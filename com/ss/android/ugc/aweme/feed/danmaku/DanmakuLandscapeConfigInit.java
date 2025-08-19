package com.ss.android.ugc.aweme.feed.danmaku;

import X.C0X8V;
import X.C830350Wb0;
import X.C848010X8i;
import X.InterfaceC830320Wax;
import X.InterfaceC848070X8o;
import android.content.Context;
import android.graphics.Typeface;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuLandscapeConfigInit implements IDanmakuConfigInit, InterfaceC848070X8o {
    public static volatile DanmakuLandscapeConfigInit LIZJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(244));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(243));

    public static DanmakuLandscapeConfigInit LJ() {
        if (LIZJ == null) {
            synchronized (DanmakuLandscapeConfigInit.class) {
                if (LIZJ == null) {
                    LIZJ = new DanmakuLandscapeConfigInit();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit
    public final String LIZ() {
        return "landscape";
    }

    @Override // X.InterfaceC848070X8o
    public final void LIZIZ() {
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZJ = C848010X8i.LIZJ("landscape");
        if (danmakuConfigLIZJ != null) {
            InterfaceC830320Wax.LIZ.getClass();
            C830350Wb0.LIZ(danmakuConfigLIZJ).LJJI(C830350Wb0.LIZ(danmakuConfigLIZJ).LJIIZILJ());
        }
    }

    @Override // X.InterfaceC848070X8o
    public final void LIZJ(ConfigContentBean configBean) {
        Intrinsics.checkNotNullParameter(configBean, "configBean");
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZJ = C848010X8i.LIZJ("landscape");
        if (danmakuConfigLIZJ != null) {
            InterfaceC830320Wax.LIZ.getClass();
            C830350Wb0.LIZ(danmakuConfigLIZJ).LJJI(configBean);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.IDanmakuConfigInit
    public final void LIZLLL(DanmakuConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        config.LJIIJ.LIZIZ = (Typeface) this.LIZ.getValue();
        config.LJII.LIZLLL = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 812, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        config.LJII.LIZLLL(UIUtils.dip2Px(applicationContext, 1.0f));
        config.LJII.LJI = UIUtils.dip2Px(applicationContext, 45.0f);
        C0X8V c0x8v = config.LJIIJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000");
        c0x8v.getClass();
        C0X8V c0x8v2 = config.LJIIJ;
        UIUtils.dip2Px(applicationContext, 0.5f);
        c0x8v2.getClass();
        InterfaceC830320Wax.LIZ.getClass();
        C830350Wb0.LIZ(config).restore();
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        config.LIZIZ = C848010X8i.LIZIZ((String) this.LIZIZ.getValue()).LJII();
    }
}
