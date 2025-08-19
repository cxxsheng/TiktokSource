package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EJG;
import X.C367460EMb;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class PoiProductGrouponStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIJ = {null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, new ArrayListSerializer(C0EJG.LIZ), null, null, null, null, null, null};
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;
    public final List<PoiProductGrouponSaleTagStruct> LIZLLL;
    public final String LJ;
    public final PoiSpuEntryStruct LJFF;
    public final PoiSpuEntryStruct LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final String LJIIIZ;

    public static final class Companion {
        public final KSerializer<PoiProductGrouponStruct> serializer() {
            return C367460EMb.LIZ;
        }
    }

    public PoiProductGrouponStruct() {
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
    }

    public PoiProductGrouponStruct(int i, PoiSpuEntryStruct poiSpuEntryStruct, PoiSpuEntryStruct poiSpuEntryStruct2, UrlModel urlModel, Integer num, String str, String str2, String str3, String str4, String str5, List list) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367460EMb.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = urlModel;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str3;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = poiSpuEntryStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = poiSpuEntryStruct2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str4;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = num;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
    }
}
