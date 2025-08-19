package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C09C7;
import X.C1694970u6G;
import X.C1698990uCk;
import X.C1699130uCy;
import X.C509940JsT;
import X.C849320XDj;
import Y.ACListenerS45S0200000_33;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.payment.mix.PaymentContentType;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ChargeStrategyStruct;
import com.ss.ugc.aweme.MixChargeStruct;
import com.vivo.push.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AbsSplitMixBottomPresenter extends QPresenter {
    public final Fragment a;
    public LandscapeFeedItem b;
    public final Lazy c;
    public C09C7 d;
    public final Lazy e;
    public TextView f;
    public View g;
    public View h;

    public void X(boolean z) {
    }

    public final LandscapeActivityVM U() {
        return (LandscapeActivityVM) this.c.getValue();
    }

    public final C849320XDj V() {
        return (C849320XDj) this.e.getValue();
    }

    public final LandscapeFeedItem W() {
        LandscapeFeedItem landscapeFeedItem = this.b;
        if (landscapeFeedItem != null) {
            return landscapeFeedItem;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C09C7 c09c7 = this.d;
        if (c09c7 != null) {
            EventBusWrapper.unregister(c09c7);
        }
        this.d = null;
    }

    public void Z() {
        View view = this.g;
        if (view != null) {
            ViewExtensionsKt.LJIIIIZZ(view);
        }
        View view2 = this.g;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS45S0200000_33(view2, this, 9));
        }
    }

    public void a0() {
        MixStruct mixInfo;
        TextView textView;
        TextView textView2;
        Aweme aweme = W().getAweme();
        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
            T(mixInfo);
            int i = 0;
            if (!C1699130uCy.LJJIIZI(mixInfo) || ((textView2 = this.f) != null && ViewExtensionsKt.isVisibile(textView2))) {
                View view = this.g;
                if (view != null) {
                    ViewExtensionsKt.makeGone(view);
                }
            } else {
                Z();
            }
            Y(mixInfo);
            View view2 = getView();
            if (!C1699130uCy.LJJIIZI(mixInfo) && !C1699130uCy.LJJIIJZLJL(mixInfo) && ((textView = this.f) == null || !ViewExtensionsKt.isVisibile(textView))) {
                i = 8;
            }
            view2.setVisibility(i);
        }
    }

    public AbsSplitMixBottomPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 503));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 506));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.b = landscapeFeedItem;
            a0();
            V().g.observe(getQContext().lifecycleOwner(), new C509940JsT(new ALambdaS917S0100000_33(this, 356)));
        }
    }

    public void T(MixStruct mixInfo) {
        String uid;
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
        TextView textView = this.f;
        MixChargeStruct mixChargeStruct = mixInfo.chargeInfo;
        ChargeStrategyStruct chargeStrategyStruct = mixInfo.chargeStrategy;
        PaymentContentType paymentContentType = PaymentContentType.MIX;
        String str = mixInfo.mixId;
        if (str == null) {
            str = "";
        }
        User user = mixInfo.author;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        iMixPaymentTagServiceLIZIZ.LJI(new C1694970u6G(textView, mixChargeStruct, chargeStrategyStruct, paymentContentType, str, uid, U().g1, U().p1, TicketEntrance.SELECTION_PANEL.getType(), null, new ALambdaS864S0100000_33(this, BuildConfig.VERSION_CODE), new ALambdaS864S0100000_33(this, 505), true, U().L, Boolean.valueOf(C1699130uCy.LJIJ(mixInfo)), null, null, null, null, mixInfo, null, null, 3637248), true);
    }

    public void Y(MixStruct mixInfo) {
        int i;
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        View view = this.h;
        if (view != null) {
            C09C7 c09c7 = new C09C7(this.a, view, U().g1, U().p1, W().getAweme(), U().P3, U().V3, U().b4, new ALambdaS917S0100000_33(this, 355));
            this.d = c09c7;
            c09c7.LIZ(mixInfo);
            View view2 = this.h;
            if (view2 != null) {
                if (C1699130uCy.LJJIIJZLJL(mixInfo)) {
                    i = 0;
                } else {
                    i = 8;
                }
                view2.setVisibility(i);
            }
        }
    }
}
