package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive;

import X.C089200Fb;
import X.C0O2L;
import X.C0XNL;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C1163404a5;
import X.C13T1;
import X.C14KQ;
import X.C550160Lb9;
import X.C613690NvQ;
import X.C903750ZQs;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECLiveBoxOptimize;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridLiveBoxForLynx extends IHybridLiveBoxView implements View.OnAttachStateChangeListener {
    public String a;
    public String b;
    public C613690NvQ c;
    public String d;
    public int e;
    public boolean f;
    public String g;
    public LivePlayerView h;
    public final RemoteImageView i;
    public final C0ZP5 j;
    public final Lazy k;
    public final Lazy l;

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void saveFrameV2(Function2<? super Map<String, ? extends Object>, ? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    static {
        new Object() { // from class: X.0NCS
        };
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void destroy() {
        releasePlayerClient("live card destroy");
    }

    private final boolean getSmoothEnterRoom() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    private final boolean getSmoothEnterRoomWithAnim() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final boolean playing() {
        ILivePlayerClient client;
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView == null || (client = livePlayerView.getClient()) == null || !client.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setStreamData(String str) {
        this.b = str;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        this.d = poster;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setRoomID(String roomID) {
        Intrinsics.checkNotNullParameter(roomID, "roomID");
        this.a = roomID;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        setSharePlayer(false);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        releasePlayerClient("live card on detach");
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setVolume(float f) {
        ILivePlayerClient client;
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.setPlayerVolume(f);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void switchResolution(String resolution) {
        ILivePlayerClient client;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.g = resolution;
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.switchResolution(resolution);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void handlePoster(boolean z) {
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        if (z) {
            this.i.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(this.d) || ((livePlayerView = this.h) != null && (client = livePlayerView.getClient()) != null && client.isPlaying())) {
            this.i.setVisibility(8);
        } else {
            this.i.setVisibility(0);
            FrescoHelper.bindImage(this.i, this.d);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco4.hyb40", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomlive_HybridLiveBoxForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setLiveData(String liveData) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        C13T1.LIZ.getClass();
        C613690NvQ c613690NvQLJ = C13T1.LJ(liveData);
        this.c = c613690NvQLJ;
        String strLIZIZ = null;
        if (c613690NvQLJ != null) {
            strLIZJ = c613690NvQLJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        this.b = strLIZJ;
        C613690NvQ c613690NvQ = this.c;
        if (c613690NvQ != null) {
            strLIZIZ = c613690NvQ.LIZIZ();
        }
        this.a = strLIZIZ;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setMute(boolean z) {
        ILivePlayerClient client;
        ILivePlayerClient client2;
        if (z) {
            LivePlayerView livePlayerView = this.h;
            if (livePlayerView != null && (client2 = livePlayerView.getClient()) != null) {
                client2.mute("HybridLiveBoxForLynx.setMute");
            }
        } else {
            LivePlayerView livePlayerView2 = this.h;
            if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null) {
                client.unmute("HybridLiveBoxForLynx.setMute");
            }
        }
        this.f = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void enterDetail(Map<String, ? extends Object> params) {
        Long lLIZIZ;
        HybridLiveBoxForLynx hybridLiveBoxForLynx;
        ILivePlayerClient client;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = this.a;
        if (str != null && (lLIZIZ = C550160Lb9.LIZIZ(str)) != null) {
            long jLongValue = lLIZIZ.longValue();
            String str2 = this.b;
            if (str2 == null) {
                return;
            }
            if (getSmoothEnterRoomWithAnim()) {
                hybridLiveBoxForLynx = this;
            } else {
                hybridLiveBoxForLynx = null;
            }
            LivePlayerView livePlayerView = this.h;
            boolean z = false;
            if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
                client.setShouldDestroy(false);
            }
            C0O2L c0o2l = C0O2L.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (getSmoothEnterRoomWithAnim() || getSmoothEnterRoom()) {
                z = true;
            }
            c0o2l.getClass();
            C0O2L.LIZ(params, jLongValue, str2, context, hybridLiveBoxForLynx, z);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void handleObjectfit(String objectfit) {
        Intrinsics.checkNotNullParameter(objectfit, "objectfit");
        int iHashCode = objectfit.hashCode();
        if (iHashCode != -1183789060) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && objectfit.equals("contain")) {
                    this.e = 1;
                    this.i.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                }
            } else if (objectfit.equals("cover")) {
                this.e = 2;
                this.i.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
        } else if (objectfit.equals("inside")) {
            this.e = 0;
            this.i.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
        }
        IHybridLiveBoxView.handlePoster$default(this, false, 1, null);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void releasePlayerClient(String str) {
        Integer numValueOf;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to release the player[");
        LivePlayerView livePlayerView2 = this.h;
        if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null) {
            numValueOf = Integer.valueOf(client.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], invoke scene: ");
        sb.append(str);
        sb.append(", sharePlayer: ");
        sb.append(getSharePlayer());
        ALog.i("ec_mall_homepage_live_card_preview_native_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (livePlayerView = this.h) != null) {
            livePlayerView.release();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void stopPlayerClient(String str) {
        Integer numValueOf;
        LivePlayerView livePlayerView;
        ILivePlayerClient client;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to stop the player[");
        LivePlayerView livePlayerView2 = this.h;
        if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null) {
            numValueOf = Integer.valueOf(client.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], invoke scene: ");
        sb.append(str);
        sb.append(", sharePlayer: ");
        sb.append(getSharePlayer());
        ALog.i("ec_mall_homepage_live_card_preview_native_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (livePlayerView = this.h) != null) {
            livePlayerView.stop();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void stream(final Function2<? super String, ? super Map<String, ? extends Object>, Unit> sendCustomEvents) {
        Object obj;
        String str;
        Object objCreateFailure;
        ILivePlayerClient client;
        Object obj2;
        ViewParent parent;
        ViewGroup viewGroup;
        boolean z;
        IRenderView renderView;
        Intrinsics.checkNotNullParameter(sendCustomEvents, "sendCustomEvents");
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        String str2 = this.a;
        if (str2 == null) {
            str2 = "0";
        }
        int i = this.e;
        if (!TextUtils.equals("0", str2)) {
            releasePlayerClient("before createPlayer");
            LivePlayerView livePlayerView = this.h;
            if (livePlayerView != null) {
                parent = livePlayerView.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (Intrinsics.areEqual(viewGroup, this) && viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.h);
            }
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C0ZP5 c0zp5 = this.j;
            if (!getSmoothEnterRoomWithAnim() && !getSmoothEnterRoom()) {
                z = false;
            } else {
                z = true;
            }
            LivePlayerView livePlayerView2 = new LivePlayerView(context, new C903750ZQs(c0zp5, str2, null, z, false, true, IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW, false, 1812));
            this.h = livePlayerView2;
            IRenderView renderView2 = livePlayerView2.getRenderView();
            if (renderView2 != null) {
                renderView2.setScaleType(i);
            }
            LivePlayerView livePlayerView3 = this.h;
            if (livePlayerView3 != null && (renderView = livePlayerView3.getRenderView()) != null) {
                renderView.setVisibility(0);
            }
            addView(this.h, -1, -1);
        }
        HashMap mapLIZIZ = C14KQ.LIZIZ();
        if (mapLIZIZ != null) {
            obj = mapLIZIZ.get("ec_mall_homepage_live_card_preview_native");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        try {
            HashMap map = (HashMap) ABManager.getInstance().getValueSafely(true, "ec_live_player_default_resolution", 31744, HashMap.class, C089200Fb.LIZ);
            if (map != null) {
                obj2 = map.get("ec_mall_homepage_live_card_preview_native");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                objCreateFailure = (String) obj2;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.xe.eco4.hyb40", "str1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str3 = (String) objCreateFailure;
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.mute(this.f);
        String str4 = this.b;
        if (str4 == null) {
            str4 = "";
        }
        builder.streamData(str4);
        String str5 = this.g;
        if (str5 == null) {
            if (str == null) {
                if (str3 == null) {
                    str = "";
                } else {
                    str = str3;
                }
            }
        } else {
            str = str5;
        }
        builder.getClass();
        builder.LIZIZ = str;
        LiveRequest liveRequestBuild = builder.build();
        LivePlayerView livePlayerView4 = this.h;
        if (livePlayerView4 != null && (client = livePlayerView4.getClient()) != null) {
            client.stream(liveRequestBuild, new Function1<LifecycleOwner, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx.stream.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LifecycleOwner lifecycleOwner) {
                    IRenderView renderView3;
                    LivePlayerView livePlayerView5;
                    ILivePlayerClient client2;
                    ILivePlayerClient client3;
                    IRoomEventHub eventHub;
                    LifecycleOwner it = lifecycleOwner;
                    Intrinsics.checkNotNullParameter(it, "it");
                    LivePlayerView livePlayerView6 = HybridLiveBoxForLynx.this.h;
                    if (livePlayerView6 != null && (client3 = livePlayerView6.getClient()) != null && (eventHub = client3.getEventHub()) != null) {
                        MutableLiveData<Boolean> playing = eventHub.getPlaying();
                        if (playing != null) {
                            final Function2<String, Map<String, ? extends Object>, Unit> function2 = sendCustomEvents;
                            final HybridLiveBoxForLynx hybridLiveBoxForLynx = HybridLiveBoxForLynx.this;
                            playing.observe(it, new C1163404a5(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx.stream.1.1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                                        function2.invoke("play", null);
                                        hybridLiveBoxForLynx.handlePoster(true);
                                    } else {
                                        function2.invoke("pause", null);
                                    }
                                    return Unit.INSTANCE;
                                }
                            }));
                        }
                        MutableLiveData<Boolean> playResume = eventHub.getPlayResume();
                        if (playResume != null) {
                            final Function2<String, Map<String, ? extends Object>, Unit> function22 = sendCustomEvents;
                            playResume.observe(it, new C1163404a5(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx.stream.1.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    function22.invoke("resume", null);
                                    return Unit.INSTANCE;
                                }
                            }));
                        }
                        MutableLiveData<Boolean> playComplete = eventHub.getPlayComplete();
                        if (playComplete != null) {
                            final Function2<String, Map<String, ? extends Object>, Unit> function23 = sendCustomEvents;
                            playComplete.observe(it, new C1163404a5(new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx.stream.1.3
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    function23.invoke("ended", null);
                                    return Unit.INSTANCE;
                                }
                            }));
                        }
                        MutableLiveData<String> playerMediaError = eventHub.getPlayerMediaError();
                        if (playerMediaError != null) {
                            final Function2<String, Map<String, ? extends Object>, Unit> function24 = sendCustomEvents;
                            playerMediaError.observe(it, new C1163404a5(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx.stream.1.4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str6) {
                                    String str7 = str6;
                                    Function2<String, Map<String, ? extends Object>, Unit> function25 = function24;
                                    Pair[] pairArr = new Pair[1];
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    pairArr[0] = TuplesKt.to("msg", str7);
                                    function25.invoke("error", MapsKt__MapsKt.mutableMapOf(pairArr));
                                    return Unit.INSTANCE;
                                }
                            }));
                        }
                        MutableLiveData<String> seiUpdate = eventHub.getSeiUpdate();
                        if (seiUpdate != null) {
                            final Function2<String, Map<String, ? extends Object>, Unit> function25 = sendCustomEvents;
                            seiUpdate.observe(it, new C1163404a5(new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx.stream.1.5
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(String str6) {
                                    String str7 = str6;
                                    Function2<String, Map<String, ? extends Object>, Unit> function26 = function25;
                                    Pair[] pairArr = new Pair[1];
                                    if (str7 == null) {
                                        str7 = "";
                                    }
                                    pairArr[0] = TuplesKt.to("sei", str7);
                                    function26.invoke("sei", MapsKt__MapsKt.mutableMapOf(pairArr));
                                    return Unit.INSTANCE;
                                }
                            }));
                        }
                    }
                    LivePlayerView livePlayerView7 = HybridLiveBoxForLynx.this.h;
                    if (livePlayerView7 != null && (renderView3 = livePlayerView7.getRenderView()) != null && (livePlayerView5 = HybridLiveBoxForLynx.this.h) != null && (client2 = livePlayerView5.getClient()) != null) {
                        client2.bindRenderView(renderView3);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridLiveBoxForLynx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 2;
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.i = remoteImageView;
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        this.j = C0ZP6.LIZ("ec_mall_homepage_live_card_preview_native");
        this.k = LazyKt__LazyJVMKt.lazy((HybridLiveBoxForLynx$smoothEnterRoomWithAnim$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx$smoothEnterRoomWithAnim$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                ECLiveBoxOptimize.LIZ.getClass();
                boolean z = true;
                if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() != 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        this.l = LazyKt__LazyJVMKt.lazy((HybridLiveBoxForLynx$smoothEnterRoom$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive.HybridLiveBoxForLynx$smoothEnterRoom$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                ECLiveBoxOptimize.LIZ.getClass();
                if (((Number) ECLiveBoxOptimize.LIZIZ.getValue()).intValue() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        });
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }
}
