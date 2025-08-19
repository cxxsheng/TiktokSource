package com.bytedance.kmp.aweme;

import X.C367420ELx;
import X.C368190EOw;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CardEntriesInfoV3 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZJ = {new ArrayListSerializer(C368190EOw.LIZ), null};
    public final List<CardEntryStruct> LIZ;
    public final int[] LIZIZ;

    public static final class Companion {
        public final KSerializer<CardEntriesInfoV3> serializer() {
            return C367420ELx.LIZ;
        }
    }

    public CardEntriesInfoV3() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public CardEntriesInfoV3(int i, List list, int[] iArr) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367420ELx.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = list;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = iArr;
        }
    }
}
