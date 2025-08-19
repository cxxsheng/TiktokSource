package com.dragon.reader.lib.datalevel;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.Catalog;
import com.dragon.reader.lib.datalevel.model.ChapterItem;
import com.dragon.reader.lib.dispatcher.DataDispatcher;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.interfaces.IClient;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsCatalogProvider implements IClient {
    public ReaderClient a;
    public final DataDispatcher<List<Catalog>> catalogDispatcher = new DataDispatcher<>(true);

    public abstract List<Catalog> getCatalogTreeList();

    public abstract List<ChapterItem> getChapterItemList();

    public abstract ChapterItem getData(int i);

    public abstract ChapterItem getData(String str);

    public abstract String getId(int i);

    public abstract int getIndex(String str);

    public abstract String getPreviousId(String str);

    public abstract int getSize();

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.catalogDispatcher.onDestroy();
    }

    public final ReaderClient getReaderClient() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("readerClient");
        }
        return readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public void onClientAttach(ReaderClient readerClient) {
        this.a = readerClient;
    }

    public final void dispatch(List<Catalog> list) {
        this.catalogDispatcher.dispatch(list);
    }

    public final void register(IReceiver<List<Catalog>> iReceiver) {
        this.catalogDispatcher.register(iReceiver);
    }

    public final void unRegister(IReceiver<List<Catalog>> iReceiver) {
        this.catalogDispatcher.unregister(iReceiver);
    }
}
