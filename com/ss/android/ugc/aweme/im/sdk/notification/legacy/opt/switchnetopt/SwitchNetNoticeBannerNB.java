package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt;

import X.C0XNL;
import X.C855730Xaq;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTMultiNetwork;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.utils.DateUtils;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1024S0100000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SwitchNetNoticeBannerNB extends BaseBannerViewNormative {
    public static final /* synthetic */ int b = 0;
    public final Function0<Unit> a;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    public final void LIZ() {
        if (TTMultiNetwork.notifySwitchToMultiNetwork(true)) {
            C855730Xaq.LIZJ.LIZLLL(1, "key_switch_net_permission_r");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("switch_status", "on");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_switch_status_change", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "clickSwitchNetPermission", "()V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("switch_status", "fail");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_switch_status_change", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "clickSwitchNetPermission", "()V", "0");
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1163a1, 0).show();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        int iLIZ = c855730Xaq.LIZ(0, "key_shown_switch_net_notice_counts_r");
        c855730Xaq.LIZLLL(iLIZ + 1, "key_shown_switch_net_notice_counts_r");
        if (iLIZ == 1) {
            c855730Xaq.LIZLLL(DateUtils.LIZIZ(System.currentTimeMillis()), "key_shown_switch_net_notice_time_r");
        }
        Boolean boolShowUserCellularEnable = PlatformAbility.LIZIZ.getLive().showUserCellularEnable();
        if (boolShowUserCellularEnable != null && boolShowUserCellularEnable.booleanValue()) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("weak_network_notification_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_page", "live")), "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "onWindowShow", "()V", "0");
        } else {
            TrackerAttributionWrapper.LIZLLL("weak_network_notification_show", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.switchnetopt.SwitchNetNoticeBannerNB", "onWindowShow", "()V", "0");
        }
        super.onWindowShow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwitchNetNoticeBannerNB(SwitchNetNoticeHelper handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = new ALambdaS870S0100000_39(this, 506);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.switchnetopt.SwitchNetNoticeBannerNB", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_switchnetopt_SwitchNetNoticeBannerNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String string = getContext().getString(R.string.__res_0x7f1163a3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        BaseBannerViewNormative.setTitleMain$default(this, string, 0, 2, null);
        BaseBannerViewNormative.setDescriptionMain$default(this, getContext().getString(R.string.__res_0x7f11639f), false, 0, 6, null);
        String string2 = getContext().getString(R.string.__res_0x7f1163a0);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        BaseBannerViewNormative.setTailText$default(this, string2, false, false, 6, null);
        setTailTextClickListener(new ALambdaS1024S0100000_39(this, 9));
    }
}
