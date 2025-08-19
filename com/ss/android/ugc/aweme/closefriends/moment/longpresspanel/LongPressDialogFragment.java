package com.ss.android.ugc.aweme.closefriends.moment.longpresspanel;

import X.AbstractC1069060doj;
import X.C1069070dok;
import X.C1076410e0a;
import X.C1121080fAd;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.DialogPanel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LongPressDialogFragment extends AppCompatDialogFragment implements SceneInterface {
    public static final C1076410e0a Companion = new Object() { // from class: X.0e0a
    };
    public C1069070dok model;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/moment/longpresspanel/LongPressDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LongPressDialogFragment";
    }

    public final C1069070dok getModel() {
        return this.model;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        EventBusWrapper.post(new C1121080fAd(true, "cf_share_dialog"));
        super.onStart();
    }

    public final void setModel(C1069070dok c1069070dok) {
        this.model = c1069070dok;
    }

    public final void initModel(C1069070dok model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.model = model;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        EventBusWrapper.post(new C1121080fAd(false, "cf_share_dialog"));
        super.onDismiss(dialog);
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context activity = getActivity();
        if (activity == null) {
            activity = ActivityStack.getTopActivity();
        }
        Intrinsics.checkNotNull(activity);
        DialogPanel dialogPanel = new DialogPanel(activity, this, R.style.__res_0x7f120718, false);
        C1069070dok c1069070dok = this.model;
        if (c1069070dok != null) {
            c1069070dok.f = this;
            AbstractC1069060doj abstractC1069060doj = c1069070dok.l;
            if (abstractC1069060doj != null) {
                abstractC1069060doj.LIZLLL = this;
            }
            dialogPanel.init(c1069070dok, 16);
        }
        return dialogPanel;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        if (manager.findFragmentByTag(str) == null) {
            super.show(manager, "LongPressSharePanelDialogFragment");
        }
    }
}
