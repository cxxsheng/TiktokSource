package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter;

import X.C1192970h2a;
import X.C866170Xrg;
import X.InterfaceC874140YAv;
import Y.ACListenerS58S0100000_21;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.DualColumnAnchorMobFix;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.model.SearchCardStaggerModel;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardNativeAnchorPresenter;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.CardAnchorUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class SearchCardNativeAnchorPresenter extends SearchCardBasePresenter {
    public DmtTextView l;

    /* renamed from: m, reason: collision with root package name */
    public SmartImageView f9461m;
    public View n;
    public final ACListenerS58S0100000_21 o = new ACListenerS58S0100000_21(this, 44);
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 472));

    public void c0(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void d0(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public final InterfaceC874140YAv e0() {
        return (InterfaceC874140YAv) this.p.getValue();
    }

    public final void f0() {
        QLiveData<Boolean> qLiveData;
        View view = this.n;
        if (view != null) {
            view.setVisibility(8);
        }
        C866170Xrg c866170XrgU = U();
        if (c866170XrgU != null && (qLiveData = c866170XrgU.g) != null) {
            qLiveData.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.presenter.SearchCardBasePresenter
    public final void Y(SearchCardStaggerModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        final Aweme aweme = model.f8617m;
        if (aweme != null) {
            if (model.g1 == SearchCardStaggerModel.AnchorType.ANCHOR_NATIVE) {
                this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.amn);
                this.f9461m = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.aml);
                this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.anx);
                if ((this.l != null && this.f9461m != null && this.n != null) || ((Boolean) DualColumnAnchorMobFix.LIZ.getValue()).booleanValue()) {
                    if (((Boolean) DualColumnAnchorMobFix.LIZ.getValue()).booleanValue()) {
                        i0(aweme, this);
                    } else {
                        C1192970h2a.LIZ(getView(), new Runnable() { // from class: X.0Y1g
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                SearchCardNativeAnchorPresenter.i0(aweme, this);
                            }
                        });
                    }
                }
                View view = this.n;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, this.o);
                    return;
                }
                return;
            }
            f0();
        }
    }

    public static final void i0(Aweme aweme, SearchCardNativeAnchorPresenter searchCardNativeAnchorPresenter) {
        if (CardAnchorUtils.LJI(aweme)) {
            searchCardNativeAnchorPresenter.e0();
            searchCardNativeAnchorPresenter.d0(aweme);
            return;
        }
        if (CardAnchorUtils.LJFF(aweme)) {
            searchCardNativeAnchorPresenter.e0();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            return;
        }
        if (CardAnchorUtils.LJII(aweme)) {
            searchCardNativeAnchorPresenter.e0();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
        } else if (CardAnchorUtils.LJ(aweme)) {
            searchCardNativeAnchorPresenter.e0();
            Intrinsics.checkNotNullParameter(aweme, "aweme");
        } else if (CardAnchorUtils.LIZLLL(aweme)) {
            searchCardNativeAnchorPresenter.e0();
            searchCardNativeAnchorPresenter.c0(aweme);
        } else {
            searchCardNativeAnchorPresenter.f0();
        }
    }
}
