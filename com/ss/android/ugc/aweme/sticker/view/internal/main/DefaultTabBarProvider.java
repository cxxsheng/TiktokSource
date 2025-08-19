package com.ss.android.ugc.aweme.sticker.view.internal.main;

import X.AbstractC1824830xTi;
import X.C1824510xTC;
import X.InterfaceC1826330xW8;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class DefaultTabBarProvider extends AbstractC1824830xTi {
    @Override // X.InterfaceC1826480xWN
    public int LJ() {
        return R.layout.__res_0x7f0d212f;
    }

    @Override // X.InterfaceC1826480xWN
    public final InterfaceC1826330xW8 LIZIZ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.lj0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return new C1824510xTC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }

    @Override // X.InterfaceC1826480xWN
    public final StyleTabLayout LIZJ(ViewGroup content) {
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.zvt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        return (StyleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
