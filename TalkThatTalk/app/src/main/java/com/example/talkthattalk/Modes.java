package com.example.talkthattalk;

public enum Modes {
    MUSIC_PARTY,
    TALK;

    public static Modes curMode = TALK;

    public static void setMode (Modes mode) {curMode = mode;}

}
