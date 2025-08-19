package com.bytedance.kmp.aweme;

import X.C0EHA;
import X.C365770EFo;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LabelContainerV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJFF = {null, null, null, new ArrayListSerializer(C365770EFo.LIZ), null};
    public final String LIZ;
    public final Integer LIZIZ;
    public final ContainerStyleV2 LIZJ;
    public final List<LabelElementV2> LIZLLL;
    public final String LJ;

    public static final class Companion {
        public final KSerializer<LabelContainerV2> serializer() {
            return C0EHA.LIZ;
        }
    }

    public LabelContainerV2() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
    }

    public LabelContainerV2(int i, String str, Integer num, ContainerStyleV2 containerStyleV2, List list, String str2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EHA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = containerStyleV2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
    }
}
