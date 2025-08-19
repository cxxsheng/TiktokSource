package com.coremedia.iso.boxes;

import X.C21732519ui;
import X.InterfaceC21731319uW;
import com.googlecode.mp4parser.AbstractFullBox;
import com.googlecode.mp4parser.RequiresParseDetailAspect;

/* loaded from: classes41.dex */
public abstract class ChunkOffsetBox extends AbstractFullBox {
    public static final /* synthetic */ InterfaceC21731319uW ajc$tjp_0 = null;

    public abstract long[] getChunkOffsets();

    public abstract void setChunkOffsets(long[] jArr);

    static {
        ajc$preClinit();
    }

    public static /* synthetic */ void ajc$preClinit() {
        C21732519ui c21732519ui = new C21732519ui("ChunkOffsetBox.java", ChunkOffsetBox.class);
        ajc$tjp_0 = c21732519ui.LJFF(c21732519ui.LJ("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "", "java.lang.String"), 18);
    }

    public String toString() {
        RequiresParseDetailAspect.aspectOf().before(C21732519ui.LIZIZ(ajc$tjp_0, this, this));
        return getClass().getSimpleName() + "[entryCount=" + getChunkOffsets().length + "]";
    }

    public ChunkOffsetBox(String str) {
        super(str);
    }
}
