package com.bytedance.kmp.aweme;

import X.C0E97;
import X.C0E9R;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class CommerceBtn {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final String LIZ;
    public final Integer LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final List<ButtonArea> LJFF;
    public final List<ButtonArea> LJI;

    public static final class Companion {
        public final KSerializer<CommerceBtn> serializer() {
            return C0E9R.LIZ;
        }
    }

    public CommerceBtn() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        C0E97 c0e97 = C0E97.LIZ;
        LJII = new KSerializer[]{null, null, null, null, null, new ArrayListSerializer(c0e97), new ArrayListSerializer(c0e97)};
    }

    public CommerceBtn(int i, String str, Integer num, Integer num2, String str2, Integer num3, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9R.LIZIZ);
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
            this.LIZJ = num2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list2;
        }
    }
}
