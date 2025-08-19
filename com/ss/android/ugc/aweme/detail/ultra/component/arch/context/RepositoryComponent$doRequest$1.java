package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import X.AbstractC546470LOo;
import X.C546490LOq;
import X.C546520LOt;
import X.C546670LPi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.detail.ultra.context.DataChangeReason;
import com.ss.android.ugc.aweme.detail.ultra.context.LoadingState;
import com.ss.android.ugc.aweme.detail.ultra.context.RequestType;
import com.ss.android.ugc.aweme.detail.ultra.context.TriggerMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent$doRequest$1", f = "RepositoryComponent.kt", i = {}, l = {159, 167, 171, 175}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class RepositoryComponent$doRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $extraParam;
    public final /* synthetic */ RequestType $requestType;
    public int label;
    public final /* synthetic */ RepositoryComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepositoryComponent$doRequest$1(RequestType requestType, RepositoryComponent repositoryComponent, Map<String, ? extends Object> map, Continuation<? super RepositoryComponent$doRequest$1> continuation) {
        super(2, continuation);
        this.$requestType = requestType;
        this.this$0 = repositoryComponent;
        this.$extraParam = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RepositoryComponent$doRequest$1(this.$requestType, this.this$0, this.$extraParam, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LoadMoreFrameLayout loadMoreFrameLayoutLJJ;
        boolean z;
        Object objEmit;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.d.setValue(LoadingState.IDLE);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.$requestType == RequestType.LOAD_MORE && (loadMoreFrameLayoutLJJ = this.this$0.LJIILL().kV().LJJ()) != null) {
                loadMoreFrameLayoutLJJ.LJIIIIZZ();
            }
            AbstractC546470LOo abstractC546470LOo = this.this$0.b;
            if (abstractC546470LOo == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataSource");
                abstractC546470LOo = null;
            }
            RequestType requestType = this.$requestType;
            this.label = 1;
            obj = abstractC546470LOo.LJIJJ(requestType, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        List<? extends Aweme> list = (List) obj;
        if (this.$extraParam.get("trigger_method") != null && this.$extraParam.get("trigger_method") == TriggerMethod.AUTO) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is Prelaod ");
        sb.append(z);
        sb.append(" request Finished result size  = ");
        sb.append(list.size());
        C546670LPi.LIZ("Repository", StringBuilderCache.release(sb));
        int i2 = C546520LOt.LIZ[this.$requestType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    RepositoryComponent repositoryComponent = this.this$0;
                    this.label = 4;
                    List<Aweme> listLJIJJ = repositoryComponent.LJIJJ(list);
                    if (((ArrayList) listLJIJJ).isEmpty()) {
                        repositoryComponent.LJIILL().M70(new C546490LOq(RequestType.LOAD_LATEST), IDispatcher.EventType.NONE);
                    }
                    List listPlus = CollectionsKt___CollectionsKt.plus((Collection) listLJIJJ, (Iterable) CollectionsKt___CollectionsKt.toMutableList((Collection) repositoryComponent.LJIJJLI()));
                    if (z) {
                        objEmit = repositoryComponent.c.emit(new Pair<>(listPlus, DataChangeReason.LOAD_LATEST_AUTO), this);
                        if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objEmit = Unit.INSTANCE;
                        }
                    } else {
                        objEmit = repositoryComponent.c.emit(new Pair<>(listPlus, DataChangeReason.LOAD_LATEST_MANUAL), this);
                        if (objEmit != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            objEmit = Unit.INSTANCE;
                        }
                    }
                    if (objEmit == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                RepositoryComponent repositoryComponent2 = this.this$0;
                this.label = 3;
                if (repositoryComponent2.LJJII(list, z, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            RepositoryComponent repositoryComponent3 = this.this$0;
            this.label = 2;
            List<Aweme> listLJIJJ2 = repositoryComponent3.LJIJJ(list);
            if (list.isEmpty()) {
                repositoryComponent3.LJIILL().M70(new C546490LOq(RequestType.REFRESH), IDispatcher.EventType.NONE);
            }
            Object objEmit2 = repositoryComponent3.c.emit(new Pair<>(listLJIJJ2, DataChangeReason.REFRESH), this);
            if (objEmit2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objEmit2 = Unit.INSTANCE;
            }
            if (objEmit2 == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.this$0.d.setValue(LoadingState.IDLE);
        return Unit.INSTANCE;
    }
}
