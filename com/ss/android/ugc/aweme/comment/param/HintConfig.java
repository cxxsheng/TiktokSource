package com.ss.android.ugc.aweme.comment.param;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class HintConfig {
    public boolean LIZ = true;
    public String LIZIZ = "";
    public String LIZJ = "";

    public final void customAllHint(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.LIZIZ = str;
        this.LIZJ = str;
    }
}
