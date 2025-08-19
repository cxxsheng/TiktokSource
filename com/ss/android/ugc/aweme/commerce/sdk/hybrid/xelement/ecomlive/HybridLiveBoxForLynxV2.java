package com.ss.android.ugc.aweme.commerce.sdk.hybrid.xelement.ecomlive;

import X.C089200Fb;
import X.C0O2L;
import X.C0XNL;
import X.C13T1;
import X.C550160Lb9;
import X.C613670NvO;
import X.C613690NvQ;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.adapter.api.player.IECPlayerView;
import com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import defpackage.v2;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridLiveBoxForLynxV2 extends IHybridLiveBoxView implements View.OnAttachStateChangeListener {
    public static final Lazy<Boolean> l = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(526));

    /* renamed from: m, reason: collision with root package name */
    public static final Lazy<Boolean> f9073m = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(525));
    public static final WeakHashMap<String, IECPlayerView> n = new WeakHashMap<>();
    public String a;
    public String b;
    public C613690NvQ c;
    public String d;
    public int e;
    public boolean f;
    public String g;
    public final RemoteImageView h;
    public IECPlayerView i;
    public FrameLayout j;
    public IECLivePlayerClient k;

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void destroy() {
        releasePlayerClient("live card destroy");
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final boolean playing() {
        IECLivePlayerClient iECLivePlayerClient = this.k;
        if (iECLivePlayerClient == null || !iECLivePlayerClient.isPlaying()) {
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

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setVolume(float f) {
        IECLivePlayerClient iECLivePlayerClient = this.k;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.setPlayerVolume(f);
        }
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
    public final void saveFrameV2(Function2<? super Map<String, ? extends Object>, ? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IECLivePlayerClient iECLivePlayerClient = this.k;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.saveFrameV2(callback);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void switchResolution(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        this.g = resolution;
        IECLivePlayerClient iECLivePlayerClient = this.k;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.switchResolution(resolution);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public void setMute(boolean z) {
        if (z) {
            IECLivePlayerClient iECLivePlayerClient = this.k;
            if (iECLivePlayerClient != null) {
                iECLivePlayerClient.mute();
            }
        } else {
            IECLivePlayerClient iECLivePlayerClient2 = this.k;
            if (iECLivePlayerClient2 != null) {
                iECLivePlayerClient2.unmute();
            }
        }
        this.f = z;
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void handlePoster(boolean z) {
        IECLivePlayerClient iECLivePlayerClient;
        if (z) {
            this.h.setVisibility(8);
            return;
        }
        if (TextUtils.isEmpty(this.d) || ((iECLivePlayerClient = this.k) != null && iECLivePlayerClient.isPlaying())) {
            this.h.setVisibility(8);
        } else {
            this.h.setVisibility(0);
            FrescoHelper.bindImage(this.h, this.d);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.hy.xe.eco4.hyb27", "com_ss_android_ugc_aweme_commerce_sdk_hybrid_xelement_ecomlive_HybridLiveBoxForLynxV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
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
    public final void enterDetail(Map<String, ? extends Object> params) {
        Long lLIZIZ;
        HybridLiveBoxForLynxV2 hybridLiveBoxForLynxV2;
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        String str = this.a;
        if (str != null && (lLIZIZ = C550160Lb9.LIZIZ(str)) != null) {
            long jLongValue = lLIZIZ.longValue();
            String str2 = this.b;
            if (str2 == null) {
                return;
            }
            Lazy<Boolean> lazy = l;
            if (lazy.getValue().booleanValue()) {
                hybridLiveBoxForLynxV2 = this;
            } else {
                hybridLiveBoxForLynxV2 = null;
            }
            IECLivePlayerClient iECLivePlayerClient = this.k;
            if (iECLivePlayerClient != null) {
                iECLivePlayerClient.setShouldDestroy(false);
            }
            C0O2L c0o2l = C0O2L.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (!lazy.getValue().booleanValue() && !f9073m.getValue().booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            c0o2l.getClass();
            C0O2L.LIZ(params, jLongValue, str2, context, hybridLiveBoxForLynxV2, z);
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
                    this.h.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                }
            } else if (objectfit.equals("cover")) {
                this.e = 2;
                this.h.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
            }
        } else if (objectfit.equals("inside")) {
            this.e = 0;
            this.h.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
        }
        IHybridLiveBoxView.handlePoster$default(this, false, 1, null);
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void releasePlayerClient(String str) {
        Integer numValueOf;
        IECLivePlayerClient iECLivePlayerClient;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to release the player[");
        IECLivePlayerClient iECLivePlayerClient2 = this.k;
        if (iECLivePlayerClient2 != null) {
            numValueOf = Integer.valueOf(iECLivePlayerClient2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], invoke scene: ");
        sb.append(str);
        sb.append(", sharePlayer: ");
        sb.append(getSharePlayer());
        ALog.i("ec_mall_homepage_live_card_preview_native_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (iECLivePlayerClient = this.k) != null) {
            iECLivePlayerClient.release();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void stopPlayerClient(String str) {
        Integer numValueOf;
        IECLivePlayerClient iECLivePlayerClient;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try to stop the player[");
        IECLivePlayerClient iECLivePlayerClient2 = this.k;
        if (iECLivePlayerClient2 != null) {
            numValueOf = Integer.valueOf(iECLivePlayerClient2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("], invoke scene: ");
        sb.append(str);
        sb.append(", sharePlayer: ");
        sb.append(getSharePlayer());
        ALog.i("ec_mall_homepage_live_card_preview_native_log_tag", StringBuilderCache.release(sb));
        if (!getSharePlayer() && (iECLivePlayerClient = this.k) != null) {
            iECLivePlayerClient.stop();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.ui.IHybridLiveBoxView
    public final void stream(Function2<? super String, ? super Map<String, ? extends Object>, Unit> sendCustomEvents) {
        Object objCreateFailure;
        Object obj;
        IECLivePlayerClient playerClient;
        FrameLayout view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(sendCustomEvents, "sendCustomEvents");
        if (TextUtils.isEmpty(this.b)) {
            return;
        }
        String str = this.a;
        if (str == null) {
            str = "0";
        }
        int i = this.e;
        Object obj2 = null;
        if (!TextUtils.equals("0", str)) {
            releasePlayerClient("before createPlayer");
            FrameLayout frameLayout = this.j;
            if (frameLayout != null) {
                ViewParent parent = frameLayout.getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                } else {
                    viewGroup = null;
                }
                if (Intrinsics.areEqual(viewGroup, this) && viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, frameLayout);
                }
            }
            IECPlayerView iECPlayerViewRemove = n.remove(str);
            if (iECPlayerViewRemove == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iECPlayerViewRemove = C613670NvO.LIZ(context, str);
            }
            this.i = iECPlayerViewRemove;
            if (iECPlayerViewRemove != null) {
                playerClient = iECPlayerViewRemove.getPlayerClient();
            } else {
                playerClient = null;
            }
            this.k = playerClient;
            IECPlayerView iECPlayerView = this.i;
            if (iECPlayerView != null) {
                iECPlayerView.setScaleType(i);
            }
            IECPlayerView iECPlayerView2 = this.i;
            if (iECPlayerView2 != null && (view = iECPlayerView2.getView()) != null) {
                view.setVisibility(0);
                addView(view, -1, -1);
            } else {
                view = null;
            }
            this.j = view;
        }
        try {
            HashMap map = (HashMap) ABManager.getInstance().getValueSafely(true, "ec_live_player_default_resolution", 31744, HashMap.class, C089200Fb.LIZ);
            if (map != null) {
                obj = map.get("ec_mall_homepage_live_card_preview_native");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                objCreateFailure = (String) obj;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hy.xe.eco4.hyb27", "str1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        String str2 = (String) obj2;
        ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
        builder.mute(this.f);
        String str3 = this.b;
        if (str3 == null) {
            str3 = "";
        }
        builder.streamData(str3);
        String str4 = this.g;
        if (str4 == null) {
            if (str2 == null) {
                str2 = "";
            }
        } else {
            str2 = str4;
        }
        builder.resolution(str2);
        ECLiveRequest eCLiveRequestBuild = builder.build();
        IECLivePlayerClient iECLivePlayerClient = this.k;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.stream(eCLiveRequestBuild, new ALambdaS475S0200000_2(this, (HybridLiveBoxForLynxV2) sendCustomEvents, (Function2<? super String, ? super Map<String, ? extends Object>, Unit>) 22));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridLiveBoxForLynxV2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = 2;
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.h = remoteImageView;
        addView(remoteImageView, -1, -1);
        addOnAttachStateChangeListener(this);
    }
}
