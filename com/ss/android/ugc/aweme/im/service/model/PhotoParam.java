package com.ss.android.ugc.aweme.im.service.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.camera.EffectInfo;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes29.dex */
public class PhotoParam extends ChangeMediaParam implements Serializable {
    public static final Parcelable.Creator<PhotoParam> CREATOR = new C445510HSg(PhotoParam.class);
    public List<String> checkTexts;
    public Serializable compileData;
    public boolean edited;
    public EffectInfo effectInfo;
    public HashMap<String, String> ext;
    public int fromGallery;
    public int height;
    public boolean isAigc;
    public boolean isGif;
    public boolean isOnceView;
    public ImageUploadLogParams logParams;
    public String mime;
    public Boolean needSaveToAlbum;
    public String path;
    public String relativePath;
    public transient String shootEntrance;
    public int width;

    @Override // com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        super.writeToParcel(parcel, i);
        parcel.writeString(this.path);
        parcel.writeString(this.relativePath);
        parcel.writeString(this.mime);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeInt(this.fromGallery);
        parcel.writeStringList(this.checkTexts);
        parcel.writeByte(this.isGif ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isOnceView ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.effectInfo, i);
        if (this.needSaveToAlbum == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.needSaveToAlbum.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeMap(this.ext);
        parcel.writeParcelable(this.logParams, i);
        parcel.writeByte(this.edited ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isAigc ? (byte) 1 : (byte) 0);
    }

    public List<String> getCheckTexts() {
        return this.checkTexts;
    }

    public HashMap<String, String> getExt() {
        return this.ext;
    }

    public int getFromGallery() {
        return this.fromGallery;
    }

    public int getHeight() {
        return this.height;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam
    public ChangeMediaParam.MediaType getMediaType() {
        return ChangeMediaParam.MediaType.PIC;
    }

    public String getMime() {
        return this.mime;
    }

    public String getPath() {
        return this.path;
    }

    public String getRelativePath() {
        return this.relativePath;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isEdited() {
        return this.edited;
    }

    public boolean isGif() {
        return this.isGif;
    }

    public boolean isOnceView() {
        return this.isOnceView;
    }

    public PhotoParam() {
        this.fromGallery = 1;
        this.ext = new HashMap<>();
        this.edited = false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhotoParam{path='");
        sb.append(this.path);
        sb.append('\'');
        sb.append(", mime='");
        sb.append(this.mime);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", fromGallery=");
        sb.append(this.fromGallery);
        sb.append(", checkTexts=");
        sb.append(this.checkTexts);
        sb.append(", isGif=");
        sb.append(this.isGif);
        sb.append(", isOnceView=");
        sb.append(this.isOnceView);
        sb.append(", edited=");
        sb.append(this.edited);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setCheckTexts(List<String> list) {
        this.checkTexts = list;
    }

    public void setEdited(boolean z) {
        this.edited = z;
    }

    public void setFromGallery(int i) {
        this.fromGallery = i;
    }

    public void setGif(boolean z) {
        this.isGif = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setMime(String str) {
        this.mime = str;
    }

    public void setOnceView(boolean z) {
        this.isOnceView = z;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public void setRelativePath(String str) {
        this.relativePath = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public PhotoParam(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        Boolean boolValueOf;
        boolean z4;
        super(parcel);
        this.fromGallery = 1;
        this.ext = new HashMap<>();
        this.edited = false;
        this.path = parcel.readString();
        this.relativePath = parcel.readString();
        this.mime = parcel.readString();
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.fromGallery = parcel.readInt();
        this.checkTexts = parcel.createStringArrayList();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isGif = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isOnceView = z2;
        this.effectInfo = (EffectInfo) parcel.readParcelable(EffectInfo.class.getClassLoader());
        if (parcel.readByte() == 0) {
            boolValueOf = null;
        } else {
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            boolValueOf = Boolean.valueOf(z3);
        }
        this.needSaveToAlbum = boolValueOf;
        this.ext = parcel.readHashMap(PhotoParam.class.getClassLoader());
        this.logParams = (ImageUploadLogParams) parcel.readParcelable(ImageUploadLogParams.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.edited = z4;
        this.isAigc = parcel.readByte() != 0;
    }

    public void setExt(String str, String str2) {
        this.ext.put(str, str2);
    }
}
