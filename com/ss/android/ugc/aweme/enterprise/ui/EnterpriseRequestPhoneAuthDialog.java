package com.ss.android.ugc.aweme.enterprise.ui;

import X.C1271104rS;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* loaded from: classes23.dex */
public final class EnterpriseRequestPhoneAuthDialog extends DialogFragment {
    public static final C1271104rS Companion = new Object() { // from class: X.04rS
    };
    public Function1<? super String, Unit> getPhoneNumberCallback;
    public View rootView;
    public final Lazy enterpriseUIScope$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(304));
    public final Lazy enterpriseNetworkService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(113));
    public final Lazy requestPhoneNumberTv$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 219));
    public final Lazy requestRefuseButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 220));
    public final Lazy requestAllowButton$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 218));
    public final Lazy requestUseOtherPhoneNumber$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 221));

    private final CoroutineScope getEnterpriseUIScope() {
        return (CoroutineScope) this.enterpriseUIScope$delegate.getValue();
    }

    private final DmtButton getRequestAllowButton() {
        return (DmtButton) this.requestAllowButton$delegate.getValue();
    }

    private final DmtButton getRequestRefuseButton() {
        return (DmtButton) this.requestRefuseButton$delegate.getValue();
    }

    private final LinearLayout getRequestUseOtherPhoneNumber() {
        return (LinearLayout) this.requestUseOtherPhoneNumber$delegate.getValue();
    }

    public final EnterpriseRequestPhoneApi getEnterpriseNetworkService() {
        return (EnterpriseRequestPhoneApi) this.enterpriseNetworkService$delegate.getValue();
    }

    public final TextView getRequestPhoneNumberTv() {
        return (TextView) this.requestPhoneNumberTv$delegate.getValue();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12076f);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneAuthDialog$onViewCreated$1", f = "EnterpriseRequestPhoneAuthDialog.kt", i = {}, l = {GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneAuthDialog$onViewCreated$1, reason: invalid class name */
    /* loaded from: classes45.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Ref.ObjectRef<String> $phoneNumber;
        public Object L$0;
        public int label;
        public final /* synthetic */ EnterpriseRequestPhoneAuthDialog this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Ref.ObjectRef<String> objectRef, EnterpriseRequestPhoneAuthDialog enterpriseRequestPhoneAuthDialog, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$phoneNumber = objectRef;
            this.this$0 = enterpriseRequestPhoneAuthDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$phoneNumber, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneAuthDialog$onViewCreated$1$1", f = "EnterpriseRequestPhoneAuthDialog.kt", i = {}, l = {61}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.enterprise.ui.EnterpriseRequestPhoneAuthDialog$onViewCreated$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C02391 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
            public int label;
            public final /* synthetic */ EnterpriseRequestPhoneAuthDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02391(EnterpriseRequestPhoneAuthDialog enterpriseRequestPhoneAuthDialog, Continuation<? super C02391> continuation) {
                super(2, continuation);
                this.this$0 = enterpriseRequestPhoneAuthDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C02391(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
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
                        Deferred<PhoneNumberResponse> userPhoneNumberAsync = this.this$0.getEnterpriseNetworkService().getUserPhoneNumberAsync();
                        this.label = 1;
                        obj = userPhoneNumberAsync.await(this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return ((PhoneNumberResponse) obj).getMobile();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ui.EnterpriseRequestPhoneAuthDialog$onViewCreated$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                    return "";
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.ObjectRef<String> objectRef;
            T t2;
            String string;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    objectRef = (Ref.ObjectRef) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    t2 = obj;
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                objectRef = this.$phoneNumber;
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                C02391 c02391 = new C02391(this.this$0, null);
                this.L$0 = objectRef;
                this.label = 1;
                Object objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, c02391, this);
                t2 = objWithContext;
                if (objWithContext == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objectRef.element = t2;
            TextView requestPhoneNumberTv = this.this$0.getRequestPhoneNumberTv();
            if (requestPhoneNumberTv != null) {
                if (this.$phoneNumber.element.length() == 11) {
                    string = StringsKt__StringsKt.replaceRange((CharSequence) this.$phoneNumber.element, 3, 7, (CharSequence) "****").toString();
                } else {
                    string = this.$phoneNumber.element;
                }
                requestPhoneNumberTv.setText(string);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        BuildersKt__Builders_commonKt.launch$default(getEnterpriseUIScope(), null, null, new AnonymousClass1(objectRef, this, null), 3, null);
        DmtButton requestRefuseButton = getRequestRefuseButton();
        if (requestRefuseButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(requestRefuseButton, new ACListenerS40S0100000_2(this, 1988));
        }
        DmtButton requestAllowButton = getRequestAllowButton();
        if (requestAllowButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(requestAllowButton, new ACListenerS16S0200000_2(this, objectRef, 469));
        }
        LinearLayout requestUseOtherPhoneNumber = getRequestUseOtherPhoneNumber();
        if (requestUseOtherPhoneNumber != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(requestUseOtherPhoneNumber, new ACListenerS40S0100000_2(this, 1989));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fc1, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
