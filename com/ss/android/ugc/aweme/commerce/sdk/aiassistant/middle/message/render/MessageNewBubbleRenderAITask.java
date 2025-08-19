package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2326051Fua;
import X.C19913012ov;
import X.C2325071Ft0;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageNewBubbleRenderAITask extends AbstractC2326051Fua {
    public final InterfaceC2325641Ftv LIZ;
    public final C19913012ov LIZIZ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
    }

    public MessageNewBubbleRenderAITask(InterfaceC2325641Ftv depend, C19913012ov data) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = depend;
        this.LIZIZ = data;
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        C2325071Ft0 c2325071Ft0 = new C2325071Ft0(snowFlakeId.invoke().longValue());
        this.LIZ.LJJII(c2325071Ft0, lastUIData);
        this.LIZ.LJIJJLI();
        historyDataSaver.LJIL(new ALambdaS522S0200000_50(this, c2325071Ft0, 24));
        this.LIZ.LJJIII(c2325071Ft0, this, historyDataSaver);
    }
}
