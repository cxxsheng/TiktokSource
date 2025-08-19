package com.ss.android.ugc.aweme.app.service;

import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.deeplink.ILongLinkClickService;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class DefaultLongLinkClickImpl implements ILongLinkClickService {
    public static DefaultLongLinkClickImpl LIZIZ() {
        return new DefaultLongLinkClickImpl();
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILongLinkClickService
    public final void addExtraClientParam(JsonObject jsonObject, HashMap<String, Object> map) {
    }

    @Override // com.ss.android.ugc.aweme.deeplink.ILongLinkClickService
    public final void start() {
    }

    public static ILongLinkClickService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILongLinkClickService.class, false);
        if (serviceFromMap != null) {
            return (ILongLinkClickService) serviceFromMap;
        }
        return new DefaultLongLinkClickImpl();
    }
}
