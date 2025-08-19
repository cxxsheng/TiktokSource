package com.bytedance.librarian.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes49.dex */
public class Dynamic32Structure extends Elf$DynamicStructure {
    public Dynamic32Structure(ElfParser elfParser, Elf$Header elf$Header, long j, int i) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (elf$Header.LIZ) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j2 = j + (i * 8);
        this.LIZ = elfParser.LIZLLL(j2, byteBufferAllocate);
        this.LIZIZ = elfParser.LIZLLL(j2 + 4, byteBufferAllocate);
    }
}
