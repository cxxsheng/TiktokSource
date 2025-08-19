package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateCacheGcc;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateInfoGCC;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcTemplateUpdatePackInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcTemplateInfoGCC implements Parcelable, Serializable {
    public static final Parcelable.Creator<AigcTemplateInfoGCC> CREATOR = new Parcelable.Creator<AigcTemplateInfoGCC>() { // from class: X.0GkJ
        @Override // android.os.Parcelable.Creator
        public final AigcTemplateInfoGCC[] newArray(int i) {
            return new AigcTemplateInfoGCC[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcTemplateInfoGCC createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(AigcTemplateCacheGcc.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int i3 = parcel.readInt();
                arrayList2 = new ArrayList(i3);
                for (int i4 = 0; i4 != i3; i4++) {
                    arrayList2.add(AigcTemplateUpdatePackInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new AigcTemplateInfoGCC(arrayList, arrayList2);
        }
    };

    @SerializedName("aigc_cache_list")
    public List<AigcTemplateCacheGcc> aigcCache;

    @SerializedName("update_pack_list")
    public List<AigcTemplateUpdatePackInfo> updatePackInfoList;

    public final AigcTemplateInfoGCC copy(List<AigcTemplateCacheGcc> list, List<AigcTemplateUpdatePackInfo> list2) {
        return new AigcTemplateInfoGCC(list, list2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcTemplateInfoGCC)) {
            return false;
        }
        AigcTemplateInfoGCC aigcTemplateInfoGCC = (AigcTemplateInfoGCC) obj;
        return Intrinsics.areEqual(this.aigcCache, aigcTemplateInfoGCC.aigcCache) && Intrinsics.areEqual(this.updatePackInfoList, aigcTemplateInfoGCC.updatePackInfoList);
    }

    public int hashCode() {
        List<AigcTemplateCacheGcc> list = this.aigcCache;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<AigcTemplateUpdatePackInfo> list2 = this.updatePackInfoList;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcTemplateInfoGCC(aigcCache=");
        sb.append(this.aigcCache);
        sb.append(", updatePackInfoList=");
        sb.append(this.updatePackInfoList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<AigcTemplateCacheGcc> list = this.aigcCache;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<AigcTemplateCacheGcc> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        List<AigcTemplateUpdatePackInfo> list2 = this.updatePackInfoList;
        if (list2 == null) {
            dest.writeInt(0);
            return;
        }
        dest.writeInt(1);
        dest.writeInt(list2.size());
        Iterator<AigcTemplateUpdatePackInfo> it2 = list2.iterator();
        while (it2.hasNext()) {
            it2.next().writeToParcel(dest, i);
        }
    }

    public final List<AigcTemplateCacheGcc> getAigcCache() {
        return this.aigcCache;
    }

    public final List<AigcTemplateUpdatePackInfo> getUpdatePackInfoList() {
        return this.updatePackInfoList;
    }

    public AigcTemplateInfoGCC() {
        this(null, null);
    }

    public final void setAigcCache(List<AigcTemplateCacheGcc> list) {
        this.aigcCache = list;
    }

    public final void setUpdatePackInfoList(List<AigcTemplateUpdatePackInfo> list) {
        this.updatePackInfoList = list;
    }

    public AigcTemplateInfoGCC(List<AigcTemplateCacheGcc> list, List<AigcTemplateUpdatePackInfo> list2) {
        this.aigcCache = list;
        this.updatePackInfoList = list2;
    }
}
