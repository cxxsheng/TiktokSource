package com.bytedance.kmp.aweme;

import X.C0EGG;
import X.C0EMC;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class FastCommentTexts {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJ = {new ArrayListSerializer(C0EGG.LIZ), null, null, null};
    public final List<FastCommentText> LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final Boolean LIZLLL;

    public static final class Companion {
        public final KSerializer<FastCommentTexts> serializer() {
            return C0EMC.LIZ;
        }
    }

    public FastCommentTexts() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }

    public FastCommentTexts(int i, List list, Integer num, Integer num2, Boolean bool) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EMC.LIZIZ);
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
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = bool;
        }
    }
}
