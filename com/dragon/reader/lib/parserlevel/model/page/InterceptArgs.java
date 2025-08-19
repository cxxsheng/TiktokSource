package com.dragon.reader.lib.parserlevel.model.page;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.support.framechange.IFrameChange;

/* loaded from: classes43.dex */
public class InterceptArgs {
    public final IDragonPage[] dataArray;
    public final IFrameChange frameChangeType;
    public final ReaderClient readerClient;

    public IDragonPage[] getDataArray() {
        return this.dataArray;
    }

    public IFrameChange getFrameChangeType() {
        return this.frameChangeType;
    }

    public ReaderClient getReaderClient() {
        return this.readerClient;
    }

    public InterceptArgs(ReaderClient readerClient, IDragonPage[] iDragonPageArr, IFrameChange iFrameChange) {
        this.readerClient = readerClient;
        this.dataArray = iDragonPageArr;
        this.frameChangeType = iFrameChange;
    }
}
