package com.tt.miniapp.component.nativeview.rtc.view;

import X.C0XNL;
import android.content.Context;
import android.view.MotionEvent;
import android.view.TextureView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.rtc.component.RtcRoomComponent;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class EmbedRtcRoom extends RtcRoom {
    public static final Companion Companion = new Companion();
    public final RtcRoomComponent rtcRoomComponent;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_rtc_view_EmbedRtcRoom__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom
    public String getTAG() {
        return "MiniAppRtc_EmbedRtcRoom";
    }

    @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_rtc_view_EmbedRtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom
    public TextureView createView() {
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        TextureView textureView = new TextureView(getContext().getApplicationContext());
        WebViewManager.IRender webViewRuntime = this.rtcRoomComponent.getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            String str = getRtcRoomModel().rtcId;
            Intrinsics.checkNotNullExpressionValue(str, "rtcRoomModel.rtcId");
            pluginManager.LJFF(str, new EmbedRtcRoom$createView$1$1(textureView, this), null);
        }
        return textureView;
    }

    @Override // com.tt.miniapp.component.nativeview.rtc.view.RtcRoom
    public void removeView() {
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        super.removeView();
        WebViewManager.IRender webViewRuntime = this.rtcRoomComponent.getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            String str = getRtcRoomModel().rtcId;
            Intrinsics.checkNotNullExpressionValue(str, "rtcRoomModel.rtcId");
            pluginManager.unbindSurfaceView(str);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EmbedRtcRoom(AbsoluteLayout absoluteLayout, RtcRoomComponent rtcRoomComponent) {
        Intrinsics.checkNotNullParameter(absoluteLayout, "absoluteLayout");
        Intrinsics.checkNotNullParameter(rtcRoomComponent, "rtcRoomComponent");
        Context context = absoluteLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "absoluteLayout.context");
        super(context, rtcRoomComponent.getMiniAppContext());
        this.rtcRoomComponent = rtcRoomComponent;
    }

    public static boolean com_tt_miniapp_component_nativeview_rtc_view_EmbedRtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(EmbedRtcRoom embedRtcRoom, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(embedRtcRoom.com_tt_miniapp_component_nativeview_rtc_view_EmbedRtcRoom__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, embedRtcRoom);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.rt.v.EmbedRtcRoom", "com_tt_miniapp_component_nativeview_rtc_view_EmbedRtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
