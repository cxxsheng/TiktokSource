package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream;

import X.C1707490uQS;
import X.C1708980uSr;
import X.C1725770utw;
import X.C1736770vBg;
import X.C1746690vRg;
import X.C1746750vRm;
import X.C1746760vRn;
import X.C1754270vdu;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1G2P;
import X.C785060Uk9;
import X.InterfaceC1746780vRp;
import X.InterfaceC1746800vRr;
import X.InterfaceC1746810vRs;
import Y.AActionS594S0100000_34;
import Y.ACallableS406S0100000_19;
import Y.ACallableS421S0100000_34;
import Y.AFunctionS452S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.ImAiSugLoadingSetting;
import com.ss.android.ugc.aweme.im.abtest.ImStreamMsgSpeedSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* loaded from: classes29.dex */
public final class ImStreamProcessor implements InterfaceC1746780vRp {
    public final Message LIZ;
    public final BehaviorSubject<Integer> LIZIZ;
    public final BehaviorSubject<String> LIZJ;
    public final String LIZLLL;
    public final TextContent LJ;
    public final StringBuilder LJFF;
    public final List<String> LJI;
    public boolean LJII;
    public final BehaviorSubject<Integer> LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public final C785060Uk9 LJIIJJI;
    public final Lazy LJIIL;
    public final C1746750vRm LJIILIIL;
    public final boolean LJIILJJIL;
    public final StreamRepository.ThunkFetcherBackend LJIILL;

    @Override // X.InterfaceC1746780vRp
    public final void onDestroy() {
    }

    public final InterfaceC1746800vRr LJII() {
        return (InterfaceC1746800vRr) this.LJIIL.getValue();
    }

    @Override // X.InterfaceC1746780vRp
    public final void LIZ() {
        long j;
        LJII().LJ(this.LIZ);
        C785060Uk9 c785060Uk9 = this.LJIIJJI;
        if (!c785060Uk9.LJFF) {
            c785060Uk9.LJFF = true;
            int i = c785060Uk9.LIZLLL;
            if (i > 0) {
                j = c785060Uk9.LJ / i;
            } else {
                j = 0;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(c785060Uk9.LIZIZ.getMsgId(), "msg_id");
            c1849320y7D.LJIL(c785060Uk9.LIZLLL, "stutter_count");
            c1849320y7D.LJIJJLI(j, "avg_duration");
            C1866710yZG.LJFF("ai_chat_stutter", c1849320y7D.builder());
        }
    }

    @Override // X.InterfaceC1746780vRp
    public final Observable<C1725770utw> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        Observable observableFromCallable = Observable.fromCallable(new ACallableS406S0100000_19(this, 37));
        Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
        arrayList.add(observableFromCallable);
        Observable observableTakeUntil = Observable.defer(new ACallableS421S0100000_34(this, 28)).takeUntil(this.LJIIIIZZ);
        final ImStreamProcessor$streamObserver$2 imStreamProcessor$streamObserver$2 = (ImStreamProcessor$streamObserver$2) new Function1<Pair<? extends String, ? extends Integer>, Boolean>() { // from class: com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.ImStreamProcessor$streamObserver$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends Integer> pair) {
                boolean z;
                Pair<? extends String, ? extends Integer> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.getFirst().length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        Observable observableSkipWhile = observableTakeUntil.skipWhile(new Predicate(imStreamProcessor$streamObserver$2) { // from class: X.0UgQ
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(imStreamProcessor$streamObserver$2, "function");
                this.a = imStreamProcessor$streamObserver$2;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        });
        final ALambdaS956S0100000_19 aLambdaS956S0100000_19 = new ALambdaS956S0100000_19(this, 30);
        Observable observableDistinctUntilChanged = observableSkipWhile.distinctUntilChanged(new BiPredicate(aLambdaS956S0100000_19) { // from class: X.0vRt
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS956S0100000_19, "function");
                this.LIZ = aLambdaS956S0100000_19;
            }

            @Override // io.reactivex.functions.BiPredicate
            public final /* synthetic */ boolean test(Object obj, Object obj2) {
                return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
            }
        });
        final ALambdaS888S0100000_4 aLambdaS888S0100000_4 = new ALambdaS888S0100000_4(this, 264);
        Observable observableObserveOn = observableDistinctUntilChanged.takeUntil(new Predicate(aLambdaS888S0100000_4) { // from class: X.0UgQ
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS888S0100000_4, "function");
                this.a = aLambdaS888S0100000_4;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS452S0100000_19((Function1) new ALambdaS903S0100000_19(this, 490), 18)).concatWith(Observable.fromCallable(new ACallableS406S0100000_19(this, 38))).doOnComplete(new AActionS594S0100000_34(this, 3)).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        arrayList.add(observableObserveOn);
        Observable<C1725770utw> observableConcat = Observable.concat(arrayList);
        Intrinsics.checkNotNullExpressionValue(observableConcat, "concat(...)");
        return observableConcat;
    }

    @Override // X.InterfaceC1746780vRp
    public final void LIZLLL(int i) {
        int i2 = this.LJIIIZ;
        if (i2 < i) {
            C785060Uk9 c785060Uk9 = this.LJIIJJI;
            c785060Uk9.getClass();
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJIJJLI(c785060Uk9.LIZIZ.getMsgId(), "msg_id");
            c1849320y7D.LJIL(i - i2, "remain_length");
            C1866710yZG.LJFF("ai_chat_update_disturbed", c1849320y7D.builder());
        }
    }

    public final void LJIIIIZZ(boolean z) {
        String str;
        if (this.LJIILJJIL && this.LJII != z) {
            this.LJII = z;
            C1746750vRm c1746750vRm = this.LJIILIIL;
            Map<String, String> localExt = c1746750vRm.LIZ.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            if (z) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            localExt.put("follow_sug_loading", str);
            C1736770vBg.LJJII(c1746750vRm.LIZ);
        }
    }

    public final void LJIIIZ(C1746690vRg c1746690vRg) {
        Integer value;
        LJFF(c1746690vRg);
        if (c1746690vRg.LIZ() && (value = this.LIZIZ.getValue()) != null && value.intValue() == 1) {
            synchronized (this) {
                this.LIZIZ.onNext(4);
            }
        }
    }

    @Override // X.InterfaceC1746780vRp
    public final void LIZJ(Message msg) {
        int length;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object contentObj = msg.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
        }
        if (!(contentObj instanceof TextContent)) {
            contentObj = null;
        }
        TextContent textContent = (TextContent) contentObj;
        if (textContent == null) {
            return;
        }
        String text = textContent.getText();
        if (text != null) {
            length = text.length();
        } else {
            length = 0;
        }
        synchronized (this) {
            if (length > this.LJFF.length()) {
                StringsKt.clear(this.LJFF);
                this.LJFF.append(textContent.getText());
                if (this.LJIIJ.length() == 0) {
                    String text2 = textContent.getText();
                    Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                    this.LJIIJ = text2;
                }
            } else {
                textContent.setText(this.LJFF.toString());
                textContent.setAiGuidanceWords(this.LJI);
                msg.updateContent(textContent);
            }
        }
    }

    public final void LJFF(C1746690vRg c1746690vRg) {
        Pair<Integer, Integer> pairLJI;
        Integer value = this.LIZIZ.getValue();
        if ((value != null && value.intValue() == 4) || c1746690vRg.LJIIIIZZ() == null || (pairLJI = LJI(c1746690vRg)) == null) {
            return;
        }
        int iIntValue = pairLJI.getFirst().intValue();
        int iIntValue2 = pairLJI.getSecond().intValue();
        String string = this.LJFF.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        int iCodePointCount = Character.codePointCount(string, 0, string.length());
        synchronized (this) {
            if (iIntValue == iCodePointCount) {
                this.LJFF.append(c1746690vRg.LJIIIIZZ());
            } else if (iIntValue < iCodePointCount) {
                this.LJFF.replace(iIntValue, Math.min(iIntValue2, iCodePointCount), c1746690vRg.LJIIIIZZ());
            } else {
                IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("range not fit, input: ");
                sb.append(iIntValue);
                sb.append("  len: ");
                sb.append(iCodePointCount);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            }
        }
        C1746750vRm c1746750vRm = this.LJIILIIL;
        String string2 = this.LJFF.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        c1746750vRm.LIZIZ(string2, false);
    }

    public final Pair<Integer, Integer> LJI(C1746690vRg c1746690vRg) {
        boolean z;
        List<Integer> listLIZJ = c1746690vRg.LIZJ();
        if (listLIZJ != null && listLIZJ.size() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("range size != 2 ");
            sb.append(this.LIZLLL);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return null;
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) c1746690vRg.LIZJ());
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) c1746690vRg.LIZJ());
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (iIntValue > iIntValue2) {
                    IMModuleTag iMModuleTag2 = IMModuleTag.AI_CHAT;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("range start > rangeEnds ");
                    sb2.append(this.LIZLLL);
                    IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    synchronized (this) {
                        this.LIZIZ.onNext(2);
                    }
                    return null;
                }
                return TuplesKt.to(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2));
            }
            IMModuleTag iMModuleTag3 = IMModuleTag.AI_CHAT;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("range end null or empty ");
            sb3.append(this.LIZLLL);
            IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
            synchronized (this) {
                this.LIZIZ.onNext(2);
            }
            return null;
        }
        IMModuleTag iMModuleTag4 = IMModuleTag.AI_CHAT;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("range start null or empty ");
        sb4.append(this.LIZLLL);
        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
        synchronized (this) {
            this.LIZIZ.onNext(2);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [X.0vRk] */
    public ImStreamProcessor(Message msg) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ = msg;
        BehaviorSubject<Integer> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(0);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZIZ = behaviorSubjectCreateDefault;
        BehaviorSubject<String> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault("");
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LIZJ = behaviorSubjectCreateDefault2;
        String strLJIIIIZZ = C1708980uSr.LJIIIIZZ(msg);
        if (strLJIIIIZZ != null) {
            this.LIZLLL = strLJIIIIZZ;
            Object contentObj = msg.getContentObj();
            contentObj = contentObj == null ? C1754270vdu.LIZIZ().LJLIL(msg, true) : contentObj;
            TextContent textContent = (TextContent) (contentObj instanceof TextContent ? contentObj : null);
            if (textContent != null) {
                this.LJ = textContent;
                String text = textContent.getText();
                this.LJFF = new StringBuilder(text == null ? "" : text);
                List<C1707490uQS> listLIZLLL = C1708980uSr.LIZLLL(msg);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZLLL, 10));
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C1707490uQS) it.next()).LIZ);
                }
                this.LJI = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                BehaviorSubject<Integer> behaviorSubjectCreate = BehaviorSubject.create();
                Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
                this.LJIIIIZZ = behaviorSubjectCreate;
                this.LJIIJ = "";
                Long lLIZLLL = ((C1746760vRn) ImStreamMsgSpeedSettings.LIZIZ.getValue()).LIZLLL();
                if (lLIZLLL != null) {
                    jLongValue = lLIZLLL.longValue();
                } else {
                    jLongValue = 500;
                }
                this.LJIIJJI = new C785060Uk9(this.LIZ, jLongValue);
                this.LJIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(395));
                this.LJIILIIL = new C1746750vRm(this.LIZ, this.LJ);
                this.LJIILJJIL = ImAiSugLoadingSetting.LIZ();
                this.LJIILL = new StreamRepository.ThunkFetcherBackend(this.LIZLLL, new InterfaceC1746810vRs() { // from class: X.0vRk
                    @Override // X.InterfaceC1746810vRs
                    public final void onComplete() {
                        IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Stream finish ");
                        sb.append(this.LIZ.LIZLLL);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        InterfaceC1746800vRr interfaceC1746800vRrLJII = this.LIZ.LJII();
                        ImStreamProcessor imStreamProcessor = this.LIZ;
                        Message message = imStreamProcessor.LIZ;
                        String string = imStreamProcessor.LJFF.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        interfaceC1746800vRrLJII.LIZIZ(message, string, true, 1, null);
                        ImStreamProcessor imStreamProcessor2 = this.LIZ;
                        C1746750vRm c1746750vRm = imStreamProcessor2.LJIILIIL;
                        String string2 = imStreamProcessor2.LJFF.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                        c1746750vRm.LIZIZ(string2, false);
                        ImStreamProcessor imStreamProcessor3 = this.LIZ;
                        C1746750vRm c1746750vRm2 = imStreamProcessor3.LJIILIIL;
                        List<String> suggest = imStreamProcessor3.LJI;
                        c1746750vRm2.getClass();
                        Intrinsics.checkNotNullParameter(suggest, "suggest");
                        c1746750vRm2.LIZIZ.setAiGuidanceWords(suggest);
                        if (C470940ISb.LIZ()) {
                            ImTask.callInBackground("MessageUpdater_updateIfNeed", new ACallableS421S0100000_34(c1746750vRm2, 31));
                        } else {
                            c1746750vRm2.LIZ();
                        }
                        ImStreamProcessor imStreamProcessor4 = this.LIZ;
                        synchronized (imStreamProcessor4) {
                            imStreamProcessor4.LIZIZ.onNext(3);
                        }
                        C1708980uSr.LJIILJJIL(this.LIZ.LIZ);
                        EventBusWrapper.post(new C1707590uQc(this.LIZ.LIZ));
                    }

                    @Override // X.InterfaceC1746810vRs
                    public final void onFailed(Throwable th) {
                        IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Stream error ");
                        sb.append(this.LIZ.LIZLLL);
                        sb.append(", ex: ");
                        sb.append(th);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        InterfaceC1746800vRr interfaceC1746800vRrLJII = this.LIZ.LJII();
                        ImStreamProcessor imStreamProcessor = this.LIZ;
                        Message message = imStreamProcessor.LIZ;
                        String string = imStreamProcessor.LJFF.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        interfaceC1746800vRrLJII.LIZIZ(message, string, true, 1, null);
                        ImStreamProcessor imStreamProcessor2 = this.LIZ;
                        synchronized (imStreamProcessor2) {
                            imStreamProcessor2.LIZIZ.onNext(2);
                        }
                    }

                    @Override // X.InterfaceC1746810vRs
                    public final void LIZ(C1746690vRg c1746690vRg, int i) {
                        boolean z;
                        Integer numValueOf;
                        boolean z2;
                        EventBusWrapper.post(new C1707620uQf(this.LIZ.LIZ, i, System.currentTimeMillis()));
                        boolean zBooleanValue = false;
                        if (c1746690vRg != null) {
                            if (c1746690vRg.LJ() == 3) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                IMModuleTag iMModuleTag = IMModuleTag.AI_CHAT;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Stream fail ");
                                sb.append(this.LIZ.LIZLLL);
                                sb.append(", status ");
                                sb.append(c1746690vRg.LJ());
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                ImStreamProcessor imStreamProcessor = this.LIZ;
                                synchronized (imStreamProcessor) {
                                    imStreamProcessor.LIZIZ.onNext(3);
                                }
                                ImStreamProcessor imStreamProcessor2 = this.LIZ;
                                C1746750vRm c1746750vRm = imStreamProcessor2.LJIILIIL;
                                String string = imStreamProcessor2.LJFF.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                c1746750vRm.LIZIZ(string, true);
                                ImStreamProcessor imStreamProcessor3 = this.LIZ;
                                C1746750vRm c1746750vRm2 = imStreamProcessor3.LJIILIIL;
                                List<String> suggest = imStreamProcessor3.LJI;
                                c1746750vRm2.getClass();
                                Intrinsics.checkNotNullParameter(suggest, "suggest");
                                c1746750vRm2.LIZIZ.setAiGuidanceWords(suggest);
                                if (C470940ISb.LIZ()) {
                                    ImTask.callInBackground("MessageUpdater_updateIfNeed", new ACallableS421S0100000_34(c1746750vRm2, 31));
                                } else {
                                    c1746750vRm2.LIZ();
                                }
                                this.LIZ.LJIIIIZZ(false);
                                C1708980uSr.LJIILJJIL(this.LIZ.LIZ);
                                EventBusWrapper.post(new C1707590uQc(this.LIZ.LIZ));
                                return;
                            }
                            if (c1746690vRg != null && c1746690vRg.LIZLLL() == 0) {
                                IMModuleTag iMModuleTag2 = IMModuleTag.AI_CHAT;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Stream append ");
                                sb2.append(this.LIZ.LIZLLL);
                                sb2.append(", status ");
                                sb2.append(c1746690vRg.LJ());
                                sb2.append(" size ");
                                String strLJIIIIZZ2 = c1746690vRg.LJIIIIZZ();
                                if (strLJIIIIZZ2 != null) {
                                    numValueOf = Integer.valueOf(strLJIIIIZZ2.length());
                                } else {
                                    numValueOf = null;
                                }
                                sb2.append(numValueOf);
                                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                                this.LIZ.LJIIIZ(c1746690vRg);
                                C1746750vRm c1746750vRm3 = this.LIZ.LJIILIIL;
                                c1746750vRm3.getClass();
                                Conversation conversationLJII = C1723450uqC.LIZ().LJII(c1746750vRm3.LIZ.getConversationId());
                                if (conversationLJII != null && conversationLJII.isStranger()) {
                                    if (!Intrinsics.areEqual(Boolean.valueOf(c1746690vRg.LIZ()), c1746750vRm3.LIZIZ.isAnswerFinished()) && c1746690vRg.LIZ()) {
                                        c1746750vRm3.LIZIZ.setAnswerFinished(c1746690vRg.LIZ());
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (c1746690vRg.LJ() > c1746750vRm3.LIZIZ.getStreamStatus().intValue()) {
                                        c1746750vRm3.LIZIZ.setStreamStatus(c1746690vRg.LJ());
                                    } else if (z2) {
                                    }
                                    c1746750vRm3.LIZ.updateContent(c1746750vRm3.LIZIZ);
                                }
                                ImStreamProcessor imStreamProcessor4 = this.LIZ;
                                List<C0G2E> listLJII = c1746690vRg.LJII();
                                imStreamProcessor4.getClass();
                                if (listLJII != null) {
                                    for (C0G2E c0g2e : listLJII) {
                                        if (c0g2e.LIZIZ() != null) {
                                            if (c0g2e.LIZ() < imStreamProcessor4.LJI.size()) {
                                                imStreamProcessor4.LJI.set(c0g2e.LIZ(), c0g2e.LIZIZ());
                                            } else if (c0g2e.LIZ() == imStreamProcessor4.LJI.size()) {
                                                imStreamProcessor4.LJI.add(c0g2e.LIZIZ());
                                            } else {
                                                IMModuleTag iMModuleTag3 = IMModuleTag.AI_CHAT;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("date error expect, suggestionIndex ");
                                                sb3.append(c0g2e.LIZ());
                                                IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                                            }
                                        }
                                        C1746750vRm c1746750vRm4 = imStreamProcessor4.LJIILIIL;
                                        List<String> suggest2 = imStreamProcessor4.LJI;
                                        c1746750vRm4.getClass();
                                        Intrinsics.checkNotNullParameter(suggest2, "suggest");
                                        c1746750vRm4.LIZIZ.setAiGuidanceWords(suggest2);
                                    }
                                }
                                ImStreamProcessor imStreamProcessor5 = this.LIZ;
                                Boolean boolLIZIZ = c1746690vRg.LIZIZ();
                                if (boolLIZIZ != null) {
                                    zBooleanValue = boolLIZIZ.booleanValue();
                                }
                                imStreamProcessor5.LJIIIIZZ(zBooleanValue);
                                InterfaceC1746800vRr interfaceC1746800vRrLJII = this.LIZ.LJII();
                                ImStreamProcessor imStreamProcessor6 = this.LIZ;
                                Message message = imStreamProcessor6.LIZ;
                                String string2 = imStreamProcessor6.LJFF.toString();
                                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                                interfaceC1746800vRrLJII.LIZIZ(message, string2, c1746690vRg.LIZ(), 1, null);
                                if (c1746690vRg.LIZ()) {
                                    C1708980uSr.LJIILJJIL(this.LIZ.LIZ);
                                }
                                IMModuleTag iMModuleTag4 = IMModuleTag.AI_CHAT;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("receive chunk: ");
                                sb4.append(c1746690vRg.LJIIIIZZ());
                                IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                            }
                        }
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content not match ");
            sb.append(msg);
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("taskId is null ");
        sb2.append(msg);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1746780vRp
    public final void LJ(int i, List<PlogElement> list) {
        StreamRepository.ThunkFetcherBackend thunkFetcherBackend = this.LJIILL;
        C1G2P c1g2p = thunkFetcherBackend.LIZLLL;
        if (c1g2p != null) {
            c1g2p.close();
        }
        thunkFetcherBackend.LIZLLL = null;
        int iIntValue = 0;
        thunkFetcherBackend.LJ = 0;
        Disposable disposable = thunkFetcherBackend.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        thunkFetcherBackend.LIZJ = null;
        thunkFetcherBackend.LIZIZ.onComplete();
        LJII().LJ(this.LIZ);
        Integer numLJI = C1708980uSr.LJI(this.LIZ);
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        }
        if (iIntValue > 0) {
            this.LJIIIIZZ.onNext(1);
            LIZ();
            return;
        }
        if (i > 0 && C1708980uSr.LJI(this.LIZ) == null) {
            C1708980uSr.LJIILIIL(i, this.LIZ);
        } else {
            C1708980uSr.LJIILIIL(this.LJFF.length(), this.LIZ);
        }
        List<String> list2 = StreamRepository.LIZLLL;
        StreamRepository.LJIIIIZZ.add(this.LIZ);
        this.LJIIIIZZ.onNext(1);
        LIZ();
    }
}
