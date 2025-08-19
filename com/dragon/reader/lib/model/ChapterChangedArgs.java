package com.dragon.reader.lib.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.support.framechange.EmptyReason;
import com.dragon.reader.lib.support.framechange.IChapterChange;

/* loaded from: classes43.dex */
public class ChapterChangedArgs {
    public final String LIZ;
    public ChapterItem chapterItem;
    public final int pageIndex;
    public ReaderClient readerClient;
    public IChapterChange source = new EmptyReason();

    public ChapterItem getChapterItem() {
        return this.chapterItem;
    }

    public int getPageIndex() {
        return this.pageIndex;
    }

    public ReaderClient getReaderClient() {
        return this.readerClient;
    }

    public IChapterChange getSource() {
        return this.source;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterChangedArgs{bookId='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", pageIndex=");
        sb.append(this.pageIndex);
        sb.append(", chapterItem=");
        sb.append(this.chapterItem);
        sb.append(", source=");
        sb.append(this.source);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setSource(IChapterChange iChapterChange) {
        this.source = iChapterChange;
    }

    public ChapterChangedArgs(ReaderClient readerClient, String str, ChapterItem chapterItem, int i) {
        this.readerClient = readerClient;
        this.LIZ = str;
        this.chapterItem = chapterItem;
        this.pageIndex = i;
    }
}
