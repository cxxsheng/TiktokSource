package com.bytedance.kmp.aweme;

import X.C0EJ9;
import X.C367190ELa;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CollectsVideoListInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C0EJ9.LIZ), null, null};
    public final List<RawInterfaceStruct> LIZ;
    public final Long LIZIZ;
    public final Boolean LIZJ;

    public static final class Companion {
        public final KSerializer<CollectsVideoListInfoStruct> serializer() {
            return C367190ELa.LIZ;
        }
    }

    public CollectsVideoListInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public CollectsVideoListInfoStruct(int i, List list, Long l, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367190ELa.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = l;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = bool;
        }
    }
}
