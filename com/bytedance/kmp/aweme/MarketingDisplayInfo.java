package com.bytedance.kmp.aweme;

import X.C0EJI;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class MarketingDisplayInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final List<String> LIZ;

    public static final class Companion {
        public final KSerializer<MarketingDisplayInfo> serializer() {
            return C0EJI.LIZ;
        }
    }

    public MarketingDisplayInfo() {
        this.LIZ = null;
    }

    public MarketingDisplayInfo(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJI.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
