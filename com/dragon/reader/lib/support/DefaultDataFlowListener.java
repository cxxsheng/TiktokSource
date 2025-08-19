package com.dragon.reader.lib.support;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IDataFlowListener;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.framechange.IFrameChange;

/* loaded from: classes43.dex */
public class DefaultDataFlowListener implements IDataFlowListener {
    public ReaderClient client;

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onChapterParse(String str, boolean z) {
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.client = null;
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onFetchRawData(String str, boolean z) {
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public void onLoadChapterDataEnd(IDragonPage iDragonPage) {
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onLoadChapterDataStart(String str) {
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onLoadingTaskEnd(IFrameChange iFrameChange) {
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onLoadingTaskStart(IFrameChange iFrameChange) {
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onOriginalDataPagingEnd(String str, String str2) {
    }

    @Override // com.dragon.reader.lib.interfaces.IDataFlowListener
    public final void onOriginalDataPagingStart(String str, String str2) {
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.client = readerClient;
    }
}
