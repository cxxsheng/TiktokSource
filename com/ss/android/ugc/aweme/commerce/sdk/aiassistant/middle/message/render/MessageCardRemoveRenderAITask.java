package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2301711EwQ;
import X.AbstractC2325061Fsz;
import X.AbstractC2326051Fua;
import X.C2324321Frn;
import X.C2324781FsX;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageCardRemoveRenderAITask extends AbstractC2326051Fua {
    public final InterfaceC2325641Ftv LIZ;
    public final C2324321Frn LIZIZ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
    }

    public MessageCardRemoveRenderAITask(InterfaceC2325641Ftv depend, C2324321Frn card) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(card, "card");
        this.LIZ = depend;
        this.LIZIZ = card;
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process: ");
        sb.append(this);
        C2324781FsX.LIZ("MessageCardRemoveRenderAITask", StringBuilderCache.release(sb));
        String str = this.LIZIZ.LIZLLL;
        if (str != null && str.length() != 0) {
            InterfaceC1101290eei interfaceC1101290eeiLJIIL = this.LIZ.LJIIL(new ALambdaS934S0100000_50(this, 123));
            if (interfaceC1101290eeiLJIIL != null && (interfaceC1101290eeiLJIIL instanceof AbstractC2301711EwQ)) {
                historyDataSaver.LJIILIIL(((AbstractC2325061Fsz) interfaceC1101290eeiLJIIL).LIZ());
                this.LIZ.LJIILJJIL(interfaceC1101290eeiLJIIL);
                this.LIZ.LJJIII(lastUIData, this, historyDataSaver);
                return;
            }
            this.LIZ.LJJIII(lastUIData, this, historyDataSaver);
            return;
        }
        this.LIZ.LJJIII(lastUIData, this, historyDataSaver);
    }
}
