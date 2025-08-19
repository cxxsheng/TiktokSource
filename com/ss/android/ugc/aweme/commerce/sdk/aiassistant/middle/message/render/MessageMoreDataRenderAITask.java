package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2324341Frp;
import X.AbstractC2326051Fua;
import X.C2301081EvP;
import X.C2301671EwM;
import X.C2324921Fsl;
import X.C2325451Ftc;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageMoreDataRenderAITask extends AbstractC2326051Fua {
    public final InterfaceC2325641Ftv LIZ;
    public final C2301081EvP LIZIZ;
    public final C2324921Fsl LIZJ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
    }

    public MessageMoreDataRenderAITask(InterfaceC2325641Ftv depend, C2301081EvP data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        this.LIZ = depend;
        this.LIZIZ = data;
        this.LIZJ = eventData;
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        C2301081EvP c2301081EvP = this.LIZIZ;
        C2301671EwM c2301671EwM = new C2301671EwM(c2301081EvP.LIZIZ, c2301081EvP.LIZ, snowFlakeId.invoke().longValue());
        c2301671EwM.LJFF = this.LIZJ;
        if (lastUIData instanceof AbstractC2324341Frp) {
            AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) lastUIData;
            abstractC2324341Frp.LIZJ = false;
            abstractC2324341Frp.LJ = 0;
            this.LIZ.LIZIZ(lastUIData, lastUIData);
            c2301671EwM.LIZIZ = false;
        }
        C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
        C2301081EvP c2301081EvP2 = this.LIZIZ;
        c2325451Ftc.getClass();
        C2325451Ftc.LJIJJ(c2301671EwM, c2301081EvP2);
        this.LIZ.LJJII(c2301671EwM, lastUIData);
        this.LIZ.LJIJJLI();
        historyDataSaver.LJIL(new ALambdaS522S0200000_50(this, c2301671EwM, 23));
        this.LIZ.LJJIII(c2301671EwM, this, historyDataSaver);
    }
}
