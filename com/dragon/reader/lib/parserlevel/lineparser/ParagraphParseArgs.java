package com.dragon.reader.lib.parserlevel.lineparser;

/* loaded from: classes.dex */
public final class ParagraphParseArgs {
    public int LIZ;
    public final int baseTextSize;
    public int paragraphCharIndex;
    public int paragraphStartIndex;
    public int paragraphId = -1;
    public int paragraphIndex = -1;
    public String fragmentId = "";

    public final int getBaseTextSize() {
        return this.baseTextSize;
    }

    public final String getFragmentId() {
        return this.fragmentId;
    }

    public final int getParagraphCharIndex() {
        return this.paragraphCharIndex;
    }

    public final int getParagraphId() {
        return this.paragraphId;
    }

    public final int getParagraphIndex() {
        return this.paragraphIndex;
    }

    public final int getParagraphStartIndex() {
        return this.paragraphStartIndex;
    }

    public final void increaseParagraphIndex() {
        this.paragraphIndex++;
    }

    public final void setFragmentId(String str) {
        this.fragmentId = str;
    }

    public final void setParagraphCharIndex(int i) {
        this.paragraphCharIndex = i;
    }

    public final void setParagraphId(int i) {
        this.paragraphId = i;
    }

    public final void setParagraphStartIndex(int i) {
        this.paragraphStartIndex = i;
    }

    public final int getAndIncreaseContentStartIndex(int i) {
        int i2 = this.LIZ;
        this.LIZ = i + i2;
        return i2;
    }

    public final int getAndIncreaseParagraphStartIndex(int i) {
        int i2 = this.paragraphStartIndex;
        this.paragraphStartIndex = i + i2;
        return i2;
    }

    public final void increaseParagraphCharIndex(int i) {
        this.paragraphCharIndex += i;
    }

    public ParagraphParseArgs(String str, int i) {
        this.baseTextSize = i;
    }
}
