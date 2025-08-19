package com.bytedance.android.livesdk.projectmode;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class DslDebugInfoData {
    public String LIZ = "";
    public String LIZIZ = "";
    public Function1<? super String, Unit> LIZJ;

    public final String getData() {
        return this.LIZIZ;
    }

    public final Function1<String, Unit> getRefreshFunc() {
        return this.LIZJ;
    }

    public final String getTemplateData() {
        return this.LIZ;
    }

    public final void setRefreshFunc(Function1<? super String, Unit> function1) {
        this.LIZJ = function1;
    }

    public final void setData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void setTemplateData(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }
}
