package com.ss.android.ugc.aweme.watchlater.ui.bottombar;

import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.ui.bottombar.WatchLaterBottomPresenter$setBottomBarText$1", f = "WatchLaterBottomPresenter.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class WatchLaterBottomPresenter$setBottomBarText$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $previousPage;
    public final /* synthetic */ DuxTextView $watchLaterBarText;
    public int label;
    public final /* synthetic */ WatchLaterBottomPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterBottomPresenter$setBottomBarText$1(String str, DuxTextView duxTextView, WatchLaterBottomPresenter watchLaterBottomPresenter, Continuation<? super WatchLaterBottomPresenter$setBottomBarText$1> continuation) {
        super(2, continuation);
        this.$previousPage = str;
        this.$watchLaterBarText = duxTextView;
        this.this$0 = watchLaterBottomPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterBottomPresenter$setBottomBarText$1(this.$previousPage, this.$watchLaterBarText, this.this$0, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            WatchLaterBottomPresenter$setBottomBarText$1$listNum$1 watchLaterBottomPresenter$setBottomBarText$1$listNum$1 = new WatchLaterBottomPresenter$setBottomBarText$1$listNum$1(this.$previousPage, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, watchLaterBottomPresenter$setBottomBarText$1$listNum$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        if (Intrinsics.areEqual(this.$previousPage, "watch_later_finished_list")) {
            this.$watchLaterBarText.setText(this.this$0.getView().getResources().getString(R.string.__res_0x7f11b85f, Boxing.boxInt(iIntValue)));
        } else {
            this.$watchLaterBarText.setText(this.this$0.getView().getResources().getString(R.string.__res_0x7f11b85d, Boxing.boxInt(iIntValue)));
        }
        return Unit.INSTANCE;
    }
}
