package com.ss.android.ugc.aweme.goldbooster.taskpage.loading;

import X.AnonymousClass0544;
import X.C1EG0;
import Y.ACListenerS40S0100000_2;
import android.R;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TaskPageLoadingDialog extends DialogFragment {
    public Function0<Unit> cancelListener;
    public Function0<Unit> dismissListener;
    public ImageView mBgImage;
    public ImageView mCloseImage;
    public C1EG0 mLoadingView;
    public RelativeLayout mRootView;
    public Function0<Unit> refreshListener;

    public TaskPageLoadingDialog() {
        this(null);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        Function0<Unit> function0 = this.dismissListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void showErrorView() {
        C1EG0 c1eg0 = this.mLoadingView;
        if (c1eg0 != null) {
            c1eg0.LIZ(true);
        }
        C1EG0 c1eg02 = this.mLoadingView;
        if (c1eg02 != null) {
            c1eg02.LIZIZ(false);
        }
    }

    public final void showLoadingView() {
        C1EG0 c1eg0 = this.mLoadingView;
        if (c1eg0 != null) {
            c1eg0.LIZ(false);
        }
        C1EG0 c1eg02 = this.mLoadingView;
        if (c1eg02 != null) {
            c1eg02.LIZIZ(true);
        }
    }

    private final void initView() {
        RelativeLayout relativeLayout;
        ImageView imageView = this.mBgImage;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.mCloseImage;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        ImageView imageView3 = this.mCloseImage;
        if (imageView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS40S0100000_2(this, 2294));
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(13);
        C1EG0 c1eg0 = this.mLoadingView;
        if (c1eg0 != null && (relativeLayout = this.mRootView) != null) {
            relativeLayout.addView(c1eg0, layoutParams);
        }
        C1EG0 c1eg02 = this.mLoadingView;
        if (c1eg02 != null) {
            AnonymousClass0544 anonymousClass0544 = new AnonymousClass0544() { // from class: X.0543
                @Override // X.AnonymousClass0544
                public final void LIZ(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Function0<Unit> function0 = this.LIZ.refreshListener;
                    if (function0 != null) {
                        function0.invoke();
                    }
                    this.LIZ.showLoadingView();
                }
            };
            List<AnonymousClass0544> list = c1eg02.n;
            if (list != null) {
                ((ArrayList) list).add(anonymousClass0544);
            }
        }
        showLoadingView();
    }

    public final void addRetryListener(Function0<Unit> function0) {
        this.refreshListener = function0;
    }

    public final void setOnCancelListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.cancelListener = listener;
    }

    public final void setOnDismissListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.dismissListener = listener;
    }

    public TaskPageLoadingDialog(C1EG0 c1eg0) {
        this.mLoadingView = c1eg0;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.Theme.Translucent.NoTitleBar);
    }

    public final void updateProgress(int i) {
        C1EG0 c1eg0 = this.mLoadingView;
        if (c1eg0 != null) {
            c1eg0.setProgressBarPercent(i);
        }
        C1EG0 c1eg02 = this.mLoadingView;
        if (c1eg02 != null) {
            c1eg02.setLoadingProgress(i);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04ma
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i == 4) {
                        Function0<Unit> function0 = this.a.cancelListener;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        this.a.dismiss();
                        return true;
                    }
                    return false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.mBgImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.b1);
        this.mCloseImage = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, com.ss.android.ugc.aweme.R.id.f2k);
        initView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, com.ss.android.ugc.aweme.R.layout.__res_0x7f0d14c6, viewGroup, false);
        this.mRootView = relativeLayout;
        return relativeLayout;
    }
}
