package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2324341Frp;
import X.C2324921Fsl;
import X.C2325751Fu6;
import X.C2325911FuM;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes47.dex */
public final class MessageReplaceTextRenderAITask extends BaseMessageTextRenderAITask {
    public final C2325911FuM LJI;
    public final InterfaceC2325641Ftv LJII;
    public final C2324921Fsl LJIIIIZZ;

    @Override // X.AbstractC2326051Fua
    public final void LIZIZ(InterfaceC1101290eei lastUIData, Function0<Long> snowFlakeId, InterfaceC2326041FuZ historyDataSaver) {
        C2325751Fu6 c2325751Fu6;
        int length;
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(snowFlakeId, "snowFlakeId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        String strLIZLLL = this.LJI.LIZ.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        InterfaceC1101290eei interfaceC1101290eeiLJIIL = this.LJII.LJIIL(new ALambdaS934S0100000_50(this, NitaOptAB.OPEN_ALL));
        if ((interfaceC1101290eeiLJIIL instanceof C2325751Fu6) && (c2325751Fu6 = (C2325751Fu6) interfaceC1101290eeiLJIIL) != null) {
            StringBuilder sb = c2325751Fu6.LJIIIZ;
            StringsKt.clear(sb);
            sb.append(strLIZLLL);
            strLIZLLL = sb.toString();
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "toString(...)");
            c2325751Fu6.LJIIJ = this.LJI.LIZ.LIZJ();
            length = c2325751Fu6.LJI.length();
        } else {
            long jLongValue = snowFlakeId.invoke().longValue();
            C2325911FuM c2325911FuM = this.LJI;
            c2325751Fu6 = new C2325751Fu6(new SpannableStringBuilder(), jLongValue, c2325911FuM.LIZIZ, new StringBuilder(), c2325911FuM.LIZ.LIZJ());
            c2325751Fu6.LJFF = this.LJIIIIZZ;
            length = 0;
            if (lastUIData instanceof AbstractC2324341Frp) {
                AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) lastUIData;
                abstractC2324341Frp.LIZJ = false;
                abstractC2324341Frp.LJ = 0;
                this.LJII.LIZIZ(lastUIData, lastUIData);
                c2325751Fu6.LIZIZ = false;
            }
            c2325751Fu6.LJIIIZ.append(strLIZLLL);
            this.LJII.LJJII(c2325751Fu6, lastUIData);
        }
        C2325911FuM c2325911FuM2 = this.LJI;
        LIZJ(strLIZLLL, c2325911FuM2.LIZJ, c2325751Fu6.LJIIJ, length, c2325751Fu6, c2325911FuM2.LIZ.LIZIZ(), this.LJI.LIZ.LIZIZ(), historyDataSaver);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageReplaceTextRenderAITask(C2325911FuM data, TextRender textRender, InterfaceC2325641Ftv depend, C2324921Fsl receiveEventData) {
        super(textRender, depend, receiveEventData);
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(textRender, "textRender");
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        this.LJI = data;
        this.LJII = depend;
        this.LJIIIIZZ = receiveEventData;
    }
}
