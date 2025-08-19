package com.ss.android.ugc.aweme.tools.infini.effect.control;

/* loaded from: classes11.dex */
public final class PixelApplyException extends Exception {
    public final Integer code;
    public final String msg;

    public final Integer getCode() {
        return this.code;
    }

    public final String getMsg() {
        return this.msg;
    }

    public PixelApplyException(Integer num, String str) {
        super(str);
        this.code = num;
        this.msg = str;
    }
}
