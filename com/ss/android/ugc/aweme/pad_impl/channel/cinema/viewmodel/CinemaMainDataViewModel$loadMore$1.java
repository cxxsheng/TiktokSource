package com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel;

import X.C09JE;
import android.os.SystemClock;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.cinema.viewmodel.CinemaMainDataViewModel$loadMore$1", f = "CinemaMainDataViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CinemaMainDataViewModel$loadMore$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Boolean, Boolean, Unit> $callback;
    public int label;
    public final /* synthetic */ CinemaMainDataViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CinemaMainDataViewModel$loadMore$1(CinemaMainDataViewModel cinemaMainDataViewModel, Function2<? super Boolean, ? super Boolean, Unit> function2, Continuation<? super CinemaMainDataViewModel$loadMore$1> continuation) {
        super(2, continuation);
        this.this$0 = cinemaMainDataViewModel;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CinemaMainDataViewModel$loadMore$1(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Flow flowLIZ;
        Flow flowLJI;
        Flow flowLJFF;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                CinemaMainDataViewModel cinemaMainDataViewModel = this.this$0;
                cinemaMainDataViewModel.getClass();
                cinemaMainDataViewModel.x = SystemClock.elapsedRealtime();
                C09JE c09je = this.this$0.f11493t;
                if (c09je != null && (flowLIZ = c09je.LIZ(LoadType.LOAD_MORE)) != null && (flowLJI = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(flowLIZ, new ALambdaS477S0200000_4((Function2) this.$callback, (Function2<? super Boolean, ? super Boolean, Unit>) this.this$0, (CinemaMainDataViewModel) 98))) != null && (flowLJFF = com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJFF(flowLJI, new ALambdaS477S0200000_4((Function2) this.$callback, (Function2<? super Boolean, ? super Boolean, Unit>) this.this$0, (CinemaMainDataViewModel) 99))) != null) {
                    FlowKt.launchIn(flowLJFF, ViewModelKt.getViewModelScope(this.this$0));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.cin.vie1.CinemaMainDataViewModel$loadMore$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                DuxToast.showText(this.this$0.getApplication(), R.string.__res_0x7f116609);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
