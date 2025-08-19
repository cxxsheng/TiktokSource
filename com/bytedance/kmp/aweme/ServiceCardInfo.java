package com.bytedance.kmp.aweme;

import X.C367640EMt;
import X.C368190EOw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class ServiceCardInfo {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {null, new ArrayListSerializer(C368190EOw.LIZ)};
    public final int[] LIZ;
    public final List<CardEntryStruct> LIZIZ;

    public static final class Companion {
        public final KSerializer<ServiceCardInfo> serializer() {
            return C367640EMt.LIZ;
        }
    }

    public ServiceCardInfo() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public ServiceCardInfo(int i, List list, int[] iArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367640EMt.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iArr;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
    }
}
