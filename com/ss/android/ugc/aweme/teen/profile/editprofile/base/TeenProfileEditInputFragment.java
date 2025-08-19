package com.ss.android.ugc.aweme.teen.profile.editprofile.base;

import X.C05PQ;
import Y.ACListenerS540S0100000_12;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class TeenProfileEditInputFragment extends DialogFragment implements SceneInterface {
    public View mStatusBar;
    public ButtonTitleBar mTitleBar;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/editprofile/base/TeenProfileEditInputFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenProfileEditInputFragment";
    }

    public final boolean localCheckInput() {
        return true;
    }

    public abstract void returnProfileInfo();

    public final View getMStatusBar() {
        return this.mStatusBar;
    }

    public final ButtonTitleBar getMTitleBar() {
        return this.mTitleBar;
    }

    public final boolean isSaveButtonEnabled() {
        ButtonTitleBar buttonTitleBar = this.mTitleBar;
        Intrinsics.checkNotNull(buttonTitleBar);
        return buttonTitleBar.getEndBtn().isClickable();
    }

    public final void disableSaveButton() {
        ButtonTitleBar buttonTitleBar = this.mTitleBar;
        Intrinsics.checkNotNull(buttonTitleBar);
        buttonTitleBar.getEndBtn().setAlpha(0.34f);
        ButtonTitleBar buttonTitleBar2 = this.mTitleBar;
        Intrinsics.checkNotNull(buttonTitleBar2);
        buttonTitleBar2.getEndBtn().setClickable(false);
    }

    public final void enableSaveButton() {
        ButtonTitleBar buttonTitleBar = this.mTitleBar;
        Intrinsics.checkNotNull(buttonTitleBar);
        buttonTitleBar.getEndBtn().setAlpha(1.0f);
        ButtonTitleBar buttonTitleBar2 = this.mTitleBar;
        Intrinsics.checkNotNull(buttonTitleBar2);
        buttonTitleBar2.getEndBtn().setClickable(true);
    }

    public boolean onBackPressed() {
        if (isSaveButtonEnabled()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f1189d2, new ACListenerS540S0100000_12(this, 32));
            builder.setNegativeButton(R.string.__res_0x7f118993, new ACListenerS540S0100000_12(this, 33));
            builder.setMessage(R.string.__res_0x7f1189d4);
            Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
            Intrinsics.checkNotNullExpressionValue(dialogShowDefaultDialog, "showDefaultDialog(...)");
            C05PQ.LIZ(dialogShowDefaultDialog);
            return true;
        }
        dismiss();
        return true;
    }

    public final void setMStatusBar(View view) {
        this.mStatusBar = view;
    }

    public final void setMTitleBar(ButtonTitleBar buttonTitleBar) {
        this.mTitleBar = buttonTitleBar;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b44);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.05Hu
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (i == 4 && e.getAction() == 1) {
                    this.a.onBackPressed();
                    return true;
                }
                return false;
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        Intrinsics.checkNotNull(window);
        window.setSoftInputMode(4);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.ba.tee66", "s", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void checkLength(EditText editText, int i) {
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text.length() > i) {
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11899d, String.valueOf(i))).show();
            int selectionEnd = Selection.getSelectionEnd(text);
            String strSubstring = text.toString().substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            editText.setText(strSubstring);
            Editable text2 = editText.getText();
            if (selectionEnd > text2.length()) {
                selectionEnd = text2.length();
            }
            Selection.setSelection(text2, selectionEnd);
        }
    }
}
