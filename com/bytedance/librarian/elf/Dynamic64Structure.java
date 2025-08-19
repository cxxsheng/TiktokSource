package com.bytedance.librarian.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes49.dex */
public class Dynamic64Structure extends Elf$DynamicStructure {
    public Dynamic64Structure(ElfParser elfParser, Elf$Header elf$Header, long j, int i) throws IOException {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (elf$Header.LIZ) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j2 = j + (i * 16);
        elfParser.LIZIZ(8, byteBufferAllocate, j2);
        this.LIZ = byteBufferAllocate.getLong();
        elfParser.LIZIZ(8, byteBufferAllocate, j2 + 8);
        this.LIZIZ = byteBufferAllocate.getLong();
    }
}
