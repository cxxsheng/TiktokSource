package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2326051Fua;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2325751Fu6;
import X.C2325851FuG;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2326041FuZ;
import X.InterfaceC2326091Fue;
import X.RunnableC2325741Fu5;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render.BaseMessageTextRenderAITask;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render.BaseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveTextDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseMessageTextRenderAITask extends AbstractC2326051Fua {
    public final TextRender LIZ;
    public final InterfaceC2325641Ftv LIZIZ;
    public final C2324921Fsl LIZJ;
    public final Lazy LIZLLL;
    public BaseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1 LJ;
    public int LJFF;

    @Override // X.AbstractC2326051Fua
    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(((C2325851FuG) this.LIZLLL.getValue()).LIZIZ, null);
        BaseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1 baseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1 = this.LJ;
        if (baseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1 != null) {
            baseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1.run();
        }
        this.LJ = null;
    }

    public BaseMessageTextRenderAITask(TextRender textRender, InterfaceC2325641Ftv depend, C2324921Fsl receiveEventData) {
        Intrinsics.checkNotNullParameter(textRender, "textRender");
        Intrinsics.checkNotNullParameter(depend, "depend");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        this.LIZ = textRender;
        this.LIZIZ = depend;
        this.LIZJ = receiveEventData;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(163));
    }

    public final void LIZJ(String text, final int i, int i2, int i3, final C2325751Fu6 uiData, boolean z, final boolean z2, final InterfaceC2326041FuZ historyDataSaver) {
        boolean z3;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        this.LJFF = i3;
        TextRender textRender = this.LIZ;
        C2324911Fsk c2324911Fsk = this.LIZJ.LIZ;
        if (i2 > 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        SpannableStringBuilder span = TextRender.LIZJ(textRender, text, c2324911Fsk, z3, i2, 48);
        final HistoryReceiveTextDataItem historyReceiveTextDataItem = new HistoryReceiveTextDataItem(text, null, uiData.LJII, uiData.LJIIIIZZ, Integer.valueOf(i2));
        InterfaceC2326091Fue interfaceC2326091Fue = new InterfaceC2326091Fue() { // from class: X.1Ftu
            public long LIZ;

            @Override // X.InterfaceC2326091Fue
            public final void LIZIZ() {
                BaseMessageTextRenderAITask baseMessageTextRenderAITask = this.LIZIZ;
                baseMessageTextRenderAITask.LJ = null;
                if (i == 1) {
                    baseMessageTextRenderAITask.LIZIZ.LIZ(uiData.LJIIIIZZ, historyDataSaver, z2);
                    C2325661Ftx c2325661Ftx = C2325661Ftx.LIZJ;
                    SpannableStringBuilder text2 = uiData.LJI;
                    c2325661Ftx.getClass();
                    Intrinsics.checkNotNullParameter(text2, "text");
                    C2325661Ftx.LJIIIIZZ = text2.length();
                    C2325971FuS.LJFF(C2325661Ftx.LJFF, "timing_text_render_end");
                    if (C2325661Ftx.LJFF.length() > 0) {
                        c2325661Ftx.LJIIZILJ(C2325661Ftx.LJFF);
                        String str = C2325661Ftx.LJFF;
                        String str2 = C2325661Ftx.LJIIIZ;
                        if (str2 == null) {
                            str2 = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        C2325971FuS.LIZJ(str2, str, "intent_type");
                        C2325971FuS.LIZJ(Integer.valueOf(C2325661Ftx.LJII), C2325661Ftx.LJFF, "text_output_length");
                        C2325971FuS.LIZJ(Integer.valueOf(C2325661Ftx.LJIIIIZZ), C2325661Ftx.LJFF, "text_render_length");
                        C2325971FuS.LIZLLL(C2325661Ftx.LJFF);
                    }
                    c2325661Ftx.LJIJ();
                    C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                    C2325751Fu6 c2325751Fu6 = uiData;
                    c2325451Ftc.getClass();
                    C2325451Ftc.LJIJI(c2325751Fu6);
                }
                BaseMessageTextRenderAITask baseMessageTextRenderAITask2 = this.LIZIZ;
                baseMessageTextRenderAITask2.LIZIZ.LJJIII(uiData, baseMessageTextRenderAITask2, historyDataSaver);
            }

            @Override // X.InterfaceC2326091Fue
            public final void LIZ(int i4, SpannableStringBuilder span2) {
                Intrinsics.checkNotNullParameter(span2, "span");
                BaseMessageTextRenderAITask baseMessageTextRenderAITask = this.LIZIZ;
                baseMessageTextRenderAITask.LJ = new BaseMessageTextRenderAITask$printText$dataPrinterObserver$1$render$1(historyDataSaver, historyReceiveTextDataItem, i4);
                baseMessageTextRenderAITask.LJFF = i4;
                C2325751Fu6 c2325751Fu6 = uiData;
                c2325751Fu6.getClass();
                c2325751Fu6.LJI = span2;
                InterfaceC2325641Ftv interfaceC2325641Ftv = this.LIZIZ.LIZIZ;
                C2325751Fu6 c2325751Fu62 = uiData;
                interfaceC2325641Ftv.LIZIZ(c2325751Fu62, c2325751Fu62);
                if (SystemClock.elapsedRealtime() - this.LIZ > 200) {
                    this.LIZ = SystemClock.elapsedRealtime();
                    this.LIZIZ.LIZIZ.LJIJJLI();
                }
            }
        };
        historyDataSaver.LJIL(new ALambdaS934S0100000_50(historyReceiveTextDataItem, 122));
        if (z) {
            interfaceC2326091Fue.LIZ(span.length(), span);
            interfaceC2326091Fue.LIZIZ();
            return;
        }
        C2325851FuG c2325851FuG = (C2325851FuG) this.LIZLLL.getValue();
        c2325851FuG.getClass();
        Intrinsics.checkNotNullParameter(span, "span");
        QmiHandler.removeCallbacksAndMessages2(c2325851FuG.LIZIZ, null);
        c2325851FuG.LJ = interfaceC2326091Fue;
        c2325851FuG.LIZLLL = span;
        c2325851FuG.LIZJ = i3;
        c2325851FuG.LIZIZ.postDelayed(new RunnableC2325741Fu5(c2325851FuG, span), c2325851FuG.LIZ);
    }
}
