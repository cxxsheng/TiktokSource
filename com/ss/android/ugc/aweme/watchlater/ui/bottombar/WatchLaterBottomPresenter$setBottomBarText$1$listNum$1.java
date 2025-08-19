package com.ss.android.ugc.aweme.watchlater.ui.bottombar;

import X.C565030Lz8;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterCountResponse;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.ui.bottombar.WatchLaterBottomPresenter$setBottomBarText$1$listNum$1", f = "WatchLaterBottomPresenter.kt", i = {}, l = {157}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterBottomPresenter$setBottomBarText$1$listNum$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public final /* synthetic */ String $previousPage;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterBottomPresenter$setBottomBarText$1$listNum$1(String str, Continuation<? super WatchLaterBottomPresenter$setBottomBarText$1$listNum$1> continuation) {
        super(2, continuation);
        this.$previousPage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterBottomPresenter$setBottomBarText$1$listNum$1(this.$previousPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int count;
        int value;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                String str = this.$previousPage;
                if (Intrinsics.areEqual(str, "watch_later_finished_list")) {
                    value = FilterType.ITEM_FINISH.getValue();
                } else if (Intrinsics.areEqual(str, "watch_later_list")) {
                    value = FilterType.ITEM_UN_FINISH.getValue();
                } else {
                    value = FilterType.ITEM_DURATION.getValue();
                }
                String jSONString = FormatExtensionKtKt.toJSONString(new C565030Lz8(value, 0L));
                WatchLaterApi.LIZ.getClass();
                WatchLaterApi watchLaterApi = WatchLaterApi.Companion.LIZJ;
                this.label = 1;
                obj = watchLaterApi.getWatchLaterCount(jSONString, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            count = ((WatchLaterCountResponse) obj).getCount();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.ui.bo.WatchLaterBottomPresenter$setBottomBarText$1$listNum$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
            count = 0;
        }
        return Boxing.boxInt(count);
    }
}
