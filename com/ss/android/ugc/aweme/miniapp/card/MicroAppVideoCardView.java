package com.ss.android.ugc.aweme.miniapp.card;

import X.C0XNL;
import X.C146D;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp.utils.MiniAppDataUtils;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.model.Scene;
import com.ss.android.ugc.aweme.miniapp_api.model.params.ExtraParams;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import defpackage.v2;

/* loaded from: classes40.dex */
public class MicroAppVideoCardView extends ConstraintLayout {
    public static final /* synthetic */ int k = 0;
    public boolean a;
    public boolean b;
    public final View c;
    public final AnimatedImageView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final ImageView h;
    public C146D i;
    public OnClickCloseListener j;

    public interface OnClickCloseListener {
        void onClickClose();
    }

    public MicroAppVideoCardView() {
        throw null;
    }

    public void setOnClickCloseListener(OnClickCloseListener onClickCloseListener) {
        this.j = onClickCloseListener;
    }

    public MicroAppVideoCardView(Context context) {
        this(context, 0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.car.MicroAppVideoCardView", "com_ss_android_ugc_aweme_miniapp_card_MicroAppVideoCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setInCleanMode(boolean z) {
        this.b = z;
        if (!MiniAppDataUtils.LIZIZ(this.i.getAweme())) {
            setVisibility(8);
        } else if (!z && this.a) {
            setVisibility(0);
        } else {
            setVisibility(8);
        }
    }

    public final void D1(Aweme aweme) {
        String str;
        String eventType = this.i.getEventType();
        ExtraParams.Builder builder = new ExtraParams.Builder();
        builder.position("in_video_tag");
        builder.groupId(aweme.getAid());
        builder.enterFrom(eventType);
        String str2 = Scene.FEED_DETAIL;
        builder.scene(str2);
        ExtraParams extraParamsBuild = builder.build();
        String strLIZ = MiniAppDataUtils.LIZ(aweme);
        MiniAppServiceProxy.inst().getService().openMiniApp(getContext(), MiniAppDataUtils.LIZ(aweme), extraParamsBuild);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("mp_id", BdpApiUtils.getAppId(strLIZ));
        eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilderNewBuilder.appendParam("position", "transform_card");
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        eventMapBuilderNewBuilder.appendParam(com.bytedance.scene.Scene.SCENE_SERVICE, str2);
        if (BdpApiUtils.isMicroGameSchema(strLIZ)) {
            str = "micro_game";
        } else {
            str = "micro_app";
        }
        eventMapBuilderNewBuilder.appendParam("_param_for_special", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView", "com.ss.android.ugc.aweme.miniapp.card.MicroAppVideoCardView", "openMiniApp", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
        if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
            FeedRawAdLogServiceImpl.LJLLI().LIZIZ(getContext(), aweme, "draw_ad");
        }
    }

    public MicroAppVideoCardView(Context context, int i) {
        super(context, null, 0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0957, this);
        this.c = viewInflate;
        this.d = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q_f_res_0x7f0a7262);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q_d_res_0x7f0a7260);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q_e_res_0x7f0a7261);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q_g_res_0x7f0a7263);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q_c_res_0x7f0a725f);
    }
}
