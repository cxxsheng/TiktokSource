package com.ss.android.ugc.aweme.pizza_impl.data;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager$fetchRemoteData$2", f = "PzConfigDataManager.kt", i = {0, 0, 0, 2, 2, 2, 2, 2, 2, 2}, l = {111, 115, 209}, m = "invokeSuspend", n = {"$this$invokeSuspend_u24lambda_u242_u24lambda_u241", "$this$forEach$iv", "it", "result", "domainList", "unSupportDomain", "domainName", "pzDomainModel", "domainJsonStr", "index"}, s = {"L$2", "L$3", "L$4", "L$0", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"})
/* loaded from: classes30.dex */
public final class PzConfigDataManager$fetchRemoteData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isRetry;
    public final /* synthetic */ int $reqId;
    public final /* synthetic */ String $scene;
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzConfigDataManager$fetchRemoteData$2(int i, boolean z, String str, Continuation<? super PzConfigDataManager$fetchRemoteData$2> continuation) {
        super(2, continuation);
        this.$reqId = i;
        this.$isRetry = z;
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzConfigDataManager$fetchRemoteData$2(this.$reqId, this.$isRetry, this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:161:0x04da
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:270:0x02ca, B:105:0x02d2], limit reached: 282 */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02dc A[Catch: all -> 0x054c, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x054c, blocks: (B:103:0x02ca, B:108:0x02dc, B:111:0x02ec, B:113:0x02fb, B:116:0x0312, B:118:0x0318, B:119:0x031e, B:122:0x0336, B:125:0x0352), top: B:270:0x02ca }] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02ec A[Catch: all -> 0x054c, TRY_ENTER, TryCatch #16 {all -> 0x054c, blocks: (B:103:0x02ca, B:108:0x02dc, B:111:0x02ec, B:113:0x02fb, B:116:0x0312, B:118:0x0318, B:119:0x031e, B:122:0x0336, B:125:0x0352), top: B:270:0x02ca }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0486 A[Catch: all -> 0x04da, TryCatch #25 {all -> 0x04da, blocks: (B:157:0x047d, B:159:0x0486, B:160:0x048f), top: B:288:0x047d }] */
    /* JADX WARN: Removed duplicated region for block: B:160:0x048f A[Catch: all -> 0x04da, TRY_LEAVE, TryCatch #25 {all -> 0x04da, blocks: (B:157:0x047d, B:159:0x0486, B:160:0x048f), top: B:288:0x047d }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0504 A[Catch: all -> 0x0556, TRY_LEAVE, TryCatch #22 {all -> 0x0556, blocks: (B:186:0x04fe, B:188:0x0504), top: B:282:0x04fe }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05bc  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x055e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:272:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x02bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x010f A[Catch: all -> 0x0141, TRY_ENTER, TryCatch #12 {all -> 0x0141, blocks: (B:23:0x00ba, B:25:0x00d6, B:27:0x00dc, B:28:0x00eb, B:37:0x010f), top: B:263:0x00ba }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01fa  */
    /* JADX WARN: Type inference failed for: r0v106, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v200, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v204 */
    /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.CharSequence] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x02ec -> B:194:0x0548). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:113:0x02fb -> B:194:0x0548). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:122:0x0336 -> B:194:0x0548). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:125:0x0352 -> B:194:0x0548). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:137:0x03df -> B:194:0x0548). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:140:0x0405 -> B:194:0x0548). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:184:0x04f1 -> B:284:0x04f2). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r31) {
        /*
            Method dump skipped, instructions count: 1517
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataManager$fetchRemoteData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
