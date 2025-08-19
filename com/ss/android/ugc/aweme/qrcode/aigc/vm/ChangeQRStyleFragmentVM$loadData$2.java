package com.ss.android.ugc.aweme.qrcode.aigc.vm;

import X.C0LXM;
import X.C0LXP;
import X.C20668415nT;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.data.GetQRStyleListResponse;
import com.ss.android.ugc.aweme.qrcode.data.QRNetApi;
import com.ss.android.ugc.aweme.qrcode.data.QrNetRepo;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.qrcode.aigc.vm.ChangeQRStyleFragmentVM$loadData$2", f = "ChangeQRStyleFragmentVM.kt", i = {}, l = {131}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ChangeQRStyleFragmentVM$loadData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends C0LXM>>, Object> {
    public final /* synthetic */ String $scene;
    public Object L$0;
    public int label;
    public final /* synthetic */ ChangeQRStyleFragmentVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChangeQRStyleFragmentVM$loadData$2(String str, ChangeQRStyleFragmentVM changeQRStyleFragmentVM, Continuation<? super ChangeQRStyleFragmentVM$loadData$2> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.this$0 = changeQRStyleFragmentVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ChangeQRStyleFragmentVM$loadData$2(this.$scene, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends C0LXM>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<C0LXM>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<C0LXM>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object obj2;
        Object objCreateFailure2;
        ChangeQRStyleFragmentVM changeQRStyleFragmentVM;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    changeQRStyleFragmentVM = (ChangeQRStyleFragmentVM) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                String str = this.$scene;
                changeQRStyleFragmentVM = this.this$0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("qr style page loadData, ");
                sb.append(str);
                RelationLog.i("qr_log", StringBuilderCache.release(sb));
                QrNetRepo qrNetRepo = QrNetRepo.LIZ;
                String strLIZ = C20668415nT.LIZ();
                this.L$0 = changeQRStyleFragmentVM;
                this.label = 1;
                qrNetRepo.getClass();
                obj = ((QRNetApi) QrNetRepo.LIZIZ.getValue()).getAigcCodeList(strLIZ, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            GetQRStyleListResponse getQRStyleListResponse = (GetQRStyleListResponse) obj;
            objCreateFailure = TuplesKt.to(getQRStyleListResponse, changeQRStyleFragmentVM.cl1(getQRStyleListResponse));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.aig.vm.ChangeQRStyleFragmentVM$loadData$2", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strLIZ2 = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = null;
        } else {
            obj2 = objCreateFailure;
        }
        Pair pair = (Pair) obj2;
        if (Result.m1873isSuccessimpl(objCreateFailure) && pair != null) {
            objCreateFailure2 = new C0LXM((List) pair.getSecond(), (GetQRStyleListResponse) pair.getFirst());
            RelationLog.i("qr_log", "qr style page loadData, success");
            Result.m1866constructorimpl(objCreateFailure2);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("qr style page loadData, error, ");
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                strLIZ2 = C0LXP.LIZ(thM1869exceptionOrNullimpl);
            }
            sb2.append(strLIZ2);
            RelationLog.i("qr_log", StringBuilderCache.release(sb2));
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl2 == null) {
                thM1869exceptionOrNullimpl2 = new RuntimeException();
            }
            objCreateFailure2 = ResultKt.createFailure(thM1869exceptionOrNullimpl2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        return Result.m1865boximpl(objCreateFailure2);
    }
}
