package com.bytedance.timon.disclosure_detection.service;

import X.C8378038z;
import com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class DisclosureDetectionService implements IDisclosureDetectionService {
    public static volatile DisclosureDetectionService LIZ;

    public static DisclosureDetectionService LIZJ() {
        if (LIZ == null) {
            synchronized (DisclosureDetectionService.class) {
                if (LIZ == null) {
                    LIZ = new DisclosureDetectionService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService
    public final void LIZIZ(Map<String, Map<String, String>> map) {
        C8378038z.LIZIZ = map;
    }

    @Override // com.bytedance.timon.disclosure_detection_api.IDisclosureDetectionService
    public final String LIZ(String str, String str2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) C8378038z.LIZ;
        Map map = (Map) linkedHashMap.get(str);
        if (map != null && map.get(str2) != null) {
            Map map2 = (Map) linkedHashMap.get(str);
            if (map2 == null) {
                return null;
            }
            return (String) map2.get(str2);
        }
        Map<String, String> map3 = C8378038z.LIZIZ.get(str);
        if (map3 == null) {
            return null;
        }
        return map3.get(str2);
    }
}
