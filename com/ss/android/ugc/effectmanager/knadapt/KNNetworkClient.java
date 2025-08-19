package com.ss.android.ugc.effectmanager.knadapt;

import X.C2318031Fhe;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker;
import com.ss.ugc.effectplatform.bridge.network.EmptyByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import java.io.InputStream;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes35.dex */
public final class KNNetworkClient implements INetworkClient {
    public static final Companion Companion = new Companion();
    public final IEffectNetWorker effectNetWrapper;

    public static final class Companion {
    }

    public KNNetworkClient(IEffectNetWorker effectNetWrapper) {
        Intrinsics.checkNotNullParameter(effectNetWrapper, "effectNetWrapper");
        this.effectNetWrapper = effectNetWrapper;
    }

    private final void logRequestedUrl(NetRequest netRequest) {
        try {
            String strReplace = new Regex("&?device_info=[^&]*").replace(netRequest.getUrl(), "");
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            String strStringPlus = Intrinsics.stringPlus("request url: ", strReplace);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZ("KNNetworker", strStringPlus);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.knadapt.KNNetworkClient", "logRequestedUrl", "java/lang/Exception", ProfileManager.VERSION);
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("KNNetworker", "error in print url", e);
        }
    }

    @Override // com.ss.ugc.effectplatform.bridge.network.INetworkClient
    public NetResponse fetchFromNetwork(NetRequest netRequest) {
        String str;
        HashMap map;
        Intrinsics.checkNotNullParameter(netRequest, "netRequest");
        if (netRequest.getMethod() == HTTPMethod.POST) {
            str = "POST";
        } else {
            str = "GET";
        }
        logRequestedUrl(netRequest);
        EffectRequest effectRequest = new EffectRequest(str, netRequest.getUrl(), netRequest.getUseCommParam());
        effectRequest.setContentType(netRequest.getContentType());
        if (netRequest.getHeaders() != null) {
            effectRequest.setHeaders(netRequest.getHeaders());
        }
        if (netRequest.getBodyParams() != null) {
            effectRequest.setBodyParams(netRequest.getBodyParams());
        }
        try {
            InputStream inputStreamExecute = this.effectNetWrapper.execute(effectRequest);
            String logId = effectRequest.getLogId();
            if (logId != null && !StringsKt__StringsKt.isBlank(logId)) {
                map = MapsKt__MapsKt.hashMapOf(TuplesKt.to("x-tt-logid", effectRequest.getLogId()));
            } else {
                map = new HashMap();
            }
            if (inputStreamExecute != null) {
                return new NetResponse(CameraPositionSearchWaitTime.DEFAULT, new InputStreamByteRead(inputStreamExecute), effectRequest.getContentLength(), effectRequest.getErrorMsg(), "", map);
            }
            return new NetResponse(400, new EmptyByteReadStream(), 0L, effectRequest.getErrorMsg(), "", map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.eff2.knadapt.KNNetworkClient", "fetchFromNetwork", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            EmptyByteReadStream emptyByteReadStream = new EmptyByteReadStream();
            String errorMsg = effectRequest.getErrorMsg();
            if (errorMsg == null) {
                errorMsg = e.getMessage();
            }
            return new NetResponse(400, emptyByteReadStream, 0L, errorMsg, "", effectRequest.getResponseHeaders());
        }
    }
}
