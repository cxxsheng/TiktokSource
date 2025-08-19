package com.dragon.reader.lib.parserlevel;

import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.parserlevel.model.ContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.ParseAndLayoutResult;
import com.dragon.reader.lib.parserlevel.model.StreamContentParserArgs;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;

/* loaded from: classes43.dex */
public interface IChapterParser extends IClient {
    IChapterParser getProxyParser();

    void notifyLayoutThreadInterrupt(IDragonPage iDragonPage);

    ParseAndLayoutResult parseContentAndLayout(ContentParserArgs contentParserArgs);

    List<IDragonPage> relayout(ChapterInfo chapterInfo, List<? extends IDragonPage> list, IDragonPage iDragonPage, int i);

    boolean relayoutByCompress(List<? extends IDragonPage> list, int i);

    void streamParseContentAndLayout(StreamContentParserArgs streamContentParserArgs);
}
