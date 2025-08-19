package com.bytedance.caijing.sdk.infra.base.api.trip;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.ktextension.CJSchemaExtensionKt;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TripContext implements IProcess {
    public static final Companion Companion = new Companion();
    public static final Map<String, TripContext> tripContextCache = new LinkedHashMap();
    public final Map<String, Object> commonEventParams;
    public final String defaultProcessId;
    public final String schema;

    public final String getSchema() {
        return this.schema;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.trip.IProcess
    public String getProcessId() {
        return KtSafeMethodExtensionKt.ifNullOrBlank(CJSchemaExtensionKt.getQueryParameter(this.schema, "trip_process_id"), new ALambdaS870S0100000_39(this, 177));
    }

    public static final class Companion {
        public final void release(String str) {
            if (str != null) {
                TripContext.tripContextCache.remove(str);
            }
        }

        public final TripContext getFromCache(String str) {
            if (str != null) {
                return TripContext.tripContextCache.get(str);
            }
            return null;
        }
    }

    public final void putCommonEventParams(Map<String, Object> mutableMap) {
        Intrinsics.checkNotNullParameter(mutableMap, "mutableMap");
        this.commonEventParams.putAll(mutableMap);
    }

    public TripContext(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.schema = schema;
        tripContextCache.put(getProcessId(), this);
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.defaultProcessId = string;
        this.commonEventParams = new LinkedHashMap();
    }
}
