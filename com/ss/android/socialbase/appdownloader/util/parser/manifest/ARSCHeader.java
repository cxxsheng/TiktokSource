package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.EOFException;
import java.io.IOException;
import java.math.BigInteger;
import java.util.logging.Logger;

/* loaded from: classes41.dex */
public class ARSCHeader {
    public static final Logger LOGGER = Logger.getLogger(ARSCHeader.class.getName());
    public final int chunkSize;
    public final int endPosition;
    public final int headerSize;
    public final int startPosition;
    public final short type;

    public void skipChunk(ExtDataInput extDataInput) {
        extDataInput.skipBytes(this.chunkSize - this.headerSize);
    }

    public static ARSCHeader read(ExtCountingDataInput extCountingDataInput) {
        int iPosition = extCountingDataInput.position();
        try {
            return new ARSCHeader(extCountingDataInput.readShort(), extCountingDataInput.readShort(), extCountingDataInput.readInt(), iPosition);
        } catch (EOFException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ARSCHeader", "rea", "java/io/EOFException", ProfileManager.VERSION);
            return new ARSCHeader((short) -1, 0, 0, extCountingDataInput.position());
        }
    }

    public void checkForUnreadHeader(ExtCountingDataInput extCountingDataInput) throws IOException {
        int iPosition = extCountingDataInput.position() - this.startPosition;
        int i = this.headerSize - iPosition;
        if (i > 0) {
            byte[] bArr = new byte[i];
            extCountingDataInput.readFully(bArr);
            BigInteger bigInteger = new BigInteger(1, bArr);
            if (bigInteger.equals(BigInteger.ZERO)) {
                LOGGER.fine(String.format("Chunk header size (%d), read (%d), but exceeding bytes are all zero.", Integer.valueOf(this.headerSize), Integer.valueOf(iPosition)));
            } else {
                LOGGER.warning(String.format("Chunk header size (%d), read (%d). Exceeding bytes: 0x%X.", Integer.valueOf(this.headerSize), Integer.valueOf(iPosition), bigInteger));
            }
        }
    }

    public ARSCHeader(short s, int i, int i2, int i3) {
        this.type = s;
        this.headerSize = i;
        this.chunkSize = i2;
        this.startPosition = i3;
        this.endPosition = i3 + i2;
    }
}
