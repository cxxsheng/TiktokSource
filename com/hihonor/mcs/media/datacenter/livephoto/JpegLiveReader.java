package com.hihonor.mcs.media.datacenter.livephoto;

import X.C1A32;
import android.util.Pair;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes41.dex */
public class JpegLiveReader {
    public InputStream in;
    public boolean initMpf;
    public boolean initXmp;
    public List<JpegSection> list;
    public MpfInfo mMpfInfo;
    public Pair<C1A32, XmpInfo> mPairXmpInfo;

    public List<JpegSection> getJpegSections() {
        return this.list;
    }

    public XmpInfo getXmpInfo() {
        Pair<C1A32, XmpInfo> xmpPairInfo = getXmpPairInfo();
        if (xmpPairInfo == null) {
            return null;
        }
        return (XmpInfo) xmpPairInfo.second;
    }

    public boolean isLivePhoto() {
        Pair<C1A32, XmpInfo> xmpPairInfo = getXmpPairInfo();
        if (xmpPairInfo == null || ((XmpInfo) xmpPairInfo.second).getMotionPhoto() != 1) {
            return false;
        }
        return true;
    }

    public MpfInfo getMpfInfo() {
        if (this.initMpf) {
            return this.mMpfInfo;
        }
        this.initMpf = true;
        List<JpegSection> jpegSections = getJpegSections();
        if (jpegSections == null) {
            return null;
        }
        Iterator<JpegSection> it = jpegSections.iterator();
        while (it.hasNext()) {
            MpfInfo fromBuffer = MpfParser.parseFromBuffer(it.next().getData());
            if (fromBuffer != null) {
                this.mMpfInfo = fromBuffer;
                return fromBuffer;
            }
        }
        return null;
    }

    public Pair<C1A32, XmpInfo> getXmpPairInfo() {
        if (this.initXmp) {
            return this.mPairXmpInfo;
        }
        this.initXmp = true;
        List<JpegSection> jpegSections = getJpegSections();
        if (jpegSections == null) {
            return null;
        }
        Iterator<JpegSection> it = jpegSections.iterator();
        while (it.hasNext()) {
            Pair<C1A32, XmpInfo> fromSection = XmpParser.parseFromSection(it.next());
            if (fromSection != null) {
                this.mPairXmpInfo = fromSection;
                return fromSection;
            }
        }
        return null;
    }

    private void init(boolean z) {
        this.list = JpegSectionParser.parseStream(this.in, z);
    }

    public JpegLiveReader(InputStream inputStream, boolean z) throws IOException {
        if (inputStream != null) {
            this.in = inputStream;
            init(z);
            return;
        }
        throw new IOException("inputStream is null");
    }
}
