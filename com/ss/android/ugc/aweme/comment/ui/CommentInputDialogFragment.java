package com.ss.android.ugc.aweme.comment.ui;

import X.C1053070dOw;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.ui.CommentInputDialogFragment;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentInputDialogFragment extends BaseDialogFragment {
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public Fragment innerFragment;

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/CommentInputDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentInputDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment
    public boolean useImmerseMode() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view;
        ViewTreeObserver viewTreeObserver;
        super.onDestroyView();
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = this.globalLayoutListener;
        if (onGlobalLayoutListener != null && (view = getView()) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
        }
        this.globalLayoutListener = null;
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.d_s_res_0x7f0a205e);
        if (fragmentFindFragmentById != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void setInnerFragment(Fragment innerFragment) {
        Intrinsics.checkNotNullParameter(innerFragment, "innerFragment");
        this.innerFragment = innerFragment;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12064e);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setSoftInputMode(48);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.innerFragment == null) {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("show commentPage in dialog dismiss");
            commentLoggerBuilderLIZIZ.LJ("CommentInputDialogFragment", "onViewCreated");
            commentLoggerBuilderLIZIZ.LIZLLL();
            try {
                dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.com300", "ovcr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                dismissAllowingStateLoss();
            }
        } else {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ2 = C1053070dOw.LIZIZ("show commentPage in dialog success");
            commentLoggerBuilderLIZIZ2.LJ("CommentInputDialogFragment", "onViewCreated");
            commentLoggerBuilderLIZIZ2.LIZLLL();
            Fragment fragment = this.innerFragment;
            if (fragment != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.d_s_res_0x7f0a205e, fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0XJN
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Window window2;
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
                int height = view.getHeight();
                if (height > 0) {
                    ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener2 = this.globalLayoutListener;
                    if (onGlobalLayoutListener2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), onGlobalLayoutListener2);
                    }
                    CommentInputDialogFragment commentInputDialogFragment = this;
                    commentInputDialogFragment.globalLayoutListener = null;
                    Dialog dialog2 = commentInputDialogFragment.getDialog();
                    if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                        window2.setLayout(-1, height);
                    }
                }
                if (rect.bottom < view.getBottom()) {
                    View view2 = view;
                    C1072340du1.LIZ(view2, view2.getBottom() - rect.bottom);
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), onGlobalLayoutListener);
        this.globalLayoutListener = onGlobalLayoutListener;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0031  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) throws java.lang.Throwable {
        /*
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r3 = 0
            r2 = 2131559559(0x7f0d0487, float:1.8744465E38)
            if (r6 != 0) goto L31
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r1.getCurrentActivity()
            if (r0 == 0) goto L31
            android.app.Activity r0 = r1.getCurrentActivity()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 0
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r1, r2, r0, r3)
        L20:
            android.content.Context r1 = r4.getContext()
            if (r1 == 0) goto L30
            r0 = 2131100257(0x7f060261, float:1.781289E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.setBackgroundColor(r0)
        L30:
            return r2
        L31:
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r5, r2, r6, r3)
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentInputDialogFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
