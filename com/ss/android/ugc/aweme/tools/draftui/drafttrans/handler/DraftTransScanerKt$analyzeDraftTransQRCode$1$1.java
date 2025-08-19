package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransDialog;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransScanerKt$analyzeDraftTransQRCode$1$1", f = "DraftTransScaner.kt", i = {}, l = {55, 60, 66}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DraftTransScanerKt$analyzeDraftTransQRCode$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ WeakReference<Activity> $activity;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransScanerKt$analyzeDraftTransQRCode$1$1(WeakReference<Activity> weakReference, Continuation<? super DraftTransScanerKt$analyzeDraftTransQRCode$1$1> continuation) {
        super(2, continuation);
        this.$activity = weakReference;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransScanerKt$analyzeDraftTransQRCode$1$1(this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new DraftTransScanerKt$checkForUpdate$2(null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (!((Boolean) obj).booleanValue()) {
            DraftTransManager.LIZIZ().LIZIZ("receiver", "test_version", null);
            Activity activity = this.$activity.get();
            if (activity != null) {
                this.label = 2;
                Object objLJIIIIZZ = DraftTransDialog.LJIIIIZZ(activity, R.string.__res_0x7f11207a, R.string.__res_0x7f112078, R.string.__res_0x7f112028, true, this);
                if (objLJIIIIZZ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objLJIIIIZZ = Unit.INSTANCE;
                }
                if (objLJIIIIZZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            DraftTransManager.LIZIZ().LIZIZ("receiver", "low_version", null);
            Activity activity2 = this.$activity.get();
            if (activity2 != null) {
                this.label = 3;
                if (DraftTransDialog.LJFF(activity2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
