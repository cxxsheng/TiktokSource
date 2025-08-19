package com.ss.android.ugc.aweme.openplatform.ui;

import X.C0WXF;
import X.C1378405Kx;
import X.C1919230zvy;
import X.C19843612dj;
import X.C20607315dc;
import X.C20608315dm;
import X.C20608415dn;
import X.C20608515do;
import X.C813950Vpe;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment;
import com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment$Companion$newInstance$1;
import com.ss.android.ugc.aweme.openplatform.ui.AuthPageDialog;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS141S0101000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AuthPageDialog extends DialogFragment {
    public static final C20608415dn Companion = new Object() { // from class: X.15dn
    };
    public AuthLevelViewModel authLeveModel;
    public C0WXF callback;
    public boolean isHorizontal;
    public AuthPageShowType authPageShowType = AuthPageShowType.NATIVE_AUTH_PAGE;
    public final Lazy portraitMaxHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 436));
    public final Lazy horizontalDialogWidth$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(227));
    public final Lazy horizontalDialogWidthNew$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS340S0000000_42.get$arr$(228));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AuthPageShowType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AuthPageShowType[] $VALUES;
        public static final AuthPageShowType HIGH_RISK_PAGE;
        public static final AuthPageShowType LYNX_AUTH_PAGE;
        public static final AuthPageShowType NATIVE_AUTH_PAGE;

        public static EnumEntries<AuthPageShowType> getEntries() {
            return $ENTRIES;
        }

        public static AuthPageShowType[] values() {
            return (AuthPageShowType[]) $VALUES.clone();
        }

        static {
            AuthPageShowType authPageShowType = new AuthPageShowType("HIGH_RISK_PAGE", 0);
            HIGH_RISK_PAGE = authPageShowType;
            AuthPageShowType authPageShowType2 = new AuthPageShowType("LYNX_AUTH_PAGE", 1);
            LYNX_AUTH_PAGE = authPageShowType2;
            AuthPageShowType authPageShowType3 = new AuthPageShowType("NATIVE_AUTH_PAGE", 2);
            NATIVE_AUTH_PAGE = authPageShowType3;
            AuthPageShowType[] authPageShowTypeArr = {authPageShowType, authPageShowType2, authPageShowType3};
            $VALUES = authPageShowTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(authPageShowTypeArr);
        }

        public static AuthPageShowType valueOf(String str) {
            return (AuthPageShowType) Enum.valueOf(AuthPageShowType.class, str);
        }

        public AuthPageShowType(String str, int i) {
        }
    }

    public final int getHorizontalDialogWidth() {
        return ((Number) this.horizontalDialogWidth$delegate.getValue()).intValue();
    }

    public final int getHorizontalDialogWidthNew() {
        return ((Number) this.horizontalDialogWidthNew$delegate.getValue()).intValue();
    }

    public final int getPortraitMaxHeight() {
        return ((Number) this.portraitMaxHeight$delegate.getValue()).intValue();
    }

    private final void showRiskAuthPage() {
        AuthLevelViewModel authLevelViewModel = this.authLeveModel;
        C813950Vpe c813950Vpe = new C813950Vpe();
        c813950Vpe.c = authLevelViewModel;
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.a_f, c813950Vpe);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        super.onStart();
    }

    private final void showAuthPage() {
        AuthLevelViewModel authLevelViewModel = this.authLeveModel;
        if (authLevelViewModel != null) {
            C20608515do c20608515do = AwemeAuthFragment.Companion;
            C20607315dc c20607315dc = new C20607315dc(this);
            c20608515do.getClass();
            AwemeAuthFragment awemeAuthFragment = new AwemeAuthFragment();
            awemeAuthFragment.authLevelViewModel = authLevelViewModel;
            awemeAuthFragment.showStyle = c20607315dc;
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.a_f, awemeAuthFragment);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            AuthJsbType authJsbType = null;
            int i = -1;
            if (this.isHorizontal) {
                int horizontalDialogWidth = getHorizontalDialogWidth();
                AuthLevelViewModel authLevelViewModel = this.authLeveModel;
                if (authLevelViewModel != null) {
                    authJsbType = authLevelViewModel.b;
                }
                if (authJsbType == AuthJsbType.AUTH_NORMAL) {
                    horizontalDialogWidth = getHorizontalDialogWidthNew();
                }
                attributes.width = horizontalDialogWidth;
                attributes.height = -1;
                window.setWindowAnimations(R.style.__res_0x7f120a86);
                return;
            }
            attributes.width = -1;
            if (this.authPageShowType != AuthPageShowType.LYNX_AUTH_PAGE) {
                AuthLevelViewModel authLevelViewModel2 = this.authLeveModel;
                if (authLevelViewModel2 != null) {
                    authJsbType = authLevelViewModel2.b;
                }
                if (authJsbType == AuthJsbType.AUTH_NORMAL) {
                    i = -2;
                }
            }
            attributes.height = i;
            window.setWindowAnimations(R.style.bottom_dialog_anim);
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.requestFeature(1);
        }
        return dialogOnCreateDialog;
    }

    public final void showAuthInfoDialog(int i) {
        AuthShowInfoFragment authShowInfoFragmentLIZ = C1378405Kx.LIZ(i, this.isHorizontal, new ALambdaS141S0101000_42(i, this, 3));
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.a_f, authShowInfoFragmentLIZ, "AuthManagerDialog");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void showLynxPage(View view) {
        AuthLevelViewModel authLevelViewModel = this.authLeveModel;
        if (authLevelViewModel == null) {
            return;
        }
        Intrinsics.checkNotNull(authLevelViewModel);
        boolean z = this.isHorizontal;
        LynxAuthFragment lynxAuthFragment = new LynxAuthFragment();
        lynxAuthFragment.g = authLevelViewModel;
        lynxAuthFragment.d = z;
        LynxAuthFragment$Companion$newInstance$1 lynxAuthFragment$Companion$newInstance$1 = new LynxAuthFragment$Companion$newInstance$1(lynxAuthFragment, authLevelViewModel);
        AuthLevelViewModel authLevelViewModel2 = lynxAuthFragment.g;
        if (authLevelViewModel2 != null) {
            authLevelViewModel2.K = lynxAuthFragment$Companion$newInstance$1;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.a_f, lynxAuthFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        view.setBackgroundColor(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        int i = C20608315dm.LIZ[this.authPageShowType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    showAuthPage();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            showRiskAuthPage();
            return;
        }
        showLynxPage(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Window window;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
            if (this.isHorizontal) {
                window.setGravity(5);
                window.setBackgroundDrawable(new ColorDrawable(0));
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    if (C1919230zvy.LIZ().LIZ() == 1) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    setDialogImmersionBar(activity, window, true, true, z3);
                }
            } else {
                FragmentActivity activity2 = getActivity();
                if (activity2 != null) {
                    if (C1919230zvy.LIZ().LIZJ() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (C1919230zvy.LIZ().LIZIZ() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    setDialogImmersionBar(activity2, window, z, z2, false);
                }
                window.setGravity(80);
            }
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15dl
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    if ((keyEvent != null && keyEvent.getAction() == 0) || !C14QG.LIZ()) {
                        return true;
                    }
                    Fragment fragmentFindFragmentByTag = this.a.getChildFragmentManager().findFragmentByTag("AuthManagerDialog");
                    if (fragmentFindFragmentByTag != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = this.a.getChildFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                        return true;
                    }
                    AuthPageDialog authPageDialog = this.a;
                    C0WXF c0wxf = authPageDialog.callback;
                    if (c0wxf != null) {
                        c0wxf.zG(authPageDialog);
                        return true;
                    }
                    authPageDialog.dismissAllowingStateLoss();
                    return true;
                }
            });
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2737, viewGroup, false);
        if (this.isHorizontal) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(ContextCompat.getDrawable(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext(), R.drawable.__res_0x7f084ad3));
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setFitsSystemWindows(false);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void setDialogImmersionBar(Activity activity, Window window, boolean z, boolean z2, boolean z3) {
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window));
        if (z) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            if ((activity.getWindow().getAttributes().flags & 1024) != 0) {
                iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility |= 4;
            }
        }
        if (z2 && !C19843612dj.LIZIZ(activity)) {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility |= 2;
        }
        if (z3) {
            iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility | 4096 | 4 | 2 | 1024 | 512 | 256;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
    }
}
