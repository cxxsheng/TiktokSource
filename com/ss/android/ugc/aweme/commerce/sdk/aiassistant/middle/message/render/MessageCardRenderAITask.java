package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2301711EwQ;
import X.AbstractC2324341Frp;
import X.AbstractC2326051Fua;
import X.C047S;
import X.C2324321Frn;
import X.C2324781FsX;
import X.C2324921Fsl;
import X.C2325451Ftc;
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
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageCardRenderAITask extends AbstractC2326051Fua {
    public static final /* synthetic */ int LJFF = 0;
    public final ShoppingGuideViewModel LIZ;
    public final InterfaceC2325641Ftv LIZIZ;
    public final Context LIZJ;
    public final C2324321Frn LIZLLL;
    public final C2324921Fsl LJ;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause: ");
        sb.append(this);
        C2324781FsX.LIZ("MessageCardRenderTask", StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process: ");
        sb.append(this);
        C2324781FsX.LIZ("MessageCardRenderTask", StringBuilderCache.release(sb));
        Lazy lazy = DataUtil.LIZ;
        ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
        C2324321Frn c2324321Frn = this.LIZLLL;
        AbstractC2301711EwQ abstractC2301711EwQLIZLLL = DataUtil.LIZLLL(shoppingGuideViewModel, c2324321Frn.LIZ, c2324321Frn.LIZIZ, c2324321Frn.LIZJ, this.LJ, this.LIZJ, snowFlakeId.invoke().longValue(), this.LIZLLL.LIZLLL);
        if (abstractC2301711EwQLIZLLL == null) {
            this.LIZIZ.LJJIII(lastUIData, this, historyDataSaver);
            return;
        }
        C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
        C2324321Frn c2324321Frn2 = this.LIZLLL;
        c2325451Ftc.getClass();
        C2325451Ftc.LJIJJ(abstractC2301711EwQLIZLLL, c2324321Frn2);
        historyDataSaver.LJIL(new ALambdaS522S0200000_50(C2325891FuK.LIZ(this.LIZLLL), abstractC2301711EwQLIZLLL, 21));
        if (lastUIData instanceof AbstractC2324341Frp) {
            AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) lastUIData;
            abstractC2324341Frp.LIZJ = false;
            abstractC2324341Frp.LJ = 0;
            this.LIZIZ.LIZIZ(lastUIData, lastUIData);
            abstractC2301711EwQLIZLLL.LIZIZ = false;
            if ((lastUIData instanceof AbstractC2301711EwQ) && ((AbstractC2301711EwQ) lastUIData).LIZIZ() == abstractC2301711EwQLIZLLL.LIZIZ()) {
                abstractC2301711EwQLIZLLL.LIZLLL = C047S.LIZ(8);
            } else {
                abstractC2301711EwQLIZLLL.LIZLLL = C047S.LIZ(16);
            }
        }
        abstractC2301711EwQLIZLLL.LIZLLL = 0;
        abstractC2301711EwQLIZLLL.LJ = 0;
        this.LIZIZ.LJJII(abstractC2301711EwQLIZLLL, lastUIData);
        this.LIZIZ.LJIJJLI();
        this.LIZIZ.LJJIII(abstractC2301711EwQLIZLLL, this, historyDataSaver);
    }

    public MessageCardRenderAITask(ShoppingGuideViewModel shoppingGuideViewModel, InterfaceC2325641Ftv depend, Context context, C2324321Frn card, C2324921Fsl receiveEventData) {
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
