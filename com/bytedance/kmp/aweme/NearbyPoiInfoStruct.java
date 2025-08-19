package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E9O;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class NearbyPoiInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final UrlModel LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final AddressStructV2 LJI;
    public final PoiBackendTypeStructV2 LJII;
    public final UrlModel LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<NearbyPoiInfoStruct> serializer() {
            return C0E9O.LIZ;
        }
    }

    public NearbyPoiInfoStruct() {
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
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIIIZ = new KSerializer[]{null, null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0])};
    }

    public NearbyPoiInfoStruct(int i, String str, String str2, String str3, UrlModel urlModel, String str4, String str5, AddressStructV2 addressStructV2, PoiBackendTypeStructV2 poiBackendTypeStructV2, UrlModel urlModel2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E9O.LIZIZ);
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
            this.LIZJ = str3;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = urlModel;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = str4;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str5;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = addressStructV2;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = poiBackendTypeStructV2;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = urlModel2;
        }
    }
}
