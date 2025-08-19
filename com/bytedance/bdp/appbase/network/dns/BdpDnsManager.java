package com.bytedance.bdp.appbase.network.dns;

import X.C19927612rH;
import X.C2228471C3u;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.core.BdpNetOptAb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Dns;

/* loaded from: classes43.dex */
public final class BdpDnsManager implements Dns {
    public static final BdpDnsManager INSTANCE = new BdpDnsManager();
    public static final GroupConfig LIZ = BdpTask.Companion.produceGroup(1);
    public static final ConcurrentHashMap<String, C19927612rH> LIZIZ = new ConcurrentHashMap<>();

    @Override // okhttp3.Dns
    public final List<InetAddress> lookup(String hostname) throws UnknownHostException {
        C19927612rH c19927612rH;
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BdpHttpDns", "lookup", hostname);
        }
        try {
            c19927612rH = LIZIZ.get(hostname);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.dn.bdp107", "loo2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (c19927612rH != null && (!c19927612rH.LJ.isEmpty())) {
            return c19927612rH.LJ;
        }
        List<InetAddress> listLookup = Dns.SYSTEM.lookup(hostname);
        if (listLookup != null && (!listLookup.isEmpty())) {
            if (c19927612rH != null && (!c19927612rH.LJ.isEmpty())) {
                return c19927612rH.LJ;
            }
            return listLookup;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://dig.bdurl.net/q?host=");
        sb.append(hostname);
        C19927612rH c19927612rHLIZ = C2228471C3u.LIZ("", C2228471C3u.LIZIZ(null, StringBuilderCache.release(sb)));
        if (c19927612rHLIZ != null && (!c19927612rHLIZ.LJ.isEmpty())) {
            LIZIZ.put(hostname, c19927612rHLIZ);
        }
        BdpLogger.i("BdpHttpDns", "requestSyncHttpDns", hostname, c19927612rHLIZ);
        if (c19927612rHLIZ != null && (!c19927612rHLIZ.LJ.isEmpty())) {
            return c19927612rHLIZ.LJ;
        }
        throw new UnknownHostException("resolve dns failed by http dns, domain=".concat(hostname));
    }

    public final void preResolve(String appId, List<String> domains) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(domains, "domains");
        if (domains.isEmpty()) {
            return;
        }
        BdpNetOptAb bdpNetOptAb = BdpNetOptAb.INSTANCE;
        if (bdpNetOptAb.disablePreDns()) {
            return;
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(LIZ);
        builder.delayedMillis(bdpNetOptAb.getPreDnsDelayMs());
        builder.nonCancel();
        builder.onIO();
        builder.runnable(new ALambdaS216S1100000_40((List) domains, (List<String>) appId, (String) 1));
        builder.start();
    }
}
