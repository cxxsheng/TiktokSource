package com.bytedance.fresco.sr;

/* loaded from: classes32.dex */
public class SRTaskTooManyException extends Exception {
    public int mCode;

    public int getCode() {
        return this.mCode;
    }

    public SRTaskTooManyException() {
        this.mCode = -1;
    }

    public SRTaskTooManyException(String str) {
        super(str);
        this.mCode = -1;
    }

    public SRTaskTooManyException(int i, String str) {
        super(str);
        this.mCode = i;
    }
}
