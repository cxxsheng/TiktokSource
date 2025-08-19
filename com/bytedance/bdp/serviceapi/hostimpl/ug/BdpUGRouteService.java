package com.bytedance.bdp.serviceapi.hostimpl.ug;

import android.content.Intent;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.Map;

/* loaded from: classes3.dex */
public interface BdpUGRouteService extends IBdpService {

    public static final class DefaultImpls {
    }

    void injectRouteOutParamIntent(String str, String str2, Intent intent);

    void notifyRouteOutCertId(String str, Map<String, ? extends Object> map);

    void notifyRouteOutCertIdOnce(String str, Map<String, ? extends Object> map, Map<String, ? extends Object> map2);

    void removeNotifiedRouteOutCertId(String str);
}
