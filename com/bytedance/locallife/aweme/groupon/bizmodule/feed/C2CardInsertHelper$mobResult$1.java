package com.bytedance.locallife.aweme.groupon.bizmodule.feed;

import X.C547450LSi;
import X.C5662022n;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.feed.C2CardInsertHelper$mobResult$1", f = "C2CardInsertHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class C2CardInsertHelper$mobResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $errMsg;
    public final /* synthetic */ List<NearbyC2CardData> $result;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2CardInsertHelper$mobResult$1(List<? extends NearbyC2CardData> list, String str, Continuation<? super C2CardInsertHelper$mobResult$1> continuation) {
        super(2, continuation);
        this.$result = list;
        this.$errMsg = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C2CardInsertHelper$mobResult$1(this.$result, this.$errMsg, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String aid;
        String aid2;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            List<NearbyC2CardData> list = this.$result;
            String str = this.$errMsg;
            int i = 0;
            for (Object obj2 : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                NearbyC2CardData nearbyC2CardData = (NearbyC2CardData) obj2;
                if (C547450LSi.LIZIZ(nearbyC2CardData)) {
                    Integer numLIZ = C547450LSi.LIZ(nearbyC2CardData);
                    Integer numBoxInt = null;
                    if (numLIZ != null && i == numLIZ.intValue()) {
                        Aweme aweme = nearbyC2CardData.getAweme();
                        if (aweme != null) {
                            aid2 = aweme.getAid();
                        } else {
                            aid2 = null;
                        }
                        Aweme aweme2 = nearbyC2CardData.getAweme();
                        if (aweme2 != null) {
                            numBoxInt = Boxing.boxInt(aweme2.getAwemeType());
                        }
                        C5662022n.LIZ(numBoxInt, aid2, Boxing.boxInt(i), null, true, Boxing.boxInt(i));
                    } else {
                        Aweme aweme3 = nearbyC2CardData.getAweme();
                        if (aweme3 != null) {
                            aid = aweme3.getAid();
                        } else {
                            aid = null;
                        }
                        Aweme aweme4 = nearbyC2CardData.getAweme();
                        if (aweme4 != null) {
                            numBoxInt = Boxing.boxInt(aweme4.getAwemeType());
                        }
                        C5662022n.LIZ(numBoxInt, aid, C547450LSi.LIZ(nearbyC2CardData), str, false, Boxing.boxInt(i));
                    }
                }
                i = i2;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
