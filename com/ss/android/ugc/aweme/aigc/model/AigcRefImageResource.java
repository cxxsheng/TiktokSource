package com.ss.android.ugc.aweme.aigc.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc.model.AigcLocalRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource;
import java.io.Serializable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AigcRefImageResource implements Serializable, Parcelable {
    public static final Parcelable.Creator<AigcRefImageResource> CREATOR = new Parcelable.Creator<AigcRefImageResource>() { // from class: X.0GHX
        @Override // android.os.Parcelable.Creator
        public final AigcRefImageResource[] newArray(int i) {
            return new AigcRefImageResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final AigcRefImageResource createFromParcel(Parcel parcel) {
            AigcLocalRefImageResource aigcLocalRefImageResourceCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AigcRefImageResource.Type typeValueOf = AigcRefImageResource.Type.valueOf(parcel.readString());
            AigcRemoteRefImageResource aigcRemoteRefImageResourceCreateFromParcel = null;
            if (parcel.readInt() == 0) {
                aigcLocalRefImageResourceCreateFromParcel = null;
            } else {
                aigcLocalRefImageResourceCreateFromParcel = AigcLocalRefImageResource.CREATOR.createFromParcel(parcel);
            }
            AigcLocalRefImageResource aigcLocalRefImageResource = aigcLocalRefImageResourceCreateFromParcel;
            if (parcel.readInt() != 0) {
                aigcRemoteRefImageResourceCreateFromParcel = AigcRemoteRefImageResource.CREATOR.createFromParcel(parcel);
            }
            return new AigcRefImageResource(typeValueOf, aigcLocalRefImageResource, aigcRemoteRefImageResourceCreateFromParcel);
        }
    };

    @SerializedName("local_resource")
    public final AigcLocalRefImageResource localResource;

    @SerializedName("remote_resource")
    public final AigcRemoteRefImageResource remoteResource;

    @SerializedName("type")
    public final Type type;

    public final AigcRefImageResource copy(Type type, AigcLocalRefImageResource aigcLocalRefImageResource, AigcRemoteRefImageResource aigcRemoteRefImageResource) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new AigcRefImageResource(type, aigcLocalRefImageResource, aigcRemoteRefImageResource);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AigcRefImageResource)) {
            return false;
        }
        AigcRefImageResource aigcRefImageResource = (AigcRefImageResource) obj;
        return this.type == aigcRefImageResource.type && Intrinsics.areEqual(this.localResource, aigcRefImageResource.localResource) && Intrinsics.areEqual(this.remoteResource, aigcRefImageResource.remoteResource);
    }

    public int hashCode() {
        int iHashCode = this.type.hashCode() * 31;
        AigcLocalRefImageResource aigcLocalRefImageResource = this.localResource;
        int iHashCode2 = (iHashCode + (aigcLocalRefImageResource == null ? 0 : aigcLocalRefImageResource.hashCode())) * 31;
        AigcRemoteRefImageResource aigcRemoteRefImageResource = this.remoteResource;
        return iHashCode2 + (aigcRemoteRefImageResource != null ? aigcRemoteRefImageResource.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AigcRefImageResource(type=");
        sb.append(this.type);
        sb.append(", localResource=");
        sb.append(this.localResource);
        sb.append(", remoteResource=");
        sb.append(this.remoteResource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.type.name());
        AigcLocalRefImageResource aigcLocalRefImageResource = this.localResource;
        if (aigcLocalRefImageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcLocalRefImageResource.writeToParcel(dest, i);
        }
        AigcRemoteRefImageResource aigcRemoteRefImageResource = this.remoteResource;
        if (aigcRemoteRefImageResource == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            aigcRemoteRefImageResource.writeToParcel(dest, i);
        }
    }

    public final AigcLocalRefImageResource getLocalResource() {
        return this.localResource;
    }

    public final AigcRemoteRefImageResource getRemoteResource() {
        return this.remoteResource;
    }

    public final Type getType() {
        return this.type;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Local;
        public static final Type Remote;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("Local", 0);
            Local = type;
            Type type2 = new Type("Remote", 1);
            Remote = type2;
            Type[] typeArr = {type, type2};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    public AigcRefImageResource(Type type, AigcLocalRefImageResource aigcLocalRefImageResource, AigcRemoteRefImageResource aigcRemoteRefImageResource) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.type = type;
        this.localResource = aigcLocalRefImageResource;
        this.remoteResource = aigcRemoteRefImageResource;
    }
}
