package com.ss.android.ugc.aweme.poi.coi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.PoiSpuEntryStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class PoiSpuListModuleStruct implements Serializable {

    @SerializedName("entry")
    public final PoiSpuEntryStruct entry;

    @SerializedName("module_desc")
    public final String moduleDesc;

    @SerializedName("module_title")
    public final String moduleTitle;

    @SerializedName("spu_list")
    public final List<PoiSpuStruct> spuList;

    public final PoiSpuListModuleStruct copy(String str, String str2, List<PoiSpuStruct> list, PoiSpuEntryStruct poiSpuEntryStruct) {
        return new PoiSpuListModuleStruct(str, str2, list, poiSpuEntryStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuListModuleStruct)) {
            return false;
        }
        PoiSpuListModuleStruct poiSpuListModuleStruct = (PoiSpuListModuleStruct) obj;
        return Intrinsics.areEqual(this.moduleTitle, poiSpuListModuleStruct.moduleTitle) && Intrinsics.areEqual(this.moduleDesc, poiSpuListModuleStruct.moduleDesc) && Intrinsics.areEqual(this.spuList, poiSpuListModuleStruct.spuList) && Intrinsics.areEqual(this.entry, poiSpuListModuleStruct.entry);
    }

    public int hashCode() {
        String str = this.moduleTitle;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.moduleDesc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PoiSpuStruct> list = this.spuList;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        PoiSpuEntryStruct poiSpuEntryStruct = this.entry;
        return iHashCode3 + (poiSpuEntryStruct != null ? poiSpuEntryStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiSpuListModuleStruct(moduleTitle=");
        sb.append(this.moduleTitle);
        sb.append(", moduleDesc=");
        sb.append(this.moduleDesc);
        sb.append(", spuList=");
        sb.append(this.spuList);
        sb.append(", entry=");
        sb.append(this.entry);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiSpuEntryStruct getEntry() {
        return this.entry;
    }

    public final String getModuleDesc() {
        return this.moduleDesc;
    }

    public final String getModuleTitle() {
        return this.moduleTitle;
    }

    public final List<PoiSpuStruct> getSpuList() {
        return this.spuList;
    }

    public PoiSpuListModuleStruct() {
        this(null, null, null, null);
    }

    public PoiSpuListModuleStruct(String str, String str2, List<PoiSpuStruct> list, PoiSpuEntryStruct poiSpuEntryStruct) {
        this.moduleTitle = str;
        this.moduleDesc = str2;
        this.spuList = list;
        this.entry = poiSpuEntryStruct;
    }
}
