package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import X.C712260Rq1;
import X.C712270Rq2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyParams {
    public static final C712270Rq2 Companion = new Object() { // from class: X.0Rq2
    };
    public static final long serialVersionUID = 1;
    public C712260Rq1 tag = new C712260Rq1("", 0.0f, 0.0f);
    public String resourcePath = "";
    public String effectId = "";

    public final String getEffectId() {
        return this.effectId;
    }

    public final String getResourcePath() {
        return this.resourcePath;
    }

    public final C712260Rq1 getTag() {
        return this.tag;
    }

    public final void setEffectId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.effectId = str;
    }

    public final void setResourcePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resourcePath = str;
    }

    public final void setTag(C712260Rq1 c712260Rq1) {
        Intrinsics.checkNotNullParameter(c712260Rq1, "<set-?>");
        this.tag = c712260Rq1;
    }
}
