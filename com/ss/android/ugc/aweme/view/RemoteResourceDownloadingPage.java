package com.ss.android.ugc.aweme.view;

import X.C098S;
import X.C1473905j4;
import X.C1G59;
import X.C2268221DjV;
import X.C853520XTn;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage;
import java.lang.reflect.Field;
import kotlin.KotlinNothingValueException;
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
import kotlin.random.Random;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes45.dex */
public final class RemoteResourceDownloadingPage extends BottomSheetDialogFragment {
    public ImageView backBtn;
    public int progress = Random.Default.nextInt(10);
    public TextView progressTv;
    public static final Companion Companion = new Companion();
    public static final MutableSharedFlow<Integer> downloadFlow = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public static final MutableSharedFlow<Unit> canceledEvent = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        try {
            super.dismiss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.rem12", "dis", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LIZJ(ToolsLogBusiness.ComposerScheme.LIZIZ, "EditComposerCompat -> dismiss catch");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        super.onStart();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            C853520XTn.LJFF(dialog.getWindow());
            C853520XTn.LJIIL(window, true);
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle), Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
            Lifecycle lifecycle2 = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
            BuildersKt__Builders_commonKt.launch$default(LifecycleKt.getCoroutineScope(lifecycle2), Dispatchers.getMain().getImmediate(), null, new AnonymousClass2(null), 2, null);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RemoteResourceDownloadingPageKt.LIZ(canceledEvent, Unit.INSTANCE);
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120616);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$onStart$1", f = "RemoteResourceDownloadingPage.kt", i = {}, l = {308}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$onStart$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RemoteResourceDownloadingPage.this.new AnonymousClass1(continuation);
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
                MutableSharedFlow<Integer> mutableSharedFlow = RemoteResourceDownloadingPage.downloadFlow;
                final RemoteResourceDownloadingPage remoteResourceDownloadingPage = RemoteResourceDownloadingPage.this;
                FlowCollector<? super Integer> flowCollector = new FlowCollector() { // from class: X.08wj
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        int iIntValue = ((Number) obj2).intValue();
                        int i2 = iIntValue - 1;
                        RemoteResourceDownloadingPage remoteResourceDownloadingPage2 = remoteResourceDownloadingPage;
                        if (i2 > remoteResourceDownloadingPage2.progress) {
                            remoteResourceDownloadingPage2.progress = i2;
                            TextView textView = remoteResourceDownloadingPage2.progressTv;
                            if (textView != null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1157a7));
                                sb.append(' ');
                                sb.append(i2);
                                sb.append('%');
                                textView.setText(StringBuilderCache.release(sb));
                            }
                        }
                        C761090Tma c761090Tma = C761090Tma.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[initObserver] progress:");
                        sb2.append(iIntValue);
                        c761090Tma.LJIIJ(StringBuilderCache.release(sb2));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$onStart$2", f = "RemoteResourceDownloadingPage.kt", i = {}, l = {321}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage$onStart$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RemoteResourceDownloadingPage.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Boolean boolBoxBoolean;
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
                this.label = 1;
                if (DelayKt.delay(ImSdkSlowDbOpCostLimitSettings.DEFAULT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (RemoteResourceDownloadingPage.this.progress < 99) {
                RemoteResourceDownloadingPageKt.LIZ(RemoteResourceDownloadingPage.canceledEvent, Unit.INSTANCE);
                Dialog dialog = RemoteResourceDownloadingPage.this.getDialog();
                if (dialog != null) {
                    boolBoxBoolean = Boxing.boxBoolean(dialog.isShowing());
                } else {
                    boolBoxBoolean = null;
                }
                if (C098S.LIZIZ(boolBoxBoolean)) {
                    RemoteResourceDownloadingPage.this.dismiss();
                }
            }
            return Unit.INSTANCE;
        }
    }

    private final void initView(View view) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._26e_res_0x7f0abd27);
        ImageView imageView = null;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1157a7));
            sb.append(' ');
            sb.append(this.progress);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        } else {
            textView = null;
        }
        this.progressTv = textView;
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        if (imageView2 != null) {
            C1473905j4.LIZIZ(imageView2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS42S0100000_4(this, 587));
            imageView = imageView2;
        }
        this.backBtn = imageView;
    }

    private final void showAllowingStateLoss(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (fragmentManager.isStateSaved()) {
            showAllowingStateLossUseReflect(fragmentManager, str);
        } else {
            super.show(fragmentManager, str);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(manager, "manager");
        showAllowingStateLoss(manager, str);
    }

    private final void setFieldUseReflect(String str, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        try {
            Field declaredField = DialogFragment.class.getDeclaredField(str);
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(this, obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.v.rem12", "sefieuseref1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void showAllowingStateLossUseReflect(FragmentManager fragmentManager, String str) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        setFieldUseReflect("mDismissed", Boolean.FALSE);
        setFieldUseReflect("mShownByMe", Boolean.TRUE);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(this, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AppCompatDialog appCompatDialog;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null) {
            View viewFindViewById = appCompatDialog.findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                    CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
                    layoutParams2.setBehavior(null);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).height = -1;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
                }
            }
            initView(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1f4d, viewGroup, false);
    }

    /* loaded from: classes2.dex */
    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:29:0x00a0  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x014e  */
        /* JADX WARN: Type inference failed for: r0v19, types: [T, kotlinx.coroutines.Job] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static java.lang.Object LIZ(android.app.Activity r17, com.ss.ugc.aweme.EditorInstance r18, com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat r19, kotlin.coroutines.Continuation r20) {
            /*
                Method dump skipped, instructions count: 418
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.view.RemoteResourceDownloadingPage.Companion.LIZ(android.app.Activity, com.ss.ugc.aweme.EditorInstance, com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }
}
