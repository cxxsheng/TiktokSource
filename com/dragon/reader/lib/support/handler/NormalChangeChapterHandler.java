package com.dragon.reader.lib.support.handler;

import android.text.TextUtils;
import android.util.Log;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.model.ChapterChangedArgs;
import com.dragon.reader.lib.parserlevel.model.page.EmptyPage;
import com.dragon.reader.lib.support.framechange.ChapterChange;
import com.dragon.reader.lib.util.ReaderLog;

/* loaded from: classes43.dex */
public class NormalChangeChapterHandler extends AbsChangeChapterHandler {
    public NormalChangeChapterHandler(ReaderClient readerClient) {
        super(readerClient);
    }

    @Override // com.dragon.reader.lib.support.handler.AbsChangeChapterHandler, com.dragon.reader.lib.support.handler.IChangeChapterHandler
    public void onHandleChapterChange(ChapterChangedArgs chapterChangedArgs) {
        if (chapterChangedArgs.getChapterItem() == null) {
            ReaderLog.error("NormalChangeChapterHandler", "章节切换时，index data = null，error = %s", Log.getStackTraceString(new NullPointerException()));
            return;
        }
        String chapterId = chapterChangedArgs.getChapterItem().getChapterId();
        int pageIndex = chapterChangedArgs.getPageIndex();
        if (TextUtils.isEmpty(chapterId)) {
            return;
        }
        ChapterChange chapterChange = new ChapterChange(chapterChangedArgs.getSource(), false, 2, null);
        EmptyPage emptyPage = new EmptyPage(chapterId, pageIndex);
        emptyPage.setTag("reader_lib_source", chapterChangedArgs.getSource());
        this.client.getFrameController().setCurrentData(emptyPage, chapterChange);
    }
}
