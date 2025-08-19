package com.ss.android.ugc.aweme.closefriends.moment.dialog;

import X.AbstractC19824012aZ;
import X.C03L4;
import X.C112J;
import X.C1401290mSa;
import X.C1402430mUQ;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS487S0000000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class MomentTransBrowseGuideTask extends AbstractC19824012aZ<DialogFragment> {
    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.LJ() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1401290mSa.LIZ();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentTransBrowseGuideTask$runAsyncTask$1", f = "MomentTransBrowseGuideRegistry.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentTransBrowseGuideTask$runAsyncTask$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Fragment $fragment;
        public final /* synthetic */ MomentTransBrowseGuideVM $vm;
        public int label;
        public final /* synthetic */ MomentTransBrowseGuideTask this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MomentTransBrowseGuideVM momentTransBrowseGuideVM, Fragment fragment, MomentTransBrowseGuideTask momentTransBrowseGuideTask, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$vm = momentTransBrowseGuideVM;
            this.$fragment = fragment;
            this.this$0 = momentTransBrowseGuideTask;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$vm, this.$fragment, this.this$0, continuation);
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
                ((LiveData) this.$vm.a.getValue()).observe(this.$fragment, new C03L4(new ALambdaS893S0100000_9(this.this$0, 126)));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragmentLJ = context.LJ();
        if (fragmentLJ != null && (aweme = (Aweme) PopViewManager.LIZLLL("MomentTransBrowseGuideRegistry")) != null) {
            Context context2 = fragmentLJ.getContext();
            C1402430mUQ c1402430mUQ = new C1402430mUQ();
            c1402430mUQ.LIZ = aweme;
            return C1401290mSa.LIZIZ(context2, c1402430mUQ, -1L, AFLambdaS487S0000000_29.get$arr$(1));
        }
        return null;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragmentLJ = context.LJ();
        if (fragmentLJ == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass1((MomentTransBrowseGuideVM) ViewModelProviders.of(fragmentLJ).get(MomentTransBrowseGuideVM.class), fragmentLJ, this, null), 2, null);
    }
}
