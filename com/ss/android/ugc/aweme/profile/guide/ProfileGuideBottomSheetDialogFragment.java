package com.ss.android.ugc.aweme.profile.guide;

import X.C19402010oh;
import X.C2256591DDy;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public abstract class ProfileGuideBottomSheetDialogFragment extends BottomSheetDialogFragment implements InterfaceC2256481DDn, SceneInterface {
    public static final C19402010oh Companion = new Object() { // from class: X.10oh
    };
    public boolean canDrag = true;
    public QuitToastType currentQuitType = QuitToastType.CANCEL_TYPE;
    public boolean isViewValid;
    public BottomSheetBehavior<View> mBottomSheetBehavior;
    public boolean mCallCancel;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public abstract String getEventName();

    public String getFlowType() {
        return "";
    }

    public abstract int getPeekHeight();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/guide/ProfileGuideBottomSheetDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileGuideBottomSheetDialogFragment";
    }

    public boolean needAnimator() {
        return true;
    }

    public final boolean getCanDrag() {
        return this.canDrag;
    }

    public final QuitToastType getCurrentQuitType() {
        return this.currentQuitType;
    }

    public final boolean isViewValid() {
        return this.isViewValid;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        dismiss(true);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.isViewValid = false;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class QuitToastType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ QuitToastType[] $VALUES;
        public static final QuitToastType CANCEL_TYPE;
        public static final QuitToastType GIVE_UP_TYPE;
        public static final QuitToastType SLIDE_DOWN_TYPE;

        public static EnumEntries<QuitToastType> getEntries() {
            return $ENTRIES;
        }

        public static QuitToastType[] values() {
            return (QuitToastType[]) $VALUES.clone();
        }

        static {
            QuitToastType quitToastType = new QuitToastType("CANCEL_TYPE", 0);
            CANCEL_TYPE = quitToastType;
            QuitToastType quitToastType2 = new QuitToastType("GIVE_UP_TYPE", 1);
            GIVE_UP_TYPE = quitToastType2;
            QuitToastType quitToastType3 = new QuitToastType("SLIDE_DOWN_TYPE", 2);
            SLIDE_DOWN_TYPE = quitToastType3;
            QuitToastType[] quitToastTypeArr = {quitToastType, quitToastType2, quitToastType3};
            $VALUES = quitToastTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(quitToastTypeArr);
        }

        public static QuitToastType valueOf(String str) {
            return (QuitToastType) Enum.valueOf(QuitToastType.class, str);
        }

        public QuitToastType(String str, int i) {
        }
    }

    private final void setBottomSheetCallback() {
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.10oe
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (!this.LIZ.getCanDrag() && i == 1) {
                        BottomSheetBehavior.from(bottomSheet).setState(4);
                    } else {
                        if (i != 5) {
                            return;
                        }
                        this.LIZ.setCurrentQuitType(ProfileGuideBottomSheetDialogFragment.QuitToastType.SLIDE_DOWN_TYPE);
                        this.LIZ.dismiss();
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, null, null, false, false, false, true, false, false, 3967);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        Dialog dialog;
        Window window;
        if (!this.mCallCancel && (dialog = getDialog()) != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(0);
        }
        super.onStop();
    }

    private final BottomSheetBehavior<View> getBottomSheetBehavior() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        Object behavior;
        CoordinatorLayout.LayoutParams layoutParams2;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior = this.mBottomSheetBehavior;
        if (bottomSheetBehavior != null) {
            return bottomSheetBehavior;
        }
        View view2 = getView();
        BottomSheetBehavior<View> bottomSheetBehavior2 = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            behavior = layoutParams2.getBehavior();
        } else {
            behavior = null;
        }
        if (behavior instanceof BottomSheetBehavior) {
            bottomSheetBehavior2 = (BottomSheetBehavior) behavior;
        }
        this.mBottomSheetBehavior = bottomSheetBehavior2;
        return bottomSheetBehavior2;
    }

    public void onDialogShow() {
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2;
        if (!PadCustomViewServiceImpl.LIZIZ().LJI()) {
            View view3 = getView();
            Object parent2 = null;
            if (view3 != null) {
                parent = view3.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                parent2 = view2.getParent();
            }
            if ((parent2 instanceof View) && (view = (View) parent2) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9__res_0x7f0a9185)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3473));
            }
        }
    }

    public void mobExit() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "exit");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment", "mobExit", "()V", "0");
    }

    public void mobImpression() {
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("event_type", "impression");
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment", "mobImpression", "()V", "0");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        View view2;
        super.onStart();
        setPeekHeight();
        setBottomSheetCallback();
        View view3 = getView();
        Object parent = null;
        if (view3 != null) {
            parent = view3.getParent();
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null) {
            view2.setBackgroundColor(0);
        }
        if (needAnimator() && !PadCustomViewServiceImpl.LIZIZ().LJI() && (view = getView()) != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0BKx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    Dialog dialog = this.a.getDialog();
                    if (dialog != null && (window = dialog.getWindow()) != null) {
                        window.setWindowAnimations(R.style.bottom_dialog_anim);
                    }
                }
            }, 50L);
        }
    }

    public void setPeekHeight() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        CoordinatorLayout.LayoutParams layoutParams2;
        BottomSheetBehavior bottomSheetBehavior;
        View view;
        View view2 = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
            layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
            if (layoutParams2 != null) {
                behavior = layoutParams2.getBehavior();
            }
        } else {
            layoutParams2 = null;
        }
        if ((behavior instanceof BottomSheetBehavior) && (bottomSheetBehavior = (BottomSheetBehavior) behavior) != null) {
            bottomSheetBehavior.setPeekHeight(getPeekHeight());
        }
        if (layoutParams2 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).height = getPeekHeight();
        }
    }

    public final void setCanDrag(boolean z) {
        this.canDrag = z;
    }

    public final void setCurrentQuitType(QuitToastType quitToastType) {
        Intrinsics.checkNotNullParameter(quitToastType, "<set-?>");
        this.currentQuitType = quitToastType;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120a47, true));
    }

    public void dismiss(boolean z) {
        if (z) {
            mobExit();
        }
        BottomSheetBehavior<View> bottomSheetBehavior = getBottomSheetBehavior();
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.setState(4);
        }
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.pro166", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.10og
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.10of
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4 && this.a.getCanDrag()) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismiss();
                    }
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setSoftInputMode(16);
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    public final void mobUploadUserResult(boolean z) {
        String str;
        String string;
        String eventName = getEventName();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = "upload_success";
        } else {
            str = "upload_fail";
        }
        eventMapBuilderNewBuilder.appendParam("event_type", str);
        Bundle arguments = getArguments();
        String string2 = null;
        if (arguments != null) {
            string = arguments.getString("enter_from");
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment", "com.ss.android.ugc.aweme.profile.guide.ProfileGuideBottomSheetDialogFragment", "mobUploadUserResult", "(Z)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 550));
        }
        this.isViewValid = true;
        mobImpression();
    }
}
