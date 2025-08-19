package com.bytedance.ies.bullet.service.sdk.param;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BooleanParam extends Param<Boolean> {
    @Override // com.bytedance.ies.bullet.service.schema.IParam
    public final String valueToString() {
        Boolean value = getValue();
        if (value != null) {
            if (value.booleanValue()) {
                return ProfileManager.VERSION;
            }
            return "0";
        }
        return null;
    }

    public BooleanParam(Boolean bool) {
        super(bool);
    }

    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final /* bridge */ /* synthetic */ Boolean stringToValue(String str) {
        return LIZ(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
    @Override // com.bytedance.ies.bullet.service.sdk.param.Param
    public final Boolean objectToValue(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Boolean)) {
            return super.objectToValue(value);
        }
        return value;
    }

    public static Boolean LIZ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        int iHashCode = string.hashCode();
        if (iHashCode != 48) {
            if (iHashCode != 49) {
                if (iHashCode != 3569038) {
                    if (iHashCode != 97196323 || !string.equals("false")) {
                        return null;
                    }
                } else if (!string.equals("true")) {
                    return null;
                }
            } else if (!string.equals(ProfileManager.VERSION)) {
                return null;
            }
            return Boolean.TRUE;
        }
        if (!string.equals("0")) {
            return null;
        }
        return Boolean.FALSE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BooleanParam(ISchemaData data, String key, Boolean bool) {
        this(null);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        initWithData(data, key, bool);
    }
}
