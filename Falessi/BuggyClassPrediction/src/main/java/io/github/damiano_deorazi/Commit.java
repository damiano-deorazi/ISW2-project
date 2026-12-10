package io.github.damiano_deorazi;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Commit {
    private String message ;
    private String diff; //intero codice del commit
    private String List<FileDif> changedFiles;
    private String id;
    private String author;
    private ArrayList<String> tags;
    private LocalDateTime date;
}
