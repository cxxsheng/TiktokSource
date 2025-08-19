package com.bytedance.minigame.nativegame.decompress.writer;

import X.C491680J9v;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.decompress.NotReachHereException;
import com.bytedance.minigame.nativegame.downloader.config.SFileInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public class MultiFileSplitWriter implements IFileWriter {
    public int beginPoint;
    public int curIndex;
    public final List<BoundedFileWriter> splitWriters = new ArrayList();

    public int getBeginPoint() {
        return this.beginPoint;
    }

    @Override // com.bytedance.minigame.nativegame.decompress.writer.IFileWriter
    public void close() throws IOException {
        for (int i = 0; i < this.splitWriters.size(); i++) {
            BoundedFileWriter boundedFileWriter = this.splitWriters.get(i);
            if (boundedFileWriter != null) {
                boundedFileWriter.close();
            }
        }
    }

    public MultiFileSplitWriter(List<SFileInfo> list) throws IOException {
        if (list.size() <= 0) {
            return;
        }
        Collections.sort(list);
        this.beginPoint = list.get(0).getBeginOffset();
        for (SFileInfo sFileInfo : list) {
            File file = new File(sFileInfo.compatSavePath());
            C491680J9v.LIZJ(file);
            this.splitWriters.add(new BoundedFileWriter(file, sFileInfo.getOffsetInFile(), sFileInfo.getBeginOffset(), sFileInfo.getEndOffset() - sFileInfo.getBeginOffset(), sFileInfo.getFileLength()));
        }
    }

    @Override // com.bytedance.minigame.nativegame.decompress.writer.IFileWriter
    public void write(byte[] bArr, int i, int i2, int i3) throws NotReachHereException {
        while (this.curIndex < this.splitWriters.size()) {
            BoundedFileWriter boundedFileWriter = this.splitWriters.get(this.curIndex);
            if (i3 >= boundedFileWriter.getBeginOffset() && i3 < boundedFileWriter.getEndOffset()) {
                if (i3 + i2 < boundedFileWriter.getEndOffset()) {
                    boundedFileWriter.write(bArr, i, i2);
                    return;
                }
                boundedFileWriter.write(bArr, i, boundedFileWriter.getEndOffset() - i3);
            } else if (i3 < boundedFileWriter.getBeginOffset()) {
                if (i3 + i2 < boundedFileWriter.getBeginOffset()) {
                    return;
                }
                int beginOffset = boundedFileWriter.getBeginOffset() - i3;
                int i4 = i2 - beginOffset;
                if (i4 > boundedFileWriter.getLength()) {
                    boundedFileWriter.write(bArr, beginOffset, boundedFileWriter.getLength());
                } else {
                    boundedFileWriter.write(bArr, beginOffset, i4);
                    return;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not reach here, position:");
                sb.append(i3);
                sb.append(",beginOffset:");
                sb.append(boundedFileWriter.getBeginOffset());
                sb.append("endOffset:");
                sb.append(boundedFileWriter.getEndOffset());
                throw new NotReachHereException(StringBuilderCache.release(sb));
            }
            this.curIndex++;
        }
    }
}
