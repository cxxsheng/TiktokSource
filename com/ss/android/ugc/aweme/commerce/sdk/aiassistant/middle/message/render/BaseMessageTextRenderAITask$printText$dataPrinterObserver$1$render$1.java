package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.InterfaceC2326041FuZ;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveTextDataItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS146S0101000_50;

/* loaded from: classes47.dex */
public final class BaseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ InterfaceC2326041FuZ a;
    public final /* synthetic */ HistoryReceiveTextDataItem b;
    public final /* synthetic */ int c;

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LJIL(new ALambdaS146S0101000_50(this.b, this.c, 0));
    }

    public BaseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1(InterfaceC2326041FuZ interfaceC2326041FuZ, HistoryReceiveTextDataItem historyReceiveTextDataItem, int i) {
        this.a = interfaceC2326041FuZ;
        this.b = historyReceiveTextDataItem;
        this.c = i;
    }
}
