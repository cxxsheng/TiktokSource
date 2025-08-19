package com.bytedance.creationkit.domainservice.model;

import X.C1875240yn1;
import X.InterfaceC1874950ymY;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.VEUtils;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public class Asset implements Comparable<Asset>, Cloneable, Serializable {
    public long creationTime;
    public List<ILAImageBuffer> decodeImageBuffers;
    public int height;
    public String ilaId;
    public boolean isUploadType;
    public String localId;
    public long modifiedTime;
    public Integer orientation;
    public String resourcePath;
    public List<Long> singleFrameTimestamp;
    public long size;
    public long takenTime;
    public int type;
    public int videoDuration;
    public int width;

    public long getCreationTime() {
        return this.creationTime;
    }

    public List<ILAImageBuffer> getDecodeImageBuffers() {
        return this.decodeImageBuffers;
    }

    public int getHeight() {
        return this.height;
    }

    public String getILAId() {
        return this.ilaId;
    }

    public boolean getIsUploadType() {
        return this.isUploadType;
    }

    public String getLocalId() {
        return this.localId;
    }

    public long getModifiedTime() {
        return this.modifiedTime;
    }

    public String getResourcePath() {
        return this.resourcePath;
    }

    public List<Long> getSingleFrameTimestamp() {
        return this.singleFrameTimestamp;
    }

    public long getSize() {
        return this.size;
    }

    public long getTakenTime() {
        return this.takenTime;
    }

    public int getType() {
        return this.type;
    }

    public int getVideoDuration() {
        return this.videoDuration;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isImage() {
        if (this.type == 1) {
            return true;
        }
        return false;
    }

    public long getDisplayTime() {
        long j = this.takenTime;
        if (j > 0) {
            return j;
        }
        return this.creationTime;
    }

    public int hashCode() {
        return getLocalId().hashCode();
    }

    public boolean isVideo() {
        if (this.type == 3) {
            return true;
        }
        return false;
    }

    public int getOrientation() {
        VEUtils.VEVideoFileInfo videoFileInfo;
        if (this.orientation == null) {
            if (isVideo() && (videoFileInfo = VEUtils.getVideoFileInfo(this.resourcePath)) != null) {
                this.orientation = Integer.valueOf(videoFileInfo.rotation);
            }
            if (this.orientation == null) {
                this.orientation = 0;
            }
        }
        return this.orientation.intValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Asset{ilaId=");
        sb.append(this.ilaId);
        sb.append('\'');
        sb.append(",localId='");
        sb.append(this.localId);
        sb.append('\'');
        sb.append(", resourcePath='");
        sb.append(this.resourcePath);
        sb.append('\'');
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", creationTime=");
        sb.append(this.creationTime);
        sb.append(", takenTime=");
        sb.append(this.takenTime);
        sb.append(", modifiedTime=");
        sb.append(this.modifiedTime);
        sb.append(", orientation=");
        sb.append(this.orientation);
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", videoDuration=");
        sb.append(this.videoDuration);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setDecodeImageBuffers(List<ILAImageBuffer> list) {
        this.decodeImageBuffers = list;
    }

    public void setIsUploadType(boolean z) {
        this.isUploadType = z;
    }

    public void setSingleFrameTimestamp(List<Long> list) {
        this.singleFrameTimestamp = list;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public void setTakenTime(long j) {
        this.takenTime = j;
    }

    public static Asset fromPath(String str) {
        InterfaceC1874950ymY interfaceC1874950ymY = C1875240yn1.LIZ;
        if (interfaceC1874950ymY != null) {
            return interfaceC1874950ymY.LIZ(str);
        }
        throw new IllegalArgumentException("mediasource == null");
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return getLocalId().equals(((Asset) obj).getLocalId());
    }

    @Override // java.lang.Comparable
    public int compareTo(Asset asset) {
        if (asset == null) {
            return -1;
        }
        if (this == asset || this.localId.equals(asset.localId)) {
            return 0;
        }
        long displayTime = asset.getDisplayTime();
        long displayTime2 = getDisplayTime();
        if (displayTime2 > displayTime) {
            return -1;
        }
        if (displayTime2 < displayTime) {
            return 1;
        }
        return Integer.compare(hashCode(), asset.hashCode());
    }

    public Asset(String str, String str2, String str3, int i, long j, long j2, long j3, long j4, int i2, Integer num, int i3, int i4) {
        this.ilaId = str;
        this.localId = str2;
        this.resourcePath = str3;
        this.type = i;
        this.takenTime = j2;
        this.creationTime = j3;
        this.modifiedTime = j4;
        this.videoDuration = i2;
        this.orientation = num;
        this.width = i3;
        this.height = i4;
        this.size = j;
    }
}
