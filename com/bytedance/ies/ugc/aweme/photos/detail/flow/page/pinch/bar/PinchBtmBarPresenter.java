package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar;

import X.AbstractC1071370dsS;
import X.C1071640dst;
import X.C1071660dsv;
import X.C1072200dtn;
import X.C1072310dty;
import X.C1306004x5;
import X.C1663080tGp;
import X.InterfaceC1068150dnG;
import X.ViewOnTouchListenerC2204408db;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes18.dex */
public final class PinchBtmBarPresenter extends AbstractC1071370dsS {
    public View h;
    public DuxImageView i;
    public DuxImageView j;
    public final Lazy k = CommonUtilsKt.LJJIIZ(AFLambdaS322S0000000_24.get$arr$(27));
    public final OwnerViewModelLazy l = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1072200dtn.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 150), null);

    /* renamed from: m, reason: collision with root package name */
    public final OwnerViewModelLazy f7782m = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071640dst.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 151), null);
    public final OwnerViewModelLazy n = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1663080tGp.class), new ALambdaS855S0100000_24((InterfaceC1068150dnG) this, 152), null);
    public final OwnerViewModelLazy o = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS855S0100000_24(this, 149), null);
    public C1072310dty p;
    public boolean q;
    public SheetAction r;

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        this.q = false;
    }

    public final C1072200dtn LJJIZ() {
        return (C1072200dtn) this.l.getValue();
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        ((C1071640dst) this.f7782m.getValue()).d.LIZLLL(getOwner(), new C1306004x5(new ALambdaS908S0100000_24(this, 76)));
        ((C1663080tGp) this.n.getValue()).e.LIZLLL(getOwner(), new C1306004x5(new ALambdaS908S0100000_24(this, 77)));
        ((C1663080tGp) this.n.getValue()).h.LIZLLL(getOwner(), new C1306004x5(new ALambdaS908S0100000_24(this, 78)));
        ((C1071660dsv) this.o.getValue()).i.LIZLLL(getOwner(), new C1306004x5(new ALambdaS908S0100000_24(this, 79)));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJIFFI(), new View.OnClickListener() { // from class: X.04fP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1196404fP.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1196404fP viewOnClickListenerC1196404fP, View view) {
                String simpleName;
                viewOnClickListenerC1196404fP.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1196404fP.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.flo.pag.pin.bar6.PinchBtmBarPresenter$onInit$1", "com_bytedance_ies_ugc_aweme_photos_detail_flow_page_pinch_bar_PinchBtmBarPresenter$onInit$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        ViewOnTouchListenerC2204408db viewOnTouchListenerC2204408db = new ViewOnTouchListenerC2204408db(0.5f, 1.0f);
        View viewLJJII = LJJII(R.id.iw8);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewLJJII, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJII, new ACListenerS18S0200000_4(viewLJJII, this, 58));
        this.h = viewLJJII;
        DuxImageView duxImageView = (DuxImageView) LJJII(R.id.iv_play);
        duxImageView.setImageResource(R.drawable.__res_0x7f085bfb);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(duxImageView, viewOnTouchListenerC2204408db);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS61S0100000_24(this, 6));
        this.i = duxImageView;
        this.j = (DuxImageView) LJJII(R.id.nnd);
        if (PinchLargeFontExperiment.LIZ()) {
            View viewLJJII2 = LJJII(R.id.mrc);
            int i = PinchLargeFontExperiment.LIZJ;
            viewLJJII2.setPadding(i, i, i, i);
            DuxImageView duxImageView2 = this.i;
            DuxImageView duxImageView3 = null;
            if (duxImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPlay");
                duxImageView2 = null;
            }
            duxImageView2.setPadding(i, i, i, i);
            DuxImageView duxImageView4 = this.j;
            if (duxImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivDownload");
            } else {
                duxImageView3 = duxImageView4;
            }
            duxImageView3.setPadding(i, i, i, i);
        }
    }

    public final void LJJJ(Boolean bool, String str) {
        String aid;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL().getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
        C1072310dty value = ((C1071640dst) this.f7782m.getValue()).a.getValue();
        String str2 = null;
        if (value != null && (aweme = value.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("icon_name", str);
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_available", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_icon_for_visual", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarPresenter", "mobClick", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }

    public final void LJJJI(Boolean bool, String str) {
        String aid;
        Aweme aweme;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL().getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", "clear_screen_mode");
        C1072310dty value = ((C1071640dst) this.f7782m.getValue()).a.getValue();
        String str2 = null;
        if (value != null && (aweme = value.LIZ) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParamIfNotNull("icon_name", str);
        if (bool != null) {
            bool.booleanValue();
            if (bool.booleanValue()) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("is_available", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_icon_for_visual", eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.page.pinch.bar.PinchBtmBarPresenter", "mobShow", "(Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
    }
}
