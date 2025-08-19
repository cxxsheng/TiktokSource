package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0EJS;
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
public final class PoiFavRstInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJII;
    public final String LIZ;
    public final List<UrlModel> LIZIZ;
    public final List<String> LIZJ;
    public final String LIZLLL;
    public final PoiProductPlatformMergeStruct LJ;
    public final UrlModel LJFF;
    public final PoiSpuStruct LJI;

    public static final class Companion {
        public final KSerializer<PoiFavRstInfoStruct> serializer() {
            return C0EJS.LIZ;
        }
    }

    public PoiFavRstInfoStruct() {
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
        LJII = new KSerializer[]{null, new ArrayListSerializer(new ContextualSerializer(orCreateKotlinClass, c0e83, new KSerializer[0])), new ArrayListSerializer(StringSerializer.INSTANCE), null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null};
    }

    public PoiFavRstInfoStruct(int i, String str, List list, List list2, String str2, PoiProductPlatformMergeStruct poiProductPlatformMergeStruct, UrlModel urlModel, PoiSpuStruct poiSpuStruct) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EJS.LIZIZ);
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
            this.LIZJ = list2;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = str2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = poiProductPlatformMergeStruct;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = urlModel;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = poiSpuStruct;
        }
    }
}
