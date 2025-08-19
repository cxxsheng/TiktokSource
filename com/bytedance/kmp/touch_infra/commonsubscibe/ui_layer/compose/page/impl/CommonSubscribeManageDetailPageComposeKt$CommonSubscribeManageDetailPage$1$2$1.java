package com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl;

import X.C0F98;
import X.C1F8P;
import X.C384760Ew3;
import X.C389380F8j;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManageDetailPageComposeKt$CommonSubscribeManageDetailPage$1$2$1", f = "CommonSubscribeManageDetailPageCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommonSubscribeManageDetailPageComposeKt$CommonSubscribeManageDetailPage$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ ServiceAccount $serviceAccount;
    public final /* synthetic */ Lazy<C0F98> $vm$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribeManageDetailPageComposeKt$CommonSubscribeManageDetailPage$1$2$1(ServiceAccount serviceAccount, Lazy<C0F98> lazy, Continuation<? super CommonSubscribeManageDetailPageComposeKt$CommonSubscribeManageDetailPage$1$2$1> continuation) {
        super(2, continuation);
        this.$serviceAccount = serviceAccount;
        this.$vm$delegate = lazy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribeManageDetailPageComposeKt$CommonSubscribeManageDetailPage$1$2$1(this.$serviceAccount, this.$vm$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0F98 value = this.$vm$delegate.getValue();
            ServiceAccount serviceAccount = this.$serviceAccount;
            String str = serviceAccount.LIZ;
            String str2 = serviceAccount.LIZIZ;
            long jLIZIZ = C1F8P.LIZ().LIZIZ() - value.b.LJ;
            String str3 = value.b.LIZIZ;
            Long lValueOf = Long.valueOf(jLIZIZ);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            C389380F8j.LIZIZ("notice_id", str, linkedHashMap);
            C389380F8j.LIZIZ("notice_name", str2, linkedHashMap);
            C389380F8j.LIZIZ("enter_from", str3, linkedHashMap);
            if (lValueOf != null) {
                C389380F8j.LIZ(Long.valueOf(lValueOf.longValue()), "render_duration", linkedHashMap);
            }
            C389380F8j.LIZIZ("platform", "kmp", linkedHashMap);
            C384760Ew3.LIZIZ.onEvent("notice_msg_setting_show", linkedHashMap);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
