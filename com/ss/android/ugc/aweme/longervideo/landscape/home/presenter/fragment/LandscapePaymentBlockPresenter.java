package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.fragment;

import X.C1692800u2l;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1693260u3V;
import X.C1694610u5g;
import X.C1697090u9g;
import X.C1697760uAl;
import X.C2305108tq;
import X.C2305308ts;
import X.C2306208u1;
import X.C23529093s;
import Y.ACListenerS45S0200000_33;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.BuyButtonStruct;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentButtonInfo;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.EntertainmentUIConfig;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LandscapePaymentBlockPresenter extends LandscapeFragmentBasePresenter {
    public LandscapeFeedItem u;
    public boolean v;
    public final Lazy w;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJL() {
        super.LLJL();
        this.v = false;
        LLLIILIL();
    }

    public final void LLLIILIL() {
        if (Intrinsics.areEqual(LLJZIJLIL().x2.getValue(), Boolean.TRUE)) {
            getQuery().gone();
            LLJZIJLIL().x2.setValue(Boolean.FALSE);
        }
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter
    public final void LLJJL() {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        super.LLJJL();
        C1693260u3V c1693260u3V = C1693260u3V.LIZIZ;
        LandscapeFeedItem landscapeFeedItem = this.u;
        if (landscapeFeedItem == null || (aweme5 = landscapeFeedItem.getAweme()) == null || (aid = aweme5.getAid()) == null) {
            aid = "";
        }
        c1693260u3V.LJIIIIZZ(aid);
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        LandscapeFeedItem landscapeFeedItem2 = this.u;
        Aweme aweme6 = null;
        if (landscapeFeedItem2 != null) {
            aweme = landscapeFeedItem2.getAweme();
        } else {
            aweme = null;
        }
        if (c1697760uAl.LJIIL(aweme)) {
            LandscapeFeedItem landscapeFeedItem3 = this.u;
            if (landscapeFeedItem3 != null) {
                aweme2 = landscapeFeedItem3.getAweme();
            } else {
                aweme2 = null;
            }
            if (!c1697760uAl.LJIILLIIL(aweme2)) {
                LandscapeFeedItem landscapeFeedItem4 = this.u;
                if (landscapeFeedItem4 != null) {
                    aweme3 = landscapeFeedItem4.getAweme();
                } else {
                    aweme3 = null;
                }
                if (!c1697760uAl.LJI(aweme3)) {
                    LandscapeFeedItem landscapeFeedItem5 = this.u;
                    if (landscapeFeedItem5 != null) {
                        aweme6 = landscapeFeedItem5.getAweme();
                    }
                    if (!c1697760uAl.LJIIIZ(aweme6)) {
                        LLLIL();
                        LandscapeFeedItem landscapeFeedItem6 = this.u;
                        if (landscapeFeedItem6 != null && (aweme4 = landscapeFeedItem6.getAweme()) != null) {
                            c1693260u3V.LIZLLL(aweme4, LLJZ().g1, LLJZ().p1, LLJZ().P3);
                        }
                    }
                }
            }
        }
    }

    public final void LLLIL() {
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        Aweme aweme4;
        Aweme aweme5;
        String str;
        Aweme aweme6;
        EntertainmentProductStruct entertainmentProductStruct;
        C23529093s c23529093s;
        QArchLiveData<Boolean> qArchLiveData;
        C23529093s c23529093s2;
        QArchLiveData<Boolean> qArchLiveData2;
        Boolean value = LLJZIJLIL().x2.getValue();
        Boolean bool = Boolean.TRUE;
        if (!Intrinsics.areEqual(value, bool)) {
            getQuery().visible();
            LLJZIJLIL().x2.setValue(bool);
            int i = C2305108tq.LIZ;
            LandscapeFeedItem landscapeFeedItem = this.u;
            Aweme aweme7 = null;
            if (landscapeFeedItem != null) {
                aweme = landscapeFeedItem.getAweme();
            } else {
                aweme = null;
            }
            int i2 = 0;
            if (C2305108tq.LIZ(aweme) && (c23529093s = (C23529093s) this.w.getValue()) != null && (qArchLiveData = c23529093s.n) != null && Intrinsics.areEqual(qArchLiveData.getValue(), bool) && (c23529093s2 = (C23529093s) this.w.getValue()) != null && (qArchLiveData2 = c23529093s2.n) != null) {
                qArchLiveData2.setValue(Boolean.FALSE);
            }
            if (!this.v) {
                String str2 = LLJZ().g1;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                C1694610u5g c1694610u5g = C1694610u5g.LIZIZ;
                LandscapeFeedItem landscapeFeedItem2 = this.u;
                if (landscapeFeedItem2 != null) {
                    aweme2 = landscapeFeedItem2.getAweme();
                } else {
                    aweme2 = null;
                }
                eventMapBuilderNewBuilder.appendParam(c1694610u5g.LJIILL(aweme2));
                eventMapBuilderNewBuilder.appendParam("enter_from", LLJZ().g1);
                eventMapBuilderNewBuilder.appendParam("previous_page", LLJZ().p1);
                eventMapBuilderNewBuilder.appendParam("from_group_id", LLJZ().L);
                LandscapeFeedItem landscapeFeedItem3 = this.u;
                if (landscapeFeedItem3 != null) {
                    aweme3 = landscapeFeedItem3.getAweme();
                } else {
                    aweme3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_have_coupon", C1692800u2l.LIZ(aweme3) ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("is_landscape_status", ProfileManager.VERSION);
                eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) c1694610u5g.LJFF(LLJZ().x1));
                LandscapeFeedItem landscapeFeedItem4 = this.u;
                if (landscapeFeedItem4 != null && (aweme4 = landscapeFeedItem4.getAweme()) != null && aweme4.isSeriesAweme()) {
                    LandscapeFeedItem landscapeFeedItem5 = this.u;
                    if (landscapeFeedItem5 != null) {
                        aweme5 = landscapeFeedItem5.getAweme();
                    } else {
                        aweme5 = null;
                    }
                    if (C1692800u2l.LJFF(aweme5)) {
                        LandscapeFeedItem landscapeFeedItem6 = this.u;
                        if (landscapeFeedItem6 != null && (aweme6 = landscapeFeedItem6.getAweme()) != null && (entertainmentProductStruct = aweme6.entertainmentProductInfo) != null) {
                            str = entertainmentProductStruct.buyPanelSchema;
                        } else {
                            str = null;
                        }
                        if (StringExtKt.isNotNullOrEmpty(str)) {
                            i2 = 1;
                        }
                    }
                    eventMapBuilderNewBuilder.appendParam("is_balance_sufficient", i2);
                }
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                LandscapeFeedItem landscapeFeedItem7 = this.u;
                if (landscapeFeedItem7 != null) {
                    aweme7 = landscapeFeedItem7.getAweme();
                }
                C1697090u9g.LJIILJJIL(str2, "buy_complete_content_show", mapBuilder, aweme7, null);
                this.v = true;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapePaymentBlockPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 418));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        LandscapeFeedItem landscapeFeedItem2;
        Aweme aweme;
        String string;
        Aweme aweme2;
        ContentChargeStruct contentChargeStruct;
        LandscapeFeedItem landscapeFeedItem3;
        Aweme aweme3;
        EntertainmentProductStruct entertainmentProductStruct;
        BuyButtonStruct buyButtonStruct;
        String str;
        Aweme aweme4;
        LandscapeFeedItem landscapeFeedItem4;
        Aweme aweme5;
        EntertainmentUIConfig entertainmentUIConfig;
        List<EntertainmentButtonInfo> list;
        EntertainmentButtonInfo entertainmentButtonInfo;
        Aweme aweme6;
        Aweme aweme7;
        EntertainmentUIConfig entertainmentUIConfig2;
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().gone();
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
            this.u = landscapeFeedItem;
            if (!C2305308ts.LIZ(landscapeFeedItem.getAweme()) && (landscapeFeedItem2 = this.u) != null && (aweme = landscapeFeedItem2.getAweme()) != null && C1693090u3E.LJII(aweme)) {
                TextView textView = (TextView) getQuery().find(R.id.s6r).view();
                LandscapeFeedItem landscapeFeedItem5 = this.u;
                if (landscapeFeedItem5 != null && (aweme6 = landscapeFeedItem5.getAweme()) != null && C1693080u3D.LJFF(aweme6)) {
                    LandscapeFeedItem landscapeFeedItem6 = this.u;
                    if (landscapeFeedItem6 == null || (aweme7 = landscapeFeedItem6.getAweme()) == null || (entertainmentUIConfig2 = aweme7.entertainmentUiConfig) == null || (string = entertainmentUIConfig2.landMaskText) == null) {
                        string = "";
                    }
                } else {
                    LandscapeFeedItem landscapeFeedItem7 = this.u;
                    if (landscapeFeedItem7 == null || (aweme2 = landscapeFeedItem7.getAweme()) == null || (contentChargeStruct = aweme2.chargeInfo) == null || (string = contentChargeStruct.maskText) == null || string.length() <= 0) {
                        string = getQContext().context().getString(R.string.__res_0x7f115570);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                textView.setText(string);
                DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.s6m).view();
                LandscapeFeedItem landscapeFeedItem8 = this.u;
                if (landscapeFeedItem8 == null || (aweme4 = landscapeFeedItem8.getAweme()) == null || !C1693080u3D.LJFF(aweme4) ? (landscapeFeedItem3 = this.u) == null || (aweme3 = landscapeFeedItem3.getAweme()) == null || (entertainmentProductStruct = aweme3.entertainmentProductInfo) == null || (buyButtonStruct = entertainmentProductStruct.buttonInfo) == null || (str = buyButtonStruct.textWithPrice) == null || str.length() <= 0 : (landscapeFeedItem4 = this.u) == null || (aweme5 = landscapeFeedItem4.getAweme()) == null || (entertainmentUIConfig = aweme5.entertainmentUiConfig) == null || (list = entertainmentUIConfig.landscapeBlockButtons) == null || (entertainmentButtonInfo = (EntertainmentButtonInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || (str = entertainmentButtonInfo.text) == null) {
                    str = "购买完整版";
                }
                duxTextView.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS45S0200000_33(duxTextView, this, 8));
                LLJZIJLIL().g2.observe(getQContext().lifecycleOwner(), new C2306208u1(new ALambdaS917S0100000_33(this, 349)));
                LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2306208u1(new ALambdaS917S0100000_33(this, 350)));
            }
        }
    }
}
