package com.ss.android.ugc.aweme.miniluna.vip;

import X.C1280830jKI;
import X.C19855112fa;
import android.content.Context;
import android.os.SystemClock;
import android.webkit.WebView;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayResult;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.constants.CommonConstants;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.token.TTTokenManager;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class LunaCJBridgeService implements ILunaCJBridgeService {
    public static volatile LunaCJBridgeService LIZ;

    public static LunaCJBridgeService LJ() {
        if (LIZ == null) {
            synchronized (LunaCJBridgeService.class) {
                if (LIZ == null) {
                    LIZ = new LunaCJBridgeService();
                }
            }
        }
        return LIZ;
    }

    public LunaCJBridgeService() {
        C19855112fa.LIZ = 101;
        C19855112fa.LIZIZ = 102;
        C19855112fa.LIZJ = 103;
        C19855112fa.LIZLLL = 104;
        C19855112fa.LJ = 105;
        C19855112fa.LJFF = 108;
        C19855112fa.LJI = 109;
        C19855112fa.LJII = 110;
        C19855112fa.LJIIIIZZ = 111;
        C19855112fa.LJIIIZ = 112;
        C19855112fa.LJIIJ = 113;
    }

    public static TTCJPayUtils LIZLLL() {
        TTCJPayUtils companion = TTCJPayUtils.Companion.getInstance();
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        companion.setAid(String.valueOf(appContextManager.getAppId()));
        companion.setDid(TeaAgent.getServerDeviceId());
        companion.setRiskInfoParams(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("iid", DeviceRegisterManager.getInstallId()), TuplesKt.to("did", TeaAgent.getServerDeviceId()), TuplesKt.to("channel", appContextManager.getChannel())));
        return companion;
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaCJBridgeService
    public final void LIZIZ(Context context, final LunaCJBridgeObserver observer, Map requestParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        TTCJPayUtils tTCJPayUtilsLIZLLL = LIZLLL();
        tTCJPayUtilsLIZLLL.setContext(context);
        tTCJPayUtilsLIZLLL.setRequestParams(requestParams);
        tTCJPayUtilsLIZLLL.setObserver(new TTCJPayObserver() { // from class: X.12fc
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String serviceName, int i, JSONObject logExtr) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(logExtr, "logExtr");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                observer.LIZ(new C19855712fg(result.getCode(), jUptimeMillis, result.getCallBackInfo()));
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String action, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(map, "map");
                observer.onEvent(action, map);
            }
        });
        tTCJPayUtilsLIZLLL.sign();
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaCJBridgeService
    public final void LIZJ(Context context, final LunaCJBridgeObserver observer, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(url, "url");
        final long jUptimeMillis = SystemClock.uptimeMillis();
        TTCJPayUtils tTCJPayUtilsLIZLLL = LIZLLL();
        tTCJPayUtilsLIZLLL.setContext(context);
        Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(CommonConstants.LIZIZ);
        Intrinsics.checkNotNull(mapAddRequestHeader);
        mapAddRequestHeader.put("sessionid", C1280830jKI.LIZLLL());
        tTCJPayUtilsLIZLLL.setLoginToken(mapAddRequestHeader);
        tTCJPayUtilsLIZLLL.setNeedLoading(false);
        tTCJPayUtilsLIZLLL.setObserver(new TTCJPayObserver() { // from class: X.12fb
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String serviceName, int i, JSONObject logExtr) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(logExtr, "logExtr");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                observer.LIZ(new C19855712fg(result.getCode(), jUptimeMillis, result.getCallBackInfo()));
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String action, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(map, "map");
                observer.onEvent(action, map);
            }
        });
        tTCJPayUtilsLIZLLL.openH5(url, "", "0", "");
    }

    @Override // com.ss.android.ugc.aweme.miniluna.vip.ILunaCJBridgeService
    public final void LIZ(Context context, final LunaCJBridgeObserver observer, Map requestParams, boolean z, boolean z2, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(observer, "observer");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        TTCJPayUtils tTCJPayUtilsLIZLLL = LIZLLL();
        tTCJPayUtilsLIZLLL.setContext(context);
        tTCJPayUtilsLIZLLL.setRequestParams(requestParams);
        Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(CommonConstants.LIZIZ);
        Intrinsics.checkNotNull(mapAddRequestHeader);
        mapAddRequestHeader.put("sessionid", C1280830jKI.LIZLLL());
        tTCJPayUtilsLIZLLL.setLoginToken(mapAddRequestHeader);
        tTCJPayUtilsLIZLLL.setScreenOrientationType(3);
        tTCJPayUtilsLIZLLL.setNeedLoading(z2);
        tTCJPayUtilsLIZLLL.setIsTransCheckoutCounterActivityWhenLoading(z);
        tTCJPayUtilsLIZLLL.setTrackInfo(jSONObject);
        tTCJPayUtilsLIZLLL.setObserver(new TTCJPayObserver() { // from class: X.12fd
            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onMonitor(String serviceName, int i, JSONObject logExtr) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(logExtr, "logExtr");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onWebViewInit(WeakReference<WebView> weakReference) {
                Intrinsics.checkNotNullParameter(weakReference, "weakReference");
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public final void onPayCallback(TTCJPayResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                observer.LIZ(new C19855712fg(result.getCode(), jElapsedRealtime, result.getCallBackInfo()));
            }

            @Override // com.android.ttcjpaysdk.ttcjpayapi.TTCJPayObserver
            public void onEvent(String str, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(map, "map");
                if (str != null) {
                    observer.onEvent(str, map);
                }
            }
        });
        tTCJPayUtilsLIZLLL.execute();
    }
}
