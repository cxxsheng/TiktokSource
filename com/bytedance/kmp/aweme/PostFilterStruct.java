package com.bytedance.kmp.aweme;

import X.C365970EGi;
import X.C365980EGj;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PostFilterStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZIZ = {new ArrayListSerializer(C365980EGj.LIZ)};
    public final List<PostFilterOption> LIZ;

    public static final class Companion {
        public final KSerializer<PostFilterStruct> serializer() {
            return C365970EGi.LIZ;
        }
    }

    public PostFilterStruct() {
        this.LIZ = null;
    }

    public PostFilterStruct(int i, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C365970EGi.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
    }
}
