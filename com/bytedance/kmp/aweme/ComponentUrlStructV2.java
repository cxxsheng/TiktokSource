package com.bytedance.kmp.aweme;

import X.C366810EJo;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class ComponentUrlStructV2 {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, new ArrayListSerializer(StringSerializer.INSTANCE), null, null, null, null, null, null, null};
    public final String LIZ;
    public final List<String> LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<ComponentUrlStructV2> serializer() {
            return C366810EJo.LIZ;
        }
    }

    public ComponentUrlStructV2() {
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

    public ComponentUrlStructV2(int i, String str, List list, Long l, Integer num, Integer num2, String str2, String str3, String str4, String str5) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C366810EJo.LIZIZ);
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
            this.LIZJ = l;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = num;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = str3;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str5;
        }
    }
}
