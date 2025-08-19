package com.ss.android.ugc.aweme.feed.danmaku.presenter;

import X.AbstractC2339708zQ;
import X.C03K0;
import X.C0XAI;
import X.C1025120cfr;
import X.C1227850hwq;
import X.C1318760kJT;
import X.C1681970tlI;
import X.C1694320u5D;
import X.C16EO;
import X.C1972707hK;
import X.C2396821IlR;
import X.C848010X8i;
import X.C848300X9l;
import X.C848450XAa;
import X.C946670adK;
import X.InterfaceC1297170jke;
import Y.AObjectS158S0100000_20;
import Y.AObjectS76S0200000_20;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuConfig;
import com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuVisibilityFrameLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.pad_api.business.tab.IPadBottomTabService;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DanVerticalVisiblePresenter extends AbstractC2339708zQ {
    public final String b;
    public final String c;
    public final DanVerticalGuidePresenter d;
    public final View e;
    public C0XAI f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        super.onUnBind();
        C0XAI c0xai = this.f;
        QModel qModelLk1 = null;
        if (c0xai != null) {
            qModelLk1 = c0xai.Lk1();
        }
        if ((qModelLk1 instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModelLk1) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
            C848450XAa.LIZ(c1318760kJT, 8);
        }
    }

    public final boolean V() {
        if (!(getQContext().activityNullable() instanceof IMainActivity)) {
            return false;
        }
        IPadBottomTabService.Companion companion = IPadBottomTabService.LIZ;
        if (companion.getInstance().LIZ(getQContext().activity()) != 4 && companion.getInstance().LIZ(getQContext().activity()) != 3) {
            return false;
        }
        return true;
    }

    public final void W() {
        String aid;
        Aweme aweme;
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(this.b);
        C0XAI c0xai = this.f;
        if (c0xai != null && (aweme = c0xai.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (danmakuConfigLIZIZ.LJFF(aid) && !V()) {
            getView().setVisibility(0);
            U();
        } else {
            getView().setVisibility(8);
        }
    }

    public final void U() {
        String aid;
        C0XAI c0xai = this.f;
        if (c0xai != null && getView().getVisibility() == 0 && c0xai.rK()) {
            String strLIZIZ = C1972707hK.LIZ.LIZIZ(C16EO.LJJIIZ(c0xai.getPageType(), c0xai.getAweme()));
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("enter_from", c0xai.getEventType());
            Aweme aweme = c0xai.getAweme();
            String authorUid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            pairArr[1] = TuplesKt.to("group_id", aid);
            pairArr[2] = TuplesKt.to("account_type", c0xai.ha1());
            Aweme aweme2 = c0xai.getAweme();
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            pairArr[3] = TuplesKt.to("author_id", authorUid);
            pairArr[4] = TuplesKt.to("log_pb", strLIZIZ);
            pairArr[5] = TuplesKt.to("danmaku_pub_show_style", this.c);
            pairArr[6] = TuplesKt.to("ad_type", String.valueOf(C848300X9l.LIZ(c0xai.getAweme())));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("danmaku_pub_show", (Map<String, String>) MapsKt__MapsKt.mapOf(pairArr), "com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalVisiblePresenter", "com.ss.android.ugc.aweme.feed.danmaku.presenter.DanVerticalVisiblePresenter", "mobShow", "()V", "0");
        }
    }

    @Override // X.AbstractC2339708zQ
    public final void T(C0XAI model) {
        String aid;
        int i;
        DanmakuVisibilityFrameLayout danmakuVisibilityFrameLayout;
        C1025120cfr c1025120cfr;
        VideoItemParams videoItemParams;
        C1318760kJT c1318760kJT;
        Intrinsics.checkNotNullParameter(model, "model");
        this.f = model;
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(this.b);
        Aweme aweme = model.getAweme();
        String aid2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean zLJFF = danmakuConfigLIZIZ.LJFF(aid);
        View view = getView();
        if (zLJFF) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (ViewExtensionsKt.isVisibile(getView())) {
            Fragment fragmentLJJLIL = model.LJJLIL();
            if (fragmentLJJLIL instanceof C1025120cfr) {
                c1025120cfr = (C1025120cfr) fragmentLJJLIL;
            } else {
                c1025120cfr = null;
            }
            Aweme aweme2 = model.getAweme();
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            C946670adK.LIZIZ(c1025120cfr, aid2);
            QModel qModelLk1 = model.Lk1();
            if ((qModelLk1 instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModelLk1) != null && (c1318760kJT = videoItemParams.mDataCenter) != null) {
                C848450XAa.LIZ(c1318760kJT, 0);
            }
        }
        if (V()) {
            getView().setVisibility(8);
        }
        DanVerticalGuidePresenter danVerticalGuidePresenter = this.d;
        if (danVerticalGuidePresenter != null) {
            danVerticalGuidePresenter.a0();
        }
        boolean zRK = model.rK();
        this.g = zRK;
        if (zRK) {
            U();
        }
        View view2 = getView();
        if ((view2 instanceof DanmakuVisibilityFrameLayout) && (danmakuVisibilityFrameLayout = (DanmakuVisibilityFrameLayout) view2) != null) {
            danmakuVisibilityFrameLayout.setOnVisibilityChangeListener(new ALambdaS886S0100000_2(this, 216));
        }
    }

    @Override // X.AbstractC2339708zQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Lazy<Float> lazy = DanmakuConfig.LJIILJJIL;
        DanmakuConfig danmakuConfigLIZIZ = C848010X8i.LIZIZ(this.b);
        danmakuConfigLIZIZ.LJIIIZ(fragment, new AObjectS76S0200000_20(danmakuConfigLIZIZ, this, 5), false);
        C0XAI c0xai = this.f;
        if (c0xai != null) {
            c0xai.wA0(fragment, new AObjectS158S0100000_20(this, 22));
        }
        if (C2396821IlR.LIZIZ.LJJIFFI() && (getQContext().activityNullable() instanceof IMainActivity)) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(fragment);
            InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0XCu
                @Override // X.InterfaceC1297170jke
                public final void onChange(C1I11 windowSizeUpdate) {
                    Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                    this.LIZ.W();
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJ(c1227850hwq, false, interfaceC1297170jke);
            MutableLiveData<C1681970tlI> mutableLiveDataLJJIII = IPadMultiScreenDelegate.INSTANCE.LJJIII(getQContext().activity());
            if (mutableLiveDataLJJIII != null) {
                mutableLiveDataLJJIII.observe(getQContext().lifecycleOwner(), new C03K0(new ALambdaS904S0100000_20(this, 133)));
            }
            ((C1694320u5D) ViewModelProviders.of(getQContext().activity()).get(C1694320u5D.class)).a.observe(getQContext().lifecycleOwner(), new C03K0(new ALambdaS904S0100000_20(this, 134)));
        }
    }

    public DanVerticalVisiblePresenter(String configKey, DanVerticalGuidePresenter danVerticalGuidePresenter, View view) {
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        this.b = configKey;
        this.c = "3";
        this.d = danVerticalGuidePresenter;
        this.e = view;
    }
}
