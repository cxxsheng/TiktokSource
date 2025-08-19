package com.ss.android.ugc.aweme.im.service.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class GeneralFloatingBarExtModel {

    @SerializedName("bar_id")
    public final String LIZ;

    @SerializedName("bar_type")
    public final int LIZIZ;

    @SerializedName("bar_data")
    public final List<BarDataExtModel> LIZJ;

    @SerializedName("schema_extra")
    public final Map<String, String> LIZLLL;

    @SerializedName("biz_extra")
    public final Map<String, String> LJ;

    @SerializedName("version")
    public final long LJFF;

    @SerializedName("sort_time")
    public final long LJI;

    @SerializedName("visible_users")
    public final List<Long> LJII;

    @SerializedName("invisible_users")
    public final List<Long> LJIIIIZZ;

    @SerializedName("valid_templates")
    public final List<String> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GeneralFloatingBarExtModel)) {
            return false;
        }
        GeneralFloatingBarExtModel generalFloatingBarExtModel = (GeneralFloatingBarExtModel) obj;
        return Intrinsics.areEqual(this.LIZ, generalFloatingBarExtModel.LIZ) && this.LIZIZ == generalFloatingBarExtModel.LIZIZ && Intrinsics.areEqual(this.LIZJ, generalFloatingBarExtModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, generalFloatingBarExtModel.LIZLLL) && Intrinsics.areEqual(this.LJ, generalFloatingBarExtModel.LJ) && this.LJFF == generalFloatingBarExtModel.LJFF && this.LJI == generalFloatingBarExtModel.LJI && Intrinsics.areEqual(this.LJII, generalFloatingBarExtModel.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, generalFloatingBarExtModel.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, generalFloatingBarExtModel.LJIIIZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        List<BarDataExtModel> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJ;
        int iHashCode4 = map2 == null ? 0 : map2.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<Long> list2 = this.LJII;
        int iHashCode5 = (i2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Long> list3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<String> list4 = this.LJIIIZ;
        return iHashCode6 + (list4 != null ? list4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralFloatingBarExtModel(barId=");
        sb.append(this.LIZ);
        sb.append(", barType=");
        sb.append(this.LIZIZ);
        sb.append(", barData=");
        sb.append(this.LIZJ);
        sb.append(", schemaExtra=");
        sb.append(this.LIZLLL);
        sb.append(", bizExtra=");
        sb.append(this.LJ);
        sb.append(", version=");
        sb.append(this.LJFF);
        sb.append(", sortTime=");
        sb.append(this.LJI);
        sb.append(", visibleUsers=");
        sb.append(this.LJII);
        sb.append(", inVisibleUsers=");
        sb.append(this.LJIIIIZZ);
        sb.append(", validTemplates=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<BarDataExtModel> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LJ;
    }

    public final List<Long> LJ() {
        return this.LJIIIIZZ;
    }

    public final Map<String, String> LJII() {
        return this.LIZLLL;
    }

    public final long LJIIIIZZ() {
        return this.LJI;
    }

    public final List<String> LJIIIZ() {
        return this.LJIIIZ;
    }

    public final long LJIIJ() {
        return this.LJFF;
    }

    public final List<Long> LJIIJJI() {
        return this.LJII;
    }

    public final String LJFF() {
        Map<String, String> map = this.LJ;
        if (map != null) {
            return map.get("live_room_schema");
        }
        return null;
    }

    public final String LJI() {
        Map<String, String> map = this.LJ;
        if (map != null) {
            return map.get("live_user_id");
        }
        return null;
    }

    public GeneralFloatingBarExtModel() {
        this("", 0, null, null, null, 0L, 0L, null, null, null);
    }

    public final GeneralFloatingBarExtModel LJIIL(List<BarDataExtModel> list) {
        List mutableList;
        List listEmptyList;
        if (list == null) {
            return this;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BarDataExtModel) it.next()).getKey());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        List<BarDataExtModel> list2 = this.LIZJ;
        if (list2 != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2);
            if (mutableList != null) {
                CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS892S0100000_8(set, (Set<String>) 297));
            }
        } else {
            mutableList = null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (mutableList == null || (listEmptyList = CollectionsKt___CollectionsKt.toList(mutableList)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList2.addAll(listEmptyList);
        arrayList2.addAll(list);
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBar;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryReplaceUserBarData(),barDataExtModelList=");
        sb.append(list);
        sb.append(", newBarData=");
        sb.append(arrayList2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String barId = this.LIZ;
        int i = this.LIZIZ;
        Map<String, String> map = this.LIZLLL;
        Map<String, String> map2 = this.LJ;
        long j = this.LJFF;
        long j2 = this.LJI;
        List<Long> list3 = this.LJII;
        List<Long> list4 = this.LJIIIIZZ;
        List<String> list5 = this.LJIIIZ;
        Intrinsics.checkNotNullParameter(barId, "barId");
        return new GeneralFloatingBarExtModel(barId, i, arrayList2, map, map2, j, j2, list3, list4, list5);
    }

    public GeneralFloatingBarExtModel(String barId, int i, List<BarDataExtModel> list, Map<String, String> map, Map<String, String> map2, long j, long j2, List<Long> list2, List<Long> list3, List<String> list4) {
        Intrinsics.checkNotNullParameter(barId, "barId");
        this.LIZ = barId;
        this.LIZIZ = i;
        this.LIZJ = list;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = list2;
        this.LJIIIIZZ = list3;
        this.LJIIIZ = list4;
    }
}
