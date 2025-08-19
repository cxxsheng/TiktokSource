package com.hihonor.mcs.media.datacenter.livephoto;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public final class XmpInfo {
    public List<ContainerItem> itemList;
    public int motionPhoto;
    public int motionPhotoVersion;
    public int motionPhotoVideoLength;
    public long videoStartUs;
    public long motionPhotoPresentationTimestampUs = -1;
    public long videoEndUs = 1000000;

    public static final class ContainerItem {
        public int length;
        public String mimeType;
        public int padding;
        public String semantic;

        public ContainerItem() {
        }

        public int getLength() {
            return this.length;
        }

        public String getMimeType() {
            return this.mimeType;
        }

        public int getPadding() {
            return this.padding;
        }

        public String getSemantic() {
            return this.semantic;
        }

        public void setLength(int i) {
            this.length = i;
        }

        public void setMimeType(String str) {
            this.mimeType = str;
        }

        public void setPadding(int i) {
            this.padding = i;
        }

        public void setSemantic(String str) {
            this.semantic = str;
        }

        public ContainerItem(String str, String str2, int i, int i2) {
            this.mimeType = str;
            this.semantic = str2;
            this.length = i;
            this.padding = i2;
        }
    }

    public List<ContainerItem> getItemList() {
        return this.itemList;
    }

    public int getMotionPhoto() {
        return this.motionPhoto;
    }

    public long getMotionPhotoPresentationTimestampUs() {
        return this.motionPhotoPresentationTimestampUs;
    }

    public int getMotionPhotoVersion() {
        return this.motionPhotoVersion;
    }

    public int getMotionPhotoVideoLength() {
        return this.motionPhotoVideoLength;
    }

    public long getVideoEndUs() {
        return this.videoEndUs;
    }

    public long getVideoStartUs() {
        return this.videoStartUs;
    }

    public int getMotionPhotoPadding() {
        List<ContainerItem> list = this.itemList;
        if (list == null) {
            return 0;
        }
        for (ContainerItem containerItem : list) {
            if ("MotionPhoto".equals(containerItem.getSemantic())) {
                return containerItem.getPadding();
            }
        }
        return 0;
    }

    public void setItemList(List<ContainerItem> list) {
        this.itemList = list;
    }

    public void setMotionPhoto(int i) {
        this.motionPhoto = i;
    }

    public void setMotionPhotoPresentationTimestampUs(long j) {
        this.motionPhotoPresentationTimestampUs = j;
    }

    public void setMotionPhotoVersion(int i) {
        this.motionPhotoVersion = i;
    }

    public void setMotionPhotoVideoLength(int i) {
        this.motionPhotoVideoLength = i;
    }

    public void setVideoEndUs(long j) {
        this.videoEndUs = j;
    }

    public void setVideoStartUs(long j) {
        this.videoStartUs = j;
    }

    public static XmpInfo createMotionPhotoXmpInfo(int i, int i2, int i3, String str, int i4) {
        XmpInfo xmpInfo = new XmpInfo();
        xmpInfo.setMotionPhoto(1);
        xmpInfo.setMotionPhotoVersion(1);
        if (i3 < 0) {
            xmpInfo.setMotionPhotoPresentationTimestampUs(-1L);
        } else {
            xmpInfo.setMotionPhotoPresentationTimestampUs(i3 * 1000);
        }
        xmpInfo.setMotionPhotoVideoLength(i4);
        xmpInfo.setVideoStartUs(i * 1000);
        xmpInfo.setVideoEndUs((i + i2) * 1000);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ContainerItem("image/jpeg", "Primary", 0, 0));
        arrayList.add(new ContainerItem(str, "MotionPhoto", i4, 0));
        xmpInfo.setItemList(arrayList);
        return xmpInfo;
    }
}
