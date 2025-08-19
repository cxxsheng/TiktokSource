package com.ss.android.ugc.aweme.privacy.permissions.panel;

import X.C0WTF;
import X.C0WTR;
import X.C1DE0;
import X.C21692119oC;
import X.C2256591DDy;
import X.InterfaceC2256521DDr;
import X.InterfaceC748670TIg;
import X.InterfaceC823830WDi;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionDialogExitWay;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import com.ss.android.ugc.aweme.privacy.snapshot.SnapshotAction;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PermissionDialog extends BottomSheetDialogFragment implements InterfaceC748670TIg, InterfaceC2256521DDr {
    public static final C0WTR Companion = new C0WTR();
    public static long showTime;
    public BottomSheetBehavior<FrameLayout> behavior;
    public boolean callDismiss;
    public View contentView;
    public PermissionPanelParams params;
    public InterfaceC823830WDi permissionPanel;

    @JvmStatic
    public static final InterfaceC748670TIg showPermissionDialog(PermissionPanelParams permissionPanelParams) {
        Companion.getClass();
        return C0WTR.LIZIZ(permissionPanelParams);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        com_ss_android_ugc_aweme_privacy_permissions_panel_PermissionDialog_fork_by_sceneContext_onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    private final void handleBackPressed() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog.handleBackPressed.1

                @DebugMetadata(c = "com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog$handleBackPressed$1$1", f = "PermissionDialog.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
                /* renamed from: com.ss.android.ugc.aweme.privacy.permissions.panel.PermissionDialog$handleBackPressed$1$1, reason: invalid class name and collision with other inner class name */
                public static final class C03431 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    public int label;
                    public final /* synthetic */ PermissionDialog this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03431(PermissionDialog permissionDialog, Continuation<? super C03431> continuation) {
                        super(2, continuation);
                        this.this$0 = permissionDialog;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new C03431(this.this$0, continuation);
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
                            this.label = 1;
                            if (DelayKt.delay(10L, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        InterfaceC823830WDi interfaceC823830WDi = this.this$0.permissionPanel;
                        if (interfaceC823830WDi != null) {
                            interfaceC823830WDi.LIZIZ(PermissionDialogExitWay.BACK_PRESSED);
                        }
                        return Unit.INSTANCE;
                    }
                }

                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    Object obj;
                    Map<String, Object> extraMobMap;
                    PermissionPanelParams permissionPanelParams = PermissionDialog.this.params;
                    if (permissionPanelParams != null && (extraMobMap = permissionPanelParams.getExtraMobMap()) != null) {
                        obj = extraMobMap.get("pageEnterFrom");
                    } else {
                        obj = null;
                    }
                    if (Intrinsics.areEqual(obj, "video_edit_page")) {
                        if (i != 4 || keyEvent.getAction() != 1) {
                            return false;
                        }
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C03431(PermissionDialog.this, null), 2, null);
                        return true;
                    }
                    if (i == 4) {
                        InterfaceC823830WDi interfaceC823830WDi = PermissionDialog.this.permissionPanel;
                        if (interfaceC823830WDi != null) {
                            interfaceC823830WDi.LIZIZ(PermissionDialogExitWay.BACK_PRESSED);
                        }
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onDestroyView();
        }
    }

    public final void dismissSafely() {
        try {
            dismissAllowingStateLoss();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.per9.pa.PermissionDialog", "dissaf1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC2256521DDr
    public boolean isNeedTopBar() {
        Boolean boolIsNeedTopBar;
        PermissionPanelParams permissionPanelParams = this.params;
        if (permissionPanelParams != null && (boolIsNeedTopBar = permissionPanelParams.isNeedTopBar()) != null) {
            return boolIsNeedTopBar.booleanValue();
        }
        return true;
    }

    private final void initPanelContext() {
        C0WTF panelContext;
        C0WTF panelContext2;
        PermissionPanelParams permissionPanelParams = this.params;
        if (permissionPanelParams != null) {
            permissionPanelParams.setInnerLifecycleOwner(this);
        }
        PermissionPanelParams permissionPanelParams2 = this.params;
        if (permissionPanelParams2 != null && (panelContext2 = permissionPanelParams2.getPanelContext()) != null) {
            panelContext2.LIZ = new ALambdaS851S0100000_20(this, 590);
        }
        PermissionPanelParams permissionPanelParams3 = this.params;
        if (permissionPanelParams3 != null && (panelContext = permissionPanelParams3.getPanelContext()) != null) {
            panelContext.LIZJ = new ALambdaS851S0100000_20(this, 591);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
        View viewFindViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = this.contentView;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klx)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.ssz)) != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(R.color.__res_0x7f060123, false, new C1DE0(0.0f, 0.0f, 0.0f, 16.0f), new ALambdaS851S0100000_20(this, 589), false, false, false, false, false, false, 4082);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Window window;
        super.onStop();
        if (!this.callDismiss) {
            try {
                Dialog dialog = getDialog();
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    window.setWindowAnimations(0);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.per9.pa.PermissionDialog", "osto", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onStop();
        }
    }

    private final void initActions() {
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById3 = dialog.findViewById(R.id.ehu)) != null) {
            viewFindViewById3.setBackgroundColor(0);
            BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById3);
            if (bottomSheetBehaviorFrom != null) {
                bottomSheetBehaviorFrom.setState(3);
                bottomSheetBehaviorFrom.setSkipCollapsed(true);
            }
            if (Build.VERSION.SDK_INT >= 28) {
                viewFindViewById3.setAccessibilityPaneTitle(" ");
            }
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (viewFindViewById2 = dialog2.findViewById(R.id.ssz)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS57S0100000_20(this, 142));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null && (viewFindViewById = dialog3.findViewById(R.id.ehu)) != null) {
            BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom2 = BottomSheetBehavior.from(viewFindViewById);
            this.behavior = bottomSheetBehaviorFrom2;
            if (bottomSheetBehaviorFrom2 != null) {
                bottomSheetBehaviorFrom2.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WDh
                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onSlide(View p0, float f) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                    public final void onStateChanged(View p0, int i) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        if (i == 5) {
                            InterfaceC823830WDi interfaceC823830WDi = this.LIZ.permissionPanel;
                            if (interfaceC823830WDi != null) {
                                interfaceC823830WDi.LIZIZ(PermissionDialogExitWay.SLIDE_DOWN);
                            }
                            this.LIZ.dismissSafely();
                        }
                    }
                });
            }
        }
        handleBackPressed();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        final int iIntValue;
        Integer numValueOf;
        super.onStart();
        if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
            PermissionPanelParams permissionPanelParams = this.params;
            if (permissionPanelParams != null && (numValueOf = Integer.valueOf(permissionPanelParams.getBottomWindowAnimRes())) != null && numValueOf.intValue() != -1 && numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                iIntValue = R.style.bottom_dialog_anim;
            }
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0WEL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (window = dialog.getWindow()) != null) {
                            window.setWindowAnimations(iIntValue);
                        }
                    }
                }, 50L);
            }
        }
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onStart();
        }
    }

    @Override // X.InterfaceC2256511DDq
    public int getPadAdaptMaxHeight(AvailableWindowSize currentPageSize) {
        Intrinsics.checkNotNullParameter(currentPageSize, "currentPageSize");
        return UnitUtils.dp2px(2000.0d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onActivityCreated();
        }
        initActions();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String awemeId;
        super.onCreate(bundle);
        setStyle(0, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f1204e0, true));
        C21692119oC c21692119oC = C21692119oC.LIZIZ;
        SnapshotAction snapshotAction = SnapshotAction.PERMISSION_DIALOG;
        PermissionPanelParams permissionPanelParams = this.params;
        if (permissionPanelParams != null) {
            awemeId = permissionPanelParams.getAwemeId();
        } else {
            awemeId = null;
        }
        c21692119oC.LIZ(snapshotAction, awemeId);
        initPanelContext();
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onCreate();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        DialogInterface.OnDismissListener onDismissListener;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        try {
            super.onDismiss(dialog);
            this.callDismiss = true;
            PermissionPanelParams permissionPanelParams = this.params;
            if (permissionPanelParams != null && (onDismissListener = permissionPanelParams.getOnDismissListener()) != null) {
                onDismissListener.onDismiss(dialog);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pri.per9.pa.PermissionDialog", "odis", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onDismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC823830WDi interfaceC823830WDi = this.permissionPanel;
        if (interfaceC823830WDi != null) {
            interfaceC823830WDi.onViewCreated(view);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d29ed, viewGroup, false);
        this.contentView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public void com_ss_android_ugc_aweme_privacy_permissions_panel_PermissionDialog_fork_by_sceneContext_onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (i2 != -1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PublishPermissionDialog: onActivityResult not ok ");
            sb.append(i2);
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        }
    }
}
