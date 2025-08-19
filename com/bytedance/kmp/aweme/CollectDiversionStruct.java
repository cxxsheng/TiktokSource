package com.bytedance.kmp.aweme;

import X.C0ELY;
import X.C958760awp;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CollectDiversionStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C958760awp.LIZ), null};
    public final List<MusicDiversionStruct> LIZ;
    public final Integer LIZIZ;

    public static final class Companion {
        public final KSerializer<CollectDiversionStruct> serializer() {
            return C0ELY.LIZ;
        }
    }

    public CollectDiversionStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public CollectDiversionStruct(int i, Integer num, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0ELY.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
