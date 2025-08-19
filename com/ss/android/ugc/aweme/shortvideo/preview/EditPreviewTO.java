package com.ss.android.ugc.aweme.shortvideo.preview;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.preview.EditPreviewTO;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditPreviewTO implements Parcelable {
    public static final Parcelable.Creator<EditPreviewTO> CREATOR = new Parcelable.Creator<EditPreviewTO>() { // from class: X.0Rt9
        @Override // android.os.Parcelable.Creator
        public final EditPreviewTO[] newArray(int i) {
            return new EditPreviewTO[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditPreviewTO createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new EditPreviewTO((FilterBean) parcel.readParcelable(EditPreviewTO.class.getClassLoader()), parcel.readString());
        }
    };
    public final FilterBean filterBean;
    public final String filterIntensityStoreTag;

    public final EditPreviewTO copy(FilterBean filterBean, String filterIntensityStoreTag) {
        Intrinsics.checkNotNullParameter(filterIntensityStoreTag, "filterIntensityStoreTag");
        return new EditPreviewTO(filterBean, filterIntensityStoreTag);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EditPreviewTO)) {
            return false;
        }
        EditPreviewTO editPreviewTO = (EditPreviewTO) obj;
        return Intrinsics.areEqual(this.filterBean, editPreviewTO.filterBean) && Intrinsics.areEqual(this.filterIntensityStoreTag, editPreviewTO.filterIntensityStoreTag);
    }

    public int hashCode() {
        FilterBean filterBean = this.filterBean;
        return ((filterBean == null ? 0 : filterBean.hashCode()) * 31) + this.filterIntensityStoreTag.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPreviewTO(filterBean=");
        sb.append(this.filterBean);
        sb.append(", filterIntensityStoreTag=");
        sb.append(this.filterIntensityStoreTag);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.filterBean, i);
        dest.writeString(this.filterIntensityStoreTag);
    }

    public final FilterBean getFilterBean() {
        return this.filterBean;
    }

    public final String getFilterIntensityStoreTag() {
        return this.filterIntensityStoreTag;
    }

    public EditPreviewTO(FilterBean filterBean, String filterIntensityStoreTag) {
        Intrinsics.checkNotNullParameter(filterIntensityStoreTag, "filterIntensityStoreTag");
        this.filterBean = filterBean;
        this.filterIntensityStoreTag = filterIntensityStoreTag;
    }
}
