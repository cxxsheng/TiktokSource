package com.ss.android.ugc.aweme.lego.business.execution;

import com.ss.android.ugc.aweme.lego.Lego;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PageExecutionHelper {
    public static final PageExecutionHelper INSTANCE = new PageExecutionHelper();

    public final void toggle(PageExecutionType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Lego.INSTANCE.toggleExecutionLevel(type, 1);
    }
}
