package com.tt.miniapp.lynx;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class MiniGameBulletStartUpParam {
    public final String containerType;
    public final JSONObject globalProps;
    public final boolean inMainProcess;
    public final JSONObject initialData;
    public final String schema;
    public final String tag;

    public final String getContainerType() {
        return this.containerType;
    }

    public final JSONObject getGlobalProps() {
        return this.globalProps;
    }

    public final boolean getInMainProcess() {
        return this.inMainProcess;
    }

    public final JSONObject getInitialData() {
        return this.initialData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTag() {
        return this.tag;
    }

    public MiniGameBulletStartUpParam(String str, boolean z, String schema, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.containerType = str;
        this.inMainProcess = z;
        this.schema = schema;
        this.tag = str2;
        this.initialData = jSONObject;
        this.globalProps = jSONObject2;
    }
}
