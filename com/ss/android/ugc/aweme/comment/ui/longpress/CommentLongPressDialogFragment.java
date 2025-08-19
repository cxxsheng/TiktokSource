package com.ss.android.ugc.aweme.comment.ui.longpress;

import X.AbstractC1069060doj;
import X.C1053160dP5;
import X.C1063530dfo;
import X.C1063660dg1;
import X.C1064860dhx;
import X.C1064910di2;
import X.C1069070dok;
import X.C962650b36;
import X.InterfaceC1050680dL5;
import X.InterfaceC1064850dhw;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.arch.LifecycleDispatchDialogFragment;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.DialogPanel;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentLongPressDialogFragment extends LifecycleDispatchDialogFragment {
    public static final C1064910di2 Companion = new Object() { // from class: X.0di2
    };
    public CommentActionParams actionParams;
    public InterfaceC1050680dL5 listenerProvider;
    public C1069070dok model;

    @Override // com.ss.android.ugc.aweme.comment.arch.LifecycleDispatchDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/longpress/CommentLongPressDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.comment.arch.LifecycleDispatchDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentLongPressDialogFragment";
    }

    public final C1069070dok getModel() {
        return this.model;
    }

    public final void setListenerProvider(InterfaceC1050680dL5 interfaceC1050680dL5) {
        this.listenerProvider = interfaceC1050680dL5;
    }

    public final void setModel(C1069070dok c1069070dok) {
        this.model = c1069070dok;
    }

    public final void setActionParams(CommentActionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.actionParams = params;
    }

    @Override // com.ss.android.ugc.aweme.comment.arch.LifecycleDispatchDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        AbstractC1069060doj abstractC1069060doj;
        InterfaceC1064850dhw interfaceC1064850dhwLIZ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1050680dL5 interfaceC1050680dL5 = this.listenerProvider;
        if (interfaceC1050680dL5 != null && (interfaceC1064850dhwLIZ = interfaceC1050680dL5.LIZ()) != null) {
            interfaceC1064850dhwLIZ.LIZIZ(this.actionParams);
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C1063530dfo.LJ(activity, new C1063660dg1(C1053160dP5.LIZJ(activity), "jump_other_page"));
        }
        C1069070dok c1069070dok = this.model;
        if ((c1069070dok instanceof C1064860dhx) && c1069070dok != null && (abstractC1069060doj = c1069070dok.l) != null) {
            abstractC1069060doj.LIZIZ();
        }
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        int i;
        if (this.model == null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
            Dialog dialog = new Dialog(activity);
            dismissAllowingStateLoss();
            return dialog;
        }
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        DialogPanel dialogPanel = new DialogPanel(activity2, this, R.style.__res_0x7f120718, true);
        C1069070dok c1069070dok = this.model;
        if (c1069070dok != null) {
            c1069070dok.f = this;
            AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
            if (abstractC1069060doj != null) {
                abstractC1069060doj.LIZLLL = this;
            }
            if ((C962650b36.LIZ() && IMProxy.get().getShareService().LJJLI()) || (C962650b36.LIZ() && ImShareInputEmoticonExp.LIZ())) {
                i = 48;
            } else {
                i = 16;
            }
            dialogPanel.init(c1069070dok, i);
        }
        dialogPanel.setOutsideListener(new ALambdaS549S0200000_24(this, dialogPanel, 34));
        return dialogPanel;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        InterfaceC1064850dhw interfaceC1064850dhwLIZ;
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.isStateSaved() || manager.isDestroyed() || manager.findFragmentByTag(str) != null) {
            return;
        }
        InterfaceC1050680dL5 interfaceC1050680dL5 = this.listenerProvider;
        if (interfaceC1050680dL5 != null && (interfaceC1064850dhwLIZ = interfaceC1050680dL5.LIZ()) != null) {
            interfaceC1064850dhwLIZ.LIZ(this.actionParams);
        }
        super.show(manager, str);
    }
}
