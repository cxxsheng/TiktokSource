package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.card.ad.video;

import X.C2205291BCq;
import X.C2205311BCs;
import X.C847370X5w;
import X.InterfaceC2205301BCr;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AdVideoCardPresenter extends C2205311BCs {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(123));

    @Override // X.AbstractC2204171B8i
    public final void onViewAttached() {
        super.onViewAttached();
        ((InterfaceC2205301BCr) this.a.getValue()).LIZ(new C2205291BCq(getRootView(), getAweme()));
    }

    @Override // X.AbstractC2204171B8i
    public final void onViewDetached() {
        super.onViewDetached();
        ((InterfaceC2205301BCr) this.a.getValue()).LIZJ(new C2205291BCq(getRootView(), getAweme()));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        boolean zLJIIIZ = CommonAdUtilsKt.LJIIIZ(aweme);
        ((InterfaceC2205301BCr) this.a.getValue()).LIZIZ(new C2205291BCq(getRootView(), aweme), new ACListenerS40S0100000_2(this, 1523));
        ALambdaS877S0100000_46 aLambdaS877S0100000_46 = new ALambdaS877S0100000_46(this, 182);
        View rootView = getRootView();
        if (rootView != null) {
            C847370X5w.LIZIZ(aweme, rootView, true, aLambdaS877S0100000_46, new ACListenerS40S0100000_2(this, 1524));
        }
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.cxb);
        if (viewGroup != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.cyq);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (zLJIIIZ) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                return;
            } else {
                if (viewGroup == null) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getPageContext().getContext()), R.layout.__res_0x7f0d111b, viewGroup, true);
                return;
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
    }

    @Override // X.C2205311BCs
    public final void LIZ(View view, FragmentActivity activity, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (CommonAdUtilsKt.LJIIIZ(aweme)) {
            AdRouterTaskFactoryServiceImpl.LJIILIIL().LIZJ(activity, aweme);
        } else {
            RouterUtils.LIZLLL(activity, aweme, view, -1L);
        }
    }
}
