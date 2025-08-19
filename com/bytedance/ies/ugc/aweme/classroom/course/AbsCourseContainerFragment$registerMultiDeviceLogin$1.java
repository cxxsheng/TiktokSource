package com.bytedance.ies.ugc.aweme.classroom.course;

import X.C2333308yO;
import X.C842180Wu5;
import X.InterfaceC843780Wwf;
import Y.ACListenerS535S0100000_6;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.classroom.classroom_base.router.model.AbsLessonRouterParam;
import com.bytedance.classroom.classroom_base.tools.MultiDeviceLoginBroadcast;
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
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$registerMultiDeviceLogin$1", f = "AbsCourseContainerFragment.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class AbsCourseContainerFragment$registerMultiDeviceLogin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $ownerActivity;
    public int label;
    public final /* synthetic */ AbsCourseContainerFragment<AbsLessonRouterParam> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbsCourseContainerFragment$registerMultiDeviceLogin$1(FragmentActivity fragmentActivity, AbsCourseContainerFragment<AbsLessonRouterParam> absCourseContainerFragment, Continuation<? super AbsCourseContainerFragment$registerMultiDeviceLogin$1> continuation) {
        super(2, continuation);
        this.$ownerActivity = fragmentActivity;
        this.this$0 = absCourseContainerFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AbsCourseContainerFragment$registerMultiDeviceLogin$1(this.$ownerActivity, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$registerMultiDeviceLogin$1$1", f = "AbsCourseContainerFragment.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$registerMultiDeviceLogin$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ FragmentActivity $ownerActivity;
        public int label;
        public final /* synthetic */ AbsCourseContainerFragment<AbsLessonRouterParam> this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FragmentActivity fragmentActivity, AbsCourseContainerFragment<AbsLessonRouterParam> absCourseContainerFragment, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$ownerActivity = fragmentActivity;
            this.this$0 = absCourseContainerFragment;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$ownerActivity, this.this$0, continuation);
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
                MultiDeviceLoginBroadcast multiDeviceLoginBroadcast = MultiDeviceLoginBroadcast.LIZ;
                C00871 c00871 = new C00871(this.$ownerActivity, this.this$0, null);
                this.label = 1;
                if (multiDeviceLoginBroadcast.LIZ(c00871, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$registerMultiDeviceLogin$1$1$1", f = "AbsCourseContainerFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.ies.ugc.aweme.classroom.course.AbsCourseContainerFragment$registerMultiDeviceLogin$1$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes14.dex */
        public static final class C00871 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
            public final /* synthetic */ FragmentActivity $ownerActivity;
            public int label;
            public final /* synthetic */ AbsCourseContainerFragment<AbsLessonRouterParam> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00871(FragmentActivity fragmentActivity, AbsCourseContainerFragment<AbsLessonRouterParam> absCourseContainerFragment, Continuation<? super C00871> continuation) {
                super(2, continuation);
                this.$ownerActivity = fragmentActivity;
                this.this$0 = absCourseContainerFragment;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00871(this.$ownerActivity, this.this$0, continuation);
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
                AbstractDialog abstractDialog;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    if (!this.$ownerActivity.isDestroyed() && !this.$ownerActivity.isFinishing() && ((abstractDialog = this.this$0.f7603m) == null || !abstractDialog.isShowing())) {
                        AbstractDialog abstractDialog2 = this.this$0.l;
                        if (abstractDialog2 == null || !abstractDialog2.isShowing()) {
                            AbsCourseContainerFragment<AbsLessonRouterParam> absCourseContainerFragment = this.this$0;
                            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(this.$ownerActivity);
                            duxAlertDialogBuilder.title(R.string.__res_0x7f11143b);
                            duxAlertDialogBuilder.verticalButton();
                            DuxAlertDialogBuilder.positiveButton$default(duxAlertDialogBuilder, R.string.__res_0x7f11143a, new ACListenerS535S0100000_6(this.$ownerActivity, 80), (ButtonStyleController.TextColorType) null, 4, (Object) null);
                            duxAlertDialogBuilder.cancelable(false);
                            absCourseContainerFragment.l = duxAlertDialogBuilder.build();
                            AbstractDialog abstractDialog3 = this.this$0.l;
                            if (abstractDialog3 != null) {
                                abstractDialog3.setCanceledOnTouchOutside(false);
                            }
                        }
                        AbstractDialog abstractDialog4 = this.this$0.l;
                        if (abstractDialog4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(abstractDialog4);
                        }
                        InterfaceC843780Wwf interfaceC843780WwfLIZ = C842180Wu5.LIZ(this.this$0);
                        if (interfaceC843780WwfLIZ != null) {
                            interfaceC843780WwfLIZ.pause(true);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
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
            FragmentActivity fragmentActivity = this.$ownerActivity;
            Lifecycle.State state = Lifecycle.State.CREATED;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(fragmentActivity, this.this$0, null);
            this.label = 1;
            if (C2333308yO.LIZ(fragmentActivity, state, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
