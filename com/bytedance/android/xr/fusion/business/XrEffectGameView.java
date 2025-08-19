package com.bytedance.android.xr.fusion.business;

import X.C0GDR;
import X.C0XNL;
import X.C1812790xAI;
import X.C1820650xMy;
import X.C1820720xN5;
import X.C1820950xNS;
import X.C1820970xNU;
import X.C1822360xPj;
import X.C1822560xQ3;
import X.C1822620xQ9;
import X.C1824700xTV;
import X.C20956082t;
import X.InterfaceC1820960xNT;
import X.InterfaceC1823210xR6;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bef.effectsdk.view.BEFView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.business.effect.XrGameExtra;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.fusion.business.XrEffectGameView;
import com.bytedance.android.xr.fusion.resource.XrEffectResourceManager;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.XrGamePlayerRole;
import com.bytedance.android.xr.xrsdk_api.model.XrGameTerminateInfo;
import com.bytedance.android.xr.xrsdk_api.model.XrGamingData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import defpackage.v2;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS86S0100100_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes31.dex */
public final class XrEffectGameView extends FrameLayout {
    public final Function0<Long> a;
    public Map<Integer, View> b;
    public volatile C1820970xNU c;
    public volatile XrGamingData d;
    public TransmitHandler e;
    public PthreadHandlerThreadV2 f;
    public InterfaceC1820960xNT g;
    public BEFView h;
    public final XrEffectGameView$listener$1 i;
    public final C1820950xNS j;
    public Long k;
    public Boolean l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class XrEffectGameResourceState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrEffectGameResourceState[] $VALUES;
        public static final XrEffectGameResourceState START_END;
        public static final XrEffectGameResourceState STATE_DESTROY;
        public static final XrEffectGameResourceState STATE_DOWNLOAD;
        public static final XrEffectGameResourceState STATE_LOADING;
        public static final XrEffectGameResourceState STATE_PAUSE;
        public static final XrEffectGameResourceState STATE_START;
        public static final XrEffectGameResourceState STATE_WAIT;
        public final int value;

        public static EnumEntries<XrEffectGameResourceState> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static XrEffectGameResourceState[] values() {
            return (XrEffectGameResourceState[]) $VALUES.clone();
        }

        static {
            XrEffectGameResourceState xrEffectGameResourceState = new XrEffectGameResourceState("STATE_DOWNLOAD", 0, 0);
            STATE_DOWNLOAD = xrEffectGameResourceState;
            XrEffectGameResourceState xrEffectGameResourceState2 = new XrEffectGameResourceState("STATE_LOADING", 1, 1);
            STATE_LOADING = xrEffectGameResourceState2;
            XrEffectGameResourceState xrEffectGameResourceState3 = new XrEffectGameResourceState("STATE_WAIT", 2, 2);
            STATE_WAIT = xrEffectGameResourceState3;
            XrEffectGameResourceState xrEffectGameResourceState4 = new XrEffectGameResourceState("STATE_START", 3, 3);
            STATE_START = xrEffectGameResourceState4;
            XrEffectGameResourceState xrEffectGameResourceState5 = new XrEffectGameResourceState("STATE_PAUSE", 4, 4);
            STATE_PAUSE = xrEffectGameResourceState5;
            XrEffectGameResourceState xrEffectGameResourceState6 = new XrEffectGameResourceState("START_END", 5, 5);
            START_END = xrEffectGameResourceState6;
            XrEffectGameResourceState xrEffectGameResourceState7 = new XrEffectGameResourceState("STATE_DESTROY", 6, -1);
            STATE_DESTROY = xrEffectGameResourceState7;
            XrEffectGameResourceState[] xrEffectGameResourceStateArr = {xrEffectGameResourceState, xrEffectGameResourceState2, xrEffectGameResourceState3, xrEffectGameResourceState4, xrEffectGameResourceState5, xrEffectGameResourceState6, xrEffectGameResourceState7};
            $VALUES = xrEffectGameResourceStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrEffectGameResourceStateArr);
        }

        public static XrEffectGameResourceState valueOf(String str) {
            return (XrEffectGameResourceState) Enum.valueOf(XrEffectGameResourceState.class, str);
        }

        public XrEffectGameResourceState(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final XrGamingData getCurrentEffectGameInfo() {
        return this.d;
    }

    public final C1820970xNU getCurrentGameResourceInfo() {
        return this.c;
    }

    public final Long getEffectHandler() {
        return this.k;
    }

    public final Function0<Long> getGetCallRoomId() {
        return this.a;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class XrGameLoadErrorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ XrGameLoadErrorType[] $VALUES;
        public static final XrGameLoadErrorType TYPE_DOWNLOAD;
        public static final XrGameLoadErrorType TYPE_GAME_LOAD;

        public static EnumEntries<XrGameLoadErrorType> getEntries() {
            return $ENTRIES;
        }

        public static XrGameLoadErrorType[] values() {
            return (XrGameLoadErrorType[]) $VALUES.clone();
        }

        static {
            XrGameLoadErrorType xrGameLoadErrorType = new XrGameLoadErrorType("TYPE_DOWNLOAD", 0);
            TYPE_DOWNLOAD = xrGameLoadErrorType;
            XrGameLoadErrorType xrGameLoadErrorType2 = new XrGameLoadErrorType("TYPE_GAME_LOAD", 1);
            TYPE_GAME_LOAD = xrGameLoadErrorType2;
            XrGameLoadErrorType[] xrGameLoadErrorTypeArr = {xrGameLoadErrorType, xrGameLoadErrorType2};
            $VALUES = xrGameLoadErrorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(xrGameLoadErrorTypeArr);
        }

        public static XrGameLoadErrorType valueOf(String str) {
            return (XrGameLoadErrorType) Enum.valueOf(XrGameLoadErrorType.class, str);
        }

        public XrGameLoadErrorType(String str, int i) {
        }
    }

    public final boolean LJ() {
        XrEffectGameResourceState xrEffectGameResourceState;
        if (this.c != null) {
            C1820970xNU c1820970xNU = this.c;
            XrEffectGameResourceState xrEffectGameResourceState2 = null;
            if (c1820970xNU != null) {
                xrEffectGameResourceState = c1820970xNU.LIZIZ;
            } else {
                xrEffectGameResourceState = null;
            }
            if (xrEffectGameResourceState != XrEffectGameResourceState.STATE_DOWNLOAD) {
                C1820970xNU c1820970xNU2 = this.c;
                if (c1820970xNU2 != null) {
                    xrEffectGameResourceState2 = c1820970xNU2.LIZIZ;
                }
                if (xrEffectGameResourceState2 == XrEffectGameResourceState.STATE_LOADING) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public final void LJFF() {
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEffectGameView_xrgame", "onDestroy", 1);
        LJIIIIZZ();
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = this.f;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quitSafely();
        }
        this.f = null;
        this.e = null;
        this.g = null;
    }

    public final boolean LIZLLL() {
        XrEffectGameResourceState xrEffectGameResourceState;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isActive, isResume = ");
        sb.append(this.l);
        sb.append(", currentGameResourceInfo?.resourceState = ");
        C1820970xNU c1820970xNU = this.c;
        XrEffectGameResourceState xrEffectGameResourceState2 = null;
        if (c1820970xNU != null) {
            xrEffectGameResourceState = c1820970xNU.LIZIZ;
        } else {
            xrEffectGameResourceState = null;
        }
        sb.append(xrEffectGameResourceState);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        C1820970xNU c1820970xNU2 = this.c;
        if (c1820970xNU2 != null) {
            xrEffectGameResourceState2 = c1820970xNU2.LIZIZ;
        }
        if (xrEffectGameResourceState2 != XrEffectGameResourceState.STATE_DESTROY) {
            return true;
        }
        return false;
    }

    public final void LJIIIIZZ() {
        Effect effect;
        C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEffectGameView_xrgame", "reset", 1);
        BEFView bEFView = this.h;
        if (bEFView != null) {
            bEFView.removeMessageListener(this.i);
        }
        BEFView bEFView2 = this.h;
        if (bEFView2 != null) {
            bEFView2.onDestroy();
        }
        C1822620xQ9.LJ(new ALambdaS867S0100000_36(this, 119));
        C1820970xNU c1820970xNU = this.c;
        if (c1820970xNU != null && (effect = c1820970xNU.LIZ) != null) {
            XrEffectResourceManager xrEffectResourceManagerLIZ = XrEffectResourceManager.LJ.LIZ();
            String effectId = effect.getEffectId();
            xrEffectResourceManagerLIZ.getClass();
            Intrinsics.checkNotNullParameter(effectId, "effectId");
            if (xrEffectResourceManagerLIZ.LIZIZ.containsKey(effectId)) {
                xrEffectResourceManagerLIZ.LIZIZ.remove(effectId);
            }
        }
        C1820970xNU c1820970xNU2 = this.c;
        if (c1820970xNU2 != null) {
            c1820970xNU2.LIZ(XrEffectGameResourceState.STATE_DESTROY);
        }
        this.h = null;
        this.c = null;
        this.d = null;
    }

    public final void LJIIJ() {
        ProgressBar progressBar = (ProgressBar) LIZ(R.id.jsq);
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        TextView textView = (TextView) LIZ(R.id.jsr);
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f11ba81, "0%"));
        }
        View viewLIZ = LIZ(R.id.jsq);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(0);
        }
        View viewLIZ2 = LIZ(R.id.jsp);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(0);
        }
        View viewLIZ3 = LIZ(R.id.jso);
        if (viewLIZ3 != null) {
            viewLIZ3.setVisibility(0);
        }
    }

    public final void setCurrentEffectGameInfo(XrGamingData xrGamingData) {
        this.d = xrGamingData;
    }

    public final void setCurrentGameResourceInfo(C1820970xNU c1820970xNU) {
        this.c = c1820970xNU;
    }

    public final void setEffectHandler(Long l) {
        this.k = l;
    }

    public static JSONObject LJI(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return new JSONObject();
        }
        try {
            return new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.bu.xre1", "pajobsaf1", "org/json/JSONException", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public final View LIZ(int i) {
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

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.bu.xre1", "com_bytedance_android_xr_fusion_business_XrEffectGameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTheEffectHandler(Long l) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTheEffectHandler, handler = ");
        sb.append(l);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        this.k = l;
        if (l != null) {
            long jLongValue = l.longValue();
            BEFView bEFView = this.h;
            if (bEFView != null) {
                bEFView.attachEffect(jLongValue);
            }
        }
    }

    public final void LIZIZ(XrGamingData gameInfo) {
        BEFView bEFView;
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exitGameRoom, gameInfo = ");
        sb.append(gameInfo);
        sb.append(", isLoading() = ");
        sb.append(LJ());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        this.d = gameInfo;
        if (!LJ() && (bEFView = this.h) != null) {
            bEFView.postMessage(20481L, 10L, 0L, "");
        }
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", "exitGameRoom end", 1);
        BEFView bEFView2 = this.h;
        if (bEFView2 != null) {
            bEFView2.setStickerPath("");
        }
    }

    public final void setJoinGameInfos(XrGamingData gameInfo) {
        XrEffectGameResourceState xrEffectGameResourceState;
        int i;
        String strLIZJ;
        String strLIZ;
        C20956082t c20956082tLIZ;
        Intrinsics.checkNotNullParameter(gameInfo, "gameInfo");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJoinGameInfos, gameInfo = ");
        sb.append(gameInfo);
        sb.append(", isLoading() = ");
        sb.append(LJ());
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        this.d = gameInfo;
        C1820970xNU c1820970xNU = this.c;
        if (c1820970xNU != null && (xrEffectGameResourceState = c1820970xNU.LIZIZ) != null && xrEffectGameResourceState.getValue() >= XrEffectGameResourceState.STATE_WAIT.getValue()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("roomId", gameInfo.getGame_room_id());
                if (gameInfo.getFrom_user_id() == XrUserManager.LIZJ()) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("master", i);
                jSONObject.put("userId", String.valueOf(XrUserManager.LIZJ()));
                C1824700xTV c1824700xTVLIZ = XrUserManager.LIZ();
                if (c1824700xTVLIZ != null) {
                    strLIZJ = c1824700xTVLIZ.LIZJ();
                } else {
                    strLIZJ = null;
                }
                jSONObject.put("userName", strLIZJ);
                C1824700xTV c1824700xTVLIZ2 = XrUserManager.LIZ();
                if (c1824700xTVLIZ2 != null && (c20956082tLIZ = c1824700xTVLIZ2.LIZ()) != null) {
                    strLIZ = c20956082tLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONObject.put("avatarUrl", strLIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.bu.xre1", "sejogainf1", "org/json/JSONException", ProfileManager.VERSION);
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEffectGameView_xrgame", "setJoinGameInfos, data = " + strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString + '}', 1);
            BEFView bEFView = this.h;
            if (bEFView != null) {
                bEFView.postMessage(20481L, 2L, 0L, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    public final void LJIIJJI(String str) {
        C1820970xNU c1820970xNU;
        Effect effect;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startPlayGame, path = ");
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        if (TextUtils.isEmpty(str)) {
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", "startPlayGame, path is Empty", 1);
            return;
        }
        View viewLIZ = LIZ(R.id.jsp);
        if (viewLIZ != null) {
            viewLIZ.setVisibility(8);
        }
        View viewLIZ2 = LIZ(R.id.jso);
        if (viewLIZ2 != null) {
            viewLIZ2.setVisibility(8);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("loadBEFView ");
        sb2.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb2), 1);
        if (this.h == null) {
            BEFView.Builder builderObtain = BEFView.Builder.obtain();
            builderObtain.setFPS(30.0d);
            builderObtain.setRenderSize(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H);
            builderObtain.setFitMode(BEFView.FitMode.NO_CLIP);
            builderObtain.setSceneKey(BEFView.BEFViewSceneKey.GAME);
            BEFView bEFViewBuild = builderObtain.build(XQContext.INSTANCE.getContextSecurity());
            this.h = bEFViewBuild;
            if (bEFViewBuild != null) {
                bEFViewBuild.addMessageListener(this.i);
            }
        }
        BEFView bEFView = this.h;
        if (bEFView != null && (c1820970xNU = this.c) != null && (effect = c1820970xNU.LIZ) != null && !TextUtils.isEmpty(effect.getSdkExtra())) {
            try {
                String strOptString = LJI(effect.getSdkExtra()).optString("befViewResRoot");
                if (!TextUtils.isEmpty(strOptString)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(effect.getUnzipPath());
                    sb3.append(File.separator);
                    sb3.append(strOptString);
                    String strRelease = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("setStickerSupportResourcePath, absolutePath = ");
                    sb4.append(strRelease);
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb4), 1);
                    bEFView.setStickerPath(strRelease);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.fus.bu.xre1", "sestisupres2pat", "java/lang/Exception", ProfileManager.VERSION);
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEffectGameView_xrgame", "fail to get sticker support resource path from sticker.sdkExtra", 1);
                bEFView.setStickerPath(effect.getUnzipPath());
            }
        }
        Long l = this.k;
        if (l != null) {
            long jLongValue = l.longValue();
            BEFView bEFView2 = this.h;
            if (bEFView2 != null) {
                bEFView2.attachEffect(jLongValue);
            }
        }
        BEFView bEFView3 = this.h;
        if (bEFView3 != null) {
            C1822620xQ9.LJ(new ALambdaS561S0200000_36(bEFView3, this, 47));
        }
        C1820970xNU c1820970xNU2 = this.c;
        if (c1820970xNU2 != null) {
            c1820970xNU2.LIZ(XrEffectGameResourceState.STATE_LOADING);
        }
    }

    public final long LIZJ(boolean z, boolean z2) {
        if (LJ()) {
            return XrGamePlayerRole.LOADING.getValue();
        }
        if (z) {
            return XrGamePlayerRole.MASTER.getValue();
        }
        if (z2) {
            return XrGamePlayerRole.PLAYER.getValue();
        }
        return XrGamePlayerRole.GUSETER.getValue();
    }

    public final void LJII(int i, Long l) {
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quitGameByEffectCallBack gameRoomId = ");
        sb.append(l);
        sb.append("， reason = ");
        sb.append(i);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        InterfaceC1820960xNT interfaceC1820960xNT = this.g;
        if (interfaceC1820960xNT != null) {
            interfaceC1820960xNT.LJ(i, l);
        }
        LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.xr.fusion.business.XrEffectGameView$listener$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0xNS] */
    public XrEffectGameView(final Context context, Function0<Long> getCallRoomId) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(getCallRoomId, "getCallRoomId");
        this.a = getCallRoomId;
        this.b = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4543, this);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("xr_effect_game_msg");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.f = pthreadHandlerThreadV2;
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "XrEffectGameView_<init>_mGameMsgHandler");
        this.e = transmitHandler;
        this.i = new BEFView.MessageListener() { // from class: com.bytedance.android.xr.fusion.business.XrEffectGameView$listener$1
            @Override // com.bef.effectsdk.view.BEFView.MessageListener
            public final void onMessageReceived(long j, final long j2, final long j3, final String str) {
                final XrEffectGameView xrEffectGameView;
                TransmitHandler transmitHandler2;
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMessageReceived ");
                sb.append(j);
                sb.append(", ");
                sb.append(j2);
                sb.append(", ");
                sb.append(j3);
                sb.append(", ");
                sb.append(str);
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
                if (j == 20481 && (transmitHandler2 = (xrEffectGameView = this.LIZ).e) != null) {
                    transmitHandler2.post(new Runnable() { // from class: com.bytedance.android.xr.fusion.business.XrEffectGameView$listener$1$onMessageReceived$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            String str2;
                            Long game_room_id;
                            XrEffectGameView xrEffectGameView2;
                            InterfaceC1820960xNT interfaceC1820960xNT;
                            boolean z;
                            InterfaceC1820960xNT interfaceC1820960xNT2;
                            InterfaceC1820960xNT interfaceC1820960xNT3;
                            InterfaceC1820960xNT interfaceC1820960xNT4;
                            InterfaceC1820960xNT interfaceC1820960xNT5;
                            InterfaceC1820960xNT interfaceC1820960xNT6;
                            InterfaceC1820960xNT interfaceC1820960xNT7;
                            XrGameAudioPreloadModel xrGameAudioPreloadModel;
                            List<String> filePaths;
                            int i;
                            InterfaceC1820960xNT interfaceC1820960xNT8;
                            Long game_room_id2;
                            InterfaceC1820960xNT interfaceC1820960xNT9;
                            Long game_room_id3;
                            InterfaceC1820960xNT interfaceC1820960xNT10;
                            Long game_room_id4;
                            boolean z2;
                            Long game_room_id5;
                            boolean z3;
                            String effectId;
                            Long game_room_id6;
                            Effect effect;
                            Long roleId;
                            long j4 = j2;
                            boolean z4 = true;
                            if (j4 == 1) {
                                if (str == null) {
                                    return;
                                }
                                XrEffectGameView xrEffectGameView3 = xrEffectGameView;
                                C1820970xNU c1820970xNU = xrEffectGameView3.c;
                                if (c1820970xNU != null) {
                                    c1820970xNU.LIZ(XrEffectGameView.XrEffectGameResourceState.STATE_WAIT);
                                }
                                InterfaceC1820960xNT interfaceC1820960xNT11 = xrEffectGameView3.g;
                                if (interfaceC1820960xNT11 != null) {
                                    interfaceC1820960xNT11.LJIILIIL();
                                }
                                XrGamingData xrGamingData = xrEffectGameView3.d;
                                String string = null;
                                String str3 = ProfileManager.VERSION;
                                if (xrGamingData != null) {
                                    Long roleId2 = xrGamingData.getRoleId();
                                    Long game_room_id7 = xrGamingData.getGame_room_id();
                                    if (roleId2 != null && roleId2.longValue() > 0 && game_room_id7 != null) {
                                        long jLongValue = game_room_id7.longValue();
                                        long jLongValue2 = roleId2.longValue();
                                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("reConnectToGame, gameRoomId = ");
                                        sb2.append(jLongValue);
                                        sb2.append(", roleId = ");
                                        sb2.append(jLongValue2);
                                        C1822560xQ3.LIZLLL(xrRtcLogger2, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb2), 1);
                                        JSONObject jSONObject = new JSONObject();
                                        try {
                                            jSONObject.put("roleId", jLongValue2);
                                            jSONObject.put("roomId", jLongValue);
                                        } catch (JSONException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.x.fus.bu.xre1", "recon9tga", "org/json/JSONException", ProfileManager.VERSION);
                                        }
                                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                        BEFView bEFView = xrEffectGameView3.h;
                                        if (bEFView != null) {
                                            bEFView.postMessage(20481L, 22L, 0L, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                        }
                                    } else {
                                        xrEffectGameView3.setJoinGameInfos(xrGamingData);
                                    }
                                }
                                XrGamingData currentEffectGameInfo = xrEffectGameView.getCurrentEffectGameInfo();
                                if (currentEffectGameInfo == null || (roleId = currentEffectGameInfo.getRoleId()) == null || roleId.longValue() <= 0) {
                                    C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                                    String strValueOf = String.valueOf(xrEffectGameView.getGetCallRoomId().invoke().longValue());
                                    C1820970xNU currentGameResourceInfo = xrEffectGameView.getCurrentGameResourceInfo();
                                    if (currentGameResourceInfo != null && (effect = currentGameResourceInfo.LIZ) != null) {
                                        effectId = effect.getEffectId();
                                    } else {
                                        effectId = null;
                                    }
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    C1820970xNU currentGameResourceInfo2 = xrEffectGameView.getCurrentGameResourceInfo();
                                    Intrinsics.checkNotNull(currentGameResourceInfo2);
                                    long j5 = jElapsedRealtime - currentGameResourceInfo2.LIZLLL;
                                    C1820970xNU currentGameResourceInfo3 = xrEffectGameView.getCurrentGameResourceInfo();
                                    if (currentGameResourceInfo3 == null || !currentGameResourceInfo3.LIZJ) {
                                        str3 = "0";
                                    }
                                    XrGamingData currentEffectGameInfo2 = xrEffectGameView.getCurrentEffectGameInfo();
                                    if (currentEffectGameInfo2 != null && (game_room_id6 = currentEffectGameInfo2.getGame_room_id()) != null) {
                                        string = game_room_id6.toString();
                                    }
                                    C1820650xMy.LIZJ(strValueOf, effectId, string, ProfileManager.VERSION, Long.valueOf(j5), str3, null, null);
                                    return;
                                }
                                return;
                            }
                            if (j4 == 3) {
                                if (j3 == 0) {
                                    String str4 = str;
                                    if (str4 == null) {
                                        return;
                                    }
                                    xrEffectGameView.getClass();
                                    JSONObject jSONObjectLJI = XrEffectGameView.LJI(str4);
                                    long jOptLong = jSONObjectLJI.optLong("roomId");
                                    long jOptLong2 = jSONObjectLJI.optLong("roleId", -1L);
                                    XrEffectGameView xrEffectGameView4 = xrEffectGameView;
                                    InterfaceC1820960xNT interfaceC1820960xNT12 = xrEffectGameView4.g;
                                    if (interfaceC1820960xNT12 != null) {
                                        xrEffectGameView4.getCurrentGameResourceInfo();
                                        interfaceC1820960xNT12.LJIILJJIL(jOptLong, jOptLong2);
                                        return;
                                    }
                                    return;
                                }
                                String str5 = str;
                                if (str5 != null) {
                                    XrEffectGameView xrEffectGameView5 = xrEffectGameView;
                                    xrEffectGameView5.getClass();
                                    xrEffectGameView5.LJII(222, Long.valueOf(XrEffectGameView.LJI(str5).optLong("roomId")));
                                    return;
                                }
                                return;
                            }
                            if (j4 == 5) {
                                String str6 = str;
                                if (str6 == null) {
                                    return;
                                }
                                xrEffectGameView.getClass();
                                JSONObject jSONObjectLJI2 = XrEffectGameView.LJI(str6);
                                long jOptLong3 = jSONObjectLJI2.optLong("roomId");
                                jSONObjectLJI2.optInt("state");
                                long jOptLong4 = jSONObjectLJI2.optLong("role");
                                int iOptInt = jSONObjectLJI2.optInt("master");
                                C1820970xNU currentGameResourceInfo4 = xrEffectGameView.getCurrentGameResourceInfo();
                                if (currentGameResourceInfo4 != null) {
                                    currentGameResourceInfo4.LIZ(XrEffectGameView.XrEffectGameResourceState.STATE_START);
                                }
                                XrGamingData currentEffectGameInfo3 = xrEffectGameView.getCurrentEffectGameInfo();
                                if (currentEffectGameInfo3 != null && (game_room_id5 = currentEffectGameInfo3.getGame_room_id()) != null && jOptLong3 == game_room_id5.longValue()) {
                                    InterfaceC1820960xNT interfaceC1820960xNT13 = xrEffectGameView.g;
                                    if (interfaceC1820960xNT13 != null) {
                                        interfaceC1820960xNT13.LJIILL(jOptLong3);
                                    }
                                    InterfaceC1820960xNT interfaceC1820960xNT14 = xrEffectGameView.g;
                                    if (interfaceC1820960xNT14 != null) {
                                        C1820720xN5[] c1820720xN5Arr = new C1820720xN5[1];
                                        long jLIZJ = XrUserManager.LIZJ();
                                        XrEffectGameView xrEffectGameView6 = xrEffectGameView;
                                        if (iOptInt == 1) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (jOptLong4 != 0) {
                                            z4 = false;
                                        }
                                        c1820720xN5Arr[0] = new C1820720xN5(jLIZJ, xrEffectGameView6.LIZJ(z3, z4));
                                        interfaceC1820960xNT14.LJFF(CollectionsKt__CollectionsKt.arrayListOf(c1820720xN5Arr));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (j4 == 4) {
                                String str7 = str;
                                if (str7 == null) {
                                    return;
                                }
                                xrEffectGameView.getClass();
                                JSONObject jSONObjectLJI3 = XrEffectGameView.LJI(str7);
                                long jOptLong5 = jSONObjectLJI3.optLong("roomId");
                                long jOptLong6 = jSONObjectLJI3.optLong("userId");
                                long jOptLong7 = jSONObjectLJI3.optLong("role");
                                int iOptInt2 = jSONObjectLJI3.optInt("master");
                                XrGamingData currentEffectGameInfo4 = xrEffectGameView.getCurrentEffectGameInfo();
                                if (currentEffectGameInfo4 != null && (game_room_id4 = currentEffectGameInfo4.getGame_room_id()) != null && jOptLong5 == game_room_id4.longValue()) {
                                    InterfaceC1820960xNT interfaceC1820960xNT15 = xrEffectGameView.g;
                                    if (interfaceC1820960xNT15 != null) {
                                        String.valueOf(jOptLong6);
                                        interfaceC1820960xNT15.LJIIIZ();
                                    }
                                    XrEffectGameView xrEffectGameView7 = xrEffectGameView;
                                    InterfaceC1820960xNT interfaceC1820960xNT16 = xrEffectGameView7.g;
                                    if (interfaceC1820960xNT16 != null) {
                                        C1820720xN5[] c1820720xN5Arr2 = new C1820720xN5[1];
                                        if (iOptInt2 == 1) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (jOptLong7 != 0) {
                                            z4 = false;
                                        }
                                        c1820720xN5Arr2[0] = new C1820720xN5(jOptLong6, xrEffectGameView7.LIZJ(z2, z4));
                                        interfaceC1820960xNT16.LJFF(CollectionsKt__CollectionsKt.arrayListOf(c1820720xN5Arr2));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            if (j4 == 7) {
                                C1820970xNU currentGameResourceInfo5 = xrEffectGameView.getCurrentGameResourceInfo();
                                if (currentGameResourceInfo5 != null) {
                                    currentGameResourceInfo5.LIZ(XrEffectGameView.XrEffectGameResourceState.STATE_PAUSE);
                                    return;
                                }
                                return;
                            }
                            if (j4 == 8) {
                                if (str == null) {
                                    return;
                                }
                                C1820970xNU currentGameResourceInfo6 = xrEffectGameView.getCurrentGameResourceInfo();
                                if (currentGameResourceInfo6 != null) {
                                    currentGameResourceInfo6.LIZ(XrEffectGameView.XrEffectGameResourceState.START_END);
                                }
                                XrEffectGameView xrEffectGameView8 = xrEffectGameView;
                                String str8 = str;
                                xrEffectGameView8.getClass();
                                JSONObject jSONObjectLJI4 = XrEffectGameView.LJI(str8);
                                long jOptLong8 = jSONObjectLJI4.optLong("roomId");
                                jSONObjectLJI4.optInt("state");
                                XrGamingData currentEffectGameInfo5 = xrEffectGameView.getCurrentEffectGameInfo();
                                if (currentEffectGameInfo5 != null && (game_room_id3 = currentEffectGameInfo5.getGame_room_id()) != null && jOptLong8 == game_room_id3.longValue() && (interfaceC1820960xNT10 = xrEffectGameView.g) != null) {
                                    interfaceC1820960xNT10.LJII();
                                    return;
                                }
                                return;
                            }
                            if (j4 == 9) {
                                String str9 = str;
                                if (str9 == null) {
                                    return;
                                }
                                xrEffectGameView.getClass();
                                long jOptLong9 = XrEffectGameView.LJI(str9).optLong("roomId");
                                XrGamingData currentEffectGameInfo6 = xrEffectGameView.getCurrentEffectGameInfo();
                                if (currentEffectGameInfo6 != null && (game_room_id2 = currentEffectGameInfo6.getGame_room_id()) != null && jOptLong9 == game_room_id2.longValue() && (interfaceC1820960xNT9 = xrEffectGameView.g) != null) {
                                    interfaceC1820960xNT9.LJIIJJI(jOptLong9);
                                    return;
                                }
                                return;
                            }
                            if (j4 == 11) {
                                if (str != null && (interfaceC1820960xNT8 = xrEffectGameView.g) != null) {
                                    interfaceC1820960xNT8.LJIIL();
                                    return;
                                }
                                return;
                            }
                            if (j4 == 12) {
                                XrGamingData currentEffectGameInfo7 = xrEffectGameView.getCurrentEffectGameInfo();
                                if (currentEffectGameInfo7 != null) {
                                    long j6 = j3;
                                    XrEffectGameView xrEffectGameView9 = xrEffectGameView;
                                    String strValueOf2 = String.valueOf(j6);
                                    if (Intrinsics.areEqual(strValueOf2, String.valueOf(XrGameTerminateInfo.TerminateType.BY_OWNER.getValue()))) {
                                        i = 210;
                                    } else if (Intrinsics.areEqual(strValueOf2, String.valueOf(XrGameTerminateInfo.TerminateType.BY_PAGE_OWNER.getValue()))) {
                                        i = 212;
                                    } else if (Intrinsics.areEqual(strValueOf2, String.valueOf(XrGameTerminateInfo.TerminateType.AFTER_GAME.getValue()))) {
                                        i = 211;
                                    } else if (Intrinsics.areEqual(strValueOf2, String.valueOf(XrGameTerminateInfo.TerminateType.DURINGGAME_USER_LEAVE.getValue()))) {
                                        i = 251;
                                    } else if (Intrinsics.areEqual(strValueOf2, String.valueOf(XrGameTerminateInfo.TerminateType.EXCEPTION.getValue()))) {
                                        i = 223;
                                    } else if (Intrinsics.areEqual(strValueOf2, String.valueOf(XrGameTerminateInfo.TerminateType.INSUFFICIENT_USER.getValue()))) {
                                        i = 250;
                                    } else {
                                        i = 110;
                                    }
                                    xrEffectGameView9.LJII(i, currentEffectGameInfo7.getGame_room_id());
                                    return;
                                }
                                return;
                            }
                            if (j4 == 13) {
                                C1822620xQ9.LIZ(new ALambdaS86S0100100_36(xrEffectGameView, j3, 1));
                                return;
                            }
                            if (j4 != 6) {
                                if (j4 == 15) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (xrGameAudioPreloadModel = (XrGameAudioPreloadModel) GsonUtil.fromJson(str, XrGameAudioPreloadModel.class)) != null && (filePaths = xrGameAudioPreloadModel.getFilePaths()) != null) {
                                        XrEffectGameView xrEffectGameView10 = xrEffectGameView;
                                        for (String str10 : filePaths) {
                                            InterfaceC1820960xNT interfaceC1820960xNT17 = xrEffectGameView10.g;
                                            if (interfaceC1820960xNT17 != null) {
                                                interfaceC1820960xNT17.preloadEffect(str10);
                                            }
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (j4 == 16) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (interfaceC1820960xNT7 = xrEffectGameView.g) != null) {
                                        String str11 = str;
                                        if (j3 != 1) {
                                            z4 = false;
                                        }
                                        interfaceC1820960xNT7.LJIIJ(str11, z4);
                                        return;
                                    }
                                    return;
                                }
                                if (j4 == 17) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (interfaceC1820960xNT6 = xrEffectGameView.g) != null) {
                                        String str12 = str;
                                        if (j3 != 1) {
                                            z4 = false;
                                        }
                                        interfaceC1820960xNT6.LJIIJ(str12, z4);
                                        return;
                                    }
                                    return;
                                }
                                if (j4 == 18) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (interfaceC1820960xNT5 = xrEffectGameView.g) != null) {
                                        interfaceC1820960xNT5.LJIIIIZZ(str);
                                        return;
                                    }
                                    return;
                                }
                                if (j4 == 19) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (interfaceC1820960xNT4 = xrEffectGameView.g) != null) {
                                        interfaceC1820960xNT4.LJIILLIIL(str);
                                        return;
                                    }
                                    return;
                                }
                                if (j4 == 20) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (interfaceC1820960xNT3 = xrEffectGameView.g) != null) {
                                        interfaceC1820960xNT3.LJI(str);
                                        return;
                                    }
                                    return;
                                }
                                if (j4 == 21) {
                                    if (str != null && xrEffectGameView.LIZLLL() && (interfaceC1820960xNT2 = xrEffectGameView.g) != null) {
                                        interfaceC1820960xNT2.LIZJ(str);
                                        return;
                                    }
                                    return;
                                }
                                if (j4 != 23 || (str2 = str) == null) {
                                    return;
                                }
                                xrEffectGameView.getClass();
                                JSONObject jSONObjectLJI5 = XrEffectGameView.LJI(str2);
                                long jOptLong10 = jSONObjectLJI5.optLong("roomId");
                                if (j3 == 0) {
                                    long jOptLong11 = jSONObjectLJI5.optLong("userId");
                                    long jOptLong12 = jSONObjectLJI5.optLong("role");
                                    int iOptInt3 = jSONObjectLJI5.optInt("master");
                                    XrGamingData currentEffectGameInfo8 = xrEffectGameView.getCurrentEffectGameInfo();
                                    if (currentEffectGameInfo8 != null && (game_room_id = currentEffectGameInfo8.getGame_room_id()) != null && jOptLong10 == game_room_id.longValue() && (interfaceC1820960xNT = (xrEffectGameView2 = xrEffectGameView).g) != null) {
                                        C1820720xN5[] c1820720xN5Arr3 = new C1820720xN5[1];
                                        if (iOptInt3 == 1) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (jOptLong12 != 0) {
                                            z4 = false;
                                        }
                                        c1820720xN5Arr3[0] = new C1820720xN5(jOptLong11, xrEffectGameView2.LIZJ(z, z4));
                                        interfaceC1820960xNT.LJFF(CollectionsKt__CollectionsKt.arrayListOf(c1820720xN5Arr3));
                                        return;
                                    }
                                    return;
                                }
                                xrEffectGameView.LJII(ReportExperiment.MASK_REPORT, Long.valueOf(jOptLong10));
                            }
                        }
                    });
                }
            }
        };
        this.j = new InterfaceC1823210xR6() { // from class: X.0xNS
            @Override // X.InterfaceC1823210xR6
            public final void onStart() {
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEffectGameView_xrgame", "downloadListener onStart", 1);
                this.LIZ.LJIIJ();
            }

            @Override // X.InterfaceC1823210xR6
            public final void LIZIZ(int i) {
                ProgressBar progressBar = (ProgressBar) this.LIZ.LIZ(R.id.jsq);
                if (progressBar != null) {
                    progressBar.setProgress(i);
                }
                TextView textView = (TextView) this.LIZ.LIZ(R.id.jsr);
                if (textView != null) {
                    Context context2 = context;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append('%');
                    textView.setText(context2.getString(R.string.__res_0x7f11ba81, StringBuilderCache.release(sb)));
                }
                View viewLIZ = this.LIZ.LIZ(R.id.jsq);
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(0);
                }
                View viewLIZ2 = this.LIZ.LIZ(R.id.jsp);
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(0);
                }
            }

            @Override // X.InterfaceC1823210xR6
            public final void LIZLLL(Effect effect) {
                String unzipPath;
                Effect effect2;
                C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, null, "XrEffectGameView_xrgame", "downloadListener onSucceed", 1);
                View viewLIZ = this.LIZ.LIZ(R.id.jsq);
                if (viewLIZ != null) {
                    viewLIZ.setVisibility(8);
                }
                TextView textView = (TextView) this.LIZ.LIZ(R.id.jsr);
                if (textView != null) {
                    textView.setText(R.string.__res_0x7f11ba82);
                }
                View viewLIZ2 = this.LIZ.LIZ(R.id.jsp);
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(0);
                }
                XrEffectGameView xrEffectGameView = this.LIZ;
                if (effect == null || (unzipPath = effect.getUnzipPath()) == null) {
                    C1820970xNU currentGameResourceInfo = this.LIZ.getCurrentGameResourceInfo();
                    if (currentGameResourceInfo != null && (effect2 = currentGameResourceInfo.LIZ) != null) {
                        unzipPath = effect2.getUnzipPath();
                    } else {
                        unzipPath = "";
                    }
                }
                xrEffectGameView.LJIIJJI(unzipPath);
            }

            @Override // X.InterfaceC1823210xR6
            public final void LIZJ(Effect effect, String errorCode) throws JSONException {
                String effectId;
                long j;
                String str;
                Long game_room_id;
                Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadListener onError errorCode = ");
                sb.append(errorCode);
                String string = null;
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
                C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                String strValueOf = String.valueOf(this.LIZ.getGetCallRoomId().invoke().longValue());
                if (effect != null) {
                    effectId = effect.getEffectId();
                } else {
                    effectId = null;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download failed, errorCode = ");
                sb2.append(errorCode);
                String strRelease = StringBuilderCache.release(sb2);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C1820970xNU currentGameResourceInfo = this.LIZ.getCurrentGameResourceInfo();
                if (currentGameResourceInfo != null) {
                    j = currentGameResourceInfo.LIZLLL;
                } else {
                    j = 0;
                }
                long j2 = jElapsedRealtime - j;
                C1820970xNU currentGameResourceInfo2 = this.LIZ.getCurrentGameResourceInfo();
                if (currentGameResourceInfo2 != null && currentGameResourceInfo2.LIZJ) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                XrGamingData currentEffectGameInfo = this.LIZ.getCurrentEffectGameInfo();
                if (currentEffectGameInfo != null && (game_room_id = currentEffectGameInfo.getGame_room_id()) != null) {
                    string = game_room_id.toString();
                }
                C1820650xMy.LIZJ(strValueOf, effectId, string, "0", Long.valueOf(j2), str, "0", strRelease);
                InterfaceC1820960xNT interfaceC1820960xNT = this.LIZ.g;
                if (interfaceC1820960xNT != null) {
                    interfaceC1820960xNT.LIZLLL(XrEffectGameView.XrGameLoadErrorType.TYPE_DOWNLOAD);
                }
            }
        };
    }

    public static void LJIIIZ(XrEffectGameView xrEffectGameView, Effect resource) {
        String effectId;
        Effect effect;
        XrEffectGameResourceState xrEffectGameResourceState;
        EffectManager effectManager;
        Effect effect2;
        String effectId2;
        String str;
        Long game_room_id;
        Effect effect3;
        AFLambdaS334S0000000_36 succeedCallback = AFLambdaS334S0000000_36.get$arr$(130);
        Intrinsics.checkNotNullParameter(resource, "resource");
        Intrinsics.checkNotNullParameter(succeedCallback, "succeedCallback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setGameResource, resource = ");
        sb.append(resource.getEffectId());
        sb.append(", currentGameResourceInfo = ");
        C1820970xNU c1820970xNU = xrEffectGameView.c;
        String string = null;
        if (c1820970xNU != null && (effect3 = c1820970xNU.LIZ) != null) {
            effectId = effect3.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "XrEffectGameView_xrgame", StringBuilderCache.release(sb), 1);
        C1820970xNU c1820970xNU2 = xrEffectGameView.c;
        if (c1820970xNU2 != null) {
            effect = c1820970xNU2.LIZ;
        } else {
            effect = null;
        }
        if (!Intrinsics.areEqual(effect, resource)) {
            C1820970xNU c1820970xNU3 = xrEffectGameView.c;
            if (c1820970xNU3 != null) {
                xrEffectGameResourceState = c1820970xNU3.LIZIZ;
            } else {
                xrEffectGameResourceState = null;
            }
            boolean z = false;
            if (xrEffectGameResourceState == XrEffectGameResourceState.STATE_DOWNLOAD) {
                C1820970xNU c1820970xNU4 = xrEffectGameView.c;
                if (c1820970xNU4 != null && (effect2 = c1820970xNU4.LIZ) != null && (effectId2 = effect2.getEffectId()) != null) {
                    XrEffectResourceManager xrEffectResourceManagerLIZ = XrEffectResourceManager.LJ.LIZ();
                    xrEffectResourceManagerLIZ.getClass();
                    if (xrEffectResourceManagerLIZ.LIZIZ.containsKey(effectId2)) {
                        xrEffectResourceManagerLIZ.LIZIZ.remove(effectId2);
                    }
                    C1820970xNU c1820970xNU5 = xrEffectGameView.c;
                    if (c1820970xNU5 != null) {
                        c1820970xNU5.LIZ(XrEffectGameResourceState.STATE_DESTROY);
                    }
                    C1820650xMy c1820650xMy = C1820650xMy.LIZ;
                    String strValueOf = String.valueOf(xrEffectGameView.a.invoke().longValue());
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C1820970xNU c1820970xNU6 = xrEffectGameView.c;
                    Intrinsics.checkNotNull(c1820970xNU6);
                    long j = jElapsedRealtime - c1820970xNU6.LIZLLL;
                    C1820970xNU c1820970xNU7 = xrEffectGameView.c;
                    if (c1820970xNU7 != null && c1820970xNU7.LIZJ) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    XrGamingData xrGamingData = xrEffectGameView.d;
                    if (xrGamingData != null && (game_room_id = xrGamingData.getGame_room_id()) != null) {
                        string = game_room_id.toString();
                    }
                    C1820650xMy.LIZJ(strValueOf, effectId2, string, "0", Long.valueOf(j), str, "0", "change resource");
                }
            } else {
                BEFView bEFView = xrEffectGameView.h;
                if (bEFView != null) {
                    C1822360xPj.LIZ(bEFView);
                }
                BEFView bEFView2 = xrEffectGameView.h;
                if (bEFView2 != null) {
                    bEFView2.removeMessageListener(xrEffectGameView.i);
                }
                BEFView bEFView3 = xrEffectGameView.h;
                if (bEFView3 != null) {
                    bEFView3.onDestroy();
                }
                xrEffectGameView.h = null;
                xrEffectGameView.LJIIJ();
            }
            xrEffectGameView.c = new C1820970xNU(resource);
            XrGameExtra xrGameExtraLIZ = C1812790xAI.LIZ(resource);
            String bg_url = xrGameExtraLIZ.getBg_url();
            if (bg_url != null && bg_url.length() != 0) {
                ((SimpleDraweeView) xrEffectGameView.LIZ(R.id.jqu)).setImageRequest(ImageRequestBuilder.newBuilderWithSource(Uri.parse(xrGameExtraLIZ.getBg_url())).build());
                ((GenericDraweeHierarchy) ((DraweeView) xrEffectGameView.LIZ(R.id.jqu)).getHierarchy()).setRoundingParams(RoundingParams.fromCornersRadius(12.0f));
                ((TextView) xrEffectGameView.LIZ(R.id.jq__res_0x7f0a4283)).setText(resource.getName());
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(xrGameExtraLIZ.getBg_url()));
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(new IterativeBoxBlurPostProcessor(40));
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                ((GenericDraweeHierarchy) ((DraweeView) xrEffectGameView.LIZ(R.id.jro)).getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                ((SimpleDraweeView) xrEffectGameView.LIZ(R.id.jro)).setImageRequest(imageRequestBuild);
            }
            C1820970xNU c1820970xNU8 = xrEffectGameView.c;
            if (c1820970xNU8 != null) {
                c1820970xNU8.LIZLLL = SystemClock.elapsedRealtime();
            }
            C1820970xNU c1820970xNU9 = xrEffectGameView.c;
            if (c1820970xNU9 != null) {
                XrEffectResourceManager xrEffectResourceManagerLIZ2 = XrEffectResourceManager.LJ.LIZ();
                xrEffectResourceManagerLIZ2.getClass();
                C0GDR c0gdrLIZLLL = xrEffectResourceManagerLIZ2.LIZLLL();
                if (c0gdrLIZLLL != null && (effectManager = c0gdrLIZLLL.getEffectManager()) != null && effectManager.isEffectDownloaded(resource)) {
                    z = true;
                }
                c1820970xNU9.LIZJ = !z;
            }
            XrEffectResourceManager.LJ.LIZ().LIZJ(resource, xrEffectGameView.j);
            succeedCallback.invoke();
        }
    }
}
