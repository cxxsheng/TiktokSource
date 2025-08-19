package com.ss.android.ugc.aweme.homepage.caption;

import X.C0LNW;
import X.C0XUW;
import X.C0XUX;
import X.C0XYC;
import X.C0XYD;
import X.C112J;
import X.C112K;
import X.InterfaceC854670XXy;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.homepage.caption.popview.HomePageCaptionTrigger;
import java.util.List;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeCaptionAbility$showCaption$1 implements InterfaceC854670XXy {
    public final /* synthetic */ HomeCaptionAbility LIZ;
    public final /* synthetic */ C0XUW LIZIZ;
    public final /* synthetic */ C0XUX LIZJ;

    @Override // X.InterfaceC854670XXy
    public final void LIZ() {
        String type;
        List<String> list = HomeCaptionAbility.k;
        C0XYD c0xyd = this.LIZ.d;
        if (c0xyd == null || (type = c0xyd.getType()) == null) {
            type = "";
        }
        if (!list.contains(type)) {
            C0XYC c0xyc = this.LIZ.e;
            if (c0xyc != null) {
                c0xyc.LIZLLL(CaptionShowFailedReason.COMPONENT_ID_UNREGISTERED, null);
                return;
            }
            return;
        }
        FragmentActivity fragmentActivity = this.LIZ.a;
        HomePageCaptionTrigger homePageCaptionTrigger = HomePageCaptionTrigger.LIZ;
        homePageCaptionTrigger.getClass();
        PopViewManager.LJIIIIZZ(fragmentActivity, new String[]{C0LNW.LIZ(homePageCaptionTrigger)}, new ALambdaS545S0200000_20(this.LIZIZ, this.LIZJ, 63));
        C112K c112k = C112J.LIZJ;
        FragmentActivity fragmentActivity2 = this.LIZ.a;
        PopViewManager.LJIIJJI(C112K.LIZ(c112k, fragmentActivity2, fragmentActivity2), homePageCaptionTrigger);
    }

    @Override // X.InterfaceC854670XXy
    public final void LIZIZ(CaptionShowFailedReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        C0XYC c0xyc = this.LIZ.e;
        if (c0xyc != null) {
            c0xyc.LIZLLL(reason, str);
        }
        this.LIZ.LIZ();
    }

    public HomeCaptionAbility$showCaption$1(HomeCaptionAbility homeCaptionAbility, C0XUW c0xuw, C0XYC c0xyc) {
        this.LIZ = homeCaptionAbility;
        this.LIZIZ = c0xuw;
        this.LIZJ = c0xyc;
    }
}
