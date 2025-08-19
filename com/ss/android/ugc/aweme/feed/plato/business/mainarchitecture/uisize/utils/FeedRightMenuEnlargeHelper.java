package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils;

import X.C0V39;
import X.C962250b2S;
import X.InterfaceC807680VfX;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.experiment.LeftHandEnlargeAb;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.ml.api.SmartOHRService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedRightMenuEnlargeHelper {
    public static final Map<FeedRightMenu, C0V39> LIZ;
    public static final Map<FeedRightMenu, InterfaceC807680VfX> LIZIZ;
    public static final Lazy LIZJ;

    @JvmStatic
    public static final boolean LIZIZ() {
        C962250b2S c962250b2SLIZ = ((SmartOHRService) LIZJ.getValue()).LIZ();
        if (c962250b2SLIZ != null && c962250b2SLIZ.LIZ() == 1) {
            return true;
        }
        return false;
    }

    static {
        FeedRightMenu feedRightMenu = FeedRightMenu.AVATAR;
        LIZ = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(feedRightMenu, new C0V39()));
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(feedRightMenu, new InterfaceC807680VfX() { // from class: X.0VfR
            @Override // X.InterfaceC807680VfX
            public final void LIZ(View root) {
                FrameLayout.LayoutParams layoutParams;
                FrameLayout.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.id__res_0x7f0a3a35);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                        layoutParams2.leftMargin += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.fy6);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 411);
                    ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                    if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
                        int i = layoutParams.leftMargin;
                        layoutParams.leftMargin = i + ((Number) aLambdaS886S0100000_22.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue() + i;
                        layoutParams.bottomMargin = 0;
                    }
                }
            }
        }), TuplesKt.to(FeedRightMenu.DIGG, new InterfaceC807680VfX() { // from class: X.0VfU
            @Override // X.InterfaceC807680VfX
            public final void LIZ(View root) {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f64);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
                    }
                }
            }
        }), TuplesKt.to(FeedRightMenu.DISLIKE, new InterfaceC807680VfX() { // from class: X.0VfV
            @Override // X.InterfaceC807680VfX
            public final void LIZ(View root) {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.f8_);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
                    }
                }
            }
        }), TuplesKt.to(FeedRightMenu.COMMENT, new InterfaceC807680VfX() { // from class: X.0VfT
            @Override // X.InterfaceC807680VfX
            public final void LIZ(View root) {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.eez);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
                    }
                }
            }
        }), TuplesKt.to(FeedRightMenu.COLLECT, new InterfaceC807680VfX() { // from class: X.0VfS
            @Override // X.InterfaceC807680VfX
            public final void LIZ(View root) {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.d68);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
                    }
                }
            }
        }), TuplesKt.to(FeedRightMenu.SHARE, new InterfaceC807680VfX() { // from class: X.0VfW
            @Override // X.InterfaceC807680VfX
            public final void LIZ(View root) {
                FrameLayout.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(root, "root");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.x62);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 411);
                    ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                    if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                        layoutParams.leftMargin += ((Number) aLambdaS886S0100000_2.invoke(Float.valueOf(LeftHandEnlargeAb.LIZJ()))).intValue();
                    }
                }
            }
        }));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(603));
    }

    @JvmStatic
    public static final void LIZ(View feedRoot, FeedRightMenu type) {
        InterfaceC807680VfX interfaceC807680VfX;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(feedRoot, "feedRoot");
        Lazy lazy = LeftHandEnlargeAb.LIZ;
        if (LeftHandEnlargeAb.LIZIZ && (interfaceC807680VfX = LIZIZ.get(type)) != null) {
            interfaceC807680VfX.LIZ(feedRoot);
        }
    }
}
