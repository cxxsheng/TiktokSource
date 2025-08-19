package com.bytedance.frameworks.baselib.network.http.ok3.impl.httpdns;

import X.C1A3U;
import android.os.Bundle;
import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.List;

/* loaded from: classes41.dex */
public final class DnsRecord {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final WeakHandler LJFF;

    public enum CacheStaleReason {
        CACHE_UNSET,
        CACHE_VALID,
        CACHE_STALE_BOTH,
        CACHE_STALE_NETCHANGED,
        CACHE_STALE_EXPIRED,
        PRELOAD_BATCH,
        REFRESH_BATCH
    }

    public final void LIZ(Message message) {
        Bundle bundle = new Bundle();
        bundle.putString("dnsrecord_host", this.LIZ);
        message.setData(bundle);
    }

    public DnsRecord(String str, long j, List<String> list, List<String> list2, int i) {
        this.LIZ = str;
        this.LJ = j;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = i;
        C1A3U.LJ().getClass();
        WeakHandler weakHandler = new WeakHandler(C1A3U.u.getLooper(), C1A3U.LJ());
        QmiHandler.setName2(weakHandler, "DnsRecord_<init>_mHandler");
        this.LJFF = weakHandler;
    }
}
