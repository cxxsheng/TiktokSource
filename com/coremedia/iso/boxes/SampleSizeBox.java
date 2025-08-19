package com.coremedia.iso.boxes;

import X.C21732519ui;
import X.InterfaceC21731319uW;
import com.coremedia.iso.IsoTypeReader;
import com.coremedia.iso.IsoTypeWriter;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;
import com.googlecode.mp4parser.util.CastUtils;
import java.nio.ByteBuffer;

/* loaded from: classes41.dex */
public class SampleSizeBox extends AbstractFullBox {
    public static final String TYPE = "stsz";
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_0 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_1 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_2 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_3 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_4 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_5 = null;
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_6 = null;
    public int sampleCount;
    public long sampleSize;
    public long[] sampleSizes;

    static {
        ajc$preClinit();
    }

    public SampleSizeBox() {
        super(TYPE);
        this.sampleSizes = new long[0];
    }

    public long getSampleSize() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_0, this, this));
        return this.sampleSize;
    }

    public long[] getSampleSizes() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_4, this, this));
        return this.sampleSizes;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public long getContentSize() {
        int length;
        if (this.sampleSize == 0) {
            length = this.sampleSizes.length * 4;
        } else {
            length = 0;
        }
        return length + 12;
    }

    public long getSampleCount() {
        int length;
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_3, this, this));
        if (this.sampleSize > 0) {
            length = this.sampleCount;
        } else {
            length = this.sampleSizes.length;
        }
        return length;
    }

    public String toString() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_6, this, this));
        return "SampleSizeBox[sampleSize=" + getSampleSize() + ";sampleCount=" + getSampleCount() + "]";
    }

    public static /* synthetic */ void ajc$preClinit() {
        C21732519ui c21732519ui = new C21732519ui("SampleSizeBox.java", SampleSizeBox.class);
        ajc$tjp_0 = c21732519ui.LJFF(c21732519ui.LJ("getSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", "long"), 50);
        ajc$tjp_1 = c21732519ui.LJFF(c21732519ui.LJ("setSampleSize", "com.coremedia.iso.boxes.SampleSizeBox", "long", "sampleSize", "", "void"), 54);
        ajc$tjp_2 = c21732519ui.LJFF(c21732519ui.LJ("getSampleSizeAtIndex", "com.coremedia.iso.boxes.SampleSizeBox", "int", "index", "", "long"), 59);
        ajc$tjp_3 = c21732519ui.LJFF(c21732519ui.LJ("getSampleCount", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", "long"), 67);
        ajc$tjp_4 = c21732519ui.LJFF(c21732519ui.LJ("getSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", "[J"), 76);
        ajc$tjp_5 = c21732519ui.LJFF(c21732519ui.LJ("setSampleSizes", "com.coremedia.iso.boxes.SampleSizeBox", "[J", "sampleSizes", "", "void"), 80);
        ajc$tjp_6 = c21732519ui.LJFF(c21732519ui.LJ("toString", "com.coremedia.iso.boxes.SampleSizeBox", "", "", "", "java.lang.String"), 119);
    }

    public void setSampleSizes(long[] jArr) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_5, this, this, jArr));
        this.sampleSizes = jArr;
    }

    public long getSampleSizeAtIndex(int i) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_2, this, this, new Integer(i)));
        long j = this.sampleSize;
        if (j > 0) {
            return j;
        }
        return this.sampleSizes[i];
    }

    public void setSampleSize(long j) {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZJ(ajc$tjp_1, this, this, new Long(j)));
        this.sampleSize = j;
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void _parseDetails(ByteBuffer byteBuffer) {
        parseVersionAndFlags(byteBuffer);
        this.sampleSize = IsoTypeReader.readUInt32(byteBuffer);
        int iL2i = CastUtils.l2i(IsoTypeReader.readUInt32(byteBuffer));
        this.sampleCount = iL2i;
        if (this.sampleSize == 0) {
            this.sampleSizes = new long[iL2i];
            for (int i = 0; i < this.sampleCount; i++) {
                this.sampleSizes[i] = IsoTypeReader.readUInt32(byteBuffer);
            }
        }
    }

    @Override // com.googlecode.mp4parser.AbstractBox
    public void getContent(ByteBuffer byteBuffer) {
        writeVersionAndFlags(byteBuffer);
        IsoTypeWriter.writeUInt32(byteBuffer, this.sampleSize);
        if (this.sampleSize == 0) {
            IsoTypeWriter.writeUInt32(byteBuffer, this.sampleSizes.length);
            for (long j : this.sampleSizes) {
                IsoTypeWriter.writeUInt32(byteBuffer, j);
            }
            return;
        }
        IsoTypeWriter.writeUInt32(byteBuffer, this.sampleCount);
    }
}
