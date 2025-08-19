package com.ss.android.ugc.aweme.watchlater.fragment;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Collection;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1", f = "WatchLaterPlayPanelFragment.kt", i = {}, l = {BuildConfig.VERSION_CODE}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<Aweme>>, Object> {
    public int label;
    public final /* synthetic */ WatchLaterPlayPanelFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1(WatchLaterPlayPanelFragment watchLaterPlayPanelFragment, Continuation<? super WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1> continuation) {
        super(2, continuation);
        this.this$0 = watchLaterPlayPanelFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WatchLaterPlayPanelFragment$doLoadMoreUpwards$1$awemeList$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<Aweme>> continuation) {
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
            WatchLaterDataFlow watchLaterDataFlow = this.this$0.getWatchLaterDataFlow();
            if (watchLaterDataFlow == null) {
                return null;
            }
            this.label = 1;
            obj = watchLaterDataFlow.el1(null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List list = (List) obj;
        if (list == null) {
            return null;
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) list);
    }
}
