package com.bytedance.librarian.elf;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes49.dex */
public class Elf32Header extends Elf$Header {
    public final ElfParser LJI;

    @Override // com.bytedance.librarian.elf.Elf$Header
    public final Elf$SectionHeader LIZJ() {
        return new Section32Header(this.LJI, this);
    }

    @Override // com.bytedance.librarian.elf.Elf$Header
    public final Elf$ProgramHeader LIZIZ(long j) {
        return new Program32Header(this.LJI, this, j);
    }

    @Override // com.bytedance.librarian.elf.Elf$Header
    public final Elf$DynamicStructure LIZ(int i, long j) {
        return new Dynamic32Structure(this.LJI, this, j, i);
    }

    public Elf32Header(boolean z, ElfParser elfParser) {
        ByteOrder byteOrder;
        this.LIZ = z;
        this.LJI = elfParser;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        if (z) {
            byteOrder = ByteOrder.BIG_ENDIAN;
        } else {
            byteOrder = ByteOrder.LITTLE_ENDIAN;
        }
        byteBufferAllocate.order(byteOrder);
        elfParser.LIZJ(16L, byteBufferAllocate);
        this.LIZIZ = elfParser.LIZLLL(28L, byteBufferAllocate);
        this.LIZJ = elfParser.LIZLLL(32L, byteBufferAllocate);
        this.LIZLLL = elfParser.LIZJ(42L, byteBufferAllocate);
        this.LJ = elfParser.LIZJ(44L, byteBufferAllocate);
        this.LJFF = elfParser.LIZJ(46L, byteBufferAllocate);
        elfParser.LIZJ(48L, byteBufferAllocate);
        elfParser.LIZJ(50L, byteBufferAllocate);
    }
}
