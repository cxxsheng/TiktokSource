package com.ss.android.ugc.aweme.openplatform.auth;

import X.C05GI;
import X.C0WXF;
import X.C1378505Ky;
import X.C20610615e9;
import X.C20610715eA;
import X.C20847416bF;
import X.C535900KtF;
import X.InterfaceC20610815eB;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthFragment;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class RelationAuthFragment extends DialogFragment implements SceneInterface {
    public static final C20610615e9 Companion = new C20610615e9();
    public final String TAG = "RelationAuthFragment";
    public C0WXF callback;
    public boolean isHorizontal;
    public C05GI listener;
    public C20847416bF relationAuthParams;
    public InterfaceC20610815eB service;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/openplatform/auth/RelationAuthFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RelationAuthFragment";
    }

    public final void onFinish() {
        dismissAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        InterfaceC20610815eB interfaceC20610815eB = this.service;
        if (interfaceC20610815eB != null) {
            interfaceC20610815eB.onPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        super.onResume();
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
            if (this.isHorizontal) {
                window.setGravity(5);
            } else {
                window.setGravity(80);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (this.isHorizontal) {
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(C1378505Ky.LIZ(330));
                attributes.width = iRoundToInt;
                attributes.height = -1;
                window.setLayout(iRoundToInt, -1);
            } else {
                attributes.width = -1;
                attributes.height = -1;
                window.setLayout(-1, -1);
            }
        }
        InterfaceC20610815eB interfaceC20610815eB = this.service;
        if (interfaceC20610815eB != null) {
            interfaceC20610815eB.onResume();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1209b1);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Context context;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.service != null && this.relationAuthParams != null && this.listener != null && (context = getContext()) != null) {
            InterfaceC20610815eB interfaceC20610815eB = this.service;
            Intrinsics.checkNotNull(interfaceC20610815eB);
            C20847416bF c20847416bF = this.relationAuthParams;
            Intrinsics.checkNotNull(c20847416bF);
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.root_view)).addView(interfaceC20610815eB.LIZ(context, c20847416bF, new C20610715eA(this)), new ViewGroup.LayoutParams(-1, -1));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15dq
                @Override // android.content.DialogInterface.OnKeyListener
                public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    if (keyEvent != null && keyEvent.getAction() == 0) {
                        return true;
                    }
                    RelationAuthFragment relationAuthFragment = this.a;
                    C0WXF c0wxf = relationAuthFragment.callback;
                    if (c0wxf != null) {
                        c0wxf.zG(relationAuthFragment);
                        return true;
                    }
                    relationAuthFragment.dismissAllowingStateLoss();
                    return true;
                }
            });
        }
        try {
            ImmersionBar immersionBarWith = ImmersionBar.with((DialogFragment) this);
            immersionBarWith.statusBarColor(R.color.BGPrimary);
            immersionBarWith.autoStatusBarDarkModeEnable(true);
            immersionBarWith.init();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.aut.RelationAuthFragment", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZLLL(this.TAG, e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d272e, viewGroup, false);
    }
}
