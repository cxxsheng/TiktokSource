package com.bytedance.librarian.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes49.dex */
public class Program32Header extends Elf$ProgramHeader {
    public Program32Header(ElfParser elfParser, Elf$Header elf$Header, long j) {
        ByteOrder byteOrder;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (elf$Header.LIZ) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        long j2 = elf$Header.LIZIZ + (j * elf$Header.LIZLLL);
        this.LIZ = elfParser.LIZLLL(j2, byteBufferAllocate);
        this.LIZIZ = elfParser.LIZLLL(4 + j2, byteBufferAllocate);
        this.LIZJ = elfParser.LIZLLL(8 + j2, byteBufferAllocate);
        this.LIZLLL = elfParser.LIZLLL(j2 + 20, byteBufferAllocate);
    }
}
