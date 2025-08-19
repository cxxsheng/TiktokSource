package com.bytedance.kmp.aweme;

import X.C0EOL;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class SuggestInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;

    public static final class Companion {
        public final KSerializer<SuggestInfoStruct> serializer() {
            return C0EOL.LIZ;
        }
    }

    public SuggestInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public SuggestInfoStruct(int i, String str, String str2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EOL.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
    }
}
