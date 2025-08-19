package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C367350ELq;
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
public final class SearchPoiVideoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final UrlModel LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Integer LJFF;
    public final RawMapStruct LJI;

    public static final class Companion {
        public final KSerializer<SearchPoiVideoStruct> serializer() {
            return C367350ELq.LIZ;
        }
    }

    public SearchPoiVideoStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        LJII = new KSerializer[]{null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null};
    }

    public SearchPoiVideoStruct(int i, String str, UrlModel urlModel, UrlModel urlModel2, String str2, Long l, Integer num, RawMapStruct rawMapStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C367350ELq.LIZIZ);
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
            this.LIZJ = urlModel2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = l;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = num;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = rawMapStruct;
        }
    }
}
