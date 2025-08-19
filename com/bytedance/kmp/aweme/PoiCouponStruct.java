package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C368590EQk;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PoiCouponStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIJJ;
    public final String LIZ;
    public final String LIZIZ;
    public final List<UrlModel> LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final List<String> LJFF;
    public final Long LJI;
    public final Long LJII;
    public final PoiCommonEntryStruct LJIIIIZZ;
    public final String LJIIIZ;
    public final Integer LJIIJ;
    public final PoiCouponAttrStruct LJIIJJI;
    public final List<String> LJIIL;
    public final Integer LJIILIIL;
    public final List<UrlModel> LJIILJJIL;
    public final String LJIILL;
    public final List<String> LJIILLIIL;
    public final Integer LJIIZILJ;
    public final String LJIJ;
    public final RawMapStruct LJIJI;

    public static final class Companion {
        public final KSerializer<PoiCouponStruct> serializer() {
            return C368590EQk.LIZ;
        }
    }

    public PoiCouponStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = null;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(List.class);
        KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        KSerializer nullable = BuiltinSerializersKt.getNullable(new ArrayListSerializer(new ContextualSerializer(orCreateKotlinClass2, c0e83, new KSerializer[0])));
        KSerializer[] kSerializerArr = {new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), c0e83, new KSerializer[0])};
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJIJJ = new KSerializer[]{null, null, new ContextualSerializer(orCreateKotlinClass, nullable, kSerializerArr), null, null, new ArrayListSerializer(stringSerializer), null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(List.class), BuiltinSerializersKt.getNullable(new ArrayListSerializer(new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), c0e83, new KSerializer[0]))), new KSerializer[]{new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), c0e83, new KSerializer[0])}), null, new ArrayListSerializer(stringSerializer), null, null, null};
    }

    public PoiCouponStruct(int i, String str, String str2, List list, String str3, Integer num, List list2, Long l, Long l2, PoiCommonEntryStruct poiCommonEntryStruct, String str4, Integer num2, PoiCouponAttrStruct poiCouponAttrStruct, List list3, Integer num3, List list4, String str5, List list5, Integer num4, String str6, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C368590EQk.LIZIZ);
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
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = num;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = list2;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = l;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = l2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = poiCommonEntryStruct;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = num2;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = poiCouponAttrStruct;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = list3;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = num3;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = list4;
        }
        if ((32768 & i) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = str5;
        }
        if ((65536 & i) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = list5;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = num4;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = str6;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = rawMapStruct;
        }
    }
}
