package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history;

import X.AbstractC2301711EwQ;
import X.AbstractC2324341Frp;
import X.C047S;
import X.C1792750wdy;
import X.C1894850zIe;
import X.C1FS1;
import X.C21294418Ex;
import X.C2324421Frx;
import X.C2324481Fs3;
import X.C2324781FsX;
import X.C2324831Fsc;
import X.C2324941Fsn;
import X.C2324971Fsq;
import X.C2325071Ft0;
import X.C2325121Ft5;
import X.C2326511FvK;
import X.InterfaceC1101290eei;
import X.InterfaceC2325041Fsx;
import X.InterfaceC2325401FtX;
import X.InterfaceC2325791FuA;
import X.InterfaceC2326081Fud;
import X.InterfaceC2326161Ful;
import X.InterfaceC2326351Fv4;
import android.content.Context;
import android.text.SpannableStringBuilder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMShoppingAIDatabase;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveBubbleCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveFeedbackCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveMoreCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveMoreRecommendCardDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryReceiveTextDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.content.HistoryWelcomeDataItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.data.ChatReceiveFeedbackStatus;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatCard;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryChatMoreData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryHelloSugData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryHelloSugItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryImageData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistorySendTextItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryTextData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistoryWelcomeInfoData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS464S0000000_50;
import kotlin.jvm.internal.ALambdaS106S1300000_50;
import kotlin.jvm.internal.ALambdaS174S1200000_50;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HistoryMsgAIMiddleware implements InterfaceC2325041Fsx, InterfaceC2326351Fv4 {
    public final ShoppingGuideViewModel LIZ;
    public final Context LIZIZ;
    public final C2325121Ft5 LIZJ;
    public final C2326511FvK LIZLLL;
    public final InterfaceC2326161Ful LJ;
    public final InterfaceC2325401FtX LJFF;
    public final LLMShoppingAIDatabase LJI;
    public Long LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final TransmitHandler LJIIJ;
    public final List<Pair<InterfaceC2326081Fud, String>> LJIIJJI;
    public final C1894850zIe LJIIL;
    public final Map<String, InterfaceC2325791FuA<?>> LJIILIIL;
    public final Lazy LJIILJJIL;

    public final Gson LJIIIIZZ() {
        return (Gson) this.LJIIIZ.getValue();
    }

    public final void LJIIJJI() {
        ((ArrayList) this.LJIIJJI).clear();
        C1FS1.LIZ(new ALambdaS881S0100000_50(this, 168));
    }

    @Override // X.InterfaceC2325041Fsx
    public final void LIZ(final long j) {
        C1FS1.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware$remove$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LJI.LIZJ().LIZ(j);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC2326351Fv4
    public final void LJI(final Function1 messageCallback, final boolean z) {
        Intrinsics.checkNotNullParameter(messageCallback, "messageCallback");
        C1FS1.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware$initHistory$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                List<String> listDistinct = CollectionsKt___CollectionsKt.distinct(this.this$0.LJI.LIZJ().LJIIL());
                if (listDistinct.isEmpty()) {
                    final HistoryMsgAIMiddleware historyMsgAIMiddleware = this.this$0;
                    TransmitHandler transmitHandler = historyMsgAIMiddleware.LJIIJ;
                    final Function1<List<? extends InterfaceC1101290eei>, Unit> function1 = messageCallback;
                    transmitHandler.post(new Runnable() { // from class: X.1FtM
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            historyMsgAIMiddleware.LJII = null;
                            function1.invoke(CollectionsKt__CollectionsKt.emptyList());
                        }
                    });
                } else {
                    final List<C1792750wdy> listLIZIZ = this.this$0.LJI.LIZJ().LIZIZ(listDistinct);
                    final List<InterfaceC1101290eei> listLJIIIZ = this.this$0.LJIIIZ(listLIZIZ, AFLambdaS464S0000000_50.get$arr$(2));
                    final HistoryMsgAIMiddleware historyMsgAIMiddleware2 = this.this$0;
                    TransmitHandler transmitHandler2 = historyMsgAIMiddleware2.LJIIJ;
                    final boolean z2 = z;
                    final Function1<List<? extends InterfaceC1101290eei>, Unit> function12 = messageCallback;
                    transmitHandler2.post(new Runnable() { // from class: X.1FtO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Long lValueOf;
                            HistoryMsgAIMiddleware historyMsgAIMiddleware3 = historyMsgAIMiddleware2;
                            C1792750wdy c1792750wdy = (C1792750wdy) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZIZ);
                            if (c1792750wdy != null) {
                                lValueOf = Long.valueOf(c1792750wdy.LIZ);
                            } else {
                                lValueOf = null;
                            }
                            historyMsgAIMiddleware3.LJII = lValueOf;
                            if ((!listLJIIIZ.isEmpty()) && z2) {
                                List<InterfaceC1101290eei> list = listLJIIIZ;
                                final long jLIZIZ = historyMsgAIMiddleware2.LIZLLL.LIZIZ();
                                list.add(new AbstractC2325341FtR(jLIZIZ) { // from class: X.1FtP
                                });
                            }
                            function12.invoke(listLJIIIZ);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC2325051Fsy
    public final void LJ(InterfaceC2326081Fud data, String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.LJIIJJI).add(TuplesKt.to(data, messageId));
    }

    @Override // X.InterfaceC2325041Fsx
    public final void LJII(String messageId, Function1<? super List<? extends InterfaceC2326081Fud>, Unit> call) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(call, "call");
        C1FS1.LIZ(new ALambdaS174S1200000_50(this, (HistoryMsgAIMiddleware) messageId, (String) call, (Function1<? super List<? extends InterfaceC2326081Fud>, Unit>) 15));
    }

    @Override // X.InterfaceC2325051Fsy
    public final void LIZIZ(InterfaceC2326081Fud data, String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(data, "data");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update: ");
        sb.append(messageId);
        sb.append(" id: ");
        sb.append(data.getId());
        C2324781FsX.LIZ("HistoryAIMsgMiddleware", StringBuilderCache.release(sb));
        C1FS1.LIZ(new ALambdaS575S0200000_50(data, this, 24));
    }

    @Override // X.InterfaceC2325051Fsy
    public final void LIZJ(InterfaceC2326081Fud data, String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(data, "data");
        List list = CollectionsKt___CollectionsKt.toList(this.LJIIJJI);
        ((ArrayList) this.LJIIJJI).clear();
        C1FS1.LIZ(new ALambdaS106S1300000_50(list, (List<? extends Pair<? extends InterfaceC2326081Fud, String>>) this, (HistoryMsgAIMiddleware) data, (InterfaceC2326081Fud) messageId, (String) 1));
    }

    @Override // X.InterfaceC2325041Fsx
    public final void LIZLLL(final long j, final Function1<? super InterfaceC2326081Fud, Unit> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        for (Pair pair : CollectionsKt___CollectionsKt.toList(this.LJIIJJI)) {
            if (((InterfaceC2326081Fud) pair.getFirst()).getId() == j) {
                call.invoke(pair.getFirst());
                return;
            }
        }
        C1FS1.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware$getMessageData$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                String str;
                C1792750wdy c1792750wdyLJIIIZ = this.this$0.LJI.LIZJ().LJIIIZ(j);
                Map<String, InterfaceC2325791FuA<?>> map = this.this$0.LJIILIIL;
                final InterfaceC2326081Fud interfaceC2326081FudLIZ = null;
                if (c1792750wdyLJIIIZ != null) {
                    str = c1792750wdyLJIIIZ.LIZLLL;
                } else {
                    str = null;
                }
                InterfaceC2325791FuA interfaceC2325791FuA = (InterfaceC2325791FuA) ((LinkedHashMap) map).get(str);
                if (interfaceC2325791FuA != null) {
                    interfaceC2326081FudLIZ = interfaceC2325791FuA.LIZ(c1792750wdyLJIIIZ, this.this$0.LJIIIIZZ());
                }
                TransmitHandler transmitHandler = this.this$0.LJIIJ;
                final Function1<InterfaceC2326081Fud, Unit> function1 = call;
                transmitHandler.post(new Runnable() { // from class: X.18Fy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function1.invoke(interfaceC2326081FudLIZ);
                    }
                });
                return Unit.INSTANCE;
            }
        });
    }

    public final List<InterfaceC1101290eei> LJIIIZ(List<C1792750wdy> list, Function2<? super List<InterfaceC1101290eei>, ? super List<? extends InterfaceC1101290eei>, Unit> function2) {
        List<InterfaceC1101290eei> listLIZIZ;
        Object next;
        InterfaceC2326081Fud interfaceC2326081FudLIZ;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str = null;
        C2324941Fsn c2324941Fsn = null;
        for (C1792750wdy c1792750wdy : list) {
            if (!Intrinsics.areEqual(c1792750wdy.LIZIZ, str)) {
                str = c1792750wdy.LIZIZ;
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C1792750wdy c1792750wdy2 = (C1792750wdy) next;
                        if (Intrinsics.areEqual(c1792750wdy.LIZIZ, c1792750wdy2.LIZIZ) && Intrinsics.areEqual(c1792750wdy2.LIZLLL, "receive_chat_event_msg")) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1792750wdy c1792750wdy3 = (C1792750wdy) next;
                InterfaceC2325791FuA interfaceC2325791FuA = (InterfaceC2325791FuA) ((LinkedHashMap) this.LJIILIIL).get("receive_chat_event_msg");
                if (interfaceC2325791FuA != null) {
                    interfaceC2326081FudLIZ = interfaceC2325791FuA.LIZ(c1792750wdy3, LJIIIIZZ());
                } else {
                    interfaceC2326081FudLIZ = null;
                }
                if (interfaceC2326081FudLIZ instanceof C2324941Fsn) {
                    c2324941Fsn = (C2324941Fsn) interfaceC2326081FudLIZ;
                } else {
                    c2324941Fsn = null;
                }
                LJIIJ(this, arrayList, function2, arrayList2);
            }
            InterfaceC2325791FuA interfaceC2325791FuA2 = (InterfaceC2325791FuA) ((LinkedHashMap) this.LJIILIIL).get(c1792750wdy.LIZLLL);
            if (interfaceC2325791FuA2 != null && (listLIZIZ = interfaceC2325791FuA2.LIZIZ(c1792750wdy, LJIIIIZZ(), (TextRender) this.LJIIIIZZ.getValue(), this.LIZIZ, c2324941Fsn)) != null) {
                function2.invoke(arrayList, listLIZIZ);
            }
        }
        LJIIJ(this, arrayList, function2, arrayList2);
        return arrayList2;
    }

    @Override // X.InterfaceC2326361Fv5
    public final void LJFF(int i, String messageId, String data) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(data, "data");
        ((SaveHistoryMiddleware) this.LJIILJJIL.getValue()).LJFF(i, messageId, data);
    }

    public static final void LJIIJ(HistoryMsgAIMiddleware historyMsgAIMiddleware, List<InterfaceC1101290eei> list, Function2<? super List<InterfaceC1101290eei>, ? super List<? extends InterfaceC1101290eei>, Unit> function2, List<InterfaceC1101290eei> list2) {
        historyMsgAIMiddleware.getClass();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1101290eei interfaceC1101290eei : list) {
            InterfaceC1101290eei interfaceC1101290eei2 = (InterfaceC1101290eei) CollectionsKt___CollectionsKt.lastOrNull((List) arrayList);
            if (interfaceC1101290eei2 != null) {
                if (!(interfaceC1101290eei instanceof C2324481Fs3) && !(interfaceC1101290eei instanceof C2325071Ft0) && !(interfaceC1101290eei instanceof C2324971Fsq)) {
                    if ((interfaceC1101290eei2 instanceof AbstractC2324341Frp) && (interfaceC1101290eei instanceof AbstractC2324341Frp)) {
                        ((AbstractC2324341Frp) interfaceC1101290eei).LIZIZ = false;
                        AbstractC2324341Frp abstractC2324341Frp = (AbstractC2324341Frp) interfaceC1101290eei2;
                        abstractC2324341Frp.LIZJ = false;
                        abstractC2324341Frp.LJ = 0;
                    }
                    if (interfaceC1101290eei instanceof AbstractC2301711EwQ) {
                        AbstractC2324341Frp abstractC2324341Frp2 = (AbstractC2324341Frp) interfaceC1101290eei;
                        abstractC2324341Frp2.LIZLLL = 0;
                        abstractC2324341Frp2.LJ = 0;
                    } else if (interfaceC1101290eei instanceof C2324831Fsc) {
                        ((AbstractC2324341Frp) interfaceC1101290eei).LIZLLL = C047S.LIZ(16);
                    }
                }
            } else if (!(interfaceC1101290eei instanceof C2324481Fs3) && !(interfaceC1101290eei instanceof C2325071Ft0) && !(interfaceC1101290eei instanceof C2324971Fsq) && (interfaceC1101290eei instanceof AbstractC2301711EwQ)) {
                AbstractC2324341Frp abstractC2324341Frp3 = (AbstractC2324341Frp) interfaceC1101290eei;
                abstractC2324341Frp3.LIZLLL = 0;
                abstractC2324341Frp3.LJ = 0;
            }
            arrayList.add(interfaceC1101290eei);
        }
        function2.invoke(list2, list);
        ((ArrayList) list).clear();
    }

    public HistoryMsgAIMiddleware(final ShoppingGuideViewModel shoppingGuideViewModel, Context context, C2325121Ft5 sessionIdHolder, C2326511FvK snowFlake, InterfaceC2326161Ful dbFactory, C2324421Frx uiListOperator) {
        Intrinsics.checkNotNullParameter(sessionIdHolder, "sessionIdHolder");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        Intrinsics.checkNotNullParameter(dbFactory, "dbFactory");
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = context;
        this.LIZJ = sessionIdHolder;
        this.LIZLLL = snowFlake;
        this.LJ = dbFactory;
        this.LJFF = uiListOperator;
        this.LJI = dbFactory.LIZ();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 170));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(295));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HistoryMsgAIMiddleware_<init>_mainHandler");
        this.LJIIJ = transmitHandler;
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new C1894850zIe();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJIILIIL = linkedHashMap;
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 169));
        linkedHashMap.put("send_text", new InterfaceC2325791FuA<HistorySendTextItem>() { // from class: X.1FtZ
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistorySendTextItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistorySendTextItem) gson.fromJson(c1792750wdy.LJFF, HistorySendTextItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.sen21", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                String queryText;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistorySendTextItem historySendTextItemLIZJ = LIZJ(data, gson);
                    if (historySendTextItemLIZJ != null && (queryText = historySendTextItemLIZJ.getQueryText()) != null) {
                        SpannableStringBuilder spannableStringBuilderLIZJ = TextRender.LIZJ(textRender, queryText, null, false, 0, 62);
                        C2324811Fsa c2324811Fsa = new C2324811Fsa(data.LIZJ, historySendTextItemLIZJ.getRawQuery(), historySendTextItemLIZJ.getQueryText(), historySendTextItemLIZJ.getQueryType(), historySendTextItemLIZJ.getQueryTextId(), data.LIZIZ, "history");
                        c2324811Fsa.LJII = historySendTextItemLIZJ.getServerMessageId();
                        c2324811Fsa.LJIIIIZZ = historySendTextItemLIZJ.getConversationId();
                        arrayList.add(new C2325391FtW(queryText, spannableStringBuilderLIZJ, c2324811Fsa, historySendTextItemLIZJ.getId()));
                        return arrayList;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.sen21", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("hello_sug", new InterfaceC2325791FuA<HistoryHelloSugItem>() { // from class: X.1Fth
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryHelloSugItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryHelloSugItem) gson.fromJson(c1792750wdy.LJFF, HistoryHelloSugItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.hel3", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                boolean z;
                String imageUrl;
                C2324761FsV c2324761FsV;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryHelloSugItem historyHelloSugItemLIZJ = LIZJ(data, gson);
                    if (historyHelloSugItemLIZJ != null) {
                        String title = historyHelloSugItemLIZJ.getTitle();
                        String moduleType = historyHelloSugItemLIZJ.getModuleType();
                        ArrayList arrayList2 = new ArrayList();
                        List<HistoryHelloSugData> list = historyHelloSugItemLIZJ.getList();
                        if (list != null) {
                            for (HistoryHelloSugData historyHelloSugData : list) {
                                if (historyHelloSugData.getContent() != null && historyHelloSugData.getSugId() != null) {
                                    arrayList2.add(new C1919580zwX(historyHelloSugData.getContent(), historyHelloSugData.getSugId()));
                                }
                            }
                        }
                        if (title != null) {
                            int i = 1;
                            if ((!arrayList2.isEmpty()) && moduleType != null) {
                                String str = data.LIZIZ;
                                SpannableStringBuilder spannableStringBuilderLIZJ = TextRender.LIZJ(textRender, title, null, false, 0, 62);
                                List<HistoryWelcomeInfoData> welcomeInfo = historyHelloSugItemLIZJ.getWelcomeInfo();
                                ArrayList arrayList3 = null;
                                if (welcomeInfo != null) {
                                    arrayList3 = new ArrayList();
                                    for (HistoryWelcomeInfoData historyWelcomeInfoData : welcomeInfo) {
                                        String text = historyWelcomeInfoData.getText();
                                        if (text != null && text.length() != 0) {
                                            z = false;
                                        } else {
                                            z = true;
                                        }
                                        if (!z) {
                                            c2324761FsV = new C2324761FsV(TextRender.LIZJ(textRender, historyWelcomeInfoData.getText(), null, false, 0, 62), null, 2);
                                        } else {
                                            HistoryImageData image = historyWelcomeInfoData.getImage();
                                            if (image != null) {
                                                imageUrl = image.getImageUrl();
                                            } else {
                                                imageUrl = null;
                                            }
                                            if (imageUrl != null) {
                                                c2324761FsV = new C2324761FsV(null, new C1920110zxO(historyWelcomeInfoData.getImage().getImageUrl()), i);
                                            } else {
                                                c2324761FsV = null;
                                            }
                                        }
                                        if (c2324761FsV != null) {
                                            arrayList3.add(c2324761FsV);
                                        }
                                        i = 1;
                                    }
                                }
                                C2324591FsE c2324591FsE = new C2324591FsE(str, spannableStringBuilderLIZJ, arrayList2, moduleType, arrayList3, historyHelloSugItemLIZJ.getShowAgreeGuide(), historyHelloSugItemLIZJ.getId());
                                c2324591FsE.LJIIL = data.LIZJ;
                                arrayList.add(c2324591FsE);
                                return arrayList;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.hel3", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("new_session", new InterfaceC2325791FuA<C21294418Ex>() { // from class: X.1Ftl
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static C21294418Ex LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (C21294418Ex) gson.fromJson(c1792750wdy.LJFF, C21294418Ex.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.new75", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                String strLIZ;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                C21294418Ex c21294418ExLIZJ = LIZJ(data, gson);
                if (c21294418ExLIZJ != null && (strLIZ = c21294418ExLIZJ.LIZ()) != null) {
                    arrayList.add(new C2325331FtQ(c21294418ExLIZJ.LIZ, strLIZ));
                }
                return arrayList;
            }
        });
        linkedHashMap.put("simple_text", new InterfaceC2325791FuA<HistoryTextData>() { // from class: X.1Ftj
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryTextData LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryTextData) gson.fromJson(c1792750wdy.LJFF, HistoryTextData.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.sim32", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                boolean z;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryTextData historyTextDataLIZJ = LIZJ(data, gson);
                    if (historyTextDataLIZJ != null) {
                        String text = historyTextDataLIZJ.getText();
                        if (text != null && text.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (!z) {
                            arrayList.add(new C2324831Fsc(TextRender.LIZJ(textRender, text, null, false, 0, 62), historyTextDataLIZJ.getId()));
                            return arrayList;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.sim32", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("receive_chat_welcome_msg", new InterfaceC2325791FuA<HistoryWelcomeDataItem>() { // from class: X.1Ftq
            @Override // X.InterfaceC2325791FuA
            public final InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy != null) {
                    try {
                        return (HistoryWelcomeDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryWelcomeDataItem.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.wel3", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
                return null;
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                return new ArrayList();
            }
        });
        linkedHashMap.put("receive_chat_event_msg", new InterfaceC2325791FuA<C2324941Fsn>() { // from class: X.1Ftp
            @Override // X.InterfaceC2325791FuA
            public final InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy != null) {
                    try {
                        return (C2324941Fsn) gson.fromJson(c1792750wdy.LJFF, C2324941Fsn.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.bas246", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
                return null;
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                return new ArrayList();
            }
        });
        linkedHashMap.put("receive_chat_bubble_msg", new InterfaceC2325791FuA<HistoryReceiveBubbleCardDataItem>() { // from class: X.1Ftm
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryReceiveBubbleCardDataItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryReceiveBubbleCardDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryReceiveBubbleCardDataItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.bub5", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryReceiveBubbleCardDataItem historyReceiveBubbleCardDataItemLIZJ = LIZJ(data, gson);
                    if (historyReceiveBubbleCardDataItemLIZJ != null) {
                        arrayList.add(new C2325071Ft0(historyReceiveBubbleCardDataItemLIZJ.getId()));
                        return arrayList;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.bub5", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("receive_chat_card_msg", new InterfaceC2325791FuA<HistoryReceiveCardDataItem>(shoppingGuideViewModel) { // from class: X.1Fte
            public static final /* synthetic */ int LIZIZ = 0;
            public final ShoppingGuideViewModel LIZ;

            {
                this.LIZ = shoppingGuideViewModel;
            }

            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryReceiveCardDataItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryReceiveCardDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryReceiveCardDataItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.car7", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryReceiveCardDataItem historyReceiveCardDataItemLIZJ = LIZJ(data, gson);
                    if (historyReceiveCardDataItemLIZJ != null && historyReceiveCardDataItemLIZJ.getCard() != null) {
                        Lazy lazy = DataUtil.LIZ;
                        arrayList.addAll(C2325761Fu7.LIZ(this.LIZ, historyReceiveCardDataItemLIZJ.getId(), historyReceiveCardDataItemLIZJ.getCard(), DataUtil.LJI(data.LIZJ, data.LIZIZ, c2324941Fsn), context2));
                        return arrayList;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.car7", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("receive_chat_feedback_msg", new InterfaceC2325791FuA<HistoryReceiveFeedbackCardDataItem>() { // from class: X.1Ftd
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryReceiveFeedbackCardDataItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryReceiveFeedbackCardDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryReceiveFeedbackCardDataItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.fee99", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryReceiveFeedbackCardDataItem historyReceiveFeedbackCardDataItemLIZJ = LIZJ(data, gson);
                    if (historyReceiveFeedbackCardDataItemLIZJ != null && historyReceiveFeedbackCardDataItemLIZJ.getCard() != null) {
                        Lazy lazy = DataUtil.LIZ;
                        C2324921Fsl c2324921FslLJI = DataUtil.LJI(data.LIZJ, data.LIZIZ, c2324941Fsn);
                        String str = data.LIZIZ;
                        String strLJ = historyReceiveFeedbackCardDataItemLIZJ.getCard().LJ();
                        String strLIZJ = historyReceiveFeedbackCardDataItemLIZJ.getCard().LIZJ();
                        C1AAC c1aac = ChatReceiveFeedbackStatus.Companion;
                        int iLIZIZ = historyReceiveFeedbackCardDataItemLIZJ.getCard().LIZIZ();
                        c1aac.getClass();
                        ChatReceiveFeedbackStatus chatReceiveFeedbackStatus = ChatReceiveFeedbackStatus.POSITIVE;
                        if (iLIZIZ != chatReceiveFeedbackStatus.getValue()) {
                            chatReceiveFeedbackStatus = ChatReceiveFeedbackStatus.NEGATIVE;
                            if (iLIZIZ != chatReceiveFeedbackStatus.getValue()) {
                                chatReceiveFeedbackStatus = ChatReceiveFeedbackStatus.UN_CLICK;
                            }
                        }
                        C2324971Fsq c2324971Fsq = new C2324971Fsq(str, strLJ, strLIZJ, chatReceiveFeedbackStatus, historyReceiveFeedbackCardDataItemLIZJ.getId());
                        c2324971Fsq.LJFF = c2324921FslLJI;
                        arrayList.add(c2324971Fsq);
                        return arrayList;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.fee99", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("receive_chat_more_msg", new InterfaceC2325791FuA<HistoryReceiveMoreCardDataItem>() { // from class: X.1Ftf
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryReceiveMoreCardDataItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryReceiveMoreCardDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryReceiveMoreCardDataItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.mor2", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                HistoryChatMoreData card;
                String goSearch;
                String searchWord;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryReceiveMoreCardDataItem historyReceiveMoreCardDataItemLIZJ = LIZJ(data, gson);
                    if (historyReceiveMoreCardDataItemLIZJ != null && (card = historyReceiveMoreCardDataItemLIZJ.getCard()) != null && (goSearch = card.getGoSearch()) != null && (searchWord = card.getSearchWord()) != null) {
                        C2301671EwM c2301671EwM = new C2301671EwM(goSearch, searchWord, data.LIZ);
                        Lazy lazy = DataUtil.LIZ;
                        c2301671EwM.LJFF = DataUtil.LJI(data.LIZJ, data.LIZIZ, c2324941Fsn);
                        arrayList.add(c2301671EwM);
                        return arrayList;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.mor2", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
        linkedHashMap.put("receive_chat_more_recommend_msg", new InterfaceC2325791FuA<HistoryReceiveMoreRecommendCardDataItem>(shoppingGuideViewModel) { // from class: X.1Ftb
            public final ShoppingGuideViewModel LIZ;

            {
                this.LIZ = shoppingGuideViewModel;
            }

            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryReceiveMoreRecommendCardDataItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryReceiveMoreRecommendCardDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryReceiveMoreRecommendCardDataItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.mor1", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                C14S8 card;
                List<Long> cardIdList;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryReceiveMoreRecommendCardDataItem historyReceiveMoreRecommendCardDataItemLIZJ = LIZJ(data, gson);
                    if (historyReceiveMoreRecommendCardDataItemLIZJ != null && (card = historyReceiveMoreRecommendCardDataItemLIZJ.getCard()) != null && (cardIdList = historyReceiveMoreRecommendCardDataItemLIZJ.getCardIdList()) != null && card.LIZJ() != null && card.LIZ() != null) {
                        Lazy lazy = DataUtil.LIZ;
                        C2324921Fsl c2324921FslLJI = DataUtil.LJI(data.LIZJ, data.LIZIZ, c2324941Fsn);
                        ArrayList arrayList2 = new ArrayList();
                        int i = 0;
                        for (Object obj : card.LIZ()) {
                            try {
                                int i2 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                HistoryChatCard historyChatCard = (HistoryChatCard) obj;
                                Long l = (Long) CollectionsKt___CollectionsKt.getOrNull(cardIdList, i);
                                if (l != null) {
                                    List listLIZ = C2325761Fu7.LIZ(this.LIZ, l.longValue(), historyChatCard, c2324921FslLJI, context2);
                                    ArrayList arrayList3 = new ArrayList();
                                    Iterator it = ((ArrayList) listLIZ).iterator();
                                    while (it.hasNext()) {
                                        Object next = it.next();
                                        if (next instanceof AbstractC2301711EwQ) {
                                            arrayList3.add(next);
                                        }
                                    }
                                    arrayList2.addAll(arrayList3);
                                }
                                i = i2;
                            } catch (Exception e) {
                                e = e;
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.mor1", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                                EnsureManager.ensureNotReachHere(e);
                                return arrayList;
                            }
                        }
                        C2324411Frw c2324411Frw = new C2324411Frw(card.LIZJ(), data.LIZIZ, card, arrayList2, historyReceiveMoreRecommendCardDataItemLIZJ.getId(), historyReceiveMoreRecommendCardDataItemLIZJ.getExpandNum());
                        c2324411Frw.LJFF = c2324921FslLJI;
                        arrayList.add(c2324411Frw);
                        return arrayList;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
                return arrayList;
            }
        });
        linkedHashMap.put("receive_chat_text_msg", new InterfaceC2325791FuA<HistoryReceiveTextDataItem>() { // from class: X.1Ftg
            @Override // X.InterfaceC2325791FuA
            public final /* bridge */ /* synthetic */ InterfaceC2326081Fud LIZ(C1792750wdy c1792750wdy, Gson gson) {
                return LIZJ(c1792750wdy, gson);
            }

            public static HistoryReceiveTextDataItem LIZJ(C1792750wdy c1792750wdy, Gson gson) {
                Intrinsics.checkNotNullParameter(gson, "gson");
                if (c1792750wdy == null) {
                    return null;
                }
                try {
                    return (HistoryReceiveTextDataItem) gson.fromJson(c1792750wdy.LJFF, HistoryReceiveTextDataItem.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.tex38", "pathisd", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                    return null;
                }
            }

            @Override // X.InterfaceC2325791FuA
            public final List<InterfaceC1101290eei> LIZIZ(C1792750wdy data, Gson gson, TextRender textRender, Context context2, C2324941Fsn c2324941Fsn) {
                String text;
                boolean z;
                String str;
                int iIntValue;
                C2324911Fsk c2324911Fsk;
                boolean z2;
                int iIntValue2;
                SpannableStringBuilder spannableStringBuilder;
                Intrinsics.checkNotNullParameter(data, "data");
                Intrinsics.checkNotNullParameter(gson, "gson");
                Intrinsics.checkNotNullParameter(textRender, "textRender");
                ArrayList arrayList = new ArrayList();
                try {
                    HistoryReceiveTextDataItem historyReceiveTextDataItemLIZJ = LIZJ(data, gson);
                    if (historyReceiveTextDataItemLIZJ != null && (text = historyReceiveTextDataItemLIZJ.getText()) != null) {
                        if (text.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (!z) {
                            Lazy lazy = DataUtil.LIZ;
                            C2324921Fsl c2324921FslLJI = DataUtil.LJI(data.LIZJ, data.LIZIZ, c2324941Fsn);
                            Integer limitLine = historyReceiveTextDataItemLIZJ.getLimitLine();
                            C2324911Fsk c2324911Fsk2 = null;
                            if (limitLine != null) {
                                iIntValue = limitLine.intValue();
                            } else {
                                if (c2324921FslLJI == null || (c2324911Fsk = c2324921FslLJI.LIZ) == null) {
                                    str = null;
                                } else {
                                    str = c2324911Fsk.LIZLLL;
                                }
                                if (!Intrinsics.areEqual(str, BuiltinFetcher.BUILTIN_DIR)) {
                                    iIntValue = -1;
                                } else {
                                    iIntValue = 4;
                                }
                            }
                            if (c2324921FslLJI != null) {
                                c2324911Fsk2 = c2324921FslLJI.LIZ;
                            }
                            if (iIntValue > 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            SpannableStringBuilder spannableStringBuilderLIZJ = TextRender.LIZJ(textRender, text, c2324911Fsk2, z2, iIntValue, 48);
                            Integer textPos = historyReceiveTextDataItemLIZJ.getTextPos();
                            if (textPos != null) {
                                iIntValue2 = textPos.intValue();
                            } else {
                                iIntValue2 = 0;
                            }
                            if (iIntValue2 <= 0 || iIntValue2 >= spannableStringBuilderLIZJ.length()) {
                                spannableStringBuilder = spannableStringBuilderLIZJ;
                            } else {
                                spannableStringBuilder = new SpannableStringBuilder(spannableStringBuilderLIZJ, 0, iIntValue2);
                            }
                            long id = historyReceiveTextDataItemLIZJ.getId();
                            String cardId = historyReceiveTextDataItemLIZJ.getCardId();
                            if (cardId == null) {
                                cardId = "";
                            }
                            C2325751Fu6 c2325751Fu6 = new C2325751Fu6(spannableStringBuilder, id, cardId, new StringBuilder(text), iIntValue);
                            c2325751Fu6.LJFF = c2324921FslLJI;
                            arrayList.add(c2325751Fu6);
                            return arrayList;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.aia.mid.hi.br.tex38", "par5tui", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
                return arrayList;
            }
        });
    }
}
