package com.ss.android.ugc.aweme.livewallpaper.model;

import X.C2222131BrM;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.livewallpaper.model.LiveWallPaperBean;
import com.ss.android.ugc.aweme.video.FileHelper;

/* loaded from: classes43.dex */
public class LiveWallPaperBean implements Parcelable {
    public static final Parcelable.Creator<LiveWallPaperBean> CREATOR = new Parcelable.Creator<LiveWallPaperBean>() { // from class: X.1BrL
        @Override // android.os.Parcelable.Creator
        public final LiveWallPaperBean[] newArray(int i) {
            return new LiveWallPaperBean[i];
        }

        @Override // android.os.Parcelable.Creator
        public final LiveWallPaperBean createFromParcel(Parcel parcel) {
            return new LiveWallPaperBean(parcel);
        }
    };
    public int height;
    public String id;
    public String source;
    public String thumbnailPath;
    public String videoPath;
    public int width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getHeight() {
        return this.height;
    }

    public String getId() {
        return this.id;
    }

    public String getSource() {
        return this.source;
    }

    public String getThumbnailPath() {
        return this.thumbnailPath;
    }

    public String getVideoPath() {
        return this.videoPath;
    }

    public int getWidth() {
        return this.width;
    }

    public static C2222131BrM newBuilder() {
        return new C2222131BrM();
    }

    public static LiveWallPaperBean buildEmptyBean() {
        C2222131BrM c2222131BrM = new C2222131BrM();
        c2222131BrM.LIZ = "";
        c2222131BrM.LIZLLL = 0;
        c2222131BrM.LJ = 0;
        c2222131BrM.LIZIZ = "";
        c2222131BrM.LIZJ = "";
        return new LiveWallPaperBean(c2222131BrM);
    }

    public boolean isValid() {
        if (!TextUtils.isEmpty(this.id) && FileHelper.LIZ(this.thumbnailPath) && FileHelper.LIZ(this.videoPath)) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveWallPaperBean{id='");
        sb.append(this.id);
        sb.append('\'');
        sb.append(", thumbnailPath='");
        sb.append(this.thumbnailPath);
        sb.append('\'');
        sb.append(", videoPath='");
        sb.append(this.videoPath);
        sb.append('\'');
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", source=");
        sb.append(this.source);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setSource(String str) {
        this.source = str;
    }

    public void setThumbnailPath(String str) {
        this.thumbnailPath = str;
    }

    public void setVideoPath(String str) {
        this.videoPath = str;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public LiveWallPaperBean(C2222131BrM c2222131BrM) {
        this.id = c2222131BrM.LIZ;
        this.thumbnailPath = c2222131BrM.LIZIZ;
        this.videoPath = c2222131BrM.LIZJ;
        this.width = c2222131BrM.LIZLLL;
        this.height = c2222131BrM.LJ;
        this.source = c2222131BrM.LJFF;
    }

    public LiveWallPaperBean(Parcel parcel) {
        this.id = parcel.readString();
        this.thumbnailPath = parcel.readString();
        this.videoPath = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.source = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        parcel.writeString(this.thumbnailPath);
        parcel.writeString(this.videoPath);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.source);
    }
}
