package com.bytedance.bdp.bdpbase.core.preload;

import android.os.Bundle;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ExtraParams {
    public static final Companion Companion = new Companion();
    public SchemaInfo LIZ;
    public final HashMap<String, String> extraMap;

    public ExtraParams() {
        throw null;
    }

    @JvmStatic
    public static final ExtraParams create(Bundle bundle) {
        return Companion.create(bundle);
    }

    @JvmStatic
    public static final ExtraParams create(ExtraParams extraParams) {
        return Companion.create(extraParams);
    }

    @JvmStatic
    public static final ExtraParams create(Map<String, String> map) {
        return Companion.create(map);
    }

    public final SchemaInfo getSchemaInfo() {
        return this.LIZ;
    }

    public final String getAppID() {
        String str = this.extraMap.get(Constants.APP_ID);
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getInnerPreloadType() {
        String str = this.extraMap.get("__inner_preload_type");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getPluginName() {
        String str = this.extraMap.get("plugin_name");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getPreloadDegradeReason() {
        String str = this.extraMap.get("preload_degrade_reason");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getPreloadId() {
        String str = this.extraMap.get("preload_id");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String getTechType() {
        String str = this.extraMap.get("preload_tech_type");
        if (str == null) {
            return "";
        }
        return str;
    }

    public final boolean isDegrade() {
        if (getPreloadDegradeReason().length() > 0) {
            return true;
        }
        return false;
    }

    public final boolean isHighActiveness() {
        return Intrinsics.areEqual(this.extraMap.get("__inner_preload_high_active_"), "true");
    }

    public final boolean isHighAvgLoad() {
        return Intrinsics.areEqual(this.extraMap.get("__inner_preload_high_avgLoad_"), "true");
    }

    public final boolean isPythiaLowPerf() {
        return Intrinsics.areEqual(this.extraMap.get("__inner_preload_pythia_low_pref_"), "true");
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : this.extraMap.entrySet()) {
            bundle.putString(entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public final void setSchemaInfo(SchemaInfo schemaInfo) {
        this.LIZ = schemaInfo;
    }

    public final void setAppID(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.extraMap.put(Constants.APP_ID, value);
    }

    public final void setHighActiveness(boolean z) {
        this.extraMap.put("__inner_preload_high_active_", String.valueOf(z));
    }

    public final void setHighAvgLoad(boolean z) {
        this.extraMap.put("__inner_preload_high_avgLoad_", String.valueOf(z));
    }

    public final void setPreloadId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.extraMap.put("preload_id", value);
    }

    public final void setPythiaLowPerf(boolean z) {
        this.extraMap.put("__inner_preload_pythia_low_pref_", String.valueOf(z));
    }

    public final void setTechType(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.extraMap.put("preload_tech_type", value);
    }

    public final void updatePreloadDegradeReason(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.extraMap.put("preload_degrade_reason", reason);
    }

    public static final class Companion {
        @JvmStatic
        public final ExtraParams create(Map<String, String> map) {
            HashMap map2;
            if (map != null) {
                map2 = new HashMap(map);
            } else {
                map2 = new HashMap();
            }
            return new ExtraParams(map2, null);
        }

        @JvmStatic
        public final ExtraParams create(ExtraParams extraParams) {
            Intrinsics.checkNotNullParameter(extraParams, "extraParams");
            return new ExtraParams(new HashMap(extraParams.extraMap), null);
        }

        @JvmStatic
        public final ExtraParams create(Bundle bundle) {
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            HashMap map = new HashMap();
            Set<String> setKeySet = bundle.keySet();
            if (setKeySet != null) {
                for (String str : setKeySet) {
                    if (str != null) {
                        String string = bundle.getString(str, "");
                        Intrinsics.checkNotNullExpressionValue(string, "bundle.getString(it, \"\")");
                        map.put(str, string);
                    }
                }
            }
            return create(map);
        }
    }

    public ExtraParams(HashMap map, DefaultConstructorMarker defaultConstructorMarker) {
        this.extraMap = map;
    }
}
