package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ResourceDownloadedBean implements Serializable, Parcelable {
    public static final Parcelable.Creator<ResourceDownloadedBean> CREATOR = new Creator();
    public String localFilePath;
    public ResourceListModel.ResourceListBean resourceBean;

    public static final class Creator implements Parcelable.Creator<ResourceDownloadedBean> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ResourceDownloadedBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ResourceDownloadedBean((ResourceListModel.ResourceListBean) parcel.readParcelable(ResourceDownloadedBean.class.getClassLoader()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ResourceDownloadedBean[] newArray(int i) {
            return new ResourceDownloadedBean[i];
        }
    }

    private Object[] getObjects() {
        return new Object[]{this.resourceBean, this.localFilePath};
    }

    public final ResourceDownloadedBean copy(ResourceListModel.ResourceListBean resourceBean, String localFilePath) {
        Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        return new ResourceDownloadedBean(resourceBean, localFilePath);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ResourceDownloadedBean) {
            return CheckNpe.checkEqual(((ResourceDownloadedBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ResourceDownloadedBean:%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeParcelable(this.resourceBean, i);
        out.writeString(this.localFilePath);
    }

    public final String getLocalFilePath() {
        return this.localFilePath;
    }

    public final ResourceListModel.ResourceListBean getResourceBean() {
        return this.resourceBean;
    }

    public ResourceDownloadedBean() {
        this(new ResourceListModel.ResourceListBean(null, null, null), "");
    }

    public final void setLocalFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.localFilePath = str;
    }

    public final void setResourceBean(ResourceListModel.ResourceListBean resourceListBean) {
        Intrinsics.checkNotNullParameter(resourceListBean, "<set-?>");
        this.resourceBean = resourceListBean;
    }

    public ResourceDownloadedBean(ResourceListModel.ResourceListBean resourceBean, String localFilePath) {
        Intrinsics.checkNotNullParameter(resourceBean, "resourceBean");
        Intrinsics.checkNotNullParameter(localFilePath, "localFilePath");
        this.resourceBean = resourceBean;
        this.localFilePath = localFilePath;
    }
}
