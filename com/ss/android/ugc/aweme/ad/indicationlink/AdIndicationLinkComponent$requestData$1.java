package com.ss.android.ugc.aweme.ad.indicationlink;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent$requestData$1", f = "AdIndicationLinkComponent.kt", i = {}, l = {225, 239}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes40.dex */
public final class AdIndicationLinkComponent$requestData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $urlList;
    public Object L$0;
    public int label;
    public final /* synthetic */ AdIndicationLinkComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdIndicationLinkComponent$requestData$1(List<String> list, AdIndicationLinkComponent adIndicationLinkComponent, Continuation<? super AdIndicationLinkComponent$requestData$1> continuation) {
        super(2, continuation);
        this.$urlList = list;
        this.this$0 = adIndicationLinkComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdIndicationLinkComponent$requestData$1(this.$urlList, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:9|(2:52|10)|50|25|(2:12|(9:14|54|15|(3:20|(1:22)(1:24)|23)(2:17|(1:19))|50|25|(1:33)|12|(0)))(5:35|(1:37)|38|(1:40)(1:47)|(2:44|(1:46)))|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x005f, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x005c, code lost:
    
        if (r11 == r6) goto L19;
     */
    /* JADX WARN: Path cross not found for [B:12:0x0026, B:33:0x0075], limit reached: 55 */
    /* JADX WARN: Path cross not found for [B:33:0x0075, B:12:0x0026], limit reached: 55 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0075  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0064 -> B:32:0x0073). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ad.indicationlink.AdIndicationLinkComponent$requestData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
