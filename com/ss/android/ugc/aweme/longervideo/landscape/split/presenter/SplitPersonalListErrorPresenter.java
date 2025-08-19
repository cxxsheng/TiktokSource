package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.ies.ugc.aha.util.coroutines.CoroutinesUitlsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class SplitPersonalListErrorPresenter extends QPresenter {
    public final Fragment a;
    public final Lazy b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
    }

    public SplitPersonalListErrorPresenter(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 443));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        if ((qModel instanceof LandscapeFeedItem) && qModel != null) {
            CoroutinesUitlsKt.LIZIZ(FlowKt.onEach(((LandscapeActivityVM) this.b.getValue()).x, new AnonymousClass1(null)), LifecycleOwnerKt.getLifecycleScope(this.a));
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitPersonalListErrorPresenter$onBind$1", f = "SplitPersonalListErrorPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitPersonalListErrorPresenter$onBind$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
        public /* synthetic */ boolean Z$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = SplitPersonalListErrorPresenter.this.new AnonymousClass1(continuation);
            anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
            return invoke(bool.booleanValue(), continuation);
        }

        public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            View view;
            View view2;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                Object parent = null;
                if (this.Z$0) {
                    View view3 = SplitPersonalListErrorPresenter.this.getView();
                    if ((view3 instanceof ConstraintLayout) && view3 != null) {
                        parent = view3.getParent();
                    }
                    if ((parent instanceof FrameLayout) && (view2 = (View) parent) != null) {
                        view2.setVisibility(0);
                    }
                } else {
                    View view4 = SplitPersonalListErrorPresenter.this.getView();
                    if ((view4 instanceof ConstraintLayout) && view4 != null) {
                        parent = view4.getParent();
                    }
                    if ((parent instanceof FrameLayout) && (view = (View) parent) != null) {
                        view.setVisibility(8);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
