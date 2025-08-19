package com.ss.ugc.aweme;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.EditorResourceFileType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class EditorResource implements Parcelable, Serializable {
    public static final Parcelable.Creator<EditorResource> CREATOR = new Parcelable.Creator<EditorResource>() { // from class: X.0KKB
        @Override // android.os.Parcelable.Creator
        public final EditorResource[] newArray(int i) {
            return new EditorResource[i];
        }

        @Override // android.os.Parcelable.Creator
        public final EditorResource createFromParcel(Parcel parcel) {
            boolean z;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            EditorResourceFileType editorResourceFileTypeValueOf = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            if (parcel.readInt() != 0) {
                editorResourceFileTypeValueOf = EditorResourceFileType.valueOf(parcel.readString());
            }
            return new EditorResource(string, boolValueOf, editorResourceFileTypeValueOf, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };

    @SerializedName("cache")
    public String cache;

    @SerializedName("cache_key")
    public String cacheKey;

    @SerializedName("file_type")
    public EditorResourceFileType fileType;

    @SerializedName("is_local")
    public Boolean isLocal;

    @SerializedName("live_photo_video_url")
    public String livePhotoVideoUrl;

    @SerializedName("url")
    public String url;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.url);
        Boolean bool = this.isLocal;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        EditorResourceFileType editorResourceFileType = this.fileType;
        if (editorResourceFileType == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeString(editorResourceFileType.name());
        }
        dest.writeString(this.livePhotoVideoUrl);
        dest.writeString(this.cache);
        dest.writeString(this.cacheKey);
    }

    public final String getCache() {
        return this.cache;
    }

    public final String getCacheKey() {
        return this.cacheKey;
    }

    public final EditorResourceFileType getFileType() {
        return this.fileType;
    }

    public final String getLivePhotoVideoUrl() {
        return this.livePhotoVideoUrl;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Boolean isLocal() {
        return this.isLocal;
    }

    public EditorResource() {
        this(null, null, null, null, null, null);
    }

    public final void setCache(String str) {
        this.cache = str;
    }

    public final void setCacheKey(String str) {
        this.cacheKey = str;
    }

    public final void setFileType(EditorResourceFileType editorResourceFileType) {
        this.fileType = editorResourceFileType;
    }

    public final void setLivePhotoVideoUrl(String str) {
        this.livePhotoVideoUrl = str;
    }

    public final void setLocal(Boolean bool) {
        this.isLocal = bool;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public EditorResource(String str, Boolean bool, EditorResourceFileType editorResourceFileType, String str2, String str3, String str4) {
        this.url = str;
        this.isLocal = bool;
        this.fileType = editorResourceFileType;
        this.livePhotoVideoUrl = str2;
        this.cache = str3;
        this.cacheKey = str4;
    }
}
