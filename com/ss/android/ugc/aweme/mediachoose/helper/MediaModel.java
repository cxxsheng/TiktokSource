package com.ss.android.ugc.aweme.mediachoose.helper;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;

/* loaded from: classes9.dex */
public class MediaModel implements Comparable<MediaModel>, Parcelable {
    public MediaAudio audio;
    public int bitrate;
    public int codec;
    public long date;
    public long dateToken;
    public long duration;
    public long editedDuration;
    public String editedFileLocalUriPath;
    public int editedHeight;
    public int editedRotateDegree;
    public int editedWidth;
    public int endTime;
    public String extra;
    public String fileLocalUriPath;
    public String fileName;
    public long fileSize;
    public int fps;
    public int height;
    public long id;
    public double latitude;
    public double longitude;
    public String mimeType;
    public long modify;
    public int orientation;
    public String relativePath;
    public int rotateDegree;
    public float speed;
    public int startTime;
    public int subtype;
    public String thumbnail;
    public int type;
    public int width;
    public static MediaModel EMPTY_MEDIA_MODEL_HOLDER = new MediaModel() { // from class: com.ss.android.ugc.aweme.mediachoose.helper.MediaModel.1
        {
            setFileLocalUriPath("");
        }

        @Override // com.ss.android.ugc.aweme.mediachoose.helper.MediaModel, java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(MediaModel mediaModel) {
            return super.compareTo(mediaModel);
        }
    };
    public static final Parcelable.Creator<MediaModel> CREATOR = new Parcelable.Creator<MediaModel>() { // from class: X.0QW4
        @Override // android.os.Parcelable.Creator
        public final MediaModel[] newArray(int i) {
            return new MediaModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MediaModel createFromParcel(Parcel parcel) {
            return new MediaModel(parcel);
        }
    };

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MediaAudio getAudio() {
        return this.audio;
    }

    public int getBitrate() {
        return this.bitrate;
    }

    public int getCodec() {
        return this.codec;
    }

    public long getDate() {
        return this.date;
    }

    public long getDateToken() {
        return this.dateToken;
    }

    public long getDuration() {
        return this.duration;
    }

    public long getEditedDuration() {
        return this.editedDuration;
    }

    public String getEditedFileLocalUriPath() {
        return this.editedFileLocalUriPath;
    }

    public int getEditedHeight() {
        return this.editedHeight;
    }

    public int getEditedRotateDegree() {
        return this.editedRotateDegree;
    }

    public int getEditedWidth() {
        return this.editedWidth;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public String getExtra() {
        return this.extra;
    }

    public String getFileLocalUriPath() {
        return this.fileLocalUriPath;
    }

    public String getFileName() {
        return this.fileName;
    }

    public long getFileSize() {
        return this.fileSize;
    }

    public int getFps() {
        return this.fps;
    }

    public int getHeight() {
        return this.height;
    }

    public long getId() {
        return this.id;
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public String getMimeType() {
        return this.mimeType;
    }

    public long getModify() {
        return this.modify;
    }

    public int getOrientation() {
        return this.orientation;
    }

    public String getRelativePath() {
        return this.relativePath;
    }

    public int getRotateDegree() {
        return this.rotateDegree;
    }

    public float getSpeed() {
        return this.speed;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public int getSubtype() {
        return this.subtype;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public int getType() {
        return this.type;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isImageType() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    private boolean isReverseWidthHeight() {
        int i = this.rotateDegree;
        if (i != 90 && i != 270) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Long.valueOf(this.id).hashCode();
    }

    public boolean isLivePhotoType() {
        if (this.type == 1 && this.subtype == 6) {
            return true;
        }
        return false;
    }

    public boolean isVideoType() {
        if (this.type == 4) {
            return true;
        }
        return false;
    }

    public int[] getDisplayResolution() {
        if (isReverseWidthHeight()) {
            return new int[]{this.height, this.width};
        }
        return new int[]{this.width, this.height};
    }

    public MediaModel copy() {
        MediaModel mediaModel = new MediaModel(this.id);
        mediaModel.fileLocalUriPath = this.fileLocalUriPath;
        mediaModel.relativePath = this.relativePath;
        mediaModel.fileName = this.fileName;
        mediaModel.date = this.date;
        mediaModel.type = this.type;
        mediaModel.duration = this.duration;
        mediaModel.fileSize = this.fileSize;
        mediaModel.mimeType = this.mimeType;
        mediaModel.thumbnail = this.thumbnail;
        mediaModel.width = this.width;
        mediaModel.height = this.height;
        mediaModel.latitude = this.latitude;
        mediaModel.longitude = this.longitude;
        mediaModel.startTime = this.startTime;
        mediaModel.endTime = this.endTime;
        mediaModel.extra = this.extra;
        mediaModel.rotateDegree = this.rotateDegree;
        mediaModel.dateToken = this.dateToken;
        mediaModel.orientation = this.orientation;
        mediaModel.audio = this.audio;
        mediaModel.subtype = this.subtype;
        mediaModel.fps = this.fps;
        mediaModel.bitrate = this.bitrate;
        return mediaModel;
    }

    public String getLngLatStr() {
        if (this.latitude != 0.0d && this.longitude != 0.0d) {
            StringBuilder sb = StringBuilderCache.get();
            Locale locale = Locale.US;
            sb.append(String.format(locale, "%.6f", Double.valueOf(this.longitude)));
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(String.format(locale, "%.6f", Double.valueOf(this.latitude)));
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public void setAudio(MediaAudio mediaAudio) {
        this.audio = mediaAudio;
    }

    public void setBitrate(int i) {
        this.bitrate = i;
    }

    public void setCodec(int i) {
        this.codec = i;
    }

    public void setDate(long j) {
        this.date = j;
    }

    public void setDateToken(long j) {
        this.dateToken = j;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setEditedDuration(long j) {
        this.editedDuration = j;
    }

    public void setEditedFileLocalUriPath(String str) {
        this.editedFileLocalUriPath = str;
    }

    public void setEditedHeight(int i) {
        this.editedHeight = i;
    }

    public void setEditedRotateDegree(int i) {
        this.editedRotateDegree = i;
    }

    public void setEditedWidth(int i) {
        this.editedWidth = i;
    }

    public void setEndTime(int i) {
        this.endTime = i;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setFileLocalUriPath(String str) {
        this.fileLocalUriPath = str;
    }

    public void setFileName(String str) {
        this.fileName = str;
    }

    public void setFileSize(long j) {
        this.fileSize = j;
    }

    public void setFps(int i) {
        this.fps = i;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setId(long j) {
        this.id = j;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public void setMimeType(String str) {
        this.mimeType = str;
    }

    public void setModify(long j) {
        this.modify = j;
    }

    public void setOrientation(int i) {
        this.orientation = i;
    }

    public void setRelativePath(String str) {
        this.relativePath = str;
    }

    public void setRotateDegree(int i) {
        this.rotateDegree = i;
    }

    public void setSpeed(float f) {
        this.speed = f;
    }

    public void setStartTime(int i) {
        this.startTime = i;
    }

    public void setSubtype(int i) {
        this.subtype = i;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public void setType(int i) {
        this.type = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public MediaModel(long j) {
        this.editedWidth = -1;
        this.editedHeight = -1;
        this.width = -1;
        this.height = -1;
        this.speed = 1.0f;
        this.audio = new MediaAudio();
        this.fps = -1;
        this.bitrate = -1;
        this.codec = -1;
        this.id = j;
    }

    @Override // java.lang.Comparable
    public int compareTo(MediaModel mediaModel) {
        long j = this.date;
        long j2 = mediaModel.date;
        if (j > j2) {
            return -1;
        }
        if (j < j2) {
            return 1;
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof MediaModel) && this.id == ((MediaModel) obj).id) {
            return true;
        }
        return false;
    }

    public MediaModel(Parcel parcel) {
        this.editedWidth = -1;
        this.editedHeight = -1;
        this.width = -1;
        this.height = -1;
        this.speed = 1.0f;
        this.audio = new MediaAudio();
        this.fps = -1;
        this.bitrate = -1;
        this.codec = -1;
        this.id = parcel.readLong();
        this.fileLocalUriPath = parcel.readString();
        this.relativePath = parcel.readString();
        this.fileName = parcel.readString();
        this.date = parcel.readLong();
        this.type = parcel.readInt();
        this.duration = parcel.readLong();
        this.fileSize = parcel.readLong();
        this.mimeType = parcel.readString();
        this.thumbnail = parcel.readString();
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.latitude = parcel.readDouble();
        this.longitude = parcel.readDouble();
        this.startTime = parcel.readInt();
        this.endTime = parcel.readInt();
        this.extra = parcel.readString();
        this.rotateDegree = parcel.readInt();
        this.dateToken = parcel.readLong();
        this.orientation = parcel.readInt();
        this.dateToken = parcel.readLong();
        this.audio = (MediaAudio) parcel.readParcelable(MediaAudio.class.getClassLoader());
        this.fps = parcel.readInt();
        this.bitrate = parcel.readInt();
        this.subtype = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.fileLocalUriPath);
        parcel.writeString(this.relativePath);
        parcel.writeString(this.fileName);
        parcel.writeLong(this.date);
        parcel.writeInt(this.type);
        parcel.writeLong(this.duration);
        parcel.writeLong(this.fileSize);
        parcel.writeString(this.mimeType);
        parcel.writeString(this.thumbnail);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeDouble(this.latitude);
        parcel.writeDouble(this.longitude);
        parcel.writeInt(this.startTime);
        parcel.writeInt(this.endTime);
        parcel.writeString(this.extra);
        parcel.writeInt(this.rotateDegree);
        parcel.writeLong(this.dateToken);
        parcel.writeInt(this.orientation);
        parcel.writeLong(this.dateToken);
        parcel.writeParcelable(this.audio, 0);
        parcel.writeInt(this.fps);
        parcel.writeInt(this.bitrate);
        parcel.writeInt(this.subtype);
    }
}
