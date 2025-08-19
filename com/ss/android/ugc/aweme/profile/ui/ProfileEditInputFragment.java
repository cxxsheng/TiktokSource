package com.ss.android.ugc.aweme.profile.ui;

import Y.ACListenerS569S0100000_51;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.view.KeyEvent;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public abstract class ProfileEditInputFragment extends ProfileDetailEditFragment {
    public ButtonTitleBar mTitleBar;

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/ProfileEditInputFragment";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.ProfileDetailEditFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ProfileEditInputFragment";
    }

    public boolean localCheckInput() {
        return true;
    }

    public abstract void returnProfileInfo();

    public void hideSaveButton() {
        disableSaveButton();
        this.mTitleBar.getEndBtn().setVisibility(8);
    }

    public boolean isSaveButtonEnabled() {
        return this.mTitleBar.getEndBtn().isClickable();
    }

    public void disableSaveButton() {
        this.mTitleBar.getEndBtn().setEnabled(false);
        this.mTitleBar.getEndBtn().setAlpha(0.34f);
        this.mTitleBar.getEndBtn().setClickable(false);
    }

    public void enableSaveButton() {
        this.mTitleBar.getEndBtn().setAlpha(1.0f);
        this.mTitleBar.getEndBtn().setClickable(true);
        this.mTitleBar.getEndBtn().setEnabled(true);
    }

    public boolean onBackPressed() {
        if (isSaveButtonEnabled()) {
            DmtDialog.Builder builder = new DmtDialog.Builder(getContext());
            builder.setPositiveButton(R.string.__res_0x7f11772f, new ACListenerS569S0100000_51(this, 10));
            builder.setNegativeButton(R.string.__res_0x7f113616, new ACListenerS569S0100000_51(this, 11));
            builder.setMessage(R.string.__res_0x7f117768);
            builder.create().showDefaultDialog();
            return true;
        }
        dismissAllowingStateLoss();
        return true;
    }

    public void setTitleBarLargeFont() {
        if (this.mTitleBar.getStartBtn() != null) {
            this.mTitleBar.getStartBtn().setScaleType(ImageView.ScaleType.FIT_CENTER);
            ProfileLargeFontModeUtil.LIZ.LIZLLL(40, this.mTitleBar.getStartBtn());
        }
        if (this.mTitleBar.getTitleView() != null) {
            DmtTextView titleView = this.mTitleBar.getTitleView();
            ProfileLargeFontModeUtil.LIZ.getClass();
            titleView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(17));
        }
        if (this.mTitleBar.getEndBtn() != null) {
            DmtTextView endBtn = this.mTitleBar.getEndBtn();
            ProfileLargeFontModeUtil.LIZ.getClass();
            endBtn.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120a4a);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.1HFW
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                return this.a.lambda$onCreateDialog$2(dialogInterface, i, keyEvent);
            }
        });
        dialogOnCreateDialog.getWindow().setSoftInputMode(4);
        return dialogOnCreateDialog;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$1(DialogInterface dialogInterface, int i) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBackPressed$0(DialogInterface dialogInterface, int i) {
        if (localCheckInput()) {
            returnProfileInfo();
            dismiss();
        } else {
            dialogInterface.dismiss();
        }
    }

    public boolean checkLength(EditText editText, int i) {
        Editable text = editText.getText();
        if (text.length() <= i) {
            return false;
        }
        if (getActivity() != null) {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            FragmentActivity context = getActivity();
            DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent("已超出最大字数限制");
            duxToastV2.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            duxToastV2.LJFF(context, duxToastTextContent, null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
        }
        int selectionEnd = Selection.getSelectionEnd(text);
        editText.setText(text.toString().substring(0, i));
        Editable text2 = editText.getText();
        if (selectionEnd > text2.length()) {
            selectionEnd = text2.length();
        }
        Selection.setSelection(text2, selectionEnd);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateDialog$2(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 1) {
            onBackPressed();
            return true;
        }
        return false;
    }
}
