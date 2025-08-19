package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.AnonymousClass1246;
import X.AnonymousClass1255;
import X.AnonymousClass1258;
import X.AnonymousClass1262;
import X.AnonymousClass1263;
import X.C0X5S;
import X.C123Y;
import X.C124W;
import X.C124X;
import X.C129P;
import X.C129V;
import X.C12AB;
import X.C192183100k;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197394124v;
import X.C197402125d;
import X.C197407125i;
import X.C197411125m;
import X.C19756012Bf;
import X.C19758012Bz;
import X.C1EWE;
import X.InterfaceC197421125w;
import X.InterfaceC197466127p;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.activity.CloudGameHostMiddleActivity;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudControlPanelTab;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePayHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CustomGameMessageHelper;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.XPlaySyncState;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.LiveEnvProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.RtcConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.utils.PreCheckUtils;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameNetworkView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class CGRuntimeProvider extends C123Y implements InterfaceC197421125w, C0X5S {
    public final String b = "CGRuntimeProvider";
    public AnonymousClass1258 c;
    public AnonymousClass1262 d;

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // X.InterfaceC197421125w
    public final C19758012Bz LJJJJLI() {
        return this.a;
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
        LJJJJZI();
        this.c = null;
        this.d = null;
    }

    @Override // X.InterfaceC197421125w
    public final AnonymousClass1258 LJJIJL() {
        AnonymousClass1258 anonymousClass1258LJJJLIIL = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL == null) {
            AnonymousClass1258 anonymousClass1258 = new AnonymousClass1258(this);
            this.c = anonymousClass1258;
            return anonymousClass1258;
        }
        return anonymousClass1258LJJJLIIL;
    }

    public final AnonymousClass1258 LJJJLIIL() {
        if (this.c == null) {
            this.c = new AnonymousClass1258(this);
        }
        return this.c;
    }

    public final AnonymousClass1262 LJJJLL() {
        if (this.d == null) {
            this.d = new AnonymousClass1262();
        }
        return this.d;
    }

    @Override // X.InterfaceC197421125w
    public final Context context() {
        InterfaceC197466127p interfaceC197466127p;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            return interfaceC197466127p.getContext();
        }
        return null;
    }

    @Override // X.InterfaceC197421125w
    public final FrameLayout rootView() {
        InterfaceC197466127p interfaceC197466127p;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            return interfaceC197466127p.getContainer();
        }
        return null;
    }

    @Override // X.InterfaceC197421125w
    public final C19756012Bf LIZ() {
        CGLoadingProvider cGLoadingProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGLoadingProvider = (CGLoadingProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGLoadingProvider.class))) != null) {
            return cGLoadingProvider.d;
        }
        return null;
    }

    @Override // X.InterfaceC197421125w
    public final IXPlayApiForLive LJFF() {
        CGCoreProvider cGCoreProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            return cGCoreProvider.c;
        }
        return null;
    }

    @Override // X.InterfaceC197421125w
    public final CloudGameStartParam LJIJJ() {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            return cGRuntimeContextProvider.b;
        }
        return null;
    }

    @Override // X.InterfaceC197421125w
    public final boolean LJJLIIIJL() {
        InterfaceC197466127p interfaceC197466127p;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz == null || (interfaceC197466127p = c19758012Bz.LIZ) == null || !interfaceC197466127p.LJJLIIIJL()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC197421125w
    public final void hide() {
        InterfaceC197466127p interfaceC197466127p;
        Context context;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null && (context = interfaceC197466127p.getContext()) != null) {
            CloudGameHostMiddleActivity.Companion.LIZ(context, new ALambdaS870S0100000_39(this, 336));
        }
    }

    @Override // X.InterfaceC197421125w
    public final boolean isShowing() {
        CGRuntimeContainerProvider cGRuntimeContainerProvider;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz == null || (cGRuntimeContainerProvider = (CGRuntimeContainerProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContainerProvider.class))) == null || !cGRuntimeContainerProvider.b) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC197421125w
    public final CloudGameNetworkView LJIJI() {
        C19758012Bz c19758012Bz;
        InterfaceC197466127p interfaceC197466127p;
        FrameLayout container;
        if (C192183100k.LIZ.getValue().booleanValue() || (c19758012Bz = this.a) == null || (interfaceC197466127p = c19758012Bz.LIZ) == null || (container = interfaceC197466127p.getContainer()) == null) {
            return null;
        }
        return (CloudGameNetworkView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id._4pg_res_0x7f0ac717);
    }

    public final void LJJJJZI() {
        AnonymousClass1262 anonymousClass1262LJJJLL = LJJJLL();
        if (anonymousClass1262LJJJLL != null) {
            Iterator it = ((LinkedHashMap) anonymousClass1262LJJJLL.LIZ).entrySet().iterator();
            while (it.hasNext()) {
                ((C129V) ((Map.Entry) it.next()).getValue()).onRemove();
            }
            ((LinkedHashMap) anonymousClass1262LJJJLL.LIZ).clear();
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.InterfaceC197421125w
    @Deprecated(message = "兼容旧版本的provider实现")
    public final <T extends C129V> T LJIJ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        AnonymousClass1262 anonymousClass1262LJJJLL = LJJJLL();
        if (anonymousClass1262LJJJLL == null) {
            anonymousClass1262LJJJLL = new AnonymousClass1262();
            this.d = anonymousClass1262LJJJLL;
        }
        T t2 = (T) anonymousClass1262LJJJLL.LIZ(this, clazz, true);
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.bytedance.gamecp.cloudgame_impl.provider.SingleProvider.getProvider");
        return t2;
    }

    @Override // X.InterfaceC197421125w
    public final void LJJIIZ(CloudGameCloseReason reason) {
        CGCoreProvider cGCoreProvider;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            cGCoreProvider.LJJJJZI(reason, false);
        }
    }

    @Override // X.InterfaceC197421125w
    @Deprecated(message = "兼容旧版本的provider实现")
    public final <T extends C129V> T LJJJJIZL(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        AnonymousClass1262 anonymousClass1262LJJJLL = LJJJLL();
        if (anonymousClass1262LJJJLL != null) {
            return (T) anonymousClass1262LJJJLL.LIZ(this, clazz, false);
        }
        return null;
    }

    @Override // X.InterfaceC197421125w
    @Deprecated(message = "兼容旧版本的provider实现")
    public final <T extends C129V> void LJII(Class<T> clazz) {
        C129V c129vRemove;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        AnonymousClass1262 anonymousClass1262LJJJLL = LJJJLL();
        if (anonymousClass1262LJJJLL != null) {
            synchronized (anonymousClass1262LJJJLL) {
                String canonicalName = clazz.getCanonicalName();
                if (canonicalName != null && (c129vRemove = anonymousClass1262LJJJLL.LIZ.remove(canonicalName)) != null) {
                    c129vRemove.onRemove();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.1264] */
    public final void LJJJLZIJ(JSONObject jSONObject) {
        C19758012Bz c19758012Bz;
        final CGDouyinLoginProvider cGDouyinLoginProvider;
        InterfaceC197466127p interfaceC197466127p;
        FragmentActivity activity;
        Object objCreateFailure;
        C124W c124wLIZIZ;
        C197394124v c197394124v;
        if (Intrinsics.areEqual(jSONObject.optString("type"), "cloud_authorize") && (c19758012Bz = this.a) != null && (cGDouyinLoginProvider = (CGDouyinLoginProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGDouyinLoginProvider.class))) != null) {
            String strOptString = jSONObject.optString("data");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openDouyinAuthDialog: jsonStr = ");
            sb.append(strOptString);
            C197347123a.LIZLLL("CGDouyinLoginProvider", StringBuilderCache.release(sb));
            C19758012Bz c19758012Bz2 = cGDouyinLoginProvider.a;
            Object obj = null;
            if (c19758012Bz2 != null && (interfaceC197466127p = c19758012Bz2.LIZ) != null && (activity = interfaceC197466127p.getActivity()) != null) {
                try {
                    objCreateFailure = (IOpenAuthListener.OpenData) new Gson().fromJson(strOptString, IOpenAuthListener.OpenData.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGDouyinLoginProvider", "openDouyinAuthDialog", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null) {
                    obj = objCreateFailure;
                }
                IOpenAuthListener.OpenData openData = (IOpenAuthListener.OpenData) obj;
                if (openData != null) {
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    C19758012Bz c19758012Bz3 = cGDouyinLoginProvider.a;
                    if (c19758012Bz3 != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz3)) != null && (c197394124v = c124wLIZIZ.h) != null) {
                        c197394124v.LIZ.LJL("livesdk_cg_douyin_gamelogin_pullup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("auth_method", "sdk")));
                    }
                    final IOpenAuthListener.ResultData resultData = new IOpenAuthListener.ResultData();
                    resultData.setAuthId(openData.getAuthId());
                    HostProxy.getHostService().getUserService().LLIIII(activity, openData, new IOpenAuthListener() { // from class: X.1264
                        @Override // com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener
                        public final void LIZ(int i, String errorMsg) {
                            C124W c124wLIZIZ2;
                            C197394124v c197394124v2;
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onCancel: errorCode = ");
                            sb2.append(i);
                            sb2.append(", errorMsg = ");
                            sb2.append(errorMsg);
                            C197347123a.LIZLLL("CGDouyinLoginProvider", StringBuilderCache.release(sb2));
                            C19758012Bz c19758012Bz4 = cGDouyinLoginProvider.a;
                            if (c19758012Bz4 != null && (c124wLIZIZ2 = C197349123c.LIZIZ(c19758012Bz4)) != null && (c197394124v2 = c124wLIZIZ2.h) != null) {
                                c197394124v2.LIZJ(errorMsg, "sdk");
                            }
                            resultData.setErrorCode(i);
                            resultData.setErrorMsg(errorMsg);
                            cGDouyinLoginProvider.LJJJLIIL(resultData);
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener
                        public final void onFail(int i, String errorMsg) {
                            C124W c124wLIZIZ2;
                            C197394124v c197394124v2;
                            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onFail: errorCode = ");
                            sb2.append(i);
                            sb2.append(", errorMsg = ");
                            sb2.append(errorMsg);
                            C197347123a.LIZLLL("CGDouyinLoginProvider", StringBuilderCache.release(sb2));
                            C19758012Bz c19758012Bz4 = cGDouyinLoginProvider.a;
                            if (c19758012Bz4 != null && (c124wLIZIZ2 = C197349123c.LIZIZ(c19758012Bz4)) != null && (c197394124v2 = c124wLIZIZ2.h) != null) {
                                c197394124v2.LIZJ(errorMsg, "sdk");
                            }
                            resultData.setErrorCode(i);
                            resultData.setErrorMsg(errorMsg);
                            cGDouyinLoginProvider.LJJJLIIL(resultData);
                        }

                        @Override // com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener
                        public final void onSuccess(String authCode, String grantedPermissions) {
                            C124W c124wLIZIZ2;
                            C197394124v c197394124v2;
                            Intrinsics.checkNotNullParameter(authCode, "authCode");
                            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onSuccess: authCode = ");
                            sb2.append(authCode);
                            sb2.append(", grantedPermissions = ");
                            sb2.append(grantedPermissions);
                            C197347123a.LIZLLL("CGDouyinLoginProvider", StringBuilderCache.release(sb2));
                            C19758012Bz c19758012Bz4 = cGDouyinLoginProvider.a;
                            if (c19758012Bz4 != null && (c124wLIZIZ2 = C197349123c.LIZIZ(c19758012Bz4)) != null && (c197394124v2 = c124wLIZIZ2.h) != null) {
                                c197394124v2.LIZLLL(System.currentTimeMillis() - jCurrentTimeMillis, authCode, "sdk");
                            }
                            resultData.setAuthCode(authCode);
                            resultData.setGrantedPermissions(grantedPermissions);
                            cGDouyinLoginProvider.LJJJLIIL(resultData);
                        }
                    });
                }
            }
        }
    }

    @Deprecated(message = "兼容旧版本的provider实现")
    public final <T extends C129V> void LJJL(Class<T> clazz, T provide) {
        C129V c129vLIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(provide, "provide");
        AnonymousClass1262 anonymousClass1262LJJJLL = LJJJLL();
        if (anonymousClass1262LJJJLL != null && (c129vLIZ = anonymousClass1262LJJJLL.LIZ(this, clazz, false)) != null) {
            c129vLIZ.onRemove();
        }
        AnonymousClass1262 anonymousClass1262LJJJLL2 = LJJJLL();
        if (anonymousClass1262LJJJLL2 != null) {
            anonymousClass1262LJJJLL2.LIZIZ(this, clazz, provide);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x01c1 A[PHI: r0
      0x01c1: PHI (r0v59 java.lang.String) = (r0v29 java.lang.String), (r0v60 java.lang.String) binds: [B:111:0x01bf, B:109:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c5 A[PHI: r0
      0x01c5: PHI (r0v58 java.lang.String) = (r0v29 java.lang.String), (r0v59 java.lang.String) binds: [B:111:0x01bf, B:113:0x01c3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider.LJJJZ(com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0349  */
    /* JADX WARN: Type inference failed for: r1v21, types: [T, com.bytedance.android.annie.api.card.HybridCard, com.bytedance.android.annie.api.card.IHybridComponent] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLI(boolean r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 870
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider.LJJLI(boolean, boolean):void");
    }

    @Override // X.InterfaceC197421125w
    public final void LJIIIIZZ(CloudGameStartParam params, String from, C12AB restartExtra) throws JSONException {
        String str;
        String str2;
        Context context;
        CloudGameInternalDataProvider cloudGameInternalDataProvider;
        CGLoadingProvider cGLoadingProvider;
        C197402125d c197402125d;
        InterfaceC197421125w interfaceC197421125w;
        InterfaceC197421125w interfaceC197421125w2;
        InterfaceC197466127p interfaceC197466127p;
        CloudGamePayHelper cloudGamePayHelper;
        InterfaceC197421125w interfaceC197421125w3;
        C124W c124wLIZJ;
        InterfaceC197421125w interfaceC197421125w4;
        C197407125i c197407125iLIZ;
        InterfaceC197421125w interfaceC197421125w5;
        C197407125i c197407125iLIZ2;
        InterfaceC197421125w interfaceC197421125w6;
        C124W c124wLIZJ2;
        CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
        C129P c129p;
        boolean z;
        CustomGameMessageHelper customGameMessageHelper;
        FragmentManager fragmentManager;
        FragmentTransaction fragmentTransactionBeginTransaction;
        CloudGameDialogHelper cloudGameDialogHelper;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CGMapPlayProvider cGMapPlayProvider;
        CloudGameFeedbackHelper cloudGameFeedbackHelper;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(restartExtra, "restartExtra");
        String str3 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reStartGame from = ");
        sb.append(from);
        C1EWE.LIZIZ(4, str3, StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(from, "restart_game_when_game_is_running") && !PreCheckUtils.LIZ(params)) {
            C197347123a.LIZLLL(this.b, "reStartGame 命中防抖动检测");
            return;
        }
        if (Intrinsics.areEqual(from, "float_ball")) {
            str = "restart";
        } else {
            str = from;
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type com.bytedance.gamecp.cloudgame_impl.providerv2.base.BaseCGRuntimeLifecycleProvider");
        C124W c124wLIZ = AnonymousClass1255.LIZ(this);
        CloudGameInternalDataProvider cloudGameInternalDataProvider2 = null;
        if (c124wLIZ != null) {
            c124wLIZ.LJJLJ(CloudGameCloseReason.Companion.fromSuc(str, CloudGameCloseStatus.USER_STOP));
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL != null && (cloudGameFeedbackHelper = anonymousClass1258LJJJLIIL.LJIJI) != null) {
            cloudGameFeedbackHelper.f7534m = 0L;
            cloudGameFeedbackHelper.n = 0L;
            cloudGameFeedbackHelper.o = false;
            cloudGameFeedbackHelper.q = false;
            cloudGameFeedbackHelper.s = false;
            cloudGameFeedbackHelper.f7535t = 0;
            cloudGameFeedbackHelper.u = false;
            cloudGameFeedbackHelper.w.clear();
            cloudGameFeedbackHelper.v.clear();
            cloudGameFeedbackHelper.n = System.currentTimeMillis();
        }
        params.LJFF(restartExtra.LIZ);
        if (params.LJJJLZIJ == XPlaySyncState.BOOT) {
            params.LJJJLZIJ = XPlaySyncState.RESTART;
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null) {
            cGRuntimeContextProvider.b = params;
            params.LJJJJ = null;
            C19758012Bz c19758012Bz2 = cGRuntimeContextProvider.a;
            if (c19758012Bz2 != null && (cGMapPlayProvider = (CGMapPlayProvider) c19758012Bz2.LIZIZ(Reflection.getOrCreateKotlinClass(CGMapPlayProvider.class))) != null && cGMapPlayProvider.c != null) {
                params.LJJJJ = CloudControlPanelTab.WELFARE_TAB.getTabName();
            }
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL2 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL2 != null && (cloudGameDialogHelper = anonymousClass1258LJJJLIIL2.LJ) != null) {
            Iterator it = ((ArrayList) cloudGameDialogHelper.g).iterator();
            while (it.hasNext()) {
                ((Dialog) it.next()).dismiss();
            }
            ((ArrayList) cloudGameDialogHelper.g).clear();
            Iterator it2 = ((ArrayList) cloudGameDialogHelper.h).iterator();
            while (it2.hasNext()) {
                try {
                    ((DialogFragment) it2.next()).dismissAllowingStateLoss();
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo25", "cledi", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            ((ArrayList) cloudGameDialogHelper.h).clear();
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL3 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL3 != null && (customGameMessageHelper = anonymousClass1258LJJJLIIL3.LJIILIIL) != null) {
            AnonymousClass1246 anonymousClass1246 = customGameMessageHelper.d;
            if (anonymousClass1246 != null && (fragmentManager = customGameMessageHelper.e) != null && (fragmentTransactionBeginTransaction = fragmentManager.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.remove(anonymousClass1246);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            customGameMessageHelper.d = null;
        }
        LiveEnvProvider liveEnvProvider = (LiveEnvProvider) LJJJJIZL(LiveEnvProvider.class);
        LiveEnvProvider liveEnvProvider2 = new LiveEnvProvider();
        String idStr = params.LJIILIIL;
        if (idStr == null || idStr.length() == 0) {
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ != null) {
                idStr = roomLIZJ.getIdStr();
            } else {
                idStr = null;
            }
        }
        liveEnvProvider2.LIZIZ(idStr);
        if (liveEnvProvider != null) {
            str2 = liveEnvProvider.d;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(idStr, str2)) {
            if (liveEnvProvider != null) {
                z = liveEnvProvider.c;
            } else {
                z = false;
            }
            liveEnvProvider2.c = z;
        }
        LJJL(LiveEnvProvider.class, liveEnvProvider2);
        CloudGameInternalDataProvider cloudGameInternalDataProvider3 = new CloudGameInternalDataProvider();
        CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider3, params, null, null, 6);
        LJJL(CloudGameInternalDataProvider.class, cloudGameInternalDataProvider3);
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (cGRuntimeProviderDispatcher = c19758012Bz3.LIZJ) != null && (c129p = (C129P) cGRuntimeProviderDispatcher.LIZJ.getValue()) != null) {
            c129p.LJJIZ(from);
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL4 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL4 != null && (interfaceC197421125w6 = anonymousClass1258LJJJLIIL4.LIZ) != null && (c124wLIZJ2 = C197349123c.LIZJ(interfaceC197421125w6)) != null) {
            c124wLIZJ2.LJJJLZIJ(params, true);
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL5 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL5 != null && (interfaceC197421125w5 = anonymousClass1258LJJJLIIL5.LIZ) != null && (c197407125iLIZ2 = C197348123b.LIZ(interfaceC197421125w5)) != null) {
            c197407125iLIZ2.LJJLJ(false);
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL6 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL6 != null && (interfaceC197421125w4 = anonymousClass1258LJJJLIIL6.LIZ) != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w4)) != null) {
            c197407125iLIZ.LJJLIIIJJI(from);
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL7 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL7 != null && (interfaceC197421125w3 = anonymousClass1258LJJJLIIL7.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
            C124X c124x = c124wLIZJ.f;
            c124x.getClass();
            c124x.LIZIZ = System.currentTimeMillis();
            c124x.LIZJ = System.currentTimeMillis();
            c124x.LJII();
            c124x.LJFF();
            c124x.LIZ.LJL("livesdk_cg_restart", MapsKt__MapsKt.emptyMap());
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL8 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL8 != null && (cloudGamePayHelper = anonymousClass1258LJJJLIIL8.LJII) != null) {
            C197411125m c197411125m = cloudGamePayHelper.LJIIIZ;
            if (c197411125m != null) {
                c197411125m.LIZIZ();
            }
            cloudGamePayHelper.LJIIIZ = null;
            CompositeDisposable compositeDisposable = cloudGamePayHelper.LJFF;
            if (compositeDisposable != null) {
                compositeDisposable.dispose();
            }
            cloudGamePayHelper.LJFF = null;
        }
        LJII(RtcConfigProvider.class);
        C19758012Bz c19758012Bz4 = this.a;
        if (c19758012Bz4 != null && (interfaceC197466127p = c19758012Bz4.LIZ) != null) {
            context = interfaceC197466127p.getContext();
        } else {
            context = null;
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL9 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL9 != null && (interfaceC197421125w2 = anonymousClass1258LJJJLIIL9.LIZ) != null) {
            cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w2.LJIJ(CloudGameInternalDataProvider.class);
        } else {
            cloudGameInternalDataProvider = null;
        }
        CloudGameLaunchCommon.LIZLLL(context, cloudGameInternalDataProvider, params);
        AnonymousClass1258 anonymousClass1258LJJJLIIL10 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL10 != null && (interfaceC197421125w = anonymousClass1258LJJJLIIL10.LIZ) != null) {
            cloudGameInternalDataProvider2 = (CloudGameInternalDataProvider) interfaceC197421125w.LJIJ(CloudGameInternalDataProvider.class);
        }
        CloudGameLaunchCommon.LJ(params, cloudGameInternalDataProvider2, restartExtra.LIZIZ);
        LJJJZ(params, true);
        AnonymousClass1258 anonymousClass1258LJJJLIIL11 = LJJJLIIL();
        if (anonymousClass1258LJJJLIIL11 != null && (c197402125d = (C197402125d) AnonymousClass1263.LIZ(anonymousClass1258LJJJLIIL11, C197402125d.class)) != null) {
            c197402125d.LIZIZ(params.LJIIL, true, null);
        }
        C19758012Bz c19758012Bz5 = this.a;
        if (c19758012Bz5 != null && (cGLoadingProvider = (CGLoadingProvider) c19758012Bz5.LIZ(Reflection.getOrCreateKotlinClass(CGLoadingProvider.class))) != null) {
            cGLoadingProvider.LJJJLZIJ(new ALambdaS313S0300000_39(this, params, restartExtra, 29));
        }
    }
}
