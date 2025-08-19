package com.ss.android.ugc.aweme.innerpush.banner.window;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushDialogCommitSettings;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class DialogBannerFragment extends DialogFragment implements SceneInterface {
    public static final Companion Companion = new Companion();
    public View bannerView;
    public FrameLayout.LayoutParams layoutParams;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/innerpush/banner/window/DialogBannerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DialogBannerFragment";
    }

    private final void checkParams() {
        if (this.bannerView == null || this.layoutParams == null) {
            InnerPushLog2.i(InnerPushModuleTag.WINDOW, "checkParams fragment is restored,dismissAllowingStateLoss", null);
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        checkParams();
        setStyle(0, R.style.__res_0x7f1208d9);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        int i2;
        int i3;
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 32);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 1024);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 256);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 8, 8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            FrameLayout.LayoutParams layoutParams = this.layoutParams;
            if (layoutParams != null) {
                i = layoutParams.gravity;
            } else {
                i = 48;
            }
            attributes.gravity = i;
            if (layoutParams != null) {
                i2 = layoutParams.topMargin;
            } else {
                i2 = 0;
            }
            attributes.y = i2;
            if (layoutParams != null) {
                i3 = layoutParams.width;
            } else {
                i3 = -1;
            }
            attributes.width = i3;
            attributes.height = -2;
            window.setAttributes(attributes);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.window.DialogBannerFragment.onCreateDialog.2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i4, KeyEvent keyEvent) {
                return i4 == 4;
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return this.bannerView;
    }

    public static final class Companion {
        public final DialogBannerFragment showDialogBanner(Activity activity, View bannerView, FrameLayout.LayoutParams layoutParams) {
            DialogBannerFragment dialogBannerFragment;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bannerView, "bannerView");
            Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
            if (activity instanceof FragmentActivity) {
                FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                if (InnerPushDialogCommitSettings.isEnabled()) {
                    supportFragmentManager.executePendingTransactions();
                }
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("DialogBannerFragment");
                if (!(fragmentFindFragmentByTag instanceof DialogBannerFragment) || (dialogBannerFragment = (DialogBannerFragment) fragmentFindFragmentByTag) == null) {
                    dialogBannerFragment = new DialogBannerFragment();
                }
                if (!dialogBannerFragment.isAdded()) {
                    FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
                    fragmentTransactionBeginTransaction.add(dialogBannerFragment, "DialogBannerFragment");
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
                dialogBannerFragment.bannerView = bannerView;
                dialogBannerFragment.layoutParams = layoutParams;
                return dialogBannerFragment;
            }
            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.WINDOW;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDialogBanner fail,because of activity is not FragmentActivity,Activity name is ");
            sb.append(activity.getClass().getSimpleName());
            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
            return null;
        }
    }
}
