package com.dragon.reader.lib.model;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.parserlevel.model.RawData;
import java.util.List;

/* loaded from: classes43.dex */
public class LineParserArgs {
    public final ChapterInfo LIZ;
    public final ImmutableRect LIZIZ;
    public final List<RawData> rawTextDataList;
    public final ReaderClient readerMgr;

    public List<RawData> getRawTextDataList() {
        return this.rawTextDataList;
    }

    public ReaderClient getReaderClient() {
        return this.readerMgr;
    }

    public String getChapterId() {
        return this.LIZ.getChapterId();
    }

    public LineParserArgs(ReaderClient readerClient, ChapterInfo chapterInfo, List<RawData> list, ImmutableRect immutableRect) {
        this.readerMgr = readerClient;
        this.LIZ = chapterInfo;
        this.rawTextDataList = list;
        this.LIZIZ = immutableRect;
    }
}
