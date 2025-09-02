package com.quiz.service;

import com.quiz.model.Result;
import com.quiz.util.FileUtil;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ResultService {
    private final String RESULTS_DIR = "data/results";
    private final String RESULTS_FILE = RESULTS_DIR + File.separator + "results.csv";
    private boolean headerWritten = false;

    public ResultService() {
        FileUtil.ensureDir(RESULTS_DIR);
        File f = new File(RESULTS_FILE);
        headerWritten = f.exists() && f.length() > 0;
    }

    public void saveResult(Result result) throws IOException {
        File f = new File(RESULTS_FILE);
        boolean writeHeader = !f.exists() || f.length() == 0;
        try (FileWriter fw = new FileWriter(f, true)) {
            if (writeHeader) {
                fw.write(result.toCsvHeader() + System.lineSeparator());
            }
            fw.write(result.toCsvLine() + System.lineSeparator());
        }
    }
}
