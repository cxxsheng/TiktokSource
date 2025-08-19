package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import X.C21742819wN;
import X.C2375811Hse;
import X.C2375931Hsq;
import android.util.Pair;
import com.hihonor.mcs.media.datacenter.livephoto.XmpInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes41.dex */
public class JpegLiveCreator {
    public JpegLiveWriter jpegLiveWriter;
    public int vidLength;
    public InputStream videoStream;

    public void release() {
        JpegLiveWriter jpegLiveWriter = this.jpegLiveWriter;
        if (jpegLiveWriter != null) {
            jpegLiveWriter.release();
            this.jpegLiveWriter = null;
        }
        Utils.closeSilently(this.videoStream);
    }

    public boolean writeVideoData() {
        InputStream inputStream = this.videoStream;
        if (inputStream == null) {
            return false;
        }
        try {
            return this.jpegLiveWriter.writeVideoData(inputStream);
        } catch (IOException unused) {
            return false;
        }
    }

    private boolean writeJpegMpf() {
        MpfInfo mpfInfo = this.jpegLiveWriter.getMpfInfo();
        if (mpfInfo == null) {
            return true;
        }
        JpegUtils.updateMpfPrimaryImageSize(mpfInfo, this.jpegLiveWriter.getXmpSectionLengthChanged());
        return this.jpegLiveWriter.writeMpfInfo(mpfInfo);
    }

    public JpegLiveCreator(InputStream inputStream, InputStream inputStream2, File file) {
        if (inputStream != null && inputStream2 != null && file != null) {
            this.videoStream = inputStream2;
            this.jpegLiveWriter = new JpegLiveWriter(inputStream, file);
            return;
        }
        throw new NullPointerException("inputStream is null");
    }

    public boolean writeJpegData(int i, int i2, int i3, String str) {
        if (!writeJpegXmp(i, i2, i3, str) || !writeJpegMpf()) {
            return false;
        }
        return this.jpegLiveWriter.writeJpegFile();
    }

    private boolean writeJpegXmp(int i, int i2, int i3, String str) {
        XmpInfo xmpInfoCreateMotionPhotoXmpInfo;
        C1A32 c2375811Hse;
        try {
            this.vidLength = this.videoStream.available();
            Pair<C1A32, XmpInfo> xmpPairInfo = this.jpegLiveWriter.getXmpPairInfo();
            if (xmpPairInfo != null && (xmpInfoCreateMotionPhotoXmpInfo = (XmpInfo) xmpPairInfo.second) != null) {
                updateMotionPhotoXmp(xmpInfoCreateMotionPhotoXmpInfo, i, i2, i3, str, this.vidLength);
            } else {
                xmpInfoCreateMotionPhotoXmpInfo = XmpInfo.createMotionPhotoXmpInfo(i, i2, i3, str, this.vidLength);
            }
            if (xmpPairInfo == null || (c2375811Hse = (C1A32) xmpPairInfo.first) == null) {
                C2375931Hsq c2375931Hsq = C21742819wN.LIZ;
                c2375811Hse = new C2375811Hse();
            }
            return this.jpegLiveWriter.writeXmpMetaData(XmpGenerator.updateXmpMeta(c2375811Hse, xmpInfoCreateMotionPhotoXmpInfo));
        } catch (IOException unused) {
            return false;
        }
    }

    private void updateMotionPhotoXmp(XmpInfo xmpInfo, int i, int i2, int i3, String str, int i4) {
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
        List<XmpInfo.ContainerItem> itemList = xmpInfo.getItemList();
        if (itemList == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new XmpInfo.ContainerItem("image/jpeg", "Primary", 0, 0));
            arrayList.add(new XmpInfo.ContainerItem(str, "MotionPhoto", i4, 0));
            xmpInfo.setItemList(arrayList);
            return;
        }
        boolean z = false;
        boolean z2 = false;
        for (XmpInfo.ContainerItem containerItem : itemList) {
            if ("MotionPhoto".equals(containerItem.getSemantic())) {
                containerItem.setMimeType(str);
                containerItem.setLength(i4);
                z = true;
            } else if ("Primary".equals(containerItem.getSemantic())) {
                z2 = true;
            }
        }
        if (!z) {
            itemList.add(new XmpInfo.ContainerItem(str, "MotionPhoto", i4, 0));
        }
        if (!z2) {
            itemList.add(new XmpInfo.ContainerItem("image/jpeg", "Primary", 0, 0));
        }
        xmpInfo.setItemList(itemList);
    }
}
