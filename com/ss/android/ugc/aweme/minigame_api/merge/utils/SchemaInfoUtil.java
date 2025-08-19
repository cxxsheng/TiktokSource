package com.ss.android.ugc.aweme.minigame_api.merge.utils;

import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class SchemaInfoUtil {
    public SchemaInfo.Builder builder;

    public SchemaInfoUtil() {
    }

    public final SchemaInfoUtil launchHostStack() {
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.launchMode(SchemaInfo.LaunchMode.HOST_STACK);
        }
        return this;
    }

    public final String toSchema() {
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            Intrinsics.checkNotNull(builder);
            if (builder.build() != null) {
                SchemaInfo.Builder builder2 = this.builder;
                Intrinsics.checkNotNull(builder2);
                SchemaInfo schemaInfoBuild = builder2.build();
                Intrinsics.checkNotNull(schemaInfoBuild);
                return schemaInfoBuild.toSchema();
            }
            return "";
        }
        return "";
    }

    public SchemaInfoUtil(String str) {
        this();
        this.builder = new SchemaInfo.Builder(str);
    }

    public final SchemaInfoUtil bdpLogLaunchFrom(String launchFrom) {
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.bdpLogLaunchFrom(launchFrom);
        }
        return this;
    }

    public final SchemaInfoUtil bdpLogLocation(String location) {
        Intrinsics.checkNotNullParameter(location, "location");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.bdpLogLocation(location);
        }
        return this;
    }

    public final SchemaInfoUtil scene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.scene(scene);
        }
        return this;
    }

    public final SchemaInfoUtil customField(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.customField(key, z);
        }
        return this;
    }

    public final SchemaInfoUtil bdpLogField(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.bdpLogField(key, value);
        }
        return this;
    }

    public final SchemaInfoUtil customField(String key, JSONObject rawValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.customField(key, rawValue);
        }
        return this;
    }

    public final SchemaInfoUtil extraField(String key, String value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.extraField(key, value);
        }
        return this;
    }

    public final SchemaInfoUtil bdpLogField(String key, JSONObject rawValue) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.bdpLogField(key, rawValue);
        }
        return this;
    }

    public final SchemaInfoUtil customField(String key, String rawValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rawValue, "rawValue");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.customField(key, rawValue);
        }
        return this;
    }

    public final SchemaInfoUtil extraField(String key, JSONObject value) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SchemaInfo.Builder builder = this.builder;
        if (builder != null) {
            builder.extraField(key, value);
        }
        return this;
    }
}
