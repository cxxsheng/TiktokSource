package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvSizeCCG;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAlbumAutoFilmData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class InfiniAlbumAutoFilmData implements Parcelable, Serializable {
    public static final Parcelable.Creator<InfiniAlbumAutoFilmData> CREATOR = new Parcelable.Creator<InfiniAlbumAutoFilmData>() { // from class: X.0TlF
        @Override // android.os.Parcelable.Creator
        public final InfiniAlbumAutoFilmData[] newArray(int i) {
            return new InfiniAlbumAutoFilmData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final InfiniAlbumAutoFilmData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            ArrayList arrayList = new ArrayList(i);
            for (int i2 = 0; i2 != i; i2++) {
                arrayList.add(parcel.readParcelable(InfiniAlbumAutoFilmData.class.getClassLoader()));
            }
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            MvSizeCCG mvSizeCCG = (MvSizeCCG) parcel.readParcelable(InfiniAlbumAutoFilmData.class.getClassLoader());
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new InfiniAlbumAutoFilmData(arrayList, arrayListCreateStringArrayList, mvSizeCCG, z, z2, z3, z4);
        }
    };

    @SerializedName("apply_template_ing")
    public boolean applyTemplateIng;

    @SerializedName("recommend_template_list")
    public final List<CKGenericTemplateModel> data;

    @SerializedName("first_is_dynamic_template")
    public boolean firstIsDynamicTemplate;

    @SerializedName("isFromMemorise")
    public boolean isFromMemorise;

    @SerializedName("mv_size")
    public MvSizeCCG mvSize;

    @SerializedName("need_insert_music_beat")
    public boolean needInsertMusicBeat;

    @SerializedName("recommend_id")
    public final List<String> recommendIds;

    public final InfiniAlbumAutoFilmData copy(List<CKGenericTemplateModel> data, List<String> recommendIds, MvSizeCCG mvSizeCCG, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(recommendIds, "recommendIds");
        return new InfiniAlbumAutoFilmData(data, recommendIds, mvSizeCCG, z, z2, z3, z4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InfiniAlbumAutoFilmData)) {
            return false;
        }
        InfiniAlbumAutoFilmData infiniAlbumAutoFilmData = (InfiniAlbumAutoFilmData) obj;
        return Intrinsics.areEqual(this.data, infiniAlbumAutoFilmData.data) && Intrinsics.areEqual(this.recommendIds, infiniAlbumAutoFilmData.recommendIds) && Intrinsics.areEqual(this.mvSize, infiniAlbumAutoFilmData.mvSize) && this.applyTemplateIng == infiniAlbumAutoFilmData.applyTemplateIng && this.needInsertMusicBeat == infiniAlbumAutoFilmData.needInsertMusicBeat && this.isFromMemorise == infiniAlbumAutoFilmData.isFromMemorise && this.firstIsDynamicTemplate == infiniAlbumAutoFilmData.firstIsDynamicTemplate;
    }

    public int hashCode() {
        int iHashCode = ((this.data.hashCode() * 31) + this.recommendIds.hashCode()) * 31;
        MvSizeCCG mvSizeCCG = this.mvSize;
        return ((((((((iHashCode + (mvSizeCCG == null ? 0 : mvSizeCCG.hashCode())) * 31) + (this.applyTemplateIng ? 1231 : 1237)) * 31) + (this.needInsertMusicBeat ? 1231 : 1237)) * 31) + (this.isFromMemorise ? 1231 : 1237)) * 31) + (this.firstIsDynamicTemplate ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniAlbumAutoFilmData(data=");
        sb.append(this.data);
        sb.append(", recommendIds=");
        sb.append(this.recommendIds);
        sb.append(", mvSize=");
        sb.append(this.mvSize);
        sb.append(", applyTemplateIng=");
        sb.append(this.applyTemplateIng);
        sb.append(", needInsertMusicBeat=");
        sb.append(this.needInsertMusicBeat);
        sb.append(", isFromMemorise=");
        sb.append(this.isFromMemorise);
        sb.append(", firstIsDynamicTemplate=");
        sb.append(this.firstIsDynamicTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        List<CKGenericTemplateModel> list = this.data;
        dest.writeInt(list.size());
        Iterator<CKGenericTemplateModel> it = list.iterator();
        while (it.hasNext()) {
            dest.writeParcelable(it.next(), i);
        }
        dest.writeStringList(this.recommendIds);
        dest.writeParcelable(this.mvSize, i);
        dest.writeInt(this.applyTemplateIng ? 1 : 0);
        dest.writeInt(this.needInsertMusicBeat ? 1 : 0);
        dest.writeInt(this.isFromMemorise ? 1 : 0);
        dest.writeInt(this.firstIsDynamicTemplate ? 1 : 0);
    }

    public final boolean getApplyTemplateIng() {
        return this.applyTemplateIng;
    }

    public final List<CKGenericTemplateModel> getData() {
        return this.data;
    }

    public final boolean getFirstIsDynamicTemplate() {
        return this.firstIsDynamicTemplate;
    }

    public final MvSizeCCG getMvSize() {
        return this.mvSize;
    }

    public final boolean getNeedInsertMusicBeat() {
        return this.needInsertMusicBeat;
    }

    public final List<String> getRecommendIds() {
        return this.recommendIds;
    }

    public final boolean isFromMemorise() {
        return this.isFromMemorise;
    }

    public InfiniAlbumAutoFilmData() {
        this(new ArrayList(), CollectionsKt__CollectionsKt.emptyList(), null, false, false, false, false);
    }

    public final void setApplyTemplateIng(boolean z) {
        this.applyTemplateIng = z;
    }

    public final void setFirstIsDynamicTemplate(boolean z) {
        this.firstIsDynamicTemplate = z;
    }

    public final void setFromMemorise(boolean z) {
        this.isFromMemorise = z;
    }

    public final void setMvSize(MvSizeCCG mvSizeCCG) {
        this.mvSize = mvSizeCCG;
    }

    public final void setNeedInsertMusicBeat(boolean z) {
        this.needInsertMusicBeat = z;
    }

    public InfiniAlbumAutoFilmData(List<CKGenericTemplateModel> data, List<String> recommendIds, MvSizeCCG mvSizeCCG, boolean z, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(recommendIds, "recommendIds");
        this.data = data;
        this.recommendIds = recommendIds;
        this.mvSize = mvSizeCCG;
        this.applyTemplateIng = z;
        this.needInsertMusicBeat = z2;
        this.isFromMemorise = z3;
        this.firstIsDynamicTemplate = z4;
    }
}
