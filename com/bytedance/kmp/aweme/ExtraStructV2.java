package com.bytedance.kmp.aweme;

import X.C0EQA;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ExtraStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null, null};
    public final Long LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final String LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<ExtraStructV2> serializer() {
            return C0EQA.LIZ;
        }
    }

    public ExtraStructV2() {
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

    public ExtraStructV2(int i, Long l, String str, List list, String str2, Long l2, String str3, String str4, Boolean bool, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EQA.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = l;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = bool;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str5;
        }
    }
}
