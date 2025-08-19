package com.bytedance.kmp.aweme;

import X.C0E83;
import X.C0ECJ;
import X.C2394411IhY;
import X.C364730EBo;
import androidx.core.view.ViewCompat;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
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
/* loaded from: classes50.dex */
public final class SimplePoiInfoStruct {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LJJLIIIJJI;
    public final String LIZ;
    public final String LIZIZ;
    public final UrlModel LIZJ;
    public final Double LIZLLL;
    public final Double LJ;
    public final Double LJFF;
    public final Double LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final AddressStructV2 LJIIJJI;
    public final List<String> LJIIL;
    public final String LJIILIIL;
    public final PoiBackendTypeStructV2 LJIILJJIL;
    public final Long LJIILL;
    public final Long LJIILLIIL;
    public final Long LJIIZILJ;
    public final List<PoiIconServiceType> LJIJ;
    public final Boolean LJIJI;
    public final UrlModel LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final List<String> LJJ;
    public final UrlModel LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public final Long LJJIII;
    public final String LJJIIJ;
    public final SearchPoiExtra LJJIIJZLJL;
    public final Double LJJIIZ;
    public final String LJJIIZI;
    public final String LJJIJ;
    public final UrlModel LJJIJIIJI;
    public final String LJJIJIIJIL;
    public final String LJJIJIL;
    public final String LJJIJL;
    public final String LJJIJLIJ;
    public final DitoSchemaStruct LJJIL;
    public final UrlModel LJJIZ;
    public final String LJJJ;
    public final PoiSpuStruct LJJJI;
    public final Boolean LJJJIL;
    public final String LJJJJ;
    public final PoiScoreInfo LJJJJI;
    public final String LJJJJIZL;
    public final String LJJJJJ;
    public final List<CommentMeta> LJJJJJL;
    public final RecommendInfo LJJJJL;
    public final String LJJJJLI;
    public final Boolean LJJJJLL;
    public final String LJJJJZ;
    public final String LJJJJZI;
    public final String LJJJLIIL;
    public final RawMapStruct LJJJLL;
    public final String LJJJLZIJ;
    public final String LJJJZ;
    public final Integer LJJL;
    public final RawMapStruct LJJLI;
    public final String LJJLIIIIJ;
    public final String LJJLIIIJ;
    public final String LJJLIIIJILLIZJL;

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<SimplePoiInfoStruct> serializer() {
            return C2394411IhY.LIZ;
        }
    }

    public SimplePoiInfoStruct(int i, int i2, String str, String str2, UrlModel urlModel, Double d, Double d2, Double d3, Double d4, String str3, String str4, String str5, String str6, AddressStructV2 addressStructV2, List list, String str7, PoiBackendTypeStructV2 poiBackendTypeStructV2, Long l, Long l2, Long l3, List list2, Boolean bool, UrlModel urlModel2, String str8, String str9, List list3, UrlModel urlModel3, String str10, String str11, Long l4, String str12, SearchPoiExtra searchPoiExtra, Double d5, String str13, String str14, UrlModel urlModel4, String str15, String str16, String str17, String str18, DitoSchemaStruct ditoSchemaStruct, UrlModel urlModel5, String str19, PoiSpuStruct poiSpuStruct, Boolean bool2, String str20, PoiScoreInfo poiScoreInfo, String str21, String str22, List list4, RecommendInfo recommendInfo, String str23, Boolean bool3, String str24, String str25, String str26, RawMapStruct rawMapStruct, String str27, String str28, Integer num, RawMapStruct rawMapStruct2, String str29, String str30, String str31) {
        if (0 != 0) {
            PluginExceptionsKt.throwArrayMissingFieldException(new int[]{i, i2}, new int[]{0, 0}, C2394411IhY.LIZIZ);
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
            this.LIZJ = urlModel;
        }
        if ((i & 8) == 0) {
            this.LIZLLL = null;
        } else {
            this.LIZLLL = d;
        }
        if ((i & 16) == 0) {
            this.LJ = null;
        } else {
            this.LJ = d2;
        }
        if ((i & 32) == 0) {
            this.LJFF = null;
        } else {
            this.LJFF = d3;
        }
        if ((i & 64) == 0) {
            this.LJI = null;
        } else {
            this.LJI = d4;
        }
        if ((i & 128) == 0) {
            this.LJII = null;
        } else {
            this.LJII = str3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = null;
        } else {
            this.LJIIIIZZ = str4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = null;
        } else {
            this.LJIIIZ = str5;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = null;
        } else {
            this.LJIIJ = str6;
        }
        if ((i & 2048) == 0) {
            this.LJIIJJI = null;
        } else {
            this.LJIIJJI = addressStructV2;
        }
        if ((i & 4096) == 0) {
            this.LJIIL = null;
        } else {
            this.LJIIL = list;
        }
        if ((i & 8192) == 0) {
            this.LJIILIIL = null;
        } else {
            this.LJIILIIL = str7;
        }
        if ((i & 16384) == 0) {
            this.LJIILJJIL = null;
        } else {
            this.LJIILJJIL = poiBackendTypeStructV2;
        }
        if ((i & 32768) == 0) {
            this.LJIILL = null;
        } else {
            this.LJIILL = l;
        }
        if ((i & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJIILLIIL = null;
        } else {
            this.LJIILLIIL = l2;
        }
        if ((i & 131072) == 0) {
            this.LJIIZILJ = null;
        } else {
            this.LJIIZILJ = l3;
        }
        if ((i & 262144) == 0) {
            this.LJIJ = null;
        } else {
            this.LJIJ = list2;
        }
        if ((i & 524288) == 0) {
            this.LJIJI = null;
        } else {
            this.LJIJI = bool;
        }
        if ((i & 1048576) == 0) {
            this.LJIJJ = null;
        } else {
            this.LJIJJ = urlModel2;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = null;
        } else {
            this.LJIJJLI = str8;
        }
        if ((i & 4194304) == 0) {
            this.LJIL = null;
        } else {
            this.LJIL = str9;
        }
        if ((i & 8388608) == 0) {
            this.LJJ = null;
        } else {
            this.LJJ = list3;
        }
        if ((i & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJI = null;
        } else {
            this.LJJI = urlModel3;
        }
        if ((i & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0) {
            this.LJJIFFI = null;
        } else {
            this.LJJIFFI = str10;
        }
        if ((67108864 & i) == 0) {
            this.LJJII = null;
        } else {
            this.LJJII = str11;
        }
        if ((134217728 & i) == 0) {
            this.LJJIII = null;
        } else {
            this.LJJIII = l4;
        }
        if ((268435456 & i) == 0) {
            this.LJJIIJ = null;
        } else {
            this.LJJIIJ = str12;
        }
        if ((536870912 & i) == 0) {
            this.LJJIIJZLJL = null;
        } else {
            this.LJJIIJZLJL = searchPoiExtra;
        }
        if ((1073741824 & i) == 0) {
            this.LJJIIZ = null;
        } else {
            this.LJJIIZ = d5;
        }
        if ((i & Integer.MIN_VALUE) == 0) {
            this.LJJIIZI = null;
        } else {
            this.LJJIIZI = str13;
        }
        if ((i2 & 1) == 0) {
            this.LJJIJ = null;
        } else {
            this.LJJIJ = str14;
        }
        if ((i2 & 2) == 0) {
            this.LJJIJIIJI = null;
        } else {
            this.LJJIJIIJI = urlModel4;
        }
        if ((i2 & 4) == 0) {
            this.LJJIJIIJIL = null;
        } else {
            this.LJJIJIIJIL = str15;
        }
        if ((i2 & 8) == 0) {
            this.LJJIJIL = null;
        } else {
            this.LJJIJIL = str16;
        }
        if ((i2 & 16) == 0) {
            this.LJJIJL = null;
        } else {
            this.LJJIJL = str17;
        }
        if ((i2 & 32) == 0) {
            this.LJJIJLIJ = null;
        } else {
            this.LJJIJLIJ = str18;
        }
        if ((i2 & 64) == 0) {
            this.LJJIL = null;
        } else {
            this.LJJIL = ditoSchemaStruct;
        }
        if ((i2 & 128) == 0) {
            this.LJJIZ = null;
        } else {
            this.LJJIZ = urlModel5;
        }
        if ((i2 & 256) == 0) {
            this.LJJJ = null;
        } else {
            this.LJJJ = str19;
        }
        if ((i2 & 512) == 0) {
            this.LJJJI = null;
        } else {
            this.LJJJI = poiSpuStruct;
        }
        if ((i2 & 1024) == 0) {
            this.LJJJIL = null;
        } else {
            this.LJJJIL = bool2;
        }
        if ((i2 & 2048) == 0) {
            this.LJJJJ = null;
        } else {
            this.LJJJJ = str20;
        }
        if ((i2 & 4096) == 0) {
            this.LJJJJI = null;
        } else {
            this.LJJJJI = poiScoreInfo;
        }
        if ((i2 & 8192) == 0) {
            this.LJJJJIZL = null;
        } else {
            this.LJJJJIZL = str21;
        }
        if ((i2 & 16384) == 0) {
            this.LJJJJJ = null;
        } else {
            this.LJJJJJ = str22;
        }
        if ((i2 & 32768) == 0) {
            this.LJJJJJL = null;
        } else {
            this.LJJJJJL = list4;
        }
        if ((i2 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) == 0) {
            this.LJJJJL = null;
        } else {
            this.LJJJJL = recommendInfo;
        }
        if ((i2 & 131072) == 0) {
            this.LJJJJLI = null;
        } else {
            this.LJJJJLI = str23;
        }
        if ((i2 & 262144) == 0) {
            this.LJJJJLL = null;
        } else {
            this.LJJJJLL = bool3;
        }
        if ((i2 & 524288) == 0) {
            this.LJJJJZ = null;
        } else {
            this.LJJJJZ = str24;
        }
        if ((i2 & 1048576) == 0) {
            this.LJJJJZI = null;
        } else {
            this.LJJJJZI = str25;
        }
        if ((i2 & 2097152) == 0) {
            this.LJJJLIIL = null;
        } else {
            this.LJJJLIIL = str26;
        }
        if ((i2 & 4194304) == 0) {
            this.LJJJLL = null;
        } else {
            this.LJJJLL = rawMapStruct;
        }
        if ((i2 & 8388608) == 0) {
            this.LJJJLZIJ = null;
        } else {
            this.LJJJLZIJ = str27;
        }
        if ((i2 & ViewCompat.MEASURED_STATE_TOO_SMALL) == 0) {
            this.LJJJZ = null;
        } else {
            this.LJJJZ = str28;
        }
        if ((i2 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) == 0) {
            this.LJJL = null;
        } else {
            this.LJJL = num;
        }
        if ((67108864 & i2) == 0) {
            this.LJJLI = null;
        } else {
            this.LJJLI = rawMapStruct2;
        }
        if ((134217728 & i2) == 0) {
            this.LJJLIIIIJ = null;
        } else {
            this.LJJLIIIIJ = str29;
        }
        if ((268435456 & i2) == 0) {
            this.LJJLIIIJ = null;
        } else {
            this.LJJLIIIJ = str30;
        }
        if ((536870912 & i2) == 0) {
            this.LJJLIIIJILLIZJL = null;
        } else {
            this.LJJLIIIJILLIZJL = str31;
        }
    }

    public SimplePoiInfoStruct() {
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
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJIFFI = null;
        this.LJJII = null;
        this.LJJIII = null;
        this.LJJIIJ = null;
        this.LJJIIJZLJL = null;
        this.LJJIIZ = null;
        this.LJJIIZI = null;
        this.LJJIJ = null;
        this.LJJIJIIJI = null;
        this.LJJIJIIJIL = null;
        this.LJJIJIL = null;
        this.LJJIJL = null;
        this.LJJIJLIJ = null;
        this.LJJIL = null;
        this.LJJIZ = null;
        this.LJJJ = null;
        this.LJJJI = null;
        this.LJJJIL = null;
        this.LJJJJ = null;
        this.LJJJJI = null;
        this.LJJJJIZL = null;
        this.LJJJJJ = null;
        this.LJJJJJL = null;
        this.LJJJJL = null;
        this.LJJJJLI = null;
        this.LJJJJLL = null;
        this.LJJJJZ = null;
        this.LJJJJZI = null;
        this.LJJJLIIL = null;
        this.LJJJLL = null;
        this.LJJJLZIJ = null;
        this.LJJJZ = null;
        this.LJJL = null;
        this.LJJLI = null;
        this.LJJLIIIIJ = null;
        this.LJJLIIIJ = null;
        this.LJJLIIIJILLIZJL = null;
    }

    static {
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(UrlModel.class);
        C0E83 c0e83 = C0E83.LIZLLL;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        LJJLIIIJJI = new KSerializer[]{null, null, new ContextualSerializer(orCreateKotlinClass, BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, null, new ArrayListSerializer(stringSerializer), null, null, null, null, null, new ArrayListSerializer(C364730EBo.LIZ), null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, new ArrayListSerializer(stringSerializer), new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, new ContextualSerializer(Reflection.getOrCreateKotlinClass(UrlModel.class), BuiltinSerializersKt.getNullable(c0e83), new KSerializer[0]), null, null, null, null, null, null, null, new ArrayListSerializer(C0ECJ.LIZ), null, null, null, null, null, null, null, null, null, null, null, null, null, null};
    }
}
