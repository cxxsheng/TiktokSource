package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* loaded from: classes41.dex */
public class JpegLiveWriter {
    public InputStream in;
    public OutputStream out;
    public JpegLiveReader reader;
    public List<JpegSection> sectionList;
    public int xmpSectionLengthChanged;

    public int getXmpSectionLengthChanged() {
        return this.xmpSectionLengthChanged;
    }

    public void finalize() throws Throwable {
        super.finalize();
        release();
    }

    public MpfInfo getMpfInfo() {
        return this.reader.getMpfInfo();
    }

    public Pair<C1A32, XmpInfo> getXmpPairInfo() {
        return this.reader.getXmpPairInfo();
    }

    public void release() {
        Utils.closeSilently(this.in);
        Utils.closeSilently(this.out);
    }

    public boolean writeJpegFile() {
        return JpegUtils.writeJpegFile(this.out, this.sectionList);
    }

    public boolean writeMpfInfo(MpfInfo mpfInfo) {
        if (mpfInfo == null || JpegUtils.updateSectionMpf(this.sectionList, mpfInfo) == null) {
            return false;
        }
        return true;
    }

    public boolean writeVideoData(InputStream inputStream) throws IOException {
        if (inputStream == null || this.out == null) {
            return false;
        }
        byte[] bArr = new byte[32768];
        while (true) {
            int i = inputStream.read(bArr);
            if (i != -1) {
                this.out.write(bArr, 0, i);
            } else {
                return true;
            }
        }
    }

    public boolean writeXmpMetaData(C1A32 c1a32) {
        boolean z;
        if (c1a32 == null) {
            return false;
        }
        Pair<List<JpegSection>, Integer> pairUpdateSectionXmp = JpegUtils.updateSectionXmp(this.sectionList, c1a32);
        List<JpegSection> list = (List) pairUpdateSectionXmp.first;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSectionXmp result: ");
        if (list != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (list == null) {
            return false;
        }
        this.sectionList = list;
        this.xmpSectionLengthChanged = ((Integer) pairUpdateSectionXmp.second).intValue();
        return true;
    }

    public JpegLiveWriter(InputStream inputStream, File file) {
        if (inputStream != null && file != null) {
            this.in = inputStream;
            this.out = new FileOutputStream(file);
            JpegLiveReader jpegLiveReader = new JpegLiveReader(this.in, false);
            this.reader = jpegLiveReader;
            this.sectionList = jpegLiveReader.getJpegSections();
            return;
        }
        throw new NullPointerException("fileName is empty");
    }
}
