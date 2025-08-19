package com.bytedance.android.ug.legacy.wallpaper;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("live_wall_paper_optim_vid")
/* loaded from: classes.dex */
public final class LiveWallPaperExposeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((LiveWallPaperExposeExperiment$sVid$2) new Function0<String>() { // from class: com.bytedance.android.ug.legacy.wallpaper.LiveWallPaperExposeExperiment$sVid$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            return ABManager.getInstance().getStringValue(true, "live_wall_paper_optim_vid", 31744, "");
        }
    });
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("live_wall_paper_optim_vid", 1);
}
