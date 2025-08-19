package com.tt.miniapp.component.nativeview.liveplayer.scheme.cover;

import X.C0XNL;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer;
import com.tt.miniapp.component.nativeview.liveplayer.LivePlayerComponent;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.core.controller.PluginLivePlayerController;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class DigHoleLivePlayer extends CommonLivePlayer {
    public boolean com_tt_miniapp_component_nativeview_liveplayer_scheme_cover_DigHoleLivePlayer__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.CommonLivePlayer, com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_liveplayer_scheme_cover_DigHoleLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer
    public PluginLivePlayerController createLivePlayerController() {
        return new DigHoleLivePlayerController(getMComponent(), getMMiniAppContext());
    }

    public static boolean com_tt_miniapp_component_nativeview_liveplayer_scheme_cover_DigHoleLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DigHoleLivePlayer digHoleLivePlayer, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(digHoleLivePlayer.com_tt_miniapp_component_nativeview_liveplayer_scheme_cover_DigHoleLivePlayer__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, digHoleLivePlayer);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.sch6.cov.DigHoleLivePlayer", "com_tt_miniapp_component_nativeview_liveplayer_scheme_cover_DigHoleLivePlayer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DigHoleLivePlayer(AbsoluteLayout parent, LivePlayerComponent component, LivePlayerModel model) {
        super(parent, component, model);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(model, "model");
    }
}
