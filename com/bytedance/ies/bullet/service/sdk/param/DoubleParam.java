package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DoubleParam extends Param<Double> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Double value = getValue();
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    public DoubleParam(Double d) {
        super(d);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final /* bridge */ /* synthetic */ Double stringToValue(String str) {
        return LIZ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Double, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Double objectToValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Double)) {
            return super.objectToValue(value);
        }
        return value;
    }

    public static Double LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            return Double.valueOf(Double.parseDouble(string));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.par1.dou37", "strtva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleParam(ISchemaData data, String key, Double d) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, d);
    }
}
