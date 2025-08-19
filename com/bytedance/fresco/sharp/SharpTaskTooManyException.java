package com.bytedance.fresco.sharp;

/* loaded from: classes32.dex */
public class SharpTaskTooManyException extends Exception {
    public int mCode;

    public int getCode() {
        return this.mCode;
    }

    public SharpTaskTooManyException() {
        this.mCode = -1;
    }

    public SharpTaskTooManyException(String str) {
        super(str);
        this.mCode = -1;
    }

    public SharpTaskTooManyException(int i, String str) {
        super(str);
        this.mCode = i;
    }
}
