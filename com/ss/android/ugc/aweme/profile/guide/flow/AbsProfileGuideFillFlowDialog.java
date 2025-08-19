package com.ss.android.ugc.aweme.profile.guide.flow;

import O.O;
import X.C108Q;
import X.C1323830kRe;
import X.C1323900kRl;
import X.C819590Vyk;
import X.InterfaceC1327330kXI;
import X.InterfaceC1327410kXQ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public abstract class AbsProfileGuideFillFlowDialog extends DialogFragment implements C108Q, InterfaceC1327410kXQ {
    public static final C1323830kRe Companion = new Object() { // from class: X.0kRe
    };
    public boolean isFirst;
    public boolean isLast;
    public boolean mCallCancel;
    public String mDialogTitle;
    public Function1<? super String, Unit> mDismissListener;
    public Function0<Unit> mProfileUpdateListener;
    public InterfaceC1327330kXI mScene;
    public final Handler mUIHandler;
    public final Lazy userPresenter$delegate;

    public abstract /* synthetic */ boolean canPass();

    public abstract View getContentView(LayoutInflater layoutInflater, ViewGroup viewGroup);

    @Override // X.InterfaceC1327410kXQ
    public abstract /* synthetic */ String getDialogTag();

    @Override // X.InterfaceC1327410kXQ
    public abstract /* synthetic */ String getDialogType();

    public int getSoftInputMode() {
        return 16;
    }

    @Override // X.InterfaceC1327410kXQ
    public boolean needForceInterruptFlow() {
        return false;
    }

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    public abstract void resetLoading(boolean z);

    public abstract void retry();

    public final String getMDialogTitle() {
        return this.mDialogTitle;
    }

    public final Function0<Unit> getMProfileUpdateListener() {
        return this.mProfileUpdateListener;
    }

    public final InterfaceC1327330kXI getMScene() {
        return this.mScene;
    }

    public final Handler getMUIHandler() {
        return this.mUIHandler;
    }

    public final boolean isFirst() {
        return this.isFirst;
    }

    public final boolean isLast() {
        return this.isLast;
    }

    public final User getCurrentUser() {
        User curUser = AccountProxyService.userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        return curUser;
    }

    public final UserPresenter getUserPresenter() {
        return (UserPresenter) this.userPresenter$delegate.getValue();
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

    public AbsProfileGuideFillFlowDialog() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsProfileGuideFillFlowDialog_<init>_mUIHandler");
        this.mUIHandler = transmitHandler;
        this.userPresenter$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 576));
    }

    public final void mobEditProfileShow() {
        String strC = O.C("edit_profile_", getDialogType(), "_show");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "profile_flow");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strC, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog", "com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog", "mobEditProfileShow", "()V", "0");
    }

    public void onDialogShow() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDialogShow: dialogType=");
        sb.append(getDialogType());
        sb.append(", top activity=");
        sb.append(ActivityStack.getTopActivity());
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
        mobEditProfileShow();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        View view;
        super.onStart();
        View view2 = getView();
        Object parent = null;
        if (view2 != null) {
            parent = view2.getParent();
        }
        if ((parent instanceof View) && (view = (View) parent) != null) {
            view.setBackgroundColor(0);
        }
        View view3 = getView();
        if (view3 != null) {
            TimonTransmit.android_view_View_postDelayed(view3, new Runnable() { // from class: X.0jus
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

    public final void mobEditProfileSave() {
        String enterMethod;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String strC = O.C("edit_profile_", getDialogType(), "_save");
        InterfaceC1327330kXI interfaceC1327330kXI = this.mScene;
        String enterFrom = null;
        if (interfaceC1327330kXI != null) {
            enterMethod = interfaceC1327330kXI.getEnterMethod();
        } else {
            enterMethod = null;
        }
        String str = "homepage_task_card";
        if (Intrinsics.areEqual(enterMethod, "homepage_task_card")) {
            InterfaceC1327330kXI interfaceC1327330kXI2 = this.mScene;
            if (interfaceC1327330kXI2 != null) {
                enterFrom = interfaceC1327330kXI2.getEnterFrom();
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        } else {
            str = "profile_flow";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strC, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog", "com.ss.android.ugc.aweme.profile.guide.flow.AbsProfileGuideFillFlowDialog", "mobEditProfileSave", "()V", "0");
    }

    public final void setFirst(boolean z) {
        this.isFirst = z;
    }

    @Override // X.InterfaceC1327410kXQ
    public void setFirstFlag(boolean z) {
        this.isFirst = z;
    }

    public final void setLast(boolean z) {
        this.isLast = z;
    }

    @Override // X.InterfaceC1327410kXQ
    public void setLastFlag(boolean z) {
        this.isLast = z;
    }

    public final void setMDialogTitle(String str) {
        this.mDialogTitle = str;
    }

    public final void setMProfileUpdateListener(Function0<Unit> function0) {
        this.mProfileUpdateListener = function0;
    }

    public final void setMScene(InterfaceC1327330kXI interfaceC1327330kXI) {
        this.mScene = interfaceC1327330kXI;
    }

    @Override // X.InterfaceC1327410kXQ
    public void setScene(InterfaceC1327330kXI interfaceC1327330kXI) {
        this.mScene = interfaceC1327330kXI;
    }

    @Override // X.InterfaceC1327410kXQ
    public void setTitle(String str) {
        this.mDialogTitle = str;
    }

    @Override // X.InterfaceC1327410kXQ
    public void setOnDismissListener(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mDismissListener = listener;
    }

    @Override // X.InterfaceC1327410kXQ
    public void setOnProfileUpdateListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mProfileUpdateListener = listener;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        this.mCallCancel = true;
        super.onCancel(dialog);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a47);
    }

    public final void toast(int i) {
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DuxToast.showText(context, i);
    }

    private final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    public final void dismiss(String way) {
        Intrinsics.checkNotNullParameter(way, "way");
        try {
            dismissAllowingStateLoss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.gu.flo.abs122", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere();
        }
        Function1<? super String, Unit> function1 = this.mDismissListener;
        if (function1 != null) {
            function1.invoke(way);
        }
    }

    public final void toast(String str) {
        Context context = getContext();
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        DuxToast.showText(context, str);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kRc
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                this.a.onDialogShow();
            }
        });
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0kRd
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setSoftInputMode(getSoftInputMode());
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dialogType=");
        sb.append(getDialogType());
        sb.append(", onDismiss");
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
    }

    public final void twiceVerify(Exception exc) {
        Context context = getContext();
        if (context == null || exc == null) {
            return;
        }
        if (!TwiceVerifyManager.LIZIZ().LIZ(getActivity(), exc, new SingleObserver<String>() { // from class: X.0kOS
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(String t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.a.retry();
            }
        })) {
            C819590Vyk.LJFF(context, exc, R.string.__res_0x7f1170f7);
        }
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        resetLoading(false);
        toast(str);
    }

    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        resetLoading(false);
        twiceVerify(exc);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void showNow(FragmentManager fragmentManager, String str) {
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (isAdded()) {
            Lazy lazy = ProfileFlowShowNowIsAddedSwitch.LIZ;
            if (!((Boolean) ProfileFlowShowNowIsAddedSwitch.LIZ.getValue()).booleanValue()) {
                return;
            }
        }
        super.showNow(fragmentManager, str);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated: dialogType=");
        sb.append(getDialogType());
        sb.append(", this=");
        sb.append(hashCode());
        C1323900kRl.LIZ(StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ad1, viewGroup, false);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        Intrinsics.checkNotNull(viewGroup2);
        View contentView = getContentView(inflater, viewGroup2);
        if (contentView != null) {
            viewGroup2.addView(contentView);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        mobEditProfileSave();
        Function0<Unit> function0 = this.mProfileUpdateListener;
        if (function0 != null) {
            function0.invoke();
        }
        resetLoading(true);
        dismiss("click_next");
    }
}
