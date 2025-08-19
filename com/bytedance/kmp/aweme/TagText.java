package com.bytedance.kmp.aweme;

import X.C367660EMv;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class TagText {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ;
    public final String LIZ;
    public final List<String> LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;

    public static final class Companion {
        public final KSerializer<TagText> serializer() {
            return C367660EMv.LIZ;
        }
    }

    public TagText() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    static {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJ = new KSerializer[]{null, new ArrayListSerializer(stringSerializer), new ArrayListSerializer(stringSerializer), null};
    }

    public TagText(int i, String str, List list, List list2, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367660EMv.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = list;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
    }
}
