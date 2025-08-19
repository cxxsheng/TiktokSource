package com.bytedance.kmp.aweme;

import X.C0EM9;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ThemeColors {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ;
    public final List<String> LIZ;
    public final List<String> LIZIZ;

    public static final class Companion {
        public final KSerializer<ThemeColors> serializer() {
            return C0EM9.LIZ;
        }
    }

    public ThemeColors() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LIZJ = new KSerializer[]{new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer)};
    }

    public ThemeColors(int i, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EM9.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list2;
        }
    }
}
