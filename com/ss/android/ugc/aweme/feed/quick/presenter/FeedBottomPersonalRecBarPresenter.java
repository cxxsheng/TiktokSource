package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1693080u3D;
import X.C18NZ;
import X.C21580519Qy;
import Y.ACListenerS26S0200000_13;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.Log;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPersonalRecBarPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomPersonalRecBarPresenter extends FeedKtAsyncPresenter {
    public FrameLayout q;
    public DuxTextView r;
    public DuxTextView s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10024t;
    public boolean u = true;
    public final C21580519Qy v = new C18NZ() { // from class: X.19Qy
        @Override // X.C18NZ
        public final void LJJLL(boolean z) {
            C978530bSi.LIZ.getClass();
            TransmitHandler transmitHandler = C978530bSi.LIZIZ;
            final FeedBottomPersonalRecBarPresenter feedBottomPersonalRecBarPresenter = this.a;
            transmitHandler.post(new Runnable() { // from class: X.0LuL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    feedBottomPersonalRecBarPresenter.LJJJJLI(ComplianceServiceProvider.businessService().isPersonalRecommendOn());
                }
            });
        }
    };

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        this.f10024t = false;
        this.u = true;
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.v);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        if (this.f10024t && this.u) {
            this.u = false;
            getQuery().LJJ(new ALambdaS875S0100000_44(this, 341));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bottom_bar_show", LJJJJLL(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPersonalRecBarPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomPersonalRecBarPresenter", "mobShow", "()V", "0");
        }
    }

    public final Map<String, String> LJJJJLL() {
        String aid;
        Long l;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        eventMapBuilderNewBuilder.appendParam("bar_name", "recommend_guide");
        Aweme aweme = LJJIZ().getAweme();
        String seriesId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 != null) {
            l = aweme2.authorUserId;
        } else {
            l = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", l);
        Aweme aweme3 = LJJIZ().getAweme();
        if (aweme3 != null && aweme3.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, LJJIZ().getAweme(), LJJIZ().getEventType()));
        }
        Aweme aweme4 = LJJIZ().getAweme();
        if (aweme4 != null && C1693080u3D.LJIIZILJ(aweme4)) {
            Aweme aweme5 = LJJIZ().getAweme();
            if (aweme5 != null) {
                seriesId = aweme5.getSeriesId();
            }
            eventMapBuilderNewBuilder.appendParam("playlet_id", seriesId);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    public final void LJJJJLI(boolean z) {
        if (z) {
            DuxTextView duxTextView = this.s;
            if (duxTextView != null) {
                duxTextView.setVisibility(8);
            }
            DuxTextView duxTextView2 = this.r;
            if (duxTextView2 != null) {
                duxTextView2.setText(ResUtilKt.getString(R.string.__res_0x7f111b9a));
                return;
            }
            return;
        }
        DuxTextView duxTextView3 = this.s;
        if (duxTextView3 != null) {
            duxTextView3.setVisibility(0);
        }
        DuxTextView duxTextView4 = this.r;
        if (duxTextView4 == null) {
            return;
        }
        duxTextView4.setText(ResUtilKt.getString(R.string.__res_0x7f111b9b));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Log.d("FeedBottomPersonalRecBarPresenter", "FeedBottomPersonalRecBarPresenter onSyncBind");
        this.f10024t = true;
        this.q = (FrameLayout) getQuery().LJIIJ(R.id.s_t_res_0x7f0a7eee).LJJIJL();
        this.r = (DuxTextView) getQuery().LJIIJ(R.id.s_u_res_0x7f0a7eef).LJJIJL();
        this.s = (DuxTextView) getQuery().LJIIJ(R.id.s_s_res_0x7f0a7eed).LJJIJL();
        LJJJJLI(false);
        DuxTextView duxTextView = this.s;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS26S0200000_13(duxTextView, this, 20));
        }
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.v);
    }
}
