package com.bytedance.kmp.aweme;

import X.C0EK3;
import X.C0EK4;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PersonalCenterStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, new ArrayListSerializer(C0EK4.LIZ), null};
    public final String LIZ;
    public final String LIZIZ;
    public final List<DigitalAreaStruct> LIZJ;
    public final CardStruct LIZLLL;

    public static final class Companion {
        public final KSerializer<PersonalCenterStruct> serializer() {
            return C0EK3.LIZ;
        }
    }

    public PersonalCenterStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public PersonalCenterStruct(int i, String str, String str2, List list, CardStruct cardStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EK3.LIZIZ);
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
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = cardStruct;
        }
    }
}
