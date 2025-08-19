package com.bytedance.librarian.elf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes49.dex */
public class Elf64Header extends Elf$Header {
    public final ElfParser LJI;

    @Override // com.bytedance.librarian.elf.Elf$Header
    public final Elf$SectionHeader LIZJ() {
        return new Section64Header(this.LJI, this);
    }

    @Override // com.bytedance.librarian.elf.Elf$Header
    public final Elf$ProgramHeader LIZIZ(long j) {
        return new Program64Header(this.LJI, this, j);
    }

    @Override // com.bytedance.librarian.elf.Elf$Header
    public final Elf$DynamicStructure LIZ(int i, long j) {
        return new Dynamic64Structure(this.LJI, this, j, i);
    }

    public Elf64Header(boolean z, ElfParser elfParser) throws IOException {
        ByteOrder byteOrder;
        this.LIZ = z;
        this.LJI = elfParser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        elfParser.LIZJ(16L, byteBufferAllocate);
        elfParser.LIZIZ(8, byteBufferAllocate, 32L);
        this.LIZIZ = byteBufferAllocate.getLong();
        elfParser.LIZIZ(8, byteBufferAllocate, 40L);
        this.LIZJ = byteBufferAllocate.getLong();
        this.LIZLLL = elfParser.LIZJ(54L, byteBufferAllocate);
        this.LJ = elfParser.LIZJ(56L, byteBufferAllocate);
        this.LJFF = elfParser.LIZJ(58L, byteBufferAllocate);
        elfParser.LIZJ(60L, byteBufferAllocate);
        elfParser.LIZJ(62L, byteBufferAllocate);
    }
}
