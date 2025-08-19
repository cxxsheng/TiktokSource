package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import android.util.Pair;
import com.hihonor.mcs.media.datacenter.livephoto.XmpInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class JpegNormalCreator {
    public File coverFile;
    public final JpegLiveReader reader;
    public List<JpegSection> sectionList;
    public int xmpSectionLengthChanged;

    public boolean updateMpfSection() {
        List<JpegSection> list = this.sectionList;
        if (list != null && !list.isEmpty()) {
            MpfInfo mpfInfo = this.reader.getMpfInfo();
            if (mpfInfo == null) {
                return true;
            }
            JpegUtils.updateMpfPrimaryImageSize(mpfInfo, this.xmpSectionLengthChanged);
            this.sectionList = JpegUtils.updateSectionMpf(this.sectionList, mpfInfo);
            return true;
        }
        return false;
    }

    public boolean updateXmpSection() {
        Pair<C1A32, XmpInfo> xmpPair;
        List<JpegSection> list = this.sectionList;
        if (list != null && !list.isEmpty() && (xmpPair = JpegUtils.getXmpPair(this.sectionList)) != null) {
            XmpInfo xmpInfo = (XmpInfo) xmpPair.second;
            C1A32 c1a32 = (C1A32) xmpPair.first;
            if (xmpInfo != null && c1a32 != null) {
                updateNormalPhotoXmp(xmpInfo);
                Pair<List<JpegSection>, Integer> pairUpdateSectionXmp = JpegUtils.updateSectionXmp(this.sectionList, XmpGenerator.removeMotionPhotoXmpMeta(c1a32, xmpInfo));
                this.sectionList = (List) pairUpdateSectionXmp.first;
                this.xmpSectionLengthChanged = ((Integer) pairUpdateSectionXmp.second).intValue();
                return true;
            }
        }
        return false;
    }

    public boolean writeJpegData() throws IOException {
        if (this.coverFile != null) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.coverFile);
                try {
                    boolean zWriteJpegFile = JpegUtils.writeJpegFile(fileOutputStream, this.sectionList);
                    fileOutputStream.close();
                    return zWriteJpegFile;
                } finally {
                }
            } catch (IOException unused) {
                return false;
            }
        }
        throw new NullPointerException("coverFile is null");
    }

    public InputStream writeJpegDataStream() throws IOException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                JpegUtils.writeJpegFile(byteArrayOutputStream, this.sectionList);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                byteArrayOutputStream.close();
                return byteArrayInputStream;
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public JpegNormalCreator(JpegLiveReader jpegLiveReader) {
        this.reader = jpegLiveReader;
        this.sectionList = jpegLiveReader.getJpegSections();
    }

    private void updateNormalPhotoXmp(XmpInfo xmpInfo) {
        xmpInfo.setMotionPhoto(0);
        List<XmpInfo.ContainerItem> itemList = xmpInfo.getItemList();
        if (itemList != null && !itemList.isEmpty()) {
            Iterator<XmpInfo.ContainerItem> it = itemList.iterator();
            while (it.hasNext()) {
                if ("MotionPhoto".equals(it.next().getSemantic())) {
                    it.remove();
                }
            }
            xmpInfo.setItemList(itemList);
        }
    }

    public void removeVideoData(int i) {
        List<JpegSection> list = this.sectionList;
        if (list != null && !list.isEmpty()) {
            int size = this.sectionList.size() - 1;
            JpegSection jpegSection = this.sectionList.get(size);
            jpegSection.setDataAvlLength(jpegSection.getDataAvlLength() - i);
            this.sectionList.set(size, jpegSection);
        }
    }

    public JpegNormalCreator(JpegLiveReader jpegLiveReader, File file) {
        if (file != null) {
            this.coverFile = file;
            this.reader = jpegLiveReader;
            this.sectionList = jpegLiveReader.getJpegSections();
            return;
        }
        throw new NullPointerException("coverFile is null");
    }
}
