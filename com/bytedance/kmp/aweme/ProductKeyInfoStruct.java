package com.bytedance.kmp.aweme;

import X.C0EJB;
import X.C0EL9;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ProductKeyInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C0EJB.LIZ), null};
    public final List<KeyInfoStruct> LIZ;
    public final Long LIZIZ;

    public static final class Companion {
        public final KSerializer<ProductKeyInfoStruct> serializer() {
            return C0EL9.LIZ;
        }
    }

    public ProductKeyInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ProductKeyInfoStruct(int i, Long l, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EL9.LIZIZ);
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
    }
}
