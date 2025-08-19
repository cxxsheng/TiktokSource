package com.ss.android.ugc.aweme.im.security.detectors.skyeye.dialogs;

import X.C0GCJ;
import X.C1098060eZV;
import X.C11A6;
import X.C15KB;
import X.C1754270vdu;
import X.C19249210Ch;
import X.C559630LqQ;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImEnterChatFragmentExp;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public abstract class ImBaseSecuritySkyEyeDialog extends AppCompatDialogFragment {
    public static final C15KB Companion = new Object() { // from class: X.15KB
    };

    public abstract int layoutId();

    public void mobActivityFinish() {
    }

    @Override // androidx.fragment.app.DialogFragment
    public final void dismiss() {
        try {
            super.dismiss();
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sec.det3.sky1.dia14.imb9", "dis", "java/lang/IllegalStateException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 12);
            super.dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120901);
    }

    public final void setTransparentStatusBar(Window window) {
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCancelable(false);
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.15KA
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
        }
        setTransparentStatusBar(dialogOnCreateDialog.getWindow());
        return dialogOnCreateDialog;
    }

    private final void fitDialogUIForPad(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f38);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            C559630LqQ.LJFF("dialog root content should use id R.id.dialog_root_content", false, false, false, 14);
            return;
        }
        ViewParent parent = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
        if (!(parent instanceof RelativeLayout) && !(parent instanceof FrameLayout) && !(parent instanceof LinearLayout)) {
            C559630LqQ.LJFF("dialog root container should be RelativeLayout or FrameLayout or LinearLayout", false, false, false, 14);
        }
        if (PlatformAbility.LIZIZ.getPad().isPad()) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            layoutParams.width = C11A6.LIZJ(context);
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 instanceof RelativeLayout.LayoutParams) {
                RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) layoutParams2;
                layoutParams3.removeRule(12);
                layoutParams3.addRule(13);
            } else if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                ((FrameLayout.LayoutParams) layoutParams2).gravity = 17;
            } else if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                ((LinearLayout.LayoutParams) layoutParams2).gravity = 17;
            } else {
                C559630LqQ.LJFF("adjust dialog root content to center failed", false, false, false, 14);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        fitDialogUIForPad(view);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, layoutId(), viewGroup, false);
    }

    public final void addActionsPath(FragmentActivity act, int i, C1098060eZV result) {
        Intrinsics.checkNotNullParameter(act, "act");
        Intrinsics.checkNotNullParameter(result, "result");
        Pair<Integer, C1098060eZV> pair = new Pair<>(Integer.valueOf(i), result);
        if (ImEnterChatFragmentExp.LIZIZ()) {
            ((C19249210Ch) C1754270vdu.LIZIZ().LJJJLZIJ(act, C19249210Ch.class)).a.postValue(pair);
        } else {
            ((C19249210Ch) ViewModelProviders.of(act).get(C19249210Ch.class)).a.postValue(pair);
        }
    }

    public final void goNextDialog(FragmentActivity activity, int i, int i2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (ImEnterChatFragmentExp.LIZIZ()) {
            ((C0GCJ) C1754270vdu.LIZIZ().LJJJLZIJ(activity, C0GCJ.class)).a.postValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
        } else {
            ((C0GCJ) ViewModelProviders.of(activity).get(C0GCJ.class)).a.postValue(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
        }
    }
}
