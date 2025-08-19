package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class RemoteAssetModel implements Serializable, Parcelable {
    public static final Parcelable.Creator<RemoteAssetModel> CREATOR = new Creator();
    public int compress_type;
    public String filePath;
    public long file_size;
    public String file_uri;
    public List<String> file_url;
    public String id;
    public long localFileSize;
    public String name;
    public String resource_type;
    public String version;

    /* loaded from: classes2.dex */
    public static final class Creator implements Parcelable.Creator<RemoteAssetModel> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteAssetModel createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new RemoteAssetModel(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.createStringArrayList(), parcel.readLong(), parcel.readInt(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteAssetModel[] newArray(int i) {
            return new RemoteAssetModel[i];
        }
    }

    public final RemoteAssetModel copy(String id, String name, String resource_type, String file_uri, List<String> list, long j, int i, String version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resource_type, "resource_type");
        Intrinsics.checkNotNullParameter(file_uri, "file_uri");
        Intrinsics.checkNotNullParameter(version, "version");
        return new RemoteAssetModel(id, name, resource_type, file_uri, list, j, i, version);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteAssetModel)) {
            return false;
        }
        RemoteAssetModel remoteAssetModel = (RemoteAssetModel) obj;
        return Intrinsics.areEqual(this.id, remoteAssetModel.id) && Intrinsics.areEqual(this.name, remoteAssetModel.name) && Intrinsics.areEqual(this.resource_type, remoteAssetModel.resource_type) && Intrinsics.areEqual(this.file_uri, remoteAssetModel.file_uri) && Intrinsics.areEqual(this.file_url, remoteAssetModel.file_url) && this.file_size == remoteAssetModel.file_size && this.compress_type == remoteAssetModel.compress_type && Intrinsics.areEqual(this.version, remoteAssetModel.version);
    }

    public int hashCode() {
        int iHashCode = ((((((this.id.hashCode() * 31) + this.name.hashCode()) * 31) + this.resource_type.hashCode()) * 31) + this.file_uri.hashCode()) * 31;
        List<String> list = this.file_url;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.file_size;
        return ((((((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.compress_type) * 31) + this.version.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteAssetModel(id=");
        sb.append(this.id);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", resource_type=");
        sb.append(this.resource_type);
        sb.append(", file_uri=");
        sb.append(this.file_uri);
        sb.append(", file_url=");
        sb.append(this.file_url);
        sb.append(", file_size=");
        sb.append(this.file_size);
        sb.append(", compress_type=");
        sb.append(this.compress_type);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.id);
        out.writeString(this.name);
        out.writeString(this.resource_type);
        out.writeString(this.file_uri);
        out.writeStringList(this.file_url);
        out.writeLong(this.file_size);
        out.writeInt(this.compress_type);
        out.writeString(this.version);
    }

    public final int getCompress_type() {
        return this.compress_type;
    }

    public final String getFilePath() {
        return this.filePath;
    }

    public final long getFile_size() {
        return this.file_size;
    }

    public final String getFile_uri() {
        return this.file_uri;
    }

    public final List<String> getFile_url() {
        return this.file_url;
    }

    public final String getId() {
        return this.id;
    }

    public final long getLocalFileSize() {
        return this.localFileSize;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResource_type() {
        return this.resource_type;
    }

    public final String getVersion() {
        return this.version;
    }

    public RemoteAssetModel() {
        this("", "", "unknown", "", null, -1L, 2, "");
    }

    public final void setCompress_type(int i) {
        this.compress_type = i;
    }

    public final void setFilePath(String str) {
        this.filePath = str;
    }

    public final void setFile_size(long j) {
        this.file_size = j;
    }

    public final void setFile_url(List<String> list) {
        this.file_url = list;
    }

    public final void setLocalFileSize(long j) {
        this.localFileSize = j;
    }

    public final void setFile_uri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.file_uri = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setResource_type(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resource_type = str;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public RemoteAssetModel(String id, String name, String resource_type, String file_uri, List<String> list, long j, int i, String version) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(resource_type, "resource_type");
        Intrinsics.checkNotNullParameter(file_uri, "file_uri");
        Intrinsics.checkNotNullParameter(version, "version");
        this.id = id;
        this.name = name;
        this.resource_type = resource_type;
        this.file_uri = file_uri;
        this.file_url = list;
        this.file_size = j;
        this.compress_type = i;
        this.version = version;
        this.localFileSize = -1L;
    }
}
