package com.ss.android.ugc.aweme.c2feed.api;

import X.C1BH6;
import X.C787702vg;
import X.C921203c7;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.service.DefaultLongLinkClickImpl;
import com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hubble.api.service.IHubbleAlienCardDataService;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.zlink.DefaultLinkManagerImpl;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class C2FeedApiBodyClientExtra implements C2FeedApiBodyExt {
    public static C2FeedApiBodyClientExtra LJJIIJ() {
        return new C2FeedApiBodyClientExtra();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final boolean LJIILLIIL(C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        if ((Intrinsics.areEqual(bodyParams.LIZ, "homepage_square") || Intrinsics.areEqual(bodyParams.LIZ, "homepage_search_home")) && bodyParams.LIZIZ.u == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2feed.flow.C2FeedApiBodyExt
    public final void LJIILIIL(JsonObject json, C921203c7 bodyParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(bodyParams, "bodyParams");
        C1BH6 c1bh6 = bodyParams.LIZIZ;
        C2VariableStore c2VariableStore = C2VariableStore.INSTANCE;
        String str = bodyParams.LIZ;
        c2VariableStore.getClass();
        Collection collectionLJIJ = C2VariableStore.LJIJ(str);
        if (!collectionLJIJ.isEmpty()) {
            json.addProperty("no_click_items", FormatExtensionKtKt.toJSONString(collectionLJIJ));
        }
        String str2 = c1bh6.f4598J;
        if (StringExtKt.isNotNullOrEmpty(str2)) {
            json.addProperty("search_id_list", str2);
        }
        JsonObject jsonObject = new JsonObject();
        try {
            String eventType = bodyParams.LIZ;
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Map mapLJIIL = C2VariableStore.LJIIL(C2VariableStore.LJIIIZ(eventType).LJ);
            if (mapLJIIL != null && !((HashMap) mapLJIIL).isEmpty()) {
                jsonObject.add("search_query_dislike", FormatExtensionKtKt.LJFF(mapLJIIL));
            }
            String eventType2 = bodyParams.LIZ;
            Intrinsics.checkNotNullParameter(eventType2, "eventType");
            Map mapLJIIL2 = C2VariableStore.LJIIL(C2VariableStore.LJIIIZ(eventType2).LJI);
            if (mapLJIIL2 != null && !((HashMap) mapLJIIL2).isEmpty()) {
                jsonObject.add("search_query_click", FormatExtensionKtKt.LJFF(mapLJIIL2));
            }
            DefaultLinkManagerImpl.LIZ().addExtraParam(jsonObject, c1bh6.M);
            DefaultLongLinkClickImpl.LIZ().addExtraClientParam(jsonObject, c1bh6.M);
            IHubbleAlienCardDataService iHubbleAlienCardDataService = (IHubbleAlienCardDataService) ServiceManager.get().getService(IHubbleAlienCardDataService.class);
            if (iHubbleAlienCardDataService != null) {
                iHubbleAlienCardDataService.addClientExtraParam(jsonObject, c1bh6.M);
            }
            for (Map.Entry<String, Object> entry : bodyParams.LIZIZ.U.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    jsonObject.addProperty(entry.getKey(), (String) value);
                } else if (value instanceof Number) {
                    jsonObject.addProperty(entry.getKey(), (Number) value);
                } else if (value instanceof Boolean) {
                    jsonObject.addProperty(entry.getKey(), (Boolean) value);
                } else if (value instanceof JsonElement) {
                    jsonObject.add(entry.getKey(), (JsonElement) value);
                } else if (value instanceof JSONObject) {
                    jsonObject.addProperty(entry.getKey(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) value));
                } else {
                    jsonObject.addProperty(entry.getKey(), FormatExtensionKtKt.toJSONString(value));
                }
            }
            json.addProperty("client_extra", jsonObject.toString());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2.api.c2f7", "apar2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
