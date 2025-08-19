package com.coremedia.iso;

import java.nio.ByteBuffer;

/* loaded from: classes41.dex */
public final class IsoTypeReaderVariable {
    public static long read(ByteBuffer byteBuffer, int i) {
        int uInt8;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 8) {
                            return IsoTypeReader.readUInt64(byteBuffer);
                        }
                        throw new RuntimeException("I don't know how to read " + i + " bytes");
                    }
                    return IsoTypeReader.readUInt32(byteBuffer);
                }
                uInt8 = IsoTypeReader.readUInt24(byteBuffer);
            } else {
                uInt8 = IsoTypeReader.readUInt16(byteBuffer);
            }
        } else {
            uInt8 = IsoTypeReader.readUInt8(byteBuffer);
        }
        return uInt8;
    }
}
