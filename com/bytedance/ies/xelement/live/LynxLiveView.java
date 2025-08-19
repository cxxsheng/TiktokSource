package com.bytedance.ies.xelement.live;

import X.C944080aZ9;
import Y.ARunnableS358S0100000_22;
import Y.ARunnableS46S1100000_22;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.xelement.live.LivePlayerContainer;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import com.lynx.tasm.ui.image.FrescoImageView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LynxLiveView extends LynxUI<LivePlayerContainer> implements View.OnAttachStateChangeListener {
    public static PipelineDraweeControllerBuilder j;
    public FrescoImageView a;
    public volatile String b;
    public volatile String c;
    public volatile String d;
    public volatile boolean e;
    public volatile String f;
    public volatile boolean g;
    public int h;
    public String i;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onDetach() {
        LivePlayerContainer view;
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        super.onDetach();
        this.b = null;
        if (!this.g && (view = getView()) != null && (playerView$x_element_live_release = view.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null) {
            client.stopAndRelease(getLynxContext());
        }
    }

    @LynxUIMethod
    public final void play(ReadableMap readableMap) {
        LIZJ(this.b);
    }

    public LynxLiveView(LynxContext lynxContext) {
        super(lynxContext);
        this.f = "0";
        this.h = 2;
        this.i = "";
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if (this.b != null) {
            LIZIZ(false);
            LIZJ(this.b);
        }
    }

    @LynxProp(name = "share-player")
    public final void setSharePlayer(Boolean bool) {
        boolean zBooleanValue;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.g = zBooleanValue;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        LivePlayerContainer view2;
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        if (!this.g && (view2 = getView()) != null && (playerView$x_element_live_release = view2.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null) {
            client.stopAndRelease(getLynxContext());
        }
    }

    @LynxUIMethod
    public final void pause(ReadableMap readableMap) {
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        LivePlayerContainer view = getView();
        if (view != null && (playerView$x_element_live_release = view.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null) {
            client.stop();
        }
        LIZIZ(false);
    }

    @LynxProp(name = "objectfit")
    public final void setObjectfit(String str) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LivePlayerContainer view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS46S1100000_22(this, str, 2));
                return;
            }
            return;
        }
        LIZ(str);
    }

    @LynxProp(name = "room-id")
    public final void setRoomId(String str) {
        if (str == null) {
            Lazy<Boolean> lazy = LivePlayerContainer.d;
            long j2 = LivePlayerContainer.c;
            LivePlayerContainer.c = 1 + j2;
            str = String.valueOf(j2);
        }
        this.f = str;
    }

    @LynxProp(name = "streamData")
    public final void setStreamData(String str) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LivePlayerContainer view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS46S1100000_22(this, str, 1));
                return;
            }
            return;
        }
        LIZJ(str);
    }

    @LynxUIMethod
    public final void stop(ReadableMap readableMap) {
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        LivePlayerContainer view = getView();
        if (view != null && (playerView$x_element_live_release = view.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null) {
            client.stop();
        }
        LIZIZ(false);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (j == null) {
            j = Fresco.newDraweeControllerBuilder();
        }
        this.a = new FrescoImageView(context, j, null, null, this);
        LivePlayerContainer livePlayerContainer = new LivePlayerContainer(context);
        livePlayerContainer.addOnAttachStateChangeListener(this);
        livePlayerContainer.addView(this.a, new ViewGroup.LayoutParams(-1, -1));
        return livePlayerContainer;
    }

    @LynxProp(name = "logextra")
    public final void setLogExtra(Dynamic dynamic) {
        ReadableType type;
        if (dynamic != null && (type = dynamic.getType()) != null && C944080aZ9.LIZ[type.ordinal()] == 1) {
            String string = dynamic.asMap().getString("live_stream_enter_method", "");
            Intrinsics.checkNotNullExpressionValue(string, "map.getString(\"live_stream_enter_method\", \"\")");
            this.i = string;
        }
    }

    @LynxProp(name = "poster")
    public final void setPoster(String str) {
        this.c = str;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LivePlayerContainer view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS358S0100000_22(this, 3));
                return;
            }
            return;
        }
        LIZIZ(false);
    }

    @LynxProp(name = "qualities")
    public final void setQualities(String str) {
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        this.d = str;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LivePlayerContainer view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new ARunnableS46S1100000_22(this, str, 0));
                return;
            }
            return;
        }
        LivePlayerContainer view2 = getView();
        if (view2 == null || (playerView$x_element_live_release = view2.getPlayerView$x_element_live_release()) == null || (client = playerView$x_element_live_release.getClient()) == null) {
            return;
        }
        if (str == null) {
            str = "";
        }
        client.switchResolution(str);
    }

    @LynxProp(defaultDouble = 0.0d, name = "volume")
    public final void setVolume(final float f) {
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LivePlayerContainer view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0aZ4
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbsLivePlayerView playerView$x_element_live_release2;
                        ILivePlayerClient client2;
                        LynxLiveView this$0 = this.a;
                        float f2 = f;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        LivePlayerContainer view2 = this$0.getView();
                        if (view2 != null && (playerView$x_element_live_release2 = view2.getPlayerView$x_element_live_release()) != null && (client2 = playerView$x_element_live_release2.getClient()) != null) {
                            client2.setPlayerVolume(f2);
                        }
                    }
                });
                return;
            }
            return;
        }
        LivePlayerContainer view2 = getView();
        if (view2 == null || (playerView$x_element_live_release = view2.getPlayerView$x_element_live_release()) == null || (client = playerView$x_element_live_release.getClient()) == null) {
            return;
        }
        client.setPlayerVolume(f);
    }

    public final void LIZ(String str) {
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != -1183789060) {
                if (iHashCode != 94852023) {
                    if (iHashCode == 951526612 && str.equals("contain")) {
                        this.h = 1;
                        FrescoImageView frescoImageView = this.a;
                        if (frescoImageView != null) {
                            frescoImageView.setScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                        }
                    }
                } else if (str.equals("cover")) {
                    this.h = 2;
                    FrescoImageView frescoImageView2 = this.a;
                    if (frescoImageView2 != null) {
                        frescoImageView2.setScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    }
                }
            } else if (str.equals("inside")) {
                this.h = 0;
                FrescoImageView frescoImageView3 = this.a;
                if (frescoImageView3 != null) {
                    frescoImageView3.setScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
                }
            }
        }
        LIZIZ(false);
    }

    public final void LIZIZ(boolean z) {
        LivePlayerContainer view;
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        if (z) {
            FrescoImageView frescoImageView = this.a;
            if (frescoImageView != null) {
                frescoImageView.setVisibility(8);
                return;
            }
            return;
        }
        FrescoImageView frescoImageView2 = this.a;
        if (frescoImageView2 != null) {
            frescoImageView2.setSrc(this.c);
        }
        if (!TextUtils.isEmpty(this.c) && (view = getView()) != null && (playerView$x_element_live_release = view.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null && !client.isPlaying()) {
            FrescoImageView frescoImageView3 = this.a;
            if (frescoImageView3 != null) {
                frescoImageView3.setVisibility(0);
                return;
            }
            return;
        }
        FrescoImageView frescoImageView4 = this.a;
        if (frescoImageView4 != null) {
            frescoImageView4.setVisibility(8);
        }
    }

    @LynxProp(name = "mute")
    public final void setMute(final Boolean bool) {
        AbsLivePlayerView playerView$x_element_live_release;
        ILivePlayerClient client;
        AbsLivePlayerView playerView$x_element_live_release2;
        ILivePlayerClient client2;
        boolean zBooleanValue;
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LivePlayerContainer view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable(this) { // from class: X.0aZ3
                    public final /* synthetic */ LynxLiveView b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        AbsLivePlayerView playerView$x_element_live_release3;
                        ILivePlayerClient client3;
                        AbsLivePlayerView playerView$x_element_live_release4;
                        ILivePlayerClient client4;
                        Boolean bool2 = bool;
                        LynxLiveView this$0 = this.b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                            LivePlayerContainer view2 = this$0.getView();
                            if (view2 != null && (playerView$x_element_live_release4 = view2.getPlayerView$x_element_live_release()) != null && (client4 = playerView$x_element_live_release4.getClient()) != null) {
                                client4.mute();
                                return;
                            }
                            return;
                        }
                        LivePlayerContainer view3 = this$0.getView();
                        if (view3 == null || (playerView$x_element_live_release3 = view3.getPlayerView$x_element_live_release()) == null || (client3 = playerView$x_element_live_release3.getClient()) == null) {
                            return;
                        }
                        client3.unmute();
                    }
                });
            }
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LivePlayerContainer view2 = getView();
            if (view2 != null && (playerView$x_element_live_release2 = view2.getPlayerView$x_element_live_release()) != null && (client2 = playerView$x_element_live_release2.getClient()) != null) {
                client2.mute();
            }
        } else {
            LivePlayerContainer view3 = getView();
            if (view3 != null && (playerView$x_element_live_release = view3.getPlayerView$x_element_live_release()) != null && (client = playerView$x_element_live_release.getClient()) != null) {
                client.unmute();
            }
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        this.e = zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.xelement.live.LynxLiveView.LIZJ(java.lang.String):void");
    }

    public final void sendCustomEvents(String str, Map<String, ? extends Object> map) {
        EventEmitter eventEmitter;
        int sign = getSign();
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, str, map);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
