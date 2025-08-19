package com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity;

import X.C616740O0v;
import androidx.core.view.MotionEventCompat;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LoadMoreFooterPresenter$onBind$2", f = "LoadMoreFooterPresenter.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_11}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LoadMoreFooterPresenter$onBind$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SmartRefreshLayout $refreshView;
    public int label;
    public final /* synthetic */ LoadMoreFooterPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreFooterPresenter$onBind$2(LoadMoreFooterPresenter loadMoreFooterPresenter, SmartRefreshLayout smartRefreshLayout, Continuation<? super LoadMoreFooterPresenter$onBind$2> continuation) {
        super(2, continuation);
        this.this$0 = loadMoreFooterPresenter;
        this.$refreshView = smartRefreshLayout;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadMoreFooterPresenter$onBind$2(this.this$0, this.$refreshView, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LoadMoreFooterPresenter$onBind$2$1", f = "LoadMoreFooterPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LoadMoreFooterPresenter$onBind$2$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C616740O0v $footer;
        public final /* synthetic */ SmartRefreshLayout $refreshView;
        public int label;
        public final /* synthetic */ LoadMoreFooterPresenter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SmartRefreshLayout smartRefreshLayout, C616740O0v c616740O0v, LoadMoreFooterPresenter loadMoreFooterPresenter, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$refreshView = smartRefreshLayout;
            this.$footer = c616740O0v;
            this.this$0 = loadMoreFooterPresenter;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$refreshView, this.$footer, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$refreshView.LJJIII(this.$footer, -2);
                LoadMoreFooterPresenter loadMoreFooterPresenter = this.this$0;
                loadMoreFooterPresenter.g = this.$footer;
                if (Intrinsics.areEqual(loadMoreFooterPresenter.V().T.getValue(), Boxing.boxBoolean(true))) {
                    this.$footer.setEmpty(true);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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
            C616740O0v c616740O0v = new C616740O0v(this.this$0.getQContext().context());
            MainCoroutineDispatcher main = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$refreshView, c616740O0v, this.this$0, null);
            this.label = 1;
            if (BuildersKt.withContext(main, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
