package com.ss.android.ugc.aweme.commerce.sdk.search;

import X.C0NGA;
import X.C0NVX;
import com.bytedance.android.ec.hybrid.card.event.ECEvent;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce.service.search.ISearchMallService;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class SearchMallServiceImpl implements ISearchMallService {
    public static SearchMallServiceImpl LIZJ() {
        return new SearchMallServiceImpl();
    }

    public static ISearchMallService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchMallService.class, false);
        if (serviceFromMap != null) {
            return (ISearchMallService) serviceFromMap;
        }
        return new SearchMallServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.commerce.service.search.ISearchMallService
    public final void LIZ(String eventName, JSONObject message) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(message, "message");
        C0NVX.LIZ.getClass();
        int i = C0NGA.LIZ[C0NVX.LIZLLL.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Event event = new Event(eventName, System.currentTimeMillis(), null);
                event.setMapParams(JsonExtKt.toMap(message));
                EventCenter.enqueueEvent(event);
                return;
            }
            return;
        }
        ECEventCenter.enqueueEvent(new ECEvent(System.currentTimeMillis(), eventName, C0NVX.LIZIZ, JsonExtKt.toMap(message), true, false));
    }
}
