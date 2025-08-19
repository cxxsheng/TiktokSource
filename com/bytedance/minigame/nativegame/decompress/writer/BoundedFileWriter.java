package com.bytedance.minigame.nativegame.decompress.writer;

import java.io.File;

/* loaded from: classes4.dex */
public class BoundedFileWriter extends SeekableFileWriter {
    public final int beginOffset;
    public final int endOffset;

    public int getBeginOffset() {
        return this.beginOffset;
    }

    public int getEndOffset() {
        return this.endOffset;
    }

    public int getLength() {
        return this.endOffset - this.beginOffset;
    }

    public BoundedFileWriter(File file, int i, int i2, int i3, int i4) {
        super(file, i, i4, i3);
        this.beginOffset = i2;
        this.endOffset = i2 + i3;
    }
}
