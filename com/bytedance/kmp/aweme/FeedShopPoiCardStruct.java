package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0E9O;
import X.C0ECR;
import X.C363820E8b;
import X.C364320E9z;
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
public final class FeedShopPoiCardStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJIIIZ = {null, null, new ArrayListSerializer(C0ECR.LIZ), new ArrayListSerializer(C0E9O.LIZ), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(C0E83.LIZLLL), new KSerializer[0]), null, null, new ArrayListSerializer(C364320E9z.LIZ), null};
    public final SimplePoiInfoStruct LIZ;
    public final SpuInfoStruct LIZIZ;
    public final List<RecommendInfoStruct> LIZJ;
    public final List<NearbyPoiInfoStruct> LIZLLL;
    public final UrlModel LJ;
    public final RawMapStruct LJFF;
    public final FeedShopBackgroundInfo LJI;
    public final List<SpuInfoStruct> LJII;
    public final String LJIIIIZZ;

    public static final class Companion {
        public final KSerializer<FeedShopPoiCardStruct> serializer() {
            return C363820E8b.LIZ;
        }
    }

    public FeedShopPoiCardStruct() {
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

    public FeedShopPoiCardStruct(int i, SimplePoiInfoStruct simplePoiInfoStruct, SpuInfoStruct spuInfoStruct, List list, List list2, UrlModel urlModel, RawMapStruct rawMapStruct, FeedShopBackgroundInfo feedShopBackgroundInfo, List list3, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C363820E8b.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = simplePoiInfoStruct;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = spuInfoStruct;
        }
        if ((i & 4) == 0) {
            this.LIZJ = null;
        } else {
            this.LIZJ = list;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = list2;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = urlModel;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = rawMapStruct;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = feedShopBackgroundInfo;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = list3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str;
        }
    }
}
