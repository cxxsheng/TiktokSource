package com.tt.miniapp.game;

/* loaded from: classes4.dex */
public class CallMGNavToResult {
    public String extraInfo;
    public boolean success;

    public CallMGNavToResult(boolean z, String str) {
        this.success = z;
        if (str == null) {
            this.extraInfo = "";
        } else {
            this.extraInfo = str;
        }
    }
}
