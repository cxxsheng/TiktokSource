package com.ss.android.ugc.aweme.face2face.v2.sharevideo;

import X.C2227308hI;
import X.C2256591DDy;
import X.C558800Lp5;
import X.InterfaceC2256481DDn;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel;
import com.ss.android.ugc.aweme.face2face.v2.VideoReceivingState;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareMessageStruct;
import com.ss.android.ugc.aweme.face2face.v2.api.model.InstantShareStatusStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;

/* loaded from: classes6.dex */
public final class F2FReceivingVideoDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C558800Lp5 Companion = new Object() { // from class: X.0Lp5
    };
    public final Lazy accept$delegate;
    public final Lazy reject$delegate;
    public final Lazy shareId$delegate;
    public final Lazy user$delegate;
    public final Lazy vm$delegate;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/v2/sharevideo/F2FReceivingVideoDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "F2FReceivingVideoDialogFragment";
    }

    private final User getUser() {
        return (User) this.user$delegate.getValue();
    }

    public final DuxButton getAccept() {
        return (DuxButton) this.accept$delegate.getValue();
    }

    public final DuxButton getReject() {
        return (DuxButton) this.reject$delegate.getValue();
    }

    public final String getShareId() {
        return (String) this.shareId$delegate.getValue();
    }

    public final F2FUserViewModel getVm() {
        return (F2FUserViewModel) this.vm$delegate.getValue();
    }

    public final void markFine() {
        getVm().el1(getShareId(), true);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, null, null, false, false, false, false, false, false, 3071);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(dialog.findViewById(R.id.ehu))) != null) {
            bottomSheetBehaviorFrom.setHideable(false);
        }
    }

    public final void reject() {
        mobEvent("reject");
        getVm().fl1(getShareId());
    }

    public F2FReceivingVideoDialogFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.shareId$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 254));
        this.user$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 255));
        this.reject$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 253));
        this.accept$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 252));
        this.vm$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS844S0100000_13(this, 256));
    }

    public final void tryToAccept() {
        mobEvent("click");
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f116223), null, null, 0, false, null, false, 252, null);
            return;
        }
        F2FUserViewModel vm = getVm();
        String shareId = getShareId();
        vm.getClass();
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        if (vm.u.get(shareId) == VideoReceivingState.RECEIVING) {
            return;
        }
        getVm().Yk1(getShareId(), new ALambdaS486S0200000_13(context, this, 32));
    }

    public final void vibrate() {
        Vibrator vibrator;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        Object systemService = null;
        if (currentActivity != null) {
            systemService = currentActivity.getSystemService("vibrator");
        }
        if ((systemService instanceof Vibrator) && (vibrator = (Vibrator) systemService) != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                vibrator.vibrate(VibrationEffect.createWaveform(new long[]{0, 100, 60, 50}, new int[]{0, 64, 0, 48}, -1));
            } else {
                vibrator.vibrate(new long[]{0, 100, 60, 50}, -1);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207dd);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        WindowManager.LayoutParams attributes;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Lp4
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return i == 4;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null && (attributes = window.getAttributes()) != null) {
            attributes.windowAnimations = R.style.__res_0x7f1207e0;
        }
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Lp3
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                F2FUserViewModel vm = this.a.getVm();
                String shareId = this.a.getShareId();
                vm.getClass();
                Intrinsics.checkNotNullParameter(shareId, "shareId");
                vm.w.add(shareId);
                this.a.mobEvent("show");
                this.a.vibrate();
            }
        });
        return dialogOnCreateDialog;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FReceivingVideoDialogFragment$onViewCreated$5", f = "F2FReceivingVideoDialogFragment.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FReceivingVideoDialogFragment$onViewCreated$5, reason: invalid class name */
    public static final class AnonymousClass5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass5(Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return F2FReceivingVideoDialogFragment.this.new AnonymousClass5(continuation);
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
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                F2FUserViewModel vm = F2FReceivingVideoDialogFragment.this.getVm();
                final String shareId = F2FReceivingVideoDialogFragment.this.getShareId();
                vm.getClass();
                Intrinsics.checkNotNullParameter(shareId, "shareId");
                final MutableSharedFlow<Map<String, VideoReceivingState>> mutableSharedFlow = vm.x;
                StateFlow stateFlowStateIn = FlowKt.stateIn(new Flow<VideoReceivingState>() { // from class: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1
                    @Override // kotlinx.coroutines.flow.Flow
                    public final Object collect(FlowCollector<? super VideoReceivingState> flowCollector, Continuation continuation) {
                        Object objCollect = mutableSharedFlow.collect(new AnonymousClass2(flowCollector, shareId), continuation);
                        if (objCollect == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objCollect;
                        }
                        return Unit.INSTANCE;
                    }

                    /* renamed from: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements FlowCollector {
                        public final /* synthetic */ FlowCollector a;
                        public final /* synthetic */ String b;

                        @DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1$2", f = "F2FUserViewModel.kt", i = {}, l = {219}, m = "emit", n = {}, s = {})
                        /* renamed from: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends ContinuationImpl {
                            public Object L$0;
                            public int label;
                            public /* synthetic */ Object result;

                            public AnonymousClass1(Continuation continuation) {
                                super(continuation);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                this.result = obj;
                                this.label |= Integer.MIN_VALUE;
                                return AnonymousClass2.this.emit(null, this);
                            }
                        }

                        public AnonymousClass2(FlowCollector flowCollector, String str) {
                            this.a = flowCollector;
                            this.b = str;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX WARN: Removed duplicated region for block: B:19:0x003f  */
                        @Override // kotlinx.coroutines.flow.FlowCollector
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L3f
                                r4 = r7
                                com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1$2$1 r4 = (com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1.AnonymousClass2.AnonymousClass1) r4
                                int r2 = r4.label
                                r1 = -2147483648(0xffffffff80000000, float:-0.0)
                                r0 = r2 & r1
                                if (r0 == 0) goto L3f
                                int r2 = r2 - r1
                                r4.label = r2
                            L12:
                                java.lang.Object r1 = r4.result
                                java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                int r0 = r4.label
                                r2 = 1
                                if (r0 == 0) goto L25
                                if (r0 != r2) goto L45
                                kotlin.ResultKt.throwOnFailure(r1)
                            L22:
                                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                                return r0
                            L25:
                                kotlin.ResultKt.throwOnFailure(r1)
                                kotlinx.coroutines.flow.FlowCollector r1 = r5.a
                                java.util.Map r6 = (java.util.Map) r6
                                java.lang.String r0 = r5.b
                                java.lang.Object r0 = r6.get(r0)
                                if (r0 != 0) goto L36
                                com.ss.android.ugc.aweme.face2face.v2.VideoReceivingState r0 = com.ss.android.ugc.aweme.face2face.v2.VideoReceivingState.SHOWING
                            L36:
                                r4.label = r2
                                java.lang.Object r0 = r1.emit(r0, r4)
                                if (r0 != r3) goto L22
                                return r3
                            L3f:
                                com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1$2$1 r4 = new com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1$2$1
                                r4.<init>(r7)
                                goto L12
                            L45:
                                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                                r1.<init>(r0)
                                throw r1
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.v2.F2FUserViewModel$getVideoReceivingStateFlow$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                        }
                    }
                }, ViewModelKt.getViewModelScope(vm), SharingStarted.Companion.getEagerly(), VideoReceivingState.SHOWING);
                final F2FReceivingVideoDialogFragment f2FReceivingVideoDialogFragment = F2FReceivingVideoDialogFragment.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0Lp6
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int i2 = C558820Lp7.LIZ[((VideoReceivingState) obj2).ordinal()];
                        if (i2 != 1) {
                            if (i2 == 2) {
                                DuxButton accept = f2FReceivingVideoDialogFragment.getAccept();
                                if (accept != null) {
                                    accept.startLoading();
                                }
                                DuxButton accept2 = f2FReceivingVideoDialogFragment.getAccept();
                                if (accept2 != null) {
                                    accept2.setText("接收中");
                                }
                                DuxButton reject = f2FReceivingVideoDialogFragment.getReject();
                                if (reject != null) {
                                    reject.setEnabled(false);
                                }
                            }
                        } else {
                            DuxButton accept3 = f2FReceivingVideoDialogFragment.getAccept();
                            if (accept3 != null) {
                                accept3.endLoading();
                            }
                            DuxButton accept4 = f2FReceivingVideoDialogFragment.getAccept();
                            if (accept4 != null) {
                                accept4.setText("接收");
                            }
                            DuxButton reject2 = f2FReceivingVideoDialogFragment.getReject();
                            if (reject2 != null) {
                                reject2.setEnabled(true);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (stateFlowStateIn.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final void mobEvent(String str) {
        Integer numValueOf;
        String objId;
        InstantShareStatusStruct status;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        User user = getUser();
        String uid = null;
        if (user != null) {
            numValueOf = Integer.valueOf(user.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        F2FUserViewModel vm = getVm();
        String shareId = getShareId();
        vm.getClass();
        Intrinsics.checkNotNullParameter(shareId, "shareId");
        InstantShareMessageStruct instantShareMessageStruct = (InstantShareMessageStruct) ((LinkedHashMap) vm.v).get(shareId);
        if (instantShareMessageStruct == null || (status = instantShareMessageStruct.getStatus()) == null || (objId = status.getObjId()) == null) {
            objId = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", objId);
        User user2 = getUser();
        if (user2 != null) {
            uid = user2.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("from_user_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_video_share_receive", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FReceivingVideoDialogFragment", "com.ss.android.ugc.aweme.face2face.v2.sharevideo.F2FReceivingVideoDialogFragment", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS897S0100000_13(this, 143));
        }
        User user = getUser();
        if (user != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarMedium()));
            lightenImageRequestBuilderLoad.with(getContext());
            lightenImageRequestBuilderLoad.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar));
            lightenImageRequestBuilderLoad.display();
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r_5_res_0x7f0a7879)).setText(UserNameUtils.LIZIZ(user, ""));
        }
        DuxButton accept = getAccept();
        if (accept != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, accept, new ALambdaS897S0100000_13(this, 144));
        }
        DuxButton reject = getReject();
        if (reject != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, reject, new ALambdaS897S0100000_13(this, 145));
        }
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(viewLifecycleOwner), null, null, new AnonymousClass5(null), 3, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b82, viewGroup, false);
    }
}
