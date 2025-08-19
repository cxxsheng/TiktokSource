package com.ss.android.ugc.aweme.profile.ui;

import androidx.fragment.app.FragmentTransaction;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.uikit.base.AbsFragment;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.ProfileProtectedNicknameEditActivity$fetchData$1$1$1", f = "ProfileProtectedNicknameEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ProfileProtectedNicknameEditActivity$fetchData$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {
    public final /* synthetic */ AbsFragment $contentFragment;
    public final /* synthetic */ String $title;
    public int label;
    public final /* synthetic */ ProfileProtectedNicknameEditActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileProtectedNicknameEditActivity$fetchData$1$1$1(ProfileProtectedNicknameEditActivity profileProtectedNicknameEditActivity, String str, AbsFragment absFragment, Continuation<? super ProfileProtectedNicknameEditActivity$fetchData$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = profileProtectedNicknameEditActivity;
        this.$title = str;
        this.$contentFragment = absFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileProtectedNicknameEditActivity$fetchData$1$1$1(this.this$0, this.$title, this.$contentFragment, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Integer> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DuxNormalTitleBar duxNormalTitleBar = this.this$0.a;
            if (duxNormalTitleBar != null) {
                duxNormalTitleBar.setTitle(this.$title);
            }
            DuxVacantView duxVacantView = this.this$0.b;
            if (duxVacantView != null) {
                ViewExtensionsKt.makeGone(duxVacantView);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = this.this$0.getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.hkp, this.$contentFragment);
            return Boxing.boxInt(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
