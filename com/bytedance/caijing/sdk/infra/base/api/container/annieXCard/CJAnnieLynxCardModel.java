package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import android.net.Uri;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJAnnieLynxCardModel {
    public Map<String, ? extends Object> globalProps;
    public Map<String, ? extends Object> initData;
    public final String schema;

    public final String getSchema() {
        return this.schema;
    }

    public final Map<String, Object> getGlobalProps() {
        Map<String, ? extends Object> map = this.globalProps;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    value = "null";
                }
                linkedHashMap.put(key, value);
            }
            return linkedHashMap;
        }
        return null;
    }

    public final Map<String, Object> getInitData() {
        Map<String, ? extends Object> map = this.initData;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value == null) {
                    value = "null";
                }
                linkedHashMap.put(key, value);
            }
            return linkedHashMap;
        }
        return null;
    }

    public final Uri getUri() {
        CJHostService cJHostService;
        Uri uri = Uri.parse(this.schema);
        Uri.Builder builderBuildUpon = uri.buildUpon();
        if (builderBuildUpon != null) {
            builderBuildUpon.appendQueryParameter("ignore_wait_reused_request", ProfileManager.VERSION);
            if (Intrinsics.areEqual(ProfileManager.VERSION, uri.getQueryParameter("enable_font_scale")) && (cJHostService = (CJHostService) CJServiceManager.INSTANCE.getService(CJHostService.class)) != null) {
                builderBuildUpon.appendQueryParameter("font_scale", String.valueOf(cJHostService.getFontScale()));
            }
            return builderBuildUpon.build();
        }
        return null;
    }

    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.globalProps = map;
    }

    public final void setInitData(Map<String, ? extends Object> map) {
        this.initData = map;
    }

    public CJAnnieLynxCardModel(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.schema = schema;
    }
}
