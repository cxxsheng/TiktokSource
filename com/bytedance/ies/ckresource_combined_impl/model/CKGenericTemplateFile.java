package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateFile;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateFileInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;

/* loaded from: classes2.dex */
public final class CKGenericTemplateFile implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Gqo
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            return new CKGenericTemplateFile(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.createStringArrayList(), (CKGenericTemplateFileInfo) CKGenericTemplateFileInfo.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateFile[i];
        }
    };
    public List<String> dependency;
    public List<String> dynamic_transitions;
    public CKGenericTemplateFileInfo file_info;
    public String file_size;
    public String md5;
    public String summary;
    public String url;

    private Object[] getObjects() {
        return new Object[]{this.md5, this.file_size, this.url, this.summary, this.dependency, this.dynamic_transitions, this.file_info};
    }

    public final CKGenericTemplateFile copy(String str, String str2, String str3, String str4, List<String> list, List<String> list2, CKGenericTemplateFileInfo cKGenericTemplateFileInfo) {
        return new CKGenericTemplateFile(str, str2, str3, str4, list, list2, cKGenericTemplateFileInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateFile) {
            return CheckNpe.checkEqual(((CKGenericTemplateFile) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateFile:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.md5);
        parcel.writeString(this.file_size);
        parcel.writeString(this.url);
        parcel.writeString(this.summary);
        parcel.writeStringList(this.dependency);
        parcel.writeStringList(this.dynamic_transitions);
        this.file_info.writeToParcel(parcel, 0);
    }

    public final List<String> getDependency() {
        return this.dependency;
    }

    public final List<String> getDynamic_transitions() {
        return this.dynamic_transitions;
    }

    public final CKGenericTemplateFileInfo getFile_info() {
        return this.file_info;
    }

    public final String getFile_size() {
        return this.file_size;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSummary() {
        return this.summary;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setDependency(List<String> list) {
        this.dependency = list;
    }

    public final void setDynamic_transitions(List<String> list) {
        this.dynamic_transitions = list;
    }

    public final void setFile_info(CKGenericTemplateFileInfo cKGenericTemplateFileInfo) {
        this.file_info = cKGenericTemplateFileInfo;
    }

    public final void setFile_size(String str) {
        this.file_size = str;
    }

    public final void setMd5(String str) {
        this.md5 = str;
    }

    public final void setSummary(String str) {
        this.summary = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public CKGenericTemplateFile(String str, String str2, String str3, String str4, List<String> list, List<String> list2, CKGenericTemplateFileInfo cKGenericTemplateFileInfo) {
        this.md5 = str;
        this.file_size = str2;
        this.url = str3;
        this.summary = str4;
        this.dependency = list;
        this.dynamic_transitions = list2;
        this.file_info = cKGenericTemplateFileInfo;
    }
}
