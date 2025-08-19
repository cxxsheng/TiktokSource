package com.bytedance.android.livesdkapi.model;

/* loaded from: classes16.dex */
public class ErrorBackendItem extends BackendItem {
    public long errorCode;
    public String errorMsg;

    public ErrorBackendItem() {
        super("", "", 0, 0L, 0L, 0L, 0L, null);
        this.errorMsg = "";
    }

    public ErrorBackendItem(String str, String str2, int i) {
        super(str, str2, i, 0L, 0L, 0L, 0L, null);
        this.errorMsg = "";
    }

    public ErrorBackendItem(String str, String str2, int i, long j, String str3) {
        super(str, str2, i, 0L, 0L, 0L, 0L, null);
        this.errorCode = j;
        this.errorMsg = str3;
    }
}
