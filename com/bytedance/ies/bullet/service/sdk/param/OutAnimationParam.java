package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class OutAnimationParam extends Param<OutAnimation> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        OutAnimation value = getValue();
        if (value != null) {
            return value.getValue();
        }
        return null;
    }

    public OutAnimationParam(OutAnimation outAnimation) {
        super(outAnimation);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final /* bridge */ /* synthetic */ OutAnimation stringToValue(String str) {
        return LIZ(str);
    }

    public static OutAnimation LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        for (OutAnimation outAnimation : OutAnimation.values()) {
            if (Intrinsics.areEqual(string, outAnimation.getValue()) || Intrinsics.areEqual(string, outAnimation.getAliasValue())) {
                return outAnimation;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.ies.bullet.service.sdk.param.OutAnimation, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final OutAnimation objectToValue(Object value) {
        Integer num;
        OutAnimation outAnimationLIZ;
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Integer) || (num = (Integer) value) == null || (outAnimationLIZ = LIZ(String.valueOf(num.intValue()))) == null) {
            return super.objectToValue(value);
        }
        return outAnimationLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OutAnimationParam(ISchemaData data, OutAnimation outAnimation) {
        super(null);
        Intrinsics.checkNotNullParameter(data, "data");
        initWithData(data, "need_out_animation", outAnimation);
    }
}
