package com.bytedance.kmp.aweme;

import X.C0EQ3;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class MusicCardTopLabelV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null};
    public final String LIZ;
    public final String LIZIZ;
    public final MusicCardUrlModelV2 LIZJ;
    public final List<String> LIZLLL;
    public final Integer LJ;

    public static final class Companion {
        public final KSerializer<MusicCardTopLabelV2> serializer() {
            return C0EQ3.LIZ;
        }
    }

    public MusicCardTopLabelV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public MusicCardTopLabelV2(int i, String str, String str2, MusicCardUrlModelV2 musicCardUrlModelV2, List list, Integer num) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQ3.LIZIZ);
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
            this.LIZJ = musicCardUrlModelV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
    }
}
