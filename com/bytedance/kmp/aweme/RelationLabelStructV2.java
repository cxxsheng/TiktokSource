package com.bytedance.kmp.aweme;

import X.C0E8U;
import X.C364370EAe;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class RelationLabelStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C0E8U.LIZ), null, null};
    public final List<RelativeUserStructV2> LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;

    public static final class Companion {
        public final KSerializer<RelationLabelStructV2> serializer() {
            return C364370EAe.LIZ;
        }
    }

    public RelationLabelStructV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
    }

    public RelationLabelStructV2(int i, Integer num, String str, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364370EAe.LIZIZ);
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
            this.LIZJ = str;
        }
    }
}
