package com.bytedance.kmp.aweme;

import X.C0E89;
import X.C0EDE;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ImageGearedStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C0E89.LIZ)};
    public final String LIZ;
    public final List<ImageUrlStructV2> LIZIZ;

    public static final class Companion {
        public final KSerializer<ImageGearedStructV2> serializer() {
            return C0EDE.LIZ;
        }
    }

    public ImageGearedStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ImageGearedStructV2(int i, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EDE.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
