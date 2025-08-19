package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive;

import X.AbstractC21647719h2;
import X.C089200Fb;
import X.C0O2K;
import X.C0XNL;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C1008700cFN;
import X.C13T1;
import X.C14KQ;
import X.C550160Lb9;
import X.C613690NvQ;
import X.C620150ODy;
import X.C903750ZQs;
import X.C923160a1P;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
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
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class ECLiveBoxForLynx extends IECLiveBoxView implements View.OnAttachStateChangeListener {
    public static final C0O2K p = new C0O2K();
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

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9072m;
    public final AObjectS152S0100000_14 n;
    public AbstractC21647719h2 o;

    private final boolean getSmoothEnterRoom() {
        return ((Boolean) this.l.getValue()).booleanValue();
    }

    private final boolean getSmoothEnterRoomWithAnim() {
        return ((Boolean) this.k.getValue()).booleanValue();
    }

    public final boolean getObserveMainTabChange() {
        return ((Boolean) this.f9072m.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public final void destroy() {
        releasePlayerClient("live card destroy");
        AbstractC21647719h2 abstractC21647719h2 = this.o;
        if (abstractC21647719h2 != null) {
            abstractC21647719h2.Fl1(this.n);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public final boolean playing() {
        ILivePlayerClient client;
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView == null || (client = livePlayerView.getClient()) == null || !client.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public void setStreamData(String str) {
        this.b = str;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public void setPoster(String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        this.d = poster;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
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

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public void setVolume(float f) {
        ILivePlayerClient client;
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.setPlayerVolume(f);
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public final void switchResolution(String resolution) {
        ILivePlayerClient client;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.g = resolution;
        LivePlayerView livePlayerView = this.h;
        if (livePlayerView != null && (client = livePlayerView.getClient()) != null) {
            client.switchResolution(resolution);
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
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

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTabChanged(C1008700cFN event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!getObserveMainTabChange()) {
            return;
        }
        if (TextUtils.equals(event.LIZ, "MALL") || TextUtils.equals(event.LIZ, "HOME")) {
            releasePlayerClient("bottomClick");
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco4.ecl8", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomlive_ECLiveBoxForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public void setLiveData(String liveData) {
        String strLIZJ;
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        C13T1.LIZ.getClass();
        C613690NvQ c613690NvQLJ = C13T1.LJ(liveData);
        this.c = c613690NvQLJ;
        String strLIZ = null;
        if (c613690NvQLJ != null) {
            strLIZJ = c613690NvQLJ.LIZJ();
        } else {
            strLIZJ = null;
        }
        this.b = strLIZJ;
        C613690NvQ c613690NvQ = this.c;
        if (c613690NvQ != null) {
            strLIZIZ = c613690NvQ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        this.a = strLIZIZ;
        C613690NvQ c613690NvQ2 = this.c;
        if (c613690NvQ2 != null) {
            strLIZ = c613690NvQ2.LIZ();
        }
        this.g = strLIZ;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public void setMute(boolean z) {
        ILivePlayerClient client;
        ILivePlayerClient client2;
        if (z) {
            LivePlayerView livePlayerView = this.h;
            if (livePlayerView != null && (client2 = livePlayerView.getClient()) != null) {
                client2.mute("ECLiveBoxForLynx.setMute");
            }
        } else {
            LivePlayerView livePlayerView2 = this.h;
            if (livePlayerView2 != null && (client = livePlayerView2.getClient()) != null) {
                client.unmute("ECLiveBoxForLynx.setMute");
            }
        }
        this.f = z;
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public final void enterDetail(Map<String, ? extends Object> params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        Long lLIZIZ = C550160Lb9.LIZIZ(this.a);
        Object obj = params.get("schema");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (lLIZIZ != null && this.b != null && str != null) {
            boolean z = false;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_room", false, 2, null)) {
                C0O2K c0o2k = p;
                long jLongValue = lLIZIZ.longValue();
                String str2 = this.b;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                c0o2k.getClass();
                C923160a1P c923160a1PLIZIZ = C0O2K.LIZIZ(params, str, this, jLongValue, str2, context);
                if (getSmoothEnterRoomWithAnim() || getSmoothEnterRoom()) {
                    z = true;
                }
                setSharePlayer(z);
                LiveOuterService.LLLLLLIL().LJJLIL();
                C620150ODy.LIZ.LIZJ(c923160a1PLIZIZ);
                return;
            }
            if (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://aweme/detaillist", false, 2, null)) {
                return;
            }
            DetailFeedRouter.Companion companion = DetailFeedRouter.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            DetailFeedRouter detailFeedRouterBuildRoute = companion.buildRoute(context2);
            detailFeedRouterBuildRoute.withUrl(str);
            detailFeedRouterBuildRoute.open();
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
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
        IECLiveBoxView.handlePoster$default(this, false, 1, null);
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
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
        ALog.i("ec_mall_homepage_live_card_preview_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (livePlayerView = this.h) != null) {
            livePlayerView.release();
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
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
        ALog.i("ec_mall_homepage_live_card_preview_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (livePlayerView = this.h) != null) {
            livePlayerView.stop();
        }
    }

    @Override // com.bytedance.android.ec.host.api.ui.xelement.IECLiveBoxView
    public final void stream(Function2<? super String, ? super Map<String, ? extends Object>, Unit> sendCustomEvents) {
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
            obj = mapLIZIZ.get("ec_mall_homepage_live_card_preview");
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
                obj2 = map.get("ec_mall_homepage_live_card_preview");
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.xe.eco4.ecl8", "str1", "java/lang/Throwable", ProfileManager.VERSION);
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
        if (str == null) {
            if (str3 == null) {
                str = this.g;
                if (str == null) {
                    str = "";
                }
            } else {
                str = str3;
            }
        }
        builder.getClass();
        builder.LIZIZ = str;
        LiveRequest liveRequestBuild = builder.build();
        LivePlayerView livePlayerView4 = this.h;
        if (livePlayerView4 != null && (client = livePlayerView4.getClient()) != null) {
            client.stream(liveRequestBuild, new ALambdaS475S0200000_2(this, (ECLiveBoxForLynx) sendCustomEvents, (Function2<? super String, ? super Map<String, ? extends Object>, Unit>) 20));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLiveBoxForLynx(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 2;
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.i = remoteImageView;
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        this.j = C0ZP6.LIZ("ec_mall_homepage_live_card_preview");
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(524));
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(523));
        this.f9072m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(522));
        this.n = new AObjectS152S0100000_14(this, 363);
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
        EventBusWrapper.register(this);
        final ALambdaS539S0200000_14 aLambdaS539S0200000_14 = new ALambdaS539S0200000_14(context, this, 151);
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Jat
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS539S0200000_14.invoke();
                }
            });
        } else {
            aLambdaS539S0200000_14.invoke();
        }
    }
}
