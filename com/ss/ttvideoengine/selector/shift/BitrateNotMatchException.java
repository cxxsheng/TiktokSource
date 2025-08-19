package com.ss.ttvideoengine.selector.shift;

/* loaded from: classes4.dex */
public class BitrateNotMatchException extends Exception {
    public final int code;

    public int getCode() {
        return this.code;
    }

    public BitrateNotMatchException(int i, String str) {
        super(str);
        this.code = i;
    }
}
