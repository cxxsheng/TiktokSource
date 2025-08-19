package com.bytedance.ies.ugc.aweme.network;

import X.C1257050ihw;
import X.C1280810jKG;
import X.C1281050jKe;
import X.C1288960jXP;
import X.C1292150jcY;
import X.C1292160jcZ;
import X.C1292170jca;
import X.C1292180jcb;
import X.C1A62;
import X.C20213713wK;
import X.C20341314bo;
import X.C20341414bp;
import Y.ACallableS68S0300000_40;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.netx.cache.disk.DiskCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.network.INetwork;
import com.ss.android.ugc.aweme.network.NetworkConfigBuilder;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes21.dex */
public class NetworkService implements INetwork {
    public static NetworkService LJII() {
        return new NetworkService();
    }

    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final boolean LIZ() {
        return C1288960jXP.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final C20213713wK LIZJ() {
        return Network.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final void LIZLLL() {
        Network network = Network.LIZ;
        Network.LJ();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0jKG] */
    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final C1280810jKG getInitConfig() {
        return new Object() { // from class: X.0jKG
        };
    }

    public static INetwork LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetwork.class, false);
        if (serviceFromMap != null) {
            return (INetwork) serviceFromMap;
        }
        return new NetworkService();
    }

    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final void LIZIZ(int i, SsResponse ssResponse) throws JSONException {
        Response responseRaw;
        Object extraInfo;
        String value;
        if (C1288960jXP.LIZ() && ssResponse != null && (responseRaw = ssResponse.raw()) != null && (extraInfo = ssResponse.raw().getExtraInfo()) != null && (extraInfo instanceof HttpRequestInfo)) {
            HttpRequestInfo httpRequestInfo = (HttpRequestInfo) extraInfo;
            try {
                ((BaseHttpRequestInfo) extraInfo).extraInfo.put("MONITOR_NETWORK_BUSINESS_CODE", i);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.net47", "monet", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String url = ssResponse.raw().getUrl();
            long j = httpRequestInfo.requestEnd;
            long j2 = httpRequestInfo.requestStart;
            long j3 = j - j2;
            Header firstHeader = responseRaw.getFirstHeader("X-TT-LOGID");
            if (firstHeader != null) {
                value = firstHeader.getValue();
            } else {
                value = "";
            }
            C1A62.LIZIZ(j3, j2, url, value, httpRequestInfo);
        }
    }

    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final void LJ(int i, int i2, int i3) {
        Network network = Network.LIZ;
        Network.LIZJ(i, i2, i3);
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [T, Y.ACallableS68S0300000_40] */
    @Override // com.ss.android.ugc.aweme.network.INetwork
    public final void LJFF(NetworkConfigBuilder builder, C1281050jKe cache, ThreadFactory threadFactory) {
        String absolutePath;
        C1257050ihw c1257050ihw = C1257050ihw.LIZ;
        Network network = Network.LIZ;
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        c1257050ihw.onInitStart();
        File file = cache.LIZ;
        long j = cache.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create disk cache, cache directory: ");
        if (file != null) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        sb.append(absolutePath);
        sb.append(", max size: ");
        sb.append(j);
        StringBuilderCache.release(sb);
        if (file != null) {
            C1292150jcY.LIZIZ = new DiskCache(file, j);
        }
        C1292150jcY.LIZ = new C1292180jcb();
        Network.LJ = builder;
        if ((cache.LIZLLL & 1) == 0) {
            Network.LIZLLL = Network.LIZ();
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new ACallableS68S0300000_40(cache, threadFactory, 8);
        }
        Task.call((Callable) callScope.getCallResult().value, cache.LIZJ);
        if ((cache.LIZLLL & 2) == 0) {
            C20341314bo.LIZ().addObserver(new C1292160jcZ());
            C20341414bp.LIZ().addObserver(new C1292170jca());
        }
    }
}
