package com.dragon.reader.lib.support.handler;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.model.ChapterChangedArgs;

/* loaded from: classes43.dex */
public abstract class AbsChangeChapterHandler implements IChangeChapterHandler {
    public ReaderClient client;

    @Override // com.dragon.reader.lib.support.handler.IChangeChapterHandler
    public abstract void onHandleChapterChange(ChapterChangedArgs chapterChangedArgs);

    public AbsChangeChapterHandler(ReaderClient readerClient) {
        this.client = readerClient;
    }
}
