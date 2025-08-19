package com.dragon.reader.lib.interfaces;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.framechange.IFrameChange;

/* loaded from: classes43.dex */
public interface IDataFlowListener extends IClient {
    void onChapterParse(String str, boolean z);

    void onFetchRawData(String str, boolean z);

    void onLoadChapterDataEnd(IDragonPage iDragonPage);

    void onLoadChapterDataStart(String str);

    void onLoadingTaskEnd(IFrameChange iFrameChange);

    void onLoadingTaskStart(IFrameChange iFrameChange);

    void onOriginalDataPagingEnd(String str, String str2);

    void onOriginalDataPagingStart(String str, String str2);
}
