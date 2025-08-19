package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C363810E8a;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class MallShopPoiStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ = {null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null};
    public final SimplePoiInfoStruct LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final PoiEntryStruct LJI;
    public final RawMapStruct LJII;

    public static final class Companion {
        public final KSerializer<MallShopPoiStruct> serializer() {
            return C363810E8a.LIZ;
        }
    }

    public MallShopPoiStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public MallShopPoiStruct(int i, SimplePoiInfoStruct simplePoiInfoStruct, String str, Integer num, UrlModel urlModel, String str2, String str3, PoiEntryStruct poiEntryStruct, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363810E8a.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = simplePoiInfoStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = str;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = num;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = poiEntryStruct;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = rawMapStruct;
        }
    }
}
