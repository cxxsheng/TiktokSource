package com.ss.android.ugc.aweme.feed.model;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes18.dex */
public final class ShareAwemeRiskWarnClickListener {
    public Function0<Unit> callback;

    public final void LIZ() {
        Function0<Unit> function0 = this.callback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LIZIZ(Function0<Unit> function0) {
        this.callback = function0;
    }
}
