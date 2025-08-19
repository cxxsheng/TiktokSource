package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class IntegerParam extends Param<Integer> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Integer value = getValue();
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    public IntegerParam(Integer num) {
        super(num);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Integer, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Integer objectToValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Integer)) {
            return super.objectToValue(value);
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Integer stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        try {
            return Integer.valueOf(Integer.parseInt(string));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.par1.int115", "strtva", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntegerParam(ISchemaData data, String key, Integer num) {
        this(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, num);
    }
}
