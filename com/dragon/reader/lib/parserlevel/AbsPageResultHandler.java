package com.dragon.reader.lib.parserlevel;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.parserlevel.processor.IPageResultProcessor;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public abstract class AbsPageResultHandler implements IClient {
    public ReaderClient a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 114));

    public final List<IPageResultProcessor> getProcessorList() {
        return (List) this.b.getValue();
    }

    public List<IPageResultProcessor> initProcessor() {
        return new ArrayList();
    }

    public final ReaderClient getClient() {
        ReaderClient readerClient = this.a;
        if (readerClient == null) {
            Intrinsics.throwUninitializedPropertyAccessException("client");
        }
        return readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public void onClientAttach(ReaderClient readerClient) {
        this.a = readerClient;
    }

    public final void setClient(ReaderClient readerClient) {
        this.a = readerClient;
    }
}
