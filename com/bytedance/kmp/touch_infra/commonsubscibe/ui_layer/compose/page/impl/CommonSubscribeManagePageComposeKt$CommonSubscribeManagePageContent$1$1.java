package com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl;

import X.C0F99;
import X.C384760Ew3;
import X.C388740F5x;
import X.C389380F8j;
import androidx.compose.foundation.lazy.LazyListState;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.bean.ServiceAccount;
import java.util.ArrayList;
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

@DebugMetadata(c = "com.bytedance.kmp.touch_infra.commonsubscibe.ui_layer.compose.page.impl.CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1", f = "CommonSubscribeManagePageCompose.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ Lazy<C0F99> $vm$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1(LazyListState lazyListState, Lazy<C0F99> lazy, Continuation<? super CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$vm$delegate = lazy;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CommonSubscribeManagePageComposeKt$CommonSubscribeManagePageContent$1$1(this.$listState, this.$vm$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ServiceAccount serviceAccount;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int iLJI = this.$listState.LJI();
            int size = (this.$listState.LJIIIIZZ().LIZ().size() + iLJI) - 1;
            if (iLJI <= size) {
                while (true) {
                    C0F99 value = this.$vm$delegate.getValue();
                    if (iLJI < ((ArrayList) value.i).size()) {
                        C388740F5x c388740F5x = (C388740F5x) ((ArrayList) value.i).get(iLJI);
                        if (!c388740F5x.LJ.LIZIZ() && c388740F5x.LJ.LIZ(false, true) && (serviceAccount = c388740F5x.LIZIZ) != null) {
                            String str = serviceAccount.LIZ;
                            String str2 = serviceAccount.LIZIZ;
                            String strAl1 = value.al1(serviceAccount);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            C389380F8j.LIZIZ("notice_id", str, linkedHashMap);
                            C389380F8j.LIZIZ("notice_name", str2, linkedHashMap);
                            C389380F8j.LIZIZ("notice_status", strAl1, linkedHashMap);
                            C389380F8j.LIZIZ("platform", "kmp", linkedHashMap);
                            C384760Ew3.LIZIZ.onEvent("notice_manage_cell_show", linkedHashMap);
                        }
                    }
                    if (iLJI == size) {
                        break;
                    }
                    iLJI++;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
