package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import X.C03WC;
import X.C0LXN;
import Y.AConsumerS100S0100000_13;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleItemBean;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS65S0201000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$realDeleteQR$1", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChangeQRStyleFragmentVM$realDeleteQR$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ QRStyleItemBean $bean;
    public int label;
    public final /* synthetic */ ChangeQRStyleFragmentVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeQRStyleFragmentVM$realDeleteQR$1(ChangeQRStyleFragmentVM changeQRStyleFragmentVM, QRStyleItemBean qRStyleItemBean, Continuation<? super ChangeQRStyleFragmentVM$realDeleteQR$1> continuation) {
        super(2, continuation);
        this.this$0 = changeQRStyleFragmentVM;
        this.$bean = qRStyleItemBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChangeQRStyleFragmentVM$realDeleteQR$1(this.this$0, this.$bean, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<QRStyleItemBean> listEmptyList;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C0LXN value = this.this$0.a.getValue();
            if (value == null || (listEmptyList = value.LIZ) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            QRStyleItemBean qRStyleItemBean = this.$bean;
            Iterator<QRStyleItemBean> it = listEmptyList.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (Intrinsics.areEqual(qRStyleItemBean.getCellId(), it.next().getCellId())) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realDeleteQR ");
            sb.append(this.$bean.getStyleModel().getId());
            RelationLog.i("qr_log", StringBuilderCache.release(sb));
            C03WC.LIZ(QRStyleManager.LIZIZ(this.$bean.getStyleModel()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS65S0201000_13(i, (int) listEmptyList, (List<QRStyleItemBean>) this.this$0, (ChangeQRStyleFragmentVM) 4), 96), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(532), 96)), this.this$0.g);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
