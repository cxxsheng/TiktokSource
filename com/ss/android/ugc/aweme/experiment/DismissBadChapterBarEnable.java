package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

@ABKey("dismiss_bad_chapter_bar_enable")
/* loaded from: classes22.dex */
public final class DismissBadChapterBarEnable {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(271));
        LIZ = lazy;
        if (((Boolean) lazy.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad()) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
    }
}
