package com.bytedance.ies.xbridge.model.params;

import X.C523910KZu;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.XReadableType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public abstract class XBaseParamModel {
    public static final Companion Companion = new Companion();

    public List<String> provideParamList() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static final class Companion {
        public final Boolean getBooleanValue(XReadableMap params, String name) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(name, "name");
            if (params.get(name).getType() == XReadableType.Boolean) {
                return Boolean.valueOf(params.getBoolean(name));
            }
            return null;
        }

        public final int getIntValue(XReadableMap params, String name, int i) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(name, "name");
            if (params.hasKey(name)) {
                if (params.get(name).getType() == XReadableType.Int) {
                    return XCollectionsKt.optInt(params, name, i);
                }
                if (params.get(name).getType() != XReadableType.Number) {
                    return i;
                }
                return (int) XCollectionsKt.optDouble(params, name, i);
            }
            return i;
        }

        public final Long getLongValue(XReadableMap params, String name, long j) {
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(name, "name");
            int i = C523910KZu.LIZ[params.get(name).getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return Long.valueOf((long) params.getDouble(name));
            }
            return Long.valueOf(params.getInt(name));
        }
    }
}
