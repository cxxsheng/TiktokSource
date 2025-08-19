package com.ss.android.ugc.aweme.comment.ui;

import X.C1053070dOw;
import X.C21629419e5;
import X.InterfaceC2238708j8;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageDialogFragment;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentListPageDialogFragment extends BaseDialogFragment {
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public InterfaceC2238708j8<C21629419e5> listener;
    public CommentListPageFragment pageFragment;

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/CommentListPageDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentListPageDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment
    public boolean useImmerseMode() {
        return true;
    }

    public final CommentListPageFragment getPageFragment() {
        return this.pageFragment;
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
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.eaf);
        if (fragmentFindFragmentById != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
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

    public final void setPageFragment(CommentListPageFragment pageFragment, InterfaceC2238708j8<C21629419e5> listener) {
        Intrinsics.checkNotNullParameter(pageFragment, "pageFragment");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.pageFragment = pageFragment;
        this.listener = listener;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.pageFragment == null) {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("show commentPage in dialog dismiss");
            commentLoggerBuilderLIZIZ.LJ("CommentListPageDialogFragment", "onViewCreated");
            commentLoggerBuilderLIZIZ.LIZLLL();
            try {
                dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.com303", "ovcr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                dismissAllowingStateLoss();
            }
        } else {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ2 = C1053070dOw.LIZIZ("show commentPage in dialog success");
            commentLoggerBuilderLIZIZ2.LJ("CommentListPageDialogFragment", "onViewCreated");
            commentLoggerBuilderLIZIZ2.LIZLLL();
            CommentListPageFragment commentListPageFragment = this.pageFragment;
            if (commentListPageFragment != null) {
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.eaf, commentListPageFragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                commentListPageFragment.QP(new InterfaceC2238708j8() { // from class: X.0XJQ
                    @Override // X.InterfaceC2238708j8
                    public final void onInternalEvent(C21629419e5 c21629419e5) {
                        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.a.listener;
                        if (interfaceC2238708j8 != null) {
                            interfaceC2238708j8.onInternalEvent(c21629419e5);
                        }
                        if (c21629419e5 != null && c21629419e5.LIZ == 57) {
                            this.a.dismissAllowingStateLoss();
                        }
                    }
                });
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0XJP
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
                    CommentListPageDialogFragment commentListPageDialogFragment = this;
                    commentListPageDialogFragment.globalLayoutListener = null;
                    Dialog dialog2 = commentListPageDialogFragment.getDialog();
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

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (viewGroup == null) {
            AppMonitor appMonitor = AppMonitor.INSTANCE;
            if (appMonitor.getCurrentActivity() != null) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(appMonitor.getCurrentActivity()), R.layout.__res_0x7f0d0487, null, false);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0487, viewGroup, false);
    }
}
