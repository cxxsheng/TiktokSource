package com.dispatchersdk.httpdns;

import X.C1A3Q;
import java.io.Serializable;
import java.util.Random;

/* loaded from: classes41.dex */
public class HostResolveJob implements Serializable, Comparable<HostResolveJob> {
    public long mCreatedTime = System.currentTimeMillis() + new Random().nextInt(10000);
    public String mHost;
    public C1A3Q mHttpDnsCallback;
    public boolean mIsLocalDnsExpired;

    public String getHost() {
        return this.mHost;
    }

    public boolean isLocalDnsExpired() {
        return this.mIsLocalDnsExpired;
    }

    @Override // java.lang.Comparable
    public int compareTo(HostResolveJob hostResolveJob) {
        long j = hostResolveJob.mCreatedTime;
        long j2 = this.mCreatedTime;
        if (j == j2) {
            return 0;
        }
        if (j < j2) {
            return -1;
        }
        return 1;
    }

    public HostResolveJob(String str, C1A3Q c1a3q, boolean z) {
        this.mHost = str;
        this.mIsLocalDnsExpired = z;
    }
}
