package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes26.dex */
public final class PercentParam extends Param<Integer> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Integer value = getValue();
        if (value != null) {
            return value.toString();
        }
        return null;
    }

    public PercentParam(Integer num) {
        super(num);
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Integer, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Integer objectToValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        Integer num = null;
        if (value instanceof Integer) {
            num = (Integer) value;
        }
        IntRange intRange = new IntRange(0, 100);
        if (num == null || !intRange.contains(num.intValue()) || num == null) {
            return super.objectToValue(value);
        }
        return num;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Integer stringToValue(String string) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(string, "string");
        Integer numValueOf = null;
        try {
            int i = Integer.parseInt(string);
            boolean z = false;
            if (i >= 0 && i < 101) {
                z = true;
            }
            if (z) {
                numValueOf = Integer.valueOf(i);
                return numValueOf;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.se.sd.par1.per54", "strtva", "java/lang/Exception", ProfileManager.VERSION);
        }
        return numValueOf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PercentParam(ISchemaData data, String key, Integer num) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, num);
    }
}
