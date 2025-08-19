package com.bytedance.ies.ugc.aweme.classroom.course;

import X.C844120WxD;
import Y.ACListenerS547S0100000_20;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.router.model.AbsLessonRouterParam;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$listenUserBanState$1$2", f = "AbsCourseContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class AbsCourseContainerFragment$listenUserBanState$1$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ AbsCourseContainerFragment<AbsLessonRouterParam> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCourseContainerFragment$listenUserBanState$1$2(AbsCourseContainerFragment<AbsLessonRouterParam> absCourseContainerFragment, Continuation<? super AbsCourseContainerFragment$listenUserBanState$1$2> continuation) {
        super(2, continuation);
        this.this$0 = absCourseContainerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AbsCourseContainerFragment$listenUserBanState$1$2 absCourseContainerFragment$listenUserBanState$1$2 = new AbsCourseContainerFragment$listenUserBanState$1$2(this.this$0, continuation);
        absCourseContainerFragment$listenUserBanState$1$2.Z$0 = ((Boolean) obj).booleanValue();
        return absCourseContainerFragment$listenUserBanState$1$2;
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
        FragmentActivity activity;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (!this.Z$0) {
                return Unit.INSTANCE;
            }
            FragmentActivity activity2 = this.this$0.getActivity();
            if ((activity2 != null && activity2.isDestroyed()) || ((activity = this.this$0.getActivity()) != null && activity.isFinishing())) {
                return Unit.INSTANCE;
            }
            AbsCourseContainerFragment<AbsLessonRouterParam> absCourseContainerFragment = this.this$0;
            if (absCourseContainerFragment.f7603m == null) {
                Context context = absCourseContainerFragment.getContext();
                if (context == null) {
                    return Unit.INSTANCE;
                }
                DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
                duxAlertDialogBuilder.title(R.string.__res_0x7f11145a);
                duxAlertDialogBuilder.message(R.string.__res_0x7f111459);
                DuxAlertDialogBuilder.negativeButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111406, new ACListenerS547S0100000_20(this.this$0, 4), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f111458, new ACListenerS547S0100000_20(this.this$0, 5), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                duxAlertDialogBuilder.autoDismiss(false);
                duxAlertDialogBuilder.cancelable(false);
                absCourseContainerFragment.f7603m = duxAlertDialogBuilder.build();
            }
            AbstractDialog abstractDialog = this.this$0.f7603m;
            if (abstractDialog != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialog);
            }
            C844120WxD.LJII("show", null, this.this$0.getRootViewModel().Zk1());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
