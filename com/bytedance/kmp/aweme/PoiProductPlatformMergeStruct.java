package com.bytedance.kmp.aweme;

import X.C0EJT;
import X.C0EMZ;
import java.util.List;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiProductPlatformMergeStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII = {null, null, null, null, new ArrayListSerializer(C0EMZ.LIZ), null, null};
    public final Integer LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final List<PoiProductItemStruct> LJ;
    public final String LJFF;
    public final Integer LJI;

    public static final class Companion {
        public final KSerializer<PoiProductPlatformMergeStruct> serializer() {
            return C0EJT.LIZ;
        }
    }

    public PoiProductPlatformMergeStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    public PoiProductPlatformMergeStruct(int i, Integer num, String str, Integer num2, String str2, List list, String str3, Integer num3) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJT.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = num;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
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
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = num3;
        }
    }
}
