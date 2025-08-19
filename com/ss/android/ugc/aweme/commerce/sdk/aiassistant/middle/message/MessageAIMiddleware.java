package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message;

import X.AbstractC2326051Fua;
import X.C1353620lDh;
import X.C21294418Ex;
import X.C2301781EwX;
import X.C2324031FrK;
import X.C2324421Frx;
import X.C2324811Fsa;
import X.C2324831Fsc;
import X.C2325001Fst;
import X.C2325021Fsv;
import X.C2325121Ft5;
import X.C2325331FtQ;
import X.C2325361FtT;
import X.C2325371FtU;
import X.C2325391FtW;
import X.C2325431Fta;
import X.C2326511FvK;
import X.InterfaceC2325031Fsw;
import X.InterfaceC2325041Fsx;
import X.InterfaceC2325171FtA;
import X.InterfaceC2325401FtX;
import X.InterfaceC2325621Ftt;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326371Fv6;
import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render.RenderTaskAIManagerV2;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.chat.MessageNetImpl;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistorySendTextItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryTextData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class MessageAIMiddleware implements InterfaceC2325171FtA {
    public final ShoppingGuideViewModel LIZ;
    public final Context LIZIZ;
    public final InterfaceC2326371Fv6 LIZJ;
    public final InterfaceC2325401FtX LIZLLL;
    public final InterfaceC2325041Fsx LJ;
    public final C2326511FvK LJFF;
    public final C2325121Ft5 LJI;
    public final MessageNetImpl LJII;
    public final Lazy LJIIIIZZ;
    public final RenderTaskAIManagerV2 LJIIIZ;

    @Override // X.InterfaceC2325171FtA
    public final boolean isWorking() {
        RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        if (renderTaskAIManagerV2.LJIJJ == RenderTaskAIManagerV2.RenderStatus.PROCESS || renderTaskAIManagerV2.LJIIZILJ) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2325171FtA
    public final void LIZIZ() {
        this.LJII.LIZIZ();
        RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        AbstractC2326051Fua abstractC2326051Fua = (AbstractC2326051Fua) CollectionsKt___CollectionsKt.getOrNull(renderTaskAIManagerV2.LJIILIIL, renderTaskAIManagerV2.LJIJI);
        if (abstractC2326051Fua != null) {
            abstractC2326051Fua.LIZ();
        }
        renderTaskAIManagerV2.LJJIIJZLJL();
        RenderTaskAIManagerV2.RenderStatus renderStatus = RenderTaskAIManagerV2.RenderStatus.UN_START;
        renderTaskAIManagerV2.LJIJJ = renderStatus;
        ((ArrayList) renderTaskAIManagerV2.LJIILIIL).clear();
        ((ArrayList) renderTaskAIManagerV2.LJIIL).clear();
        renderTaskAIManagerV2.LJIJJ = renderStatus;
        renderTaskAIManagerV2.LJIJI = 0;
        renderTaskAIManagerV2.LJIIZILJ = false;
        renderTaskAIManagerV2.LJIJ = 0L;
        this.LJIIIZ.LJI.LIZ();
    }

    @Override // X.InterfaceC2325171FtA
    public final void LIZLLL() {
        RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        InterfaceC2325041Fsx historyOperator = this.LJ;
        String sessionId = this.LJI.LIZ();
        renderTaskAIManagerV2.getClass();
        Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        renderTaskAIManagerV2.LJJIIJZLJL();
        long jLIZIZ = renderTaskAIManagerV2.LIZLLL.LIZIZ();
        renderTaskAIManagerV2.LIZJ.LJIIJJI(new C2325331FtQ(jLIZIZ, sessionId));
        historyOperator.LIZJ(new C21294418Ex(jLIZIZ, sessionId), C1353620lDh.LIZ());
        renderTaskAIManagerV2.LIZJ.LJFF(true);
        renderTaskAIManagerV2.LIZJ.LJII(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.1FuL] */
    @Override // X.InterfaceC2325171FtA
    public final void LIZ(Function0<Unit> onEnd) {
        C2325001Fst c2325001FstLIZIZ;
        Intrinsics.checkNotNullParameter(onEnd, "onEnd");
        if (isWorking()) {
            return;
        }
        final C2325391FtW c2325391FtW = new C2325391FtW("", new SpannableStringBuilder(), new C2324811Fsa(this.LJI.LIZ(), "", "", "stream", "", C1353620lDh.LIZ(), ""), 0L);
        final ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
        final Context context = this.LIZIZ;
        final RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        final String strLIZ = this.LJI.LIZ();
        final InterfaceC2325041Fsx interfaceC2325041Fsx = this.LJ;
        final C2326511FvK c2326511FvK = this.LJFF;
        final C2325121Ft5 c2325121Ft5 = this.LJI;
        final ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(onEnd, (Function0<Unit>) 174);
        ?? r3 = new C2325431Fta(context, interfaceC2325041Fsx, renderTaskAIManagerV2, c2326511FvK, c2325121Ft5, c2325391FtW, shoppingGuideViewModel, strLIZ, aLambdaS881S0100000_50) { // from class: X.1FuL
            @Override // X.InterfaceC2325621Ftt
            public final void LJJIFFI(C2248631Ct0 sendInfo) {
                Intrinsics.checkNotNullParameter(sendInfo, "sendInfo");
            }

            {
                Intrinsics.checkNotNullParameter(c2325391FtW, "sendMsg");
                Intrinsics.checkNotNullParameter(renderTaskAIManagerV2, "renderManager");
                Intrinsics.checkNotNullParameter(strLIZ, "sessionId");
                Intrinsics.checkNotNullParameter(interfaceC2325041Fsx, "historyOperator");
                Intrinsics.checkNotNullParameter(c2326511FvK, "snowFlake");
                Intrinsics.checkNotNullParameter(c2325121Ft5, "sessionIdHolder");
                Intrinsics.checkNotNullParameter(aLambdaS881S0100000_50, "onNetEnd");
            }
        };
        MessageNetImpl messageNetImpl = this.LJII;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(this.LIZ);
        if (interfaceC2325031FswLIZ != null) {
            c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ();
        } else {
            c2325001FstLIZIZ = null;
        }
        messageNetImpl.LIZJ(r3, c2325001FstLIZIZ, this.LJI.LIZ());
    }

    @Override // X.InterfaceC2325171FtA
    public final void pause(boolean z) {
        if (!isWorking()) {
            return;
        }
        MessageNetImpl messageNetImpl = this.LJII;
        InterfaceC2325621Ftt interfaceC2325621Ftt = messageNetImpl.LIZLLL;
        if (interfaceC2325621Ftt != null) {
            interfaceC2325621Ftt.LJIILL();
        }
        messageNetImpl.LIZIZ();
        long jLIZIZ = this.LJFF.LIZIZ();
        RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        C2324831Fsc c2324831Fsc = new C2324831Fsc(new SpannableStringBuilder((String) this.LJIIIIZZ.getValue()), jLIZIZ);
        renderTaskAIManagerV2.getClass();
        AbstractC2326051Fua abstractC2326051Fua = (AbstractC2326051Fua) CollectionsKt___CollectionsKt.getOrNull(renderTaskAIManagerV2.LJIILIIL, renderTaskAIManagerV2.LJIJI);
        if (abstractC2326051Fua != null) {
            abstractC2326051Fua.LIZ();
        }
        renderTaskAIManagerV2.LJJIIJZLJL();
        RenderTaskAIManagerV2.RenderStatus renderStatus = RenderTaskAIManagerV2.RenderStatus.UN_START;
        renderTaskAIManagerV2.LJIJJ = renderStatus;
        ((ArrayList) renderTaskAIManagerV2.LJIILIIL).clear();
        ((ArrayList) renderTaskAIManagerV2.LJIIL).clear();
        renderTaskAIManagerV2.LJIJJ = renderStatus;
        renderTaskAIManagerV2.LJIJI = 0;
        renderTaskAIManagerV2.LJIIZILJ = false;
        renderTaskAIManagerV2.LJIJ = 0L;
        if (z) {
            C2325371FtU c2325371FtU = renderTaskAIManagerV2.LJIIJ;
            if (c2325371FtU != null) {
                renderTaskAIManagerV2.LIZJ.LJIIIIZZ(c2325371FtU, c2324831Fsc);
                renderTaskAIManagerV2.LIZJ.LJIIJ(renderTaskAIManagerV2.LJII);
                renderTaskAIManagerV2.LJIIJ = null;
            } else {
                renderTaskAIManagerV2.LIZJ.LJIIIIZZ(renderTaskAIManagerV2.LJII, c2324831Fsc);
            }
        } else {
            renderTaskAIManagerV2.LIZJ.LJIIJ(renderTaskAIManagerV2.LJII);
        }
        this.LJ.LIZJ(new HistoryTextData((String) this.LJIIIIZZ.getValue(), jLIZIZ), C1353620lDh.LIZ());
        this.LIZJ.LIZJ();
    }

    @Override // X.InterfaceC2325171FtA
    public final boolean LJ(C2325361FtT data, String sessionId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (isWorking()) {
            return false;
        }
        C2325391FtW c2325391FtW = data.LIZJ;
        RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        renderTaskAIManagerV2.LJJIIJZLJL();
        C2325371FtU c2325371FtU = new C2325371FtU(renderTaskAIManagerV2.LIZLLL.LIZIZ());
        renderTaskAIManagerV2.LJIIJ = c2325371FtU;
        renderTaskAIManagerV2.LIZJ.LJIIJJI(c2325371FtU, renderTaskAIManagerV2.LJII);
        renderTaskAIManagerV2.LIZJ.LJFF(true);
        renderTaskAIManagerV2.LIZJ.LJII(true);
        LJFF(c2325391FtW, sessionId, data.LIZIZ);
        return true;
    }

    @Override // X.InterfaceC2325171FtA
    public final void LIZJ(C2301781EwX data, String sessionId) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (isWorking()) {
            return;
        }
        long jLIZIZ = this.LJFF.LIZIZ();
        String source = data.LIZIZ;
        RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        renderTaskAIManagerV2.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        C2325391FtW c2325391FtW = new C2325391FtW(source, TextRender.LIZJ(renderTaskAIManagerV2.LJI, source, null, false, 0, 62), new C2324811Fsa(sessionId, data.LIZ, data.LIZIZ, data.LIZJ, data.LIZLLL, C1353620lDh.LIZ(), "new"), jLIZIZ);
        c2325391FtW.LJFF = 2;
        C2324811Fsa c2324811Fsa = c2325391FtW.LIZLLL;
        HistorySendTextItem historySendTextItem = new HistorySendTextItem(c2324811Fsa.LIZIZ, c2324811Fsa.LIZJ, c2324811Fsa.LIZLLL, c2324811Fsa.LJ, data.LJ, null, null, jLIZIZ);
        RenderTaskAIManagerV2 renderTaskAIManagerV22 = this.LJIIIZ;
        renderTaskAIManagerV22.getClass();
        renderTaskAIManagerV22.LIZJ.LIZJ(1.0f, true);
        renderTaskAIManagerV22.LJJIIJZLJL();
        renderTaskAIManagerV22.LJIIIZ = c2325391FtW;
        renderTaskAIManagerV22.LJIIIIZZ = historySendTextItem;
        C2325371FtU c2325371FtU = new C2325371FtU(renderTaskAIManagerV22.LIZLLL.LIZIZ());
        renderTaskAIManagerV22.LJIIJ = c2325371FtU;
        renderTaskAIManagerV22.LIZJ.LJIIJJI(c2325391FtW, c2325371FtU, renderTaskAIManagerV22.LJII);
        renderTaskAIManagerV22.LIZJ.LJFF(true);
        renderTaskAIManagerV22.LIZJ.LJII(true);
        LJFF(c2325391FtW, sessionId, historySendTextItem);
        this.LJ.LIZJ(historySendTextItem, c2325391FtW.LIZLLL.LJFF);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1FtY] */
    public final void LJFF(final C2325391FtW c2325391FtW, final String str, final HistorySendTextItem historySendTextItem) {
        C2325001Fst c2325001FstLIZIZ;
        SystemClock.elapsedRealtime();
        final ShoppingGuideViewModel shoppingGuideViewModel = this.LIZ;
        final Context context = this.LIZIZ;
        final RenderTaskAIManagerV2 renderTaskAIManagerV2 = this.LJIIIZ;
        final InterfaceC2325401FtX interfaceC2325401FtX = this.LIZLLL;
        final InterfaceC2325041Fsx interfaceC2325041Fsx = this.LJ;
        final C2326511FvK c2326511FvK = this.LJFF;
        final C2325121Ft5 c2325121Ft5 = this.LJI;
        ?? r2 = new C2325431Fta(shoppingGuideViewModel, context, renderTaskAIManagerV2, str, c2325391FtW, historySendTextItem, interfaceC2325401FtX, interfaceC2325041Fsx, c2326511FvK, c2325121Ft5) { // from class: X.1FtY
            public final C2325391FtW LJIIJJI;
            public final HistorySendTextItem LJIIL;
            public final InterfaceC2325401FtX LJIILIIL;
            public final InterfaceC2325041Fsx LJIILJJIL;

            @Override // X.InterfaceC2325621Ftt
            public final void LJJIFFI(C2248631Ct0 sendInfo) {
                Intrinsics.checkNotNullParameter(sendInfo, "sendInfo");
                String str2 = sendInfo.LIZ;
                String str3 = this.LJIIJJI.LIZLLL.LJFF;
                HistorySendTextItem historySendTextItem2 = this.LJIIL;
                this.LJIILJJIL.LIZIZ(historySendTextItem2.copy(historySendTextItem2.rawQuery, historySendTextItem2.queryText, historySendTextItem2.queryType, historySendTextItem2.queryTextId, historySendTextItem2.extraParams, str2, sendInfo.LIZIZ, historySendTextItem2.id), str3);
                C2325391FtW c2325391FtW2 = this.LJIIJJI;
                C2324811Fsa c2324811Fsa = c2325391FtW2.LIZLLL;
                c2324811Fsa.LJIIIIZZ = sendInfo.LIZIZ;
                c2324811Fsa.LJII = str2;
                this.LJIILIIL.LIZIZ(c2325391FtW2, c2325391FtW2);
                C2324911Fsk c2324911Fsk = LJJII().LIZ;
                C2324811Fsa c2324811Fsa2 = this.LJIIJJI.LIZLLL;
                c2324911Fsk.LJIIJJI = c2324811Fsa2.LJII;
                c2324911Fsk.LJIIL = c2324811Fsa2.LJIIIIZZ;
            }

            {
                Intrinsics.checkNotNullParameter(renderTaskAIManagerV2, "renderManager");
                Intrinsics.checkNotNullParameter(str, "sessionId");
                Intrinsics.checkNotNullParameter(c2325391FtW, "sendMessage");
                Intrinsics.checkNotNullParameter(historySendTextItem, "historySendData");
                Intrinsics.checkNotNullParameter(interfaceC2325401FtX, "uiListOperator");
                Intrinsics.checkNotNullParameter(interfaceC2325041Fsx, "historyOperator");
                Intrinsics.checkNotNullParameter(c2326511FvK, "snowFlake");
                Intrinsics.checkNotNullParameter(c2325121Ft5, "sessionHolder");
                AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(296);
                this.LJIIJJI = c2325391FtW;
                this.LJIIL = historySendTextItem;
                this.LJIILIIL = interfaceC2325401FtX;
                this.LJIILJJIL = interfaceC2325041Fsx;
            }
        };
        MessageNetImpl messageNetImpl = this.LJII;
        String str2 = c2325391FtW.LIZIZ;
        InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(this.LIZ);
        JSONObject jSONObject = null;
        if (interfaceC2325031FswLIZ != null) {
            c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ();
        } else {
            c2325001FstLIZIZ = null;
        }
        Map<String, Object> extraParams = historySendTextItem.getExtraParams();
        if (extraParams != null) {
            jSONObject = new JSONObject(extraParams);
        }
        messageNetImpl.LJIIJ(str2, str, c2325001FstLIZIZ, jSONObject, (Map) ((LinkedHashMap) C2325121Ft5.LJ).get(this.LJI.LIZ), r2);
    }

    public MessageAIMiddleware(ShoppingGuideViewModel shoppingGuideViewModel, Context context, BehaviorAIDelegate msgSendHandler, C2324421Frx uiListOperator, HistoryMsgAIMiddleware historyOperator, InterfaceC2325711Fu2 netApi, C2326511FvK snowFlake, C2325121Ft5 sessionHolder, C2324031FrK topFlowOperator) {
        Intrinsics.checkNotNullParameter(msgSendHandler, "msgSendHandler");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(historyOperator, "historyOperator");
        Intrinsics.checkNotNullParameter(netApi, "netApi");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        Intrinsics.checkNotNullParameter(sessionHolder, "sessionHolder");
        Intrinsics.checkNotNullParameter(topFlowOperator, "topFlowOperator");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = context;
        this.LIZJ = msgSendHandler;
        this.LIZLLL = uiListOperator;
        this.LJ = historyOperator;
        this.LJFF = snowFlake;
        this.LJI = sessionHolder;
        this.LJII = new MessageNetImpl(netApi);
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 172));
        this.LJIIIZ = new RenderTaskAIManagerV2(shoppingGuideViewModel, context, uiListOperator, snowFlake, new ALambdaS881S0100000_50(this, 173), topFlowOperator);
    }
}
