package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2326051Fua;
import X.C1919830zww;
import X.C2324921Fsl;
import X.C2324971Fsq;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.ChatReceiveFeedbackStatus;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageFeedbackTagRenderAITask extends AbstractC2326051Fua {
    public final InterfaceC2325641Ftv LIZ;
    public final C2324921Fsl LIZIZ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
    }

    public MessageFeedbackTagRenderAITask(InterfaceC2325641Ftv depend, C1919830zww data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZ = depend;
        this.LIZIZ = eventData;
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        String str = this.LIZIZ.LIZ.LIZIZ;
        if (str == null) {
            str = "";
        }
        C2324971Fsq c2324971Fsq = new C2324971Fsq(str, "有用", "反馈", ChatReceiveFeedbackStatus.UN_CLICK, snowFlakeId.invoke().longValue());
        c2324971Fsq.LJFF = this.LIZIZ;
        this.LIZ.LJJII(c2324971Fsq, lastUIData);
        this.LIZ.LJIJJLI();
        historyDataSaver.LJIL(new ALambdaS934S0100000_50(c2324971Fsq, 125));
        this.LIZ.LJJIII(c2324971Fsq, this, historyDataSaver);
    }
}
