package com.dispatchersdk.sdk;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public final class DnsResult {
    public List<String> LIZ = new ArrayList();
    public List<String> LIZIZ = new ArrayList();

    public enum Source {
        HTTPDNS_CACHE,
        HTTPDNS_STALE_CACHE,
        HTTPDNS_REQUEST,
        LOCALDNS_REQUEST,
        LOCALDNS_CACHE
    }
}
