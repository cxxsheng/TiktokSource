package com.bytedance.kmp.aweme;

import X.C0EJM;
import X.C0EN4;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TimesCardStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ;
    public final IconText LIZ;
    public final IconText LIZIZ;
    public final List<IconText> LIZJ;
    public final CommonPriceStruct LIZLLL;
    public final IconText LJ;
    public final IconText LJFF;
    public final List<IconText> LJI;
    public final String LJII;
    public final Long LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<TimesCardStruct> serializer() {
            return C0EN4.LIZ;
        }
    }

    public TimesCardStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }

    static {
        C0EJM c0ejm = C0EJM.LIZ;
        LJIIIZ = new KSerializer[]{null, null, new ArrayListSerializer(c0ejm), null, null, null, new ArrayListSerializer(c0ejm), null, null};
    }

    public TimesCardStruct(int i, IconText iconText, IconText iconText2, List list, CommonPriceStruct commonPriceStruct, IconText iconText3, IconText iconText4, List list2, String str, Long l) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EN4.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = iconText;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = iconText2;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = commonPriceStruct;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = iconText3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = iconText4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = l;
        }
    }
}
