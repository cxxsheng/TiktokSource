package com.ss.android.ugc.effectmanager.effect.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class RemoteAssetData implements Parcelable, Serializable {
    public static final Parcelable.Creator<RemoteAssetData> CREATOR = new Creator();
    public List<RemoteAssetModel> remote_asset_list;
    public Boolean updated;
    public List<String> url_prefix;
    public String version;

    public static final class Creator implements Parcelable.Creator<RemoteAssetData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteAssetData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(RemoteAssetModel.CREATOR.createFromParcel(parcel));
                }
            }
            return new RemoteAssetData(string, arrayListCreateStringArrayList, arrayList, parcel.readInt() != 0 ? Boolean.valueOf(parcel.readInt() != 0) : null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final RemoteAssetData[] newArray(int i) {
            return new RemoteAssetData[i];
        }
    }

    public final RemoteAssetData copy(String version, List<String> list, List<RemoteAssetModel> list2, Boolean bool) {
        Intrinsics.checkNotNullParameter(version, "version");
        return new RemoteAssetData(version, list, list2, bool);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RemoteAssetData)) {
            return false;
        }
        RemoteAssetData remoteAssetData = (RemoteAssetData) obj;
        return Intrinsics.areEqual(this.version, remoteAssetData.version) && Intrinsics.areEqual(this.url_prefix, remoteAssetData.url_prefix) && Intrinsics.areEqual(this.remote_asset_list, remoteAssetData.remote_asset_list) && Intrinsics.areEqual(this.updated, remoteAssetData.updated);
    }

    public int hashCode() {
        int iHashCode = this.version.hashCode() * 31;
        List<String> list = this.url_prefix;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<RemoteAssetModel> list2 = this.remote_asset_list;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool = this.updated;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteAssetData(version=");
        sb.append(this.version);
        sb.append(", url_prefix=");
        sb.append(this.url_prefix);
        sb.append(", remote_asset_list=");
        sb.append(this.remote_asset_list);
        sb.append(", updated=");
        sb.append(this.updated);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeString(this.version);
        out.writeStringList(this.url_prefix);
        List<RemoteAssetModel> list = this.remote_asset_list;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator<RemoteAssetModel> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(out, i);
            }
        }
        Boolean bool = this.updated;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
    }

    public final List<RemoteAssetModel> getRemote_asset_list() {
        return this.remote_asset_list;
    }

    public final Boolean getUpdated() {
        return this.updated;
    }

    public final List<String> getUrl_prefix() {
        return this.url_prefix;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setRemote_asset_list(List<RemoteAssetModel> list) {
        this.remote_asset_list = list;
    }

    public final void setUpdated(Boolean bool) {
        this.updated = bool;
    }

    public final void setUrl_prefix(List<String> list) {
        this.url_prefix = list;
    }

    public final void setVersion(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.version = str;
    }

    public RemoteAssetData(String version, List<String> list, List<RemoteAssetModel> list2, Boolean bool) {
        Intrinsics.checkNotNullParameter(version, "version");
        this.version = version;
        this.url_prefix = list;
        this.remote_asset_list = list2;
        this.updated = bool;
    }
}
