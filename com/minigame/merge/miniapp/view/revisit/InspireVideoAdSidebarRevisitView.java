package com.minigame.merge.miniapp.view.revisit;

import X.C0BAJ;
import X.C0XNL;
import X.C192199101a;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.business.route.AbsSidebarRevisitService;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public final class InspireVideoAdSidebarRevisitView extends C0BAJ {
    public Map<Integer, View> b;

    @Override // X.C0BAJ
    public AbsSidebarRevisitService.AdType getAdType() {
        return AbsSidebarRevisitService.AdType.INSPIRE_VIDEO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InspireVideoAdSidebarRevisitView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d247c, this);
        this.b = new LinkedHashMap();
    }

    public final View LIZJ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0BAJ, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.mi.me.m.v.revisit.InspireVideoAdSidebarRevisitView", "com_minigame_merge_miniapp_view_revisit_InspireVideoAdSidebarRevisitView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i == 0) {
            ((LottieAnimationView) LIZJ(R.id.qxo)).cancelAnimation();
            ((LottieAnimationView) LIZJ(R.id.qxo)).setFrame(0);
            ((LottieAnimationView) LIZJ(R.id.qxo)).playAnimation();
            return;
        }
        ((LottieAnimationView) LIZJ(R.id.qxo)).cancelAnimation();
    }

    @Override // X.C0BAJ
    public final void LIZ(C192199101a config, boolean z, Function0<Unit> onInitComplete) {
        String strLIZJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(onInitComplete, "onInitComplete");
        if (config.LIZ() && (strLIZJ = config.LIZJ()) != null && !StringsKt__StringsKt.isBlank(strLIZJ) && (strLIZIZ = config.LIZIZ()) != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            ((TextView) LIZJ(R.id.qxk)).setText(config.LIZJ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.qxk), new ACListenerS19S0200000_6(this, config, 71));
            LIZJ(R.id.qxl).setVisibility(0);
        } else {
            LIZJ(R.id.qxl).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZJ(R.id.qxm), new ACListenerS43S0100000_6(this, 370));
        String strLJ = config.LJ();
        if (strLJ != null && !StringsKt__StringsKt.isBlank(strLJ)) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS311S0300000_37(this, (InspireVideoAdSidebarRevisitView) config, (C192199101a) onInitComplete, (Function0<Unit>) 22));
        }
    }
}
