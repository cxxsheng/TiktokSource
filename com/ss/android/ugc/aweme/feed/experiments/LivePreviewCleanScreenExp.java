package com.ss.android.ugc.aweme.feed.experiments;

import X.C916510Zqg;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("live_preview_clean_screen")
/* loaded from: classes16.dex */
public final class LivePreviewCleanScreenExp {

    @Group(isDefault = true, value = "关闭")
    public static final C916510Zqg LIZ = new C916510Zqg(false, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(785));

    public static final C916510Zqg LIZ() {
        return (C916510Zqg) LIZIZ.getValue();
    }
}
