package com.bytedance.bdp.serviceapi.hostimpl.social;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.Map;

/* loaded from: classes4.dex */
public interface BdpBrandService extends IBdpService {
    Map<String, String> getDefaultMapForMoment();

    String getString(int i, Map<String, String> map);

    String getString(String str, Map<String, String> map);
}
