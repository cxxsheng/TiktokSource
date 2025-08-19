package com.ss.android.ugc.aweme.homepage.touch;

import X.AbstractC1021500ca1;
import X.C964830b6c;
import X.C972810bJU;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier$collectComponentVerifyResultV2$verifyEnd$1", f = "MsgReachVerifier.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {NitaOptAB.OPEN_ALL, 129}, m = "invokeSuspend", n = {"componentId", "maxComponentCount", "index$iv", "index", "componentId", "maxComponentCount", "index$iv", "index"}, s = {"L$6", "I$0", "I$1", "I$2", "L$6", "I$0", "I$1", "I$2"})
/* loaded from: classes17.dex */
public final class MsgReachVerifier$collectComponentVerifyResultV2$verifyEnd$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ List<C964830b6c> $componentsToVerify;
    public final /* synthetic */ Ref.IntRef $latestVisitIdx;
    public final /* synthetic */ List<C972810bJU> $results;
    public final /* synthetic */ String $tabId;
    public final /* synthetic */ AbstractC1021500ca1 $trigger;
    public int I$0;
    public int I$1;
    public int I$2;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public final /* synthetic */ MsgReachVerifier this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MsgReachVerifier$collectComponentVerifyResultV2$verifyEnd$1(List<C964830b6c> list, Ref.IntRef intRef, List<C972810bJU> list2, MsgReachVerifier msgReachVerifier, AbstractC1021500ca1 abstractC1021500ca1, String str, Continuation<? super MsgReachVerifier$collectComponentVerifyResultV2$verifyEnd$1> continuation) {
        super(2, continuation);
        this.$componentsToVerify = list;
        this.$latestVisitIdx = intRef;
        this.$results = list2;
        this.this$0 = msgReachVerifier;
        this.$trigger = abstractC1021500ca1;
        this.$tabId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MsgReachVerifier$collectComponentVerifyResultV2$verifyEnd$1(this.$componentsToVerify, this.$latestVisitIdx, this.$results, this.this$0, this.$trigger, this.$tabId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:92|33|107|34|109|35|(2:37|82)|111|38|73|74|15|117|(1:16)) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:(1:99)|50|101|51|103|52|88|53|56|86|57|105|58|(2:60|83)|94|61|73|74|15|117|(1:16)) */
    /* JADX WARN: Can't wrap try/catch for region: R(21:99|50|101|51|103|52|88|53|56|86|57|105|58|(2:60|83)|94|61|73|74|15|117|(1:16)) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0141, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0144, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0147, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0148, code lost:
    
        r7 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x016d, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018e, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0191, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0194, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01a7, code lost:
    
        r15 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00d2  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.touch.MsgReachVerifier$collectComponentVerifyResultV2$verifyEnd$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
