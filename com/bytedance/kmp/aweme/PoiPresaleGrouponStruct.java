package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ECK;
import X.C364310E9y;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.ContextualSerializer;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.StringSerializer;

@Serializable
/* loaded from: classes54.dex */
public final class PoiPresaleGrouponStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIIZZ = {null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, null, null, new ArrayListSerializer(C0ECK.LIZ), new ArrayListSerializer(StringSerializer.INSTANCE)};
    public final String LIZ;
    public final UrlModel LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final PoiSpuEntryStruct LJ;
    public final String LJFF;
    public final List<DecisionInfo> LJI;
    public final List<String> LJII;

    public static final class Companion {
        public final KSerializer<PoiPresaleGrouponStruct> serializer() {
            return C364310E9y.LIZ;
        }
    }

    public PoiPresaleGrouponStruct() {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
    }

    public PoiPresaleGrouponStruct(int i, String str, UrlModel urlModel, String str2, String str3, PoiSpuEntryStruct poiSpuEntryStruct, String str4, List list, List list2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C364310E9y.LIZIZ);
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
            this.LIZLLL = str3;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = poiSpuEntryStruct;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = str4;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = list;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list2;
        }
    }
}
