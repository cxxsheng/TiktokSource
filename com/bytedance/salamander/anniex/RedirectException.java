package com.bytedance.salamander.anniex;

import X.C1F65;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class RedirectException extends Throwable {
    public static int NO_ERROR;
    public int code;
    public Throwable exception;
    public String msg;
    public static final C1F65 Companion = new Object() { // from class: X.1F65
    };
    public static int FORMAT_SCHEMA_ERROR = 5;
    public static int NO_ENTRY = 1;
    public static int NO_ENTRY_CONFIG = 3;
    public static int NO_MATCH_RULE = 4;
    public static int NO_SOURCE_CONFIG = 2;
    public static int UNKNOWN = -1;

    public int getCode() {
        return this.code;
    }

    public Throwable getException() {
        return this.exception;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setException(Throwable th) {
        this.exception = th;
    }

    public void setMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.msg = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RedirectException(int i, String msg, Throwable th) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.msg = "";
        setCode(i);
        setMsg(msg);
        setException(th);
    }
}
