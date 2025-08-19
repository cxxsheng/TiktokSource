package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2301711EwQ;
import X.AbstractC2324341Frp;
import X.AbstractC2326051Fua;
import X.C2324321Frn;
import X.C2324781FsX;
import X.C2324921Fsl;
import X.C2325891FuK;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageCardReplaceRenderAITask extends AbstractC2326051Fua {
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2325641Ftv LIZIZ;
    public final Context LIZJ;
    public final C2324321Frn LIZLLL;
    public final C2324921Fsl LJ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process: ");
        sb.append(this);
        C2324781FsX.LIZ("MessageCardReplaceRenderAITask", StringBuilderCache.release(sb));
        String str = this.LIZLLL.LIZLLL;
        if (str != null && str.length() != 0) {
            InterfaceC1101290eei interfaceC1101290eeiLJIIL = this.LIZIZ.LJIIL(new ALambdaS934S0100000_50(this, 124));
            if (interfaceC1101290eeiLJIIL != null && (interfaceC1101290eeiLJIIL instanceof AbstractC2301711EwQ)) {
                Lazy lazy = DataUtil.LIZ;
                ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
                C2324321Frn c2324321Frn = this.LIZLLL;
                AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) interfaceC1101290eeiLJIIL;
                AbstractC2301711EwQ abstractC2301711EwQLIZLLL = DataUtil.LIZLLL(shoppingGuideViewModel, c2324321Frn.LIZ, c2324321Frn.LIZIZ, c2324321Frn.LIZJ, this.LJ, this.LIZJ, abstractC2324341Frp.LIZ(), str);
                if (abstractC2301711EwQLIZLLL == null) {
                    this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
                    return;
                }
                abstractC2301711EwQLIZLLL.LIZIZ = abstractC2324341Frp.LIZIZ;
                abstractC2301711EwQLIZLLL.LIZJ = abstractC2324341Frp.LIZJ;
                abstractC2301711EwQLIZLLL.LIZLLL = abstractC2324341Frp.LIZLLL;
                abstractC2301711EwQLIZLLL.LJ = abstractC2324341Frp.LJ;
                historyDataSaver.LJIL(new ALambdaS522S0200000_50(C2325891FuK.LIZ(this.LIZLLL), interfaceC1101290eeiLJIIL, 22));
                this.LIZIZ.LJIIJ(interfaceC1101290eeiLJIIL, abstractC2301711EwQLIZLLL);
                this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
                return;
            }
            this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
            return;
        }
        this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
    }

    public MessageCardReplaceRenderAITask(ShoppingGuideViewModel shoppingGuideViewModel, InterfaceC2325641Ftv depend, Context context, C2324321Frn card, C2324921Fsl receiveEventData) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = depend;
        this.LIZJ = context;
        this.LIZLLL = card;
        this.LJ = receiveEventData;
    }
}
