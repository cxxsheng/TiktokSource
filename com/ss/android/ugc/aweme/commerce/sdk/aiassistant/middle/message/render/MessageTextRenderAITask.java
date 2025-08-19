package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2324341Frp;
import X.C2324921Fsl;
import X.C2325451Ftc;
import X.C2325661Ftx;
import X.C2325751Fu6;
import X.C2325911FuM;
import X.C2325971FuS;
import X.InterfaceC1101290eei;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class MessageTextRenderAITask extends BaseMessageTextRenderAITask {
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
        InterfaceC1101290eei interfaceC1101290eeiLJIIL = this.LJII.LJIIL(new ALambdaS934S0100000_50(this, 128));
        if (interfaceC1101290eeiLJIIL instanceof C2325751Fu6) {
            c2325751Fu6 = (C2325751Fu6) interfaceC1101290eeiLJIIL;
        } else {
            c2325751Fu6 = null;
        }
        C2325661Ftx.LIZJ.getClass();
        if (!C2325661Ftx.LJI) {
            C2325971FuS.LJFF(C2325661Ftx.LJFF, "timing_text_render_waiting_end");
            C2325971FuS.LJFF(C2325661Ftx.LJFF, "timing_text_render_start");
        }
        C2325661Ftx.LJI = true;
        if (c2325751Fu6 == null) {
            if (strLIZLLL.length() == 0) {
                this.LJII.LJJIII(lastUIData, this, historyDataSaver);
                return;
            }
            long jLongValue = snowFlakeId.invoke().longValue();
            C2325911FuM c2325911FuM = this.LJI;
            c2325751Fu6 = new C2325751Fu6(new SpannableStringBuilder(), jLongValue, c2325911FuM.LIZIZ, new StringBuilder(), c2325911FuM.LIZ.LIZJ());
            c2325751Fu6.LJFF = this.LJIIIIZZ;
            if (lastUIData instanceof AbstractC2324341Frp) {
                AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) lastUIData;
                abstractC2324341Frp.LIZJ = false;
                abstractC2324341Frp.LJ = 0;
                this.LJII.LIZIZ(lastUIData, lastUIData);
                c2325751Fu6.LIZIZ = false;
            }
            c2325751Fu6.LJIIIZ.append(strLIZLLL);
            this.LJII.LJJII(c2325751Fu6, lastUIData);
            length = 0;
        } else {
            StringBuilder sb = c2325751Fu6.LJIIIZ;
            sb.append(strLIZLLL);
            strLIZLLL = sb.toString();
            Intrinsics.checkNotNullExpressionValue(strLIZLLL, "toString(...)");
            length = c2325751Fu6.LJI.length();
            c2325751Fu6.LJIIJ = this.LJI.LIZ.LIZJ();
        }
        if (!Intrinsics.areEqual(this.LJI.LIZIZ, "local_text_-2147483648")) {
            C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
            C2325911FuM c2325911FuM2 = this.LJI;
            c2325451Ftc.getClass();
            C2325451Ftc.LJIJJ(c2325751Fu6, c2325911FuM2);
        }
        C2325911FuM c2325911FuM3 = this.LJI;
        LIZJ(strLIZLLL, c2325911FuM3.LIZJ, c2325751Fu6.LJIIJ, length, c2325751Fu6, c2325911FuM3.LIZ.LIZIZ(), this.LJI.LIZ.LIZ(), historyDataSaver);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MessageTextRenderAITask(C2325911FuM data, TextRender textRender, InterfaceC2325641Ftv depend, C2324921Fsl receiveEventData) {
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
