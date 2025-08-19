package com.bytedance.locallife.dito.utils;

import X.C1912220zkf;
import X.C1916390zrO;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.json.JSONTokener;

/* loaded from: classes21.dex */
public final class DitoPageInfoAdapter implements TypeAdapterFactory {
    @Override // com.google.gson.TypeAdapterFactory
    public final <T> TypeAdapter<T> create(Gson gson, TypeToken<T> type) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(type, "type");
        final TypeAdapter<T> delegateAdapter = gson.getDelegateAdapter(this, type);
        return new TypeAdapter<T>() { // from class: com.bytedance.locallife.dito.utils.DitoPageInfoAdapter.create.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: read */
            public final Object com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(JsonReader jsonReader) {
                boolean z;
                Map<? extends String, ? extends Object> map;
                if (this == TypeAdapters.JSON_ELEMENT) {
                    return JsonElementSortNameTypeAdapter.INSTANCE.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                }
                T tCom_google_gson_DefaultDateTypeAdapter__read$___twin___ = delegateAdapter.com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(jsonReader);
                if (!(tCom_google_gson_DefaultDateTypeAdapter__read$___twin___ instanceof DitoPageInfo)) {
                    return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                }
                DitoPageInfo ditoPageInfo = (DitoPageInfo) tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                int i = C1912220zkf.LIZ;
                Intrinsics.checkNotNullParameter(ditoPageInfo, "<this>");
                Map<String, Object> qualityParams = ditoPageInfo.getQualityParams();
                String pageId = ditoPageInfo.getPageId();
                String str = "";
                if (pageId == null) {
                    pageId = "";
                }
                qualityParams.put("dito_page_id", pageId);
                Map<String, Object> qualityParams2 = ditoPageInfo.getQualityParams();
                String id = ditoPageInfo.getId();
                if (id == null) {
                    id = "";
                }
                qualityParams2.put("dito_page_entity_id", id);
                Map<String, Object> qualityParams3 = ditoPageInfo.getQualityParams();
                String pageKey = ditoPageInfo.getPageKey();
                if (pageKey != null) {
                    str = pageKey;
                }
                qualityParams3.put("dito_page_key", str);
                Map<String, Object> globalTrackParams = ditoPageInfo.getGlobalTrackParams();
                Object objRemove = null;
                if (globalTrackParams != null) {
                    objRemove = globalTrackParams.remove("dito_quality_params");
                }
                if (objRemove instanceof Map) {
                    Map<? extends String, ? extends Object> map2 = (Map) objRemove;
                    if (map2 == null) {
                        return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                    }
                    ditoPageInfo.getQualityParams().putAll(map2);
                    return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                }
                if (!(objRemove instanceof String)) {
                    return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                }
                String str2 = (String) objRemove;
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.dit7", "isjob", "java/lang/Exception", ProfileManager.VERSION);
                    C1916390zrO.LIZ.e("Dito", "isJsonObject error:" + e.getMessage() + ",stack:" + e.getStackTrace());
                }
                if (new JSONTokener(str2).nextValue() instanceof JSONObject) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z || (map = (Map) GsonProtectorUtils.fromJson(ditoPageInfo.getGsonWithMapTypeAdapter(), str2, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sz
                }.getType())) == null) {
                    return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
                }
                ditoPageInfo.getQualityParams().putAll(map);
                return tCom_google_gson_DefaultDateTypeAdapter__read$___twin___;
            }

            @Override // com.google.gson.TypeAdapter
            public final void write(JsonWriter jsonWriter, T t2) {
                delegateAdapter.write(jsonWriter, t2);
            }
        };
    }
}
