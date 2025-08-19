package com.bytedance.ies.bullet.service.sdk.param;

import X.C1002960c67;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes26.dex */
public final class UIColorParam extends Param<Integer> {
    public Boolean useArgb;

    public final Boolean getUseArgb() {
        return this.useArgb;
    }

    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public String valueToString() {
        Integer value = getValue();
        if (value != null) {
            int iIntValue = value.intValue();
            boolean zAreEqual = Intrinsics.areEqual(this.useArgb, Boolean.TRUE);
            String argbColor = Integer.toHexString(iIntValue);
            if (zAreEqual) {
                Intrinsics.checkNotNullExpressionValue(argbColor, "{\n            argbColor\n        }");
                return argbColor;
            }
            StringBuilder sb = StringBuilderCache.get();
            Intrinsics.checkNotNullExpressionValue(argbColor, "argbColor");
            sb.append(StringsKt___StringsKt.takeLast(argbColor, 6));
            sb.append(StringsKt___StringsKt.dropLast(argbColor, 6));
            return StringBuilderCache.release(sb);
        }
        return null;
    }

    public final void setUseArgb(Boolean bool) {
        this.useArgb = bool;
    }

    public UIColorParam(Integer num) {
        super(num);
        this.useArgb = Boolean.FALSE;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public Integer stringToValue(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return C1002960c67.LIZ(string, Intrinsics.areEqual(this.useArgb, Boolean.TRUE));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UIColorParam(ISchemaData data, String key, Integer num) {
        this(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        this.useArgb = new BooleanParam(data, "use_argb", Boolean.FALSE).getValue();
        initWithData(data, key, num);
    }
}
