package com.bytedance.bmf_mods_lite_api.exception;

/* loaded from: classes32.dex */
public class BmfException extends Exception {
    public int mCode;

    public int getCode() {
        return this.mCode;
    }

    public BmfException() {
        this.mCode = -1;
    }

    public BmfException(String str) {
        super(str);
        this.mCode = -1;
    }

    public BmfException(int i, String str) {
        super(str);
        this.mCode = i;
    }
}
