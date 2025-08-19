package com.bytedance.kmp.aweme;

import X.C364630EBe;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class NearbyPeopleEnterStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<NearbyPeopleEnterStruct> serializer() {
            return C364630EBe.LIZ;
        }
    }

    public NearbyPeopleEnterStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public NearbyPeopleEnterStruct(int i, String str, String str2, String str3, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364630EBe.LIZIZ);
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
            this.LIZLLL = str3;
        }
    }
}
