package com.bytedance.bdp.serviceapi.defaults.monitor;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.Collection;
import java.util.Map;

/* loaded from: classes4.dex */
public interface BdpEnsureService extends IBdpService {
    boolean ensureFalse(boolean z);

    boolean ensureFalse(boolean z, String str);

    boolean ensureFalse(boolean z, String str, Map<String, String> map);

    boolean ensureNotEmpty(Collection collection);

    boolean ensureNotNull(Object obj);

    boolean ensureNotNull(Object obj, String str);

    void ensureNotReachHere();

    void ensureNotReachHere(String str);

    void ensureNotReachHere(String str, Map<String, String> map);

    void ensureNotReachHere(Throwable th);

    void ensureNotReachHere(Throwable th, String str);

    void ensureNotReachHere(Throwable th, String str, Map<String, String> map);

    boolean ensureTrue(boolean z);

    boolean ensureTrue(boolean z, String str);

    boolean ensureTrue(boolean z, String str, Map<String, String> map);
}
