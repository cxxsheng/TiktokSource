package com.ss.android.ugc.aweme.comment.ui;

import X.C1053070dOw;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.ui.CommentFeedDialogFragment;
import com.ss.android.ugc.aweme.commentfeed.CommentFeedFragment;
import com.ss.android.ugc.aweme.common.ui.BaseDialogFragment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class CommentFeedDialogFragment extends BaseDialogFragment {
    public CommentFeedFragment commentFeedFragment;
    public final Lazy commentKeyboardFragmentShowInDialogFix$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(193));
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public String sceneType;

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/CommentFeedDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentFeedDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment
    public boolean useImmerseMode() {
        return true;
    }

    public final String getSceneType() {
        return this.sceneType;
    }

    private final boolean getCommentKeyboardFragmentShowInDialogFix() {
        return ((Boolean) this.commentKeyboardFragmentShowInDialogFix$delegate.getValue()).booleanValue();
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
        Fragment fragmentFindFragmentById = getChildFragmentManager().findFragmentById(R.id.d_6);
        if (fragmentFindFragmentById != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentById);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void setSceneType(String str) {
        this.sceneType = str;
    }

    public final void setPageFragment(CommentFeedFragment innerFragment) {
        Intrinsics.checkNotNullParameter(innerFragment, "innerFragment");
        this.commentFeedFragment = innerFragment;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (getCommentKeyboardFragmentShowInDialogFix()) {
            setStyle(1, R.style.__res_0x7f12064f);
        } else {
            setStyle(1, R.style.__res_0x7f12064e);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            if (getCommentKeyboardFragmentShowInDialogFix()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 512, 512);
            }
            window.setSoftInputMode(48);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0XJS
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                CommentFeedFragment commentFeedFragment;
                if (i == 4 && (commentFeedFragment = this.a.commentFeedFragment) != null) {
                    commentFeedFragment.uV(false, false);
                }
                return false;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (this.commentFeedFragment == null) {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("show commentFeedPage in dialog dismiss");
            commentLoggerBuilderLIZIZ.LJ("CommentFeedDialogFragment", "onViewCreated");
            commentLoggerBuilderLIZIZ.LIZLLL();
            try {
                dismiss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.CommentFeedDialogFragment", "ovcr", "java/lang/IllegalStateException", ProfileManager.VERSION);
                dismissAllowingStateLoss();
            }
        } else {
            CommentLoggerBuilder commentLoggerBuilderLIZIZ2 = C1053070dOw.LIZIZ("show commentFeedPage in dialog success");
            commentLoggerBuilderLIZIZ2.LJ("CommentFeedDialogFragment", "onViewCreated");
            commentLoggerBuilderLIZIZ2.LIZLLL();
            CommentFeedFragment commentFeedFragment = this.commentFeedFragment;
            if (commentFeedFragment != null) {
                FragmentManager childFragmentManager = getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                commentFeedFragment.r = childFragmentManager;
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.add(R.id.d_6, commentFeedFragment, "comment_feed_page");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -1);
        }
        ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0XJR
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
                    CommentFeedDialogFragment commentFeedDialogFragment = this;
                    commentFeedDialogFragment.globalLayoutListener = null;
                    Dialog dialog2 = commentFeedDialogFragment.getDialog();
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
