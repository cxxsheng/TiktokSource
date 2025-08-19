package com.bytedance.kmp.aweme;

import X.C0EK2;
import X.C0EK5;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CardStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, null, new ArrayListSerializer(C0EK5.LIZ)};
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final List<EntryStruct> LIZLLL;

    public static final class Companion {
        public final KSerializer<CardStruct> serializer() {
            return C0EK2.LIZ;
        }
    }

    public CardStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public CardStruct(int i, Integer num, Integer num2, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EK2.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
    }
}
