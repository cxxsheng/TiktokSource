package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import X.C0LXM;
import X.C0LXN;
import X.C0LXO;
import X.C0LXR;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.data.QrNetRepo;
import com.ss.android.ugc.aweme.qrcode.userqr.vm.QRStyleManager;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.subjects.PublishSubject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$refreshWhenBack$1", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {151, 154}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChangeQRStyleFragmentVM$refreshWhenBack$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ChangeQRStyleFragmentVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeQRStyleFragmentVM$refreshWhenBack$1(ChangeQRStyleFragmentVM changeQRStyleFragmentVM, Continuation<? super ChangeQRStyleFragmentVM$refreshWhenBack$1> continuation) {
        super(2, continuation);
        this.this$0 = changeQRStyleFragmentVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChangeQRStyleFragmentVM$refreshWhenBack$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objBl1;
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objBl1 = ((Result) obj).m1875unboximpl();
        } else {
            ResultKt.throwOnFailure(obj);
            ChangeQRStyleFragmentVM changeQRStyleFragmentVM = this.this$0;
            this.label = 1;
            objBl1 = changeQRStyleFragmentVM.bl1("create_back", this);
            if (objBl1 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (Result.m1872isFailureimpl(objBl1)) {
            obj2 = null;
        } else {
            obj2 = objBl1;
        }
        C0LXM c0lxm = (C0LXM) obj2;
        if (Result.m1873isSuccessimpl(objBl1) && c0lxm != null) {
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, c0lxm, null);
            this.label = 2;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$refreshWhenBack$1$1", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$refreshWhenBack$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C0LXM $newData;
        public int label;
        public final /* synthetic */ ChangeQRStyleFragmentVM this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ChangeQRStyleFragmentVM changeQRStyleFragmentVM, C0LXM c0lxm, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = changeQRStyleFragmentVM;
            this.$newData = c0lxm;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$newData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String id;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                ChangeQRStyleFragmentVM changeQRStyleFragmentVM = this.this$0;
                C0LXM c0lxm = this.$newData;
                c0lxm.getClass();
                changeQRStyleFragmentVM.dl1(new C0LXN(c0lxm.LIZ));
                QRStyleModel qRStyleModelLIZ = this.$newData.LIZ();
                if (qRStyleModelLIZ != null) {
                    ChangeQRStyleFragmentVM changeQRStyleFragmentVM2 = this.this$0;
                    C0LXM c0lxm2 = this.$newData;
                    if (qRStyleModelLIZ.isAigc()) {
                        QRStyleModel qRStyleModel = changeQRStyleFragmentVM2.d;
                        if (qRStyleModel != null) {
                            id = qRStyleModel.getId();
                        } else {
                            id = null;
                        }
                        if (!Intrinsics.areEqual(id, qRStyleModelLIZ.getId())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("notify qr change when back from camera, ");
                            sb.append(qRStyleModelLIZ.getId());
                            RelationLog.i("qr_log", StringBuilderCache.release(sb));
                            QrNetRepo qrNetRepo = QrNetRepo.LIZ;
                            GetQRStyleListResponse getQRStyleListResponse = c0lxm2.LIZIZ;
                            qrNetRepo.getClass();
                            QRStyleManager.LJI(QrNetRepo.LIZIZ(getQRStyleListResponse));
                            PublishSubject<C0LXR> publishSubject = C0LXO.LIZ;
                            C0LXO.LIZ.onNext(new C0LXR(qRStyleModelLIZ, "camera_create_qr"));
                            changeQRStyleFragmentVM2.d = qRStyleModelLIZ;
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
