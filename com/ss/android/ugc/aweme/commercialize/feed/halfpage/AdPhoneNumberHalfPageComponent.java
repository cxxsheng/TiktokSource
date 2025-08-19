package com.ss.android.ugc.aweme.commercialize.feed.halfpage;

import X.C146D;
import X.C1567350qmQ;
import X.C1567470qmc;
import X.C1572560qup;
import X.C305420BrN;
import X.C951690alQ;
import X.InterfaceC1567420qmX;
import X.InterfaceC944310aZW;
import Y.AObjectS168S0100000_31;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdPhoneNumberHalfPageComponent extends BaseAdFeedComponent {
    public C1572560qup A;
    public InterfaceC1567420qmX B;
    public final Lazy C;
    public final Lazy D;
    public C1567350qmQ E;
    public final ArrayList<String> F;
    public final AObjectS168S0100000_31 G;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.PHONE_NUMBER_HALF_PAGE;
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJL() {
        super.LJJJJL();
        C1572560qup c1572560qup = this.A;
        if (c1572560qup != null) {
            c1572560qup.a.removeObserver(this.G);
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        super.LJJJJJL();
        ((C1567470qmc) this.D.getValue()).LIZ("adtrace_select", null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        C1572560qup c1572560qup;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
            if (viewModelProviderLIZ != null) {
                c1572560qup = (C1572560qup) viewModelProviderLIZ.get(C1572560qup.class);
            } else {
                c1572560qup = null;
            }
            this.A = c1572560qup;
            if (c1572560qup != null) {
                c1572560qup.a.observe(fragment, this.G);
            }
        }
        ((C1567470qmc) this.D.getValue()).LIZ("adtrace_bind", null);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        super.LJJJJLI();
        this.B = null;
        ViewGroup viewGroup = (ViewGroup) this.C.getValue();
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        View view = (View) this.C.getValue();
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final int LJJLIIIJJIZ(Context context) {
        if (context instanceof Activity) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()).getHeight() - C305420BrN.LIZ(context);
        }
        return ScreenUtils.getScreenHeight(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdPhoneNumberHalfPageComponent(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 313));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 314));
        this.E = new C1567350qmQ();
        this.F = new ArrayList<>();
        this.G = new AObjectS168S0100000_31(this, 38);
    }
}
