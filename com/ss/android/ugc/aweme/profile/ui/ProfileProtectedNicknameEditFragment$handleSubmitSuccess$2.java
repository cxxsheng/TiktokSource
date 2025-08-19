package com.ss.android.ugc.aweme.profile.ui;

import X.C2283181EIf;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.profile.UserResponse;
import com.ss.android.ugc.aweme.profile.model.ToastBackInfo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.ui.ProfileProtectedNicknameEditFragment$handleSubmitSuccess$2", f = "ProfileProtectedNicknameEditFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class ProfileProtectedNicknameEditFragment$handleSubmitSuccess$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $protectedName;
    public final /* synthetic */ UserResponse $response;
    public int label;
    public final /* synthetic */ C2283181EIf this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileProtectedNicknameEditFragment$handleSubmitSuccess$2(UserResponse userResponse, C2283181EIf c2283181EIf, String str, Continuation<? super ProfileProtectedNicknameEditFragment$handleSubmitSuccess$2> continuation) {
        super(2, continuation);
        this.$response = userResponse;
        this.this$0 = c2283181EIf;
        this.$protectedName = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProfileProtectedNicknameEditFragment$handleSubmitSuccess$2(this.$response, this.this$0, this.$protectedName, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZJ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ToastBackInfo toastBackInfo = this.$response.getToastBackInfo();
            if (toastBackInfo != null && (strLIZJ = toastBackInfo.LIZJ()) != null) {
                DuxToast.showText(this.this$0.requireContext(), strLIZJ);
            }
            ToastBackInfo toastBackInfo2 = this.$response.getToastBackInfo();
            if (toastBackInfo2 != null && toastBackInfo2.LIZ()) {
                FragmentActivity activity = this.this$0.getActivity();
                if (activity != null) {
                    Intent intent = new Intent();
                    C2283181EIf c2283181EIf = this.this$0;
                    String str = this.$protectedName;
                    DuxCheckBox duxCheckBox = c2283181EIf.e;
                    if (duxCheckBox != null && duxCheckBox.isChecked()) {
                        intent.putExtra("updated_nick_name", str);
                    }
                    intent.putExtra("is_protected_name_modify_success", true);
                    activity.setResult(-1, intent);
                }
                FragmentActivity activity2 = this.this$0.getActivity();
                if (activity2 != null) {
                    activity2.finish();
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
