package com.ss.android.ugc.aweme.comment.ui.longpress;

import X.AbstractC1069060doj;
import X.C1053160dP5;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1064930di4;
import X.C1069070dok;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPressPadDialogFragment extends DialogFragment implements SceneInterface {
    public static final C1064930di4 Companion = new Object() { // from class: X.0di4
    };
    public C1069070dok model;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/longpress/CommentLongPressPadDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentLongPressPadDialogFragment";
    }

    public final C1069070dok getModel() {
        return this.model;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        DuxBasePanelDialog duxBasePanelDialog;
        DuxBasePanelDialog duxBasePanelDialog2;
        super.onStart();
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (duxBasePanelDialog2 = (DuxBasePanelDialog) dialog) != null) {
            duxBasePanelDialog2.hideHeader();
        }
        Dialog dialog2 = getDialog();
        if ((dialog2 instanceof DuxBasePanelDialog) && (duxBasePanelDialog = (DuxBasePanelDialog) dialog2) != null) {
            duxBasePanelDialog.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060167));
        }
    }

    public final void setModel(C1069070dok c1069070dok) {
        this.model = c1069070dok;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1063530dfo.LJ(activity, new C1063660dg1(C1053160dP5.LIZJ(activity), "jump_other_page"));
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.model == null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            Dialog dialog = new Dialog(activity);
            dismissAllowingStateLoss();
            return dialog;
        }
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        PadDialogPanel padDialogPanel = new PadDialogPanel(activity2, this, R.style.__res_0x7f120718);
        C1069070dok c1069070dok = this.model;
        if (c1069070dok == null) {
            return padDialogPanel;
        }
        c1069070dok.f = this;
        AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
        if (abstractC1069060doj != null) {
            abstractC1069060doj.LIZLLL = this;
        }
        padDialogPanel.init(c1069070dok, 16);
        return padDialogPanel;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.isStateSaved() || manager.isDestroyed() || manager.findFragmentByTag(str) != null) {
            return;
        }
        super.show(manager, str);
    }
}
