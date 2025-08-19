package com.bytedance.kmp.aweme;

import X.C0EJ8;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class BannerCardCover {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final List<String> LIZJ;

    public static final class Companion {
        public final KSerializer<BannerCardCover> serializer() {
            return C0EJ8.LIZ;
        }
    }

    public BannerCardCover() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public BannerCardCover(int i, Integer num, Integer num2, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJ8.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
    }
}
