package com.coremedia.iso;

import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.nio.ByteBuffer;

/* loaded from: classes41.dex */
public final class IsoTypeWriterVariable {
    public static void write(long j, ByteBuffer byteBuffer, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 8) {
                            IsoTypeWriter.writeUInt64(byteBuffer, j);
                            return;
                        }
                        throw new RuntimeException("I don't know how to read " + i + " bytes");
                    }
                    IsoTypeWriter.writeUInt32(byteBuffer, j);
                    return;
                }
                IsoTypeWriter.writeUInt24(byteBuffer, (int) (j & 16777215));
                return;
            }
            IsoTypeWriter.writeUInt16(byteBuffer, (int) (j & EnvExperiment.INTERVAL_MASK));
            return;
        }
        IsoTypeWriter.writeUInt8(byteBuffer, (int) (j & 255));
    }
}
