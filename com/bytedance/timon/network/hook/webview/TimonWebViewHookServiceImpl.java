package com.bytedance.timon.network.hook.webview;

import X.AbstractC1242960iLD;
import X.C0IEL;
import X.C0W9P;
import X.C1242550iKY;
import X.C1242600iKd;
import X.C1242730iKq;
import X.C1242750iKs;
import X.C1242820iKz;
import X.C1242930iLA;
import X.C1250000iWZ;
import android.net.Uri;
import android.os.SystemClock;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.api.ITimonWebViewHookService;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.api.model.CostTimeline;
import com.bytedance.timonbase.v2.kit.Stage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TimonWebViewHookServiceImpl implements ITimonWebViewHookService {
    public static volatile TimonWebViewHookServiceImpl LIZJ;
    public final C1242750iKs LIZ = new C1242750iKs();
    public final List<Function1<WebView, Boolean>> LIZIZ = new ArrayList();

    public static TimonWebViewHookServiceImpl LIZJ() {
        if (LIZJ == null) {
            synchronized (TimonWebViewHookServiceImpl.class) {
                if (LIZJ == null) {
                    LIZJ = new TimonWebViewHookServiceImpl();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.timon.network.api.ITimonWebViewHookService
    public final boolean LIZ(WebView webView) {
        List<Function1<WebView, Boolean>> list = this.LIZIZ;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<Function1<WebView, Boolean>> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().invoke(webView).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.timon.network.api.ITimonWebViewHookService
    public final boolean LIZIZ(WebView webView, Uri uri, Map<String, String> map, String str) {
        Object objCreateFailure;
        Object obj;
        C0IEL c0iel;
        String str2 = null;
        if (C1242820iKz.LIZIZ) {
            if (webView != null) {
                str2 = C0W9P.LIZ.get(webView);
            }
            try {
                c0iel = new C0IEL(str2, uri, map, str);
                C1242600iKd c1242600iKd = C1242600iKd.LIZIZ;
                C1242550iKY c1242550iKYLIZIZ = c1242600iKd.LIZIZ(c0iel);
                c1242600iKd.LIZ(Stage.NETWORK_BL_REQUEST, c1242550iKYLIZIZ);
                c1242600iKd.LIZJ(c1242550iKYLIZIZ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.we.TimonWebViewHookServiceImpl", "processInnerV2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Intrinsics.areEqual(((C1250000iWZ) c0iel.LJIIIZ).LIZIZ.LIZ, Boolean.TRUE)) {
                return false;
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                this.LIZ.getClass();
                C1242730iKq.LIZ("TMWebViewRequest_V2", thM1869exceptionOrNullimpl);
            }
            try {
                C0IEL c0iel2 = new C0IEL(str2, uri, map, str);
                C1242600iKd c1242600iKd2 = C1242600iKd.LIZIZ;
                C1242550iKY c1242550iKYLIZIZ2 = c1242600iKd2.LIZIZ(c0iel2);
                c1242600iKd2.LIZ(Stage.NETWORK_BL_RESPONSE, c1242550iKYLIZIZ2);
                c1242600iKd2.LIZJ(c1242550iKYLIZIZ2);
                Result.m1866constructorimpl(c0iel2);
                obj = c0iel2;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.tim.n.hoo.we.TimonWebViewHookServiceImpl", "processInnerV2", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
                obj = objCreateFailure2;
            }
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(obj);
            if (thM1869exceptionOrNullimpl2 != null) {
                this.LIZ.getClass();
                C1242730iKq.LIZ("TMWebViewTraffic_V2", thM1869exceptionOrNullimpl2);
                return true;
            }
            return true;
        }
        if (webView != null) {
            str2 = C0W9P.LIZ.get(webView);
        }
        CostTimeline costTimeline = new CostTimeline(SystemClock.elapsedRealtimeNanos(), "webview_");
        final C1242930iLA c1242930iLA = new C1242930iLA(str2, uri, map, str, this.LIZ, AbsNetworkHookApi.Stage.REQUEST_FUSE);
        this.LIZ.LIZ(c1242930iLA);
        costTimeline.logCostTime("after_handleFusePipelines", null, SystemClock.elapsedRealtimeNanos());
        this.LIZ.LIZIZ(c1242930iLA);
        costTimeline.logCostTime("after_handleGuardPipelines", null, SystemClock.elapsedRealtimeNanos());
        C1242750iKs c1242750iKs = this.LIZ;
        final C1242750iKs c1242750iKs2 = this.LIZ;
        final AbsNetworkHookApi.Stage stage = AbsNetworkHookApi.Stage.TRAFFIC_GUARD;
        c1242750iKs.LIZJ(new AbstractC1242960iLD(c1242930iLA, c1242750iKs2, stage) { // from class: X.0iLB
            public final C1242930iLA LIZ;

            @Override // X.AbstractC1242960iLD
            public final String LJI() {
                return null;
            }

            @Override // X.AbstractC1242960iLD
            public final Map<String, List<String>> LJII() {
                return null;
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final String getBody() {
                return null;
            }

            @Override // X.InterfaceC1242990iLG
            public final int getStatusCode() {
                return 0;
            }

            @Override // X.InterfaceC1242990iLG
            public final String getStatusMessage() {
                return "";
            }

            @Override // X.InterfaceC1242990iLG
            public final String getTTNetLog() {
                return null;
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final String name() {
                return "webview_traffic";
            }

            @Override // X.InterfaceC1095720eVj
            public final String LIZ() {
                return this.LIZ.LJI;
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final Map<String, List<String>> getHeaders() {
                return this.LIZ.getHeaders();
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final String getHost() {
                return this.LIZ.getHost();
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final String getPath() {
                return this.LIZ.getPath();
            }

            @Override // X.InterfaceC1095720eVj
            public final Map<String, List<String>> getQueries() {
                return this.LIZ.getQueries();
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final String getSchema() {
                return this.LIZ.getSchema();
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final String getUrl() {
                return this.LIZ.getUrl();
            }

            @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
            public final boolean isModify() {
                return this.LIZ.LIZ;
            }

            {
                super(stage);
                this.LIZ = c1242930iLA;
                putExtra("webview_url", c1242930iLA.LIZLLL);
            }
        });
        costTimeline.logCostTime("after_handleGuardTrafficPipelines", null, SystemClock.elapsedRealtimeNanos());
        boolean z = !c1242930iLA.LIZ;
        this.LIZ.LJ(costTimeline);
        return z;
    }
}
