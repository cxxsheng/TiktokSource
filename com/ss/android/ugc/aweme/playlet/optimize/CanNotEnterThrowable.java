package com.ss.android.ugc.aweme.playlet.optimize;

import X.C08E7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class CanNotEnterThrowable extends Throwable {
    public final C08E7 data;
    public final String msg;

    public final C08E7 getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanNotEnterThrowable(C08E7 data, String str) {
        super(str);
        Intrinsics.checkNotNullParameter(data, "data");
        this.data = data;
        this.msg = str;
    }
}
