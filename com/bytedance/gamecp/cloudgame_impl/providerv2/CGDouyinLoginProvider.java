package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C0X5S;
import X.C122K;
import X.C123Y;
import X.C124W;
import X.C127P;
import X.C129P;
import X.C1753206n1;
import X.C197347123a;
import X.C197349123c;
import X.C197375124c;
import X.C197394124v;
import X.C19758012Bz;
import X.C1EWE;
import X.InterfaceC197466127p;
import X.InterfaceC197468127r;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.business.auth.IOpenAuthListener;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS432S0000000_19;
import kotlin.jvm.internal.ALambdaS46S0200100_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@CloudGameRuntimeProvider(isLazyInit = false)
/* loaded from: classes35.dex */
public final class CGDouyinLoginProvider extends C123Y implements C0X5S, C129P, InterfaceC197468127r {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(249));

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJ() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJI(int i, String str, IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIIJ(IXPlayApiForLive.CloudGameState cloudGameState) {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIIJIL() {
    }

    @Override // X.InterfaceC197468127r
    public final void LJJIJIL(int i, String str) {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onCommonNotify(Map<String, ? extends Object> map) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitFail(int i, String str) {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitReqSuccess() {
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onInitSuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onInitSuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onLogin() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onLogin(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlaySuccess() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlaySuccess(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveExitGameRequest() {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveExitGameRequest(this);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onPlayEvent(IXPlayApiForLive.PlayerEvent playerEvent) {
        C122K.onPlayEvent(this, playerEvent);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveCustomMsg(String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveCustomMsg(this, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceivePodInfo(JSONObject jSONObject) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceivePodInfo(this, jSONObject);
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    /* JADX WARN: Type inference failed for: r1v3, types: [X.127g] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.127f, java.lang.Object] */
    public final void LJJJLIIL(IOpenAuthListener.ResultData result) {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        Intrinsics.checkNotNullParameter(result, "result");
        try {
            ?? r2 = new Object() { // from class: X.127f

                @SerializedName("action")
                public String LIZ = "";

                @SerializedName("body")
                public C197457127g LIZIZ;

                public final void LIZ() {
                    this.LIZ = "gamecp_cloud_inner";
                }

                public final void LIZIZ(C197457127g c197457127g) {
                    this.LIZIZ = c197457127g;
                }
            };
            r2.LIZ();
            ?? r1 = new Object() { // from class: X.127g

                @SerializedName("type")
                public String LIZ = "";

                @SerializedName("data")
                public String LIZIZ = "";

                public final void LIZIZ() {
                    this.LIZ = "cloud_authorize";
                }

                public final void LIZ(String str) {
                    this.LIZIZ = str;
                }
            };
            r1.LIZIZ();
            r1.LIZ(C1753206n1.LIZ(result));
            r2.LIZIZ(r1);
            String strLIZ = C1753206n1.LIZ(r2);
            C19758012Bz c19758012Bz = this.a;
            if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
                iXPlayApiForLive.sendCustomMessage(strLIZ, AFLambdaS432S0000000_19.get$arr$(6));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.CGDouyinLoginProvider", "sendAuthResultToSDK", "java/lang/Exception", ProfileManager.VERSION);
            C197347123a.LIZLLL("CGDouyinLoginProvider", "sendAuthResultToSDK, error: " + e);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public void onCommonBizEvent(int i, Map<String, String> map) {
        C122K.onCommonBizEvent(this, i, map);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onError(String str, String str2) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onError(this, str, str2);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onPlayFail(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onPlayFail(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onReceiveLoginResult(int i, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onReceiveLoginResult(this, i, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onSwitchResolution(Integer num, String str) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onSwitchResolution(this, num, str);
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onFirstFrameCancel(int i, String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void showShareImageDialog(String imagePath, boolean z) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void LJJIFFI(String action, JSONObject jSONObject) {
        Object objCreateFailure;
        String str;
        CloudGameInternalDataProvider cloudGameInternalDataProviderLIZ;
        C124W c124wLIZIZ;
        C197394124v c197394124v;
        Intrinsics.checkNotNullParameter(action, "action");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGDouyinLoginProvider", "apiLoginIfNeed", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Intrinsics.areEqual(action, "gs_open_douyin_auth")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msg not match login action ");
            sb.append(action);
            C1EWE.LIZIZ(4, "CGDouyinLoginProvider", StringBuilderCache.release(sb));
            return;
        }
        if (jSONObject == null) {
            C1EWE.LIZIZ(6, "CGDouyinLoginProvider", "apiLogin but data == null");
            return;
        }
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz)) != null && (c197394124v = c124wLIZIZ.h) != null) {
            c197394124v.LIZ.LJL("livesdk_cg_douyin_gamelogin_pullup", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("auth_method", "api")));
        }
        String strOptString = jSONObject.optString("scope");
        String strOptString2 = jSONObject.optString("state");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_info");
        C19758012Bz c19758012Bz2 = this.a;
        if (c19758012Bz2 != null && (cloudGameInternalDataProviderLIZ = C197375124c.LIZ(c19758012Bz2)) != null) {
            str = (String) cloudGameInternalDataProviderLIZ.q.LIZ(cloudGameInternalDataProviderLIZ, CloudGameInternalDataProvider.V[15]);
        } else {
            str = null;
        }
        LJJJJZI(strOptString, strOptString2, str, jSONObjectOptJSONObject);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1EWE.LIZLLL("CGDouyinLoginProvider", "onRecMiddleMsg", thM1869exceptionOrNullimpl);
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onAudioFrame(this, byteBuffer, i, i2, i3);
    }

    public final void LJJJJZI(String str, String str2, String str3, JSONObject jSONObject) {
        FragmentActivity activity;
        C124W c124wLIZIZ;
        C197394124v c197394124v;
        C124W c124wLIZIZ2;
        C197394124v c197394124v2;
        InterfaceC197466127p interfaceC197466127p;
        C19758012Bz c19758012Bz = this.a;
        if (c19758012Bz != null && (interfaceC197466127p = c19758012Bz.LIZ) != null) {
            activity = interfaceC197466127p.getActivity();
        } else {
            activity = null;
        }
        if (activity != null && !activity.isFinishing()) {
            if (str3 != null && str3.length() != 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C127P c127p = (C127P) this.b.getValue();
                if (c127p != null) {
                    c127p.LIZ(activity, str3, str, str2, jSONObject, new ALambdaS46S0200100_39(this, jCurrentTimeMillis, jSONObject, 1));
                    return;
                }
                return;
            }
            C19758012Bz c19758012Bz2 = this.a;
            if (c19758012Bz2 != null && (c124wLIZIZ2 = C197349123c.LIZIZ(c19758012Bz2)) != null && (c197394124v2 = c124wLIZIZ2.h) != null) {
                c197394124v2.LIZJ("clientKey null", "api");
                return;
            }
            return;
        }
        C19758012Bz c19758012Bz3 = this.a;
        if (c19758012Bz3 != null && (c124wLIZIZ = C197349123c.LIZIZ(c19758012Bz3)) != null && (c197394124v = c124wLIZIZ.h) != null) {
            c197394124v.LIZJ("activity invalid", "api");
        }
    }

    @Override // com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
    public final void onVideoFrame(ByteBuffer byteBuffer, String str, int i, int i2, long j) {
        IXPlayApiForLive.PlayerListener.DefaultImpls.onVideoFrame(this, byteBuffer, str, i, i2, j);
    }
}
