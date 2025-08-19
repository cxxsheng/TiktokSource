package com.bytedance.kmp.shopping.live.pop_card.repository;

import X.C0FGB;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.shopping.live.api.pop_card.model.CardScene;
import com.bytedance.kmp.shopping.live.model.ECPopProductInfo;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$getCardData$1", f = "PopCardRepository.kt", i = {0, 1, 2, 3, 4}, l = {MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_13, MotionEventCompat.AXIS_GENERIC_16, 50, 97, 99}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "$this$flow", "$this$flow", "$this$flow"}, s = {"L$0", "L$0", "L$0", "L$0", "L$0"})
/* loaded from: classes54.dex */
public final class PopCardRepository$getCardData$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends C0FGB>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $cardId;
    public final /* synthetic */ CardScene $cardScene;
    public final /* synthetic */ String $forcePath;
    public final /* synthetic */ Map<String, String> $params;
    public final /* synthetic */ ECPopProductInfo $productInfo;
    public final /* synthetic */ LiveRoomInfo $roomInfo;
    public final /* synthetic */ boolean $useCache;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ PopCardRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardRepository$getCardData$1(boolean z, String str, PopCardRepository popCardRepository, CardScene cardScene, LiveRoomInfo liveRoomInfo, String str2, ECPopProductInfo eCPopProductInfo, Map<String, String> map, Continuation<? super PopCardRepository$getCardData$1> continuation) {
        super(2, continuation);
        this.$useCache = z;
        this.$cardId = str;
        this.this$0 = popCardRepository;
        this.$cardScene = cardScene;
        this.$roomInfo = liveRoomInfo;
        this.$forcePath = str2;
        this.$productInfo = eCPopProductInfo;
        this.$params = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PopCardRepository$getCardData$1 popCardRepository$getCardData$1 = new PopCardRepository$getCardData$1(this.$useCache, this.$cardId, this.this$0, this.$cardScene, this.$roomInfo, this.$forcePath, this.$productInfo, this.$params, continuation);
        popCardRepository$getCardData$1.L$0 = obj;
        return popCardRepository$getCardData$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends C0FGB>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<C0FGB>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<C0FGB>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x014a: INVOKE (r0 I:java.lang.Object) = (r3 I:kotlinx.coroutines.flow.FlowCollector), (r1 I:java.lang.Object), (r13 I:kotlin.coroutines.Continuation) INTERFACE call: kotlinx.coroutines.flow.FlowCollector.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object A[MD:(T, kotlin.coroutines.Continuation<? super kotlin.Unit>):java.lang.Object (m)] (LINE:17236298), block:B:53:0x0135 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087 A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0016, B:43:0x00f0, B:44:0x00f3, B:37:0x00bc, B:38:0x00bf, B:31:0x0080, B:32:0x0083, B:34:0x0087, B:40:0x00c2, B:25:0x0068, B:26:0x006b, B:13:0x0038, B:15:0x003c, B:17:0x0040, B:22:0x004b, B:28:0x006e, B:46:0x00f6), top: B:59:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2 A[Catch: Exception -> 0x011f, TryCatch #0 {Exception -> 0x011f, blocks: (B:7:0x0016, B:43:0x00f0, B:44:0x00f3, B:37:0x00bc, B:38:0x00bf, B:31:0x0080, B:32:0x0083, B:34:0x0087, B:40:0x00c2, B:25:0x0068, B:26:0x006b, B:13:0x0038, B:15:0x003c, B:17:0x0040, B:22:0x004b, B:28:0x006e, B:46:0x00f6), top: B:59:0x0007 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [kotlinx.coroutines.flow.FlowCollector] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.kmp.shopping.live.pop_card.repository.PopCardRepository$getCardData$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
