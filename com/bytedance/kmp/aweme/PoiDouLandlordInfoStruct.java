package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E94;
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

@Serializable
/* loaded from: classes54.dex */
public final class PoiDouLandlordInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ;
    public final Integer LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<UrlModel> LJ;
    public final UrlModel LJFF;
    public final PoiDouLandlordUserTouchStruct LJI;
    public final Integer LJII;

    public static final class Companion {
        public final KSerializer<PoiDouLandlordInfoStruct> serializer() {
            return C0E94.LIZ;
        }
    }

    public PoiDouLandlordInfoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJIIIIZZ = new KSerializer[]{null, null, null, null, new ArrayListSerializer(new ContextualSerializer(orCreateKotlinClass, c0e83, new KSerializer[0])), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null};
    }

    public PoiDouLandlordInfoStruct(int i, Integer num, String str, String str2, String str3, List list, UrlModel urlModel, PoiDouLandlordUserTouchStruct poiDouLandlordUserTouchStruct, Integer num2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0E94.LIZIZ);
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
            this.LIZJ = str2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = list;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = poiDouLandlordUserTouchStruct;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = num2;
        }
    }
}
