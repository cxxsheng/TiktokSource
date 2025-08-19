package com.ss.cast.discovery.mdns.nsdhelper;

import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.discovery.mdns.NsdListener;
import java.util.Locale;

/* loaded from: classes43.dex */
public class NsdListenerResolve implements NsdManager.ResolveListener {
    public NsdListener mClientListener;
    public String mDiscoveryId;
    public final boolean mIsRetry;
    public String mListenerId;
    public CastLogger mLogger;
    public final NsdHelper mNsdHelper;

    @Override // android.net.nsd.NsdManager.ResolveListener
    public void onServiceResolved(NsdServiceInfo nsdServiceInfo) {
        this.mLogger.i("NsdHelper.NsdListenerResolve", String.format(Locale.getDefault(), "onServiceResolved -> name: %s, port %d, type: %s", nsdServiceInfo.getServiceName(), Integer.valueOf(nsdServiceInfo.getPort()), nsdServiceInfo.getServiceType()));
        this.mNsdHelper.onNsdServiceResolved(nsdServiceInfo, this.mListenerId, this.mDiscoveryId, this.mIsRetry);
    }

    @Override // android.net.nsd.NsdManager.ResolveListener
    public void onResolveFailed(NsdServiceInfo nsdServiceInfo, int i) {
        int i2 = i + 262144;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResolveFailed, serviceType:");
        sb.append(nsdServiceInfo.getServiceType());
        sb.append(", errorCode:");
        sb.append(i2);
        castLogger.i("NsdHelper.NsdListenerResolve", StringBuilderCache.release(sb));
        this.mNsdHelper.onNsdResolveFailed(nsdServiceInfo, this.mListenerId, this.mDiscoveryId, i2, this.mIsRetry);
    }

    public NsdListenerResolve(ContextManager.CastContext castContext, NsdHelper nsdHelper, NsdListener nsdListener, String str, boolean z) {
        this.mNsdHelper = nsdHelper;
        this.mLogger = ContextManager.getLogger(castContext);
        this.mClientListener = nsdListener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NsdListenerResolve_");
        sb.append(System.identityHashCode(this));
        this.mListenerId = StringBuilderCache.release(sb);
        this.mDiscoveryId = str;
        this.mIsRetry = z;
    }
}
