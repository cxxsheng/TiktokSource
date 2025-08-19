package com.ss.android.ugc.aweme.commerce.sdk.feed.live;

import X.C591660N2j;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.PublisherInfo;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.feed.live.ECCheckliveStatusManager$postSubscribeRequest$1", f = "ECCheckliveStatusManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class ECCheckliveStatusManager$postSubscribeRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $triggerReason;
    public int label;
    public final /* synthetic */ ECCheckliveStatusManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECCheckliveStatusManager$postSubscribeRequest$1(ECCheckliveStatusManager eCCheckliveStatusManager, String str, Continuation<? super ECCheckliveStatusManager$postSubscribeRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = eCCheckliveStatusManager;
        this.$triggerReason = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECCheckliveStatusManager$postSubscribeRequest$1(this.this$0, this.$triggerReason, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long jLongValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ECCheckliveStatusManager eCCheckliveStatusManager = this.this$0;
            if (!eCCheckliveStatusManager.g) {
                eCCheckliveStatusManager.g = true;
                IHostCheckLive iHostCheckLive = (IHostCheckLive) eCCheckliveStatusManager.d.getValue();
                ECCheckliveStatusManager eCCheckliveStatusManager2 = this.this$0;
                iHostCheckLive.l0(eCCheckliveStatusManager2.a, eCCheckliveStatusManager2.l);
            }
            ECCheckliveStatusManager eCCheckliveStatusManager3 = this.this$0;
            String str = this.$triggerReason;
            eCCheckliveStatusManager3.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator<C591660N2j> it = eCCheckliveStatusManager3.e.iterator();
            while (it.hasNext()) {
                C591660N2j next = it.next();
                String str2 = next.LIZIZ;
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2);
                long jLongValue2 = 0;
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(next.LIZ);
                if (longOrNull2 != null) {
                    jLongValue2 = longOrNull2.longValue();
                }
                arrayList.add(new PublisherInfo(str2, Long.valueOf(jLongValue), 133, Long.valueOf(System.currentTimeMillis()), Long.valueOf(jLongValue2), new HashMap()));
            }
            TenantPublishers tenantPublishers = new TenantPublishers(arrayList, str, "", "", Long.valueOf(System.currentTimeMillis()));
            IHostCheckLive iHostCheckLive2 = (IHostCheckLive) this.this$0.d.getValue();
            ECCheckliveStatusManager eCCheckliveStatusManager4 = this.this$0;
            iHostCheckLive2.LIZLLL(eCCheckliveStatusManager4.a, tenantPublishers, eCCheckliveStatusManager4.k);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
