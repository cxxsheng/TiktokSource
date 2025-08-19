package com.dragon.reader.lib.parserlevel;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.parserlevel.processor.IParagraphLayoutProcessor;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;

/* loaded from: classes43.dex */
public abstract class AbsLayoutHandler implements IClient {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 113));

    public final List<IParagraphLayoutProcessor> getProcessorList() {
        return (List) this.a.getValue();
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
    }
}
