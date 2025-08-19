package com.tt.miniapp.component.nativeview.rtc.view;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModel;
import com.tt.miniapp.rtc.MiniAppRtcService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class RtcRoom extends FrameLayout {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public String bindUserId;
    public String curMode;
    public TextureView realView;
    public RtcRoomModel rtcRoomModel;

    public static final class Companion {
    }

    public boolean com_tt_miniapp_component_nativeview_rtc_view_RtcRoom__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public TextureView createView() {
        return null;
    }

    public String getTAG() {
        return "RtcRoom";
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_rtc_view_RtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final RtcRoomModel getRtcRoomModel() {
        RtcRoomModel rtcRoomModel = this.rtcRoomModel;
        if (rtcRoomModel != null) {
            return rtcRoomModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rtcRoomModel");
        return null;
    }

    public void removeView() {
        BdpLogger.i(getTAG(), "removeView");
        resetBindViewWithRtc(getRtcRoomModel().mode);
    }

    private final void bindViewWithRtc() {
        String str;
        this.bindUserId = getRtcRoomModel().userId;
        this.curMode = getRtcRoomModel().mode;
        MiniAppRtcService miniAppRtcService = (MiniAppRtcService) this.appContext.getService(MiniAppRtcService.class);
        String str2 = this.bindUserId;
        if (str2 != null && str2.length() != 0 && (str = this.curMode) != null && str.length() != 0) {
            String str3 = getRtcRoomModel().mode;
            if (str3 != null) {
                int iHashCode = str3.hashCode();
                TextureView textureView = null;
                if (iHashCode != -1367751899) {
                    if (iHashCode != -907689876) {
                        if (iHashCode == 112202875 && str3.equals(UGCMonitor.TYPE_VIDEO)) {
                            String tag = getTAG();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setup remote video view, user = ");
                            sb.append(getRtcRoomModel().userId);
                            BdpLogger.i(tag, StringBuilderCache.release(sb));
                            String str4 = getRtcRoomModel().userId;
                            Intrinsics.checkNotNullExpressionValue(str4, "rtcRoomModel.userId");
                            TextureView textureView2 = this.realView;
                            if (textureView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("realView");
                            } else {
                                textureView = textureView2;
                            }
                            miniAppRtcService.setRemoteVideoView(str4, textureView, false);
                            return;
                        }
                    } else if (str3.equals("screen")) {
                        String tag2 = getTAG();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("setup remote screen view, user = ");
                        sb2.append(getRtcRoomModel().userId);
                        BdpLogger.i(tag2, StringBuilderCache.release(sb2));
                        String str5 = getRtcRoomModel().userId;
                        Intrinsics.checkNotNullExpressionValue(str5, "rtcRoomModel.userId");
                        TextureView textureView3 = this.realView;
                        if (textureView3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("realView");
                        } else {
                            textureView = textureView3;
                        }
                        miniAppRtcService.setRemoteVideoView(str5, textureView, true);
                        return;
                    }
                } else if (str3.equals("camera")) {
                    String tag3 = getTAG();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("setup local video preview ,user = ");
                    sb3.append(getRtcRoomModel().userId);
                    BdpLogger.i(tag3, StringBuilderCache.release(sb3));
                    String str6 = getRtcRoomModel().userId;
                    Intrinsics.checkNotNullExpressionValue(str6, "rtcRoomModel.userId");
                    TextureView textureView4 = this.realView;
                    if (textureView4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("realView");
                    } else {
                        textureView = textureView4;
                    }
                    miniAppRtcService.setLocalVideoView(str6, textureView);
                    return;
                }
            }
            String tag4 = getTAG();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("invalid mode: ");
            sb4.append(getRtcRoomModel().mode);
            BdpLogger.i(tag4, StringBuilderCache.release(sb4));
            return;
        }
        BdpLogger.i("RtcRoom", "userId or mode has not been set yet");
    }

    public final void setRtcRoomModel(RtcRoomModel rtcRoomModel) {
        Intrinsics.checkNotNullParameter(rtcRoomModel, "<set-?>");
        this.rtcRoomModel = rtcRoomModel;
    }

    private final void resetBindViewWithRtc(String str) {
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetBindViewWithRtc, mode = ");
        sb.append(str);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        MiniAppRtcService miniAppRtcService = (MiniAppRtcService) this.appContext.getService(MiniAppRtcService.class);
        if (str != null) {
            int iHashCode = str.hashCode();
            String str2 = "";
            if (iHashCode != -1367751899) {
                if (iHashCode != -907689876) {
                    if (iHashCode == 112202875 && str.equals(UGCMonitor.TYPE_VIDEO)) {
                        String str3 = this.bindUserId;
                        if (str3 != null) {
                            str2 = str3;
                        }
                        miniAppRtcService.setRemoteVideoView(str2, null, false);
                        return;
                    }
                    return;
                }
                if (!str.equals("screen")) {
                    return;
                }
                String str4 = this.bindUserId;
                if (str4 != null) {
                    str2 = str4;
                }
                miniAppRtcService.setRemoteVideoView(str2, null, true);
                return;
            }
            if (!str.equals("camera")) {
                return;
            }
            String str5 = this.bindUserId;
            if (str5 != null) {
                str2 = str5;
            }
            miniAppRtcService.setLocalVideoView(str2, null);
        }
    }

    public void addView(RtcRoomModel rtcRoomModel) {
        Intrinsics.checkNotNullParameter(rtcRoomModel, "rtcRoomModel");
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addView, mode = ");
        sb.append(rtcRoomModel.mode);
        sb.append(",userId = ");
        sb.append(rtcRoomModel.userId);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        setRtcRoomModel(rtcRoomModel);
        TextureView textureViewCreateView = createView();
        if (textureViewCreateView != null) {
            this.realView = textureViewCreateView;
            addView(textureViewCreateView, new ViewGroup.LayoutParams(-1, -1));
            bindViewWithRtc();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcRoom(Context context, BdpAppContext appContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public static boolean com_tt_miniapp_component_nativeview_rtc_view_RtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(RtcRoom rtcRoom, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(rtcRoom.com_tt_miniapp_component_nativeview_rtc_view_RtcRoom__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, rtcRoom);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.rt.v.RtcRoom", "com_tt_miniapp_component_nativeview_rtc_view_RtcRoom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void updateView(RtcRoomModel rtcRoomModel, boolean z) {
        Intrinsics.checkNotNullParameter(rtcRoomModel, "rtcRoomModel");
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateView, mode = ");
        sb.append(rtcRoomModel.mode);
        sb.append(" userId = ");
        sb.append(rtcRoomModel.userId);
        sb.append(", forceUpdate = ");
        sb.append(z);
        BdpLogger.i(tag, StringBuilderCache.release(sb));
        setRtcRoomModel(rtcRoomModel);
        if (z) {
            BdpLogger.i(getTAG(), "force update, rebindViewWithRtc");
        } else {
            if (TextUtils.equals(rtcRoomModel.mode, this.curMode) && TextUtils.equals(rtcRoomModel.userId, this.bindUserId)) {
                return;
            }
            String tag2 = getTAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("change rtc model, rebindViewWithRtc, mode = ");
            sb2.append(rtcRoomModel.mode);
            sb2.append(", userId = ");
            sb2.append(rtcRoomModel.userId);
            BdpLogger.i(tag2, StringBuilderCache.release(sb2));
        }
        resetBindViewWithRtc(this.curMode);
        bindViewWithRtc();
    }

    public static /* synthetic */ void updateView$default(RtcRoom rtcRoom, RtcRoomModel rtcRoomModel, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            rtcRoom.updateView(rtcRoomModel, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateView");
    }
}
