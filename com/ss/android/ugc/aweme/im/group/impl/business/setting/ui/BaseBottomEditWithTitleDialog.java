package com.ss.android.ugc.aweme.im.group.impl.business.setting.ui;

import X.C1707880uR5;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseBottomEditWithTitleDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class BaseBottomEditWithTitleDialog extends BaseGroupEditDialog {
    public DuxTextView cancelBtn;
    public View clearBtn;
    public DuxTextView dialogTitleTv;
    public View editTitleContainer;
    public DuxTextView editTitleTv;
    public DuxTextView saveBtn;
    public int inputMaxLength = 10;
    public String dialogTitle = "";
    public String editHint = "";
    public String cancelContent = "";
    public String saveContent = "";
    public String initInputText = "";

    public boolean canSaveEmpty() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public int getLayoutResource() {
        return R.layout.__res_0x7f0d1697;
    }

    public void initParams() {
    }

    public void onSaveClick() {
    }

    public final String getCancelContent() {
        return this.cancelContent;
    }

    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    public final String getEditHint() {
        return this.editHint;
    }

    public final String getInitInputText() {
        return this.initInputText;
    }

    public final int getInputMaxLength() {
        return this.inputMaxLength;
    }

    public final String getSaveContent() {
        return this.saveContent;
    }

    public final DuxTextView getCancelBtn() {
        DuxTextView duxTextView = this.cancelBtn;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cancelBtn");
        return null;
    }

    public final View getClearBtn() {
        View view = this.clearBtn;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
        return null;
    }

    public final DuxTextView getDialogTitleTv() {
        DuxTextView duxTextView = this.dialogTitleTv;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dialogTitleTv");
        return null;
    }

    public final View getEditTitleContainer() {
        View view = this.editTitleContainer;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editTitleContainer");
        return null;
    }

    public final DuxTextView getEditTitleTv() {
        DuxTextView duxTextView = this.editTitleTv;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editTitleTv");
        return null;
    }

    public final DuxTextView getSaveBtn() {
        DuxTextView duxTextView = this.saveBtn;
        if (duxTextView != null) {
            return duxTextView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("saveBtn");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initEvent() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getSaveBtn(), new ACListenerS40S0100000_2(this, 2595));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getCancelBtn(), new ACListenerS40S0100000_2(this, 2596));
        getInput().addTextChangedListener(new TextWatcher() { // from class: X.0xjO
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int i;
                String strLIZIZ = C0MS0.LIZIZ(String.valueOf(editable));
                if (TextUtils.isEmpty(editable)) {
                    this.a.getSaveBtn().setEnabled(this.a.canSaveEmpty());
                } else {
                    this.a.getSaveBtn().setEnabled(!TextUtils.equals(strLIZIZ, this.a.getInitInputText()));
                }
                View clearBtn = this.a.getClearBtn();
                if (this.a.isKeyboardShow() && !TextUtils.isEmpty(editable)) {
                    i = 0;
                } else {
                    i = 8;
                }
                clearBtn.setVisibility(i);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                BaseBottomEditWithTitleDialog baseBottomEditWithTitleDialog = this.a;
                baseBottomEditWithTitleDialog.checkLength(baseBottomEditWithTitleDialog.getInput(), this.a.getInputMaxLength());
            }
        });
        getInput().setOnKeyListener(new View.OnKeyListener() { // from class: X.0xjQ
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return i == 66;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getClearBtn(), new ACListenerS40S0100000_2(this, 2597));
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog
    public void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        setDialogTitleTv((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.b5b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        setCancelBtn((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.u_6_res_0x7f0a8bd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        setSaveBtn((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.dtd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        setClearBtn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.hh5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        setEditTitleContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.gv5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        setEditTitleTv((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
        getDialogTitleTv().setText(this.dialogTitle);
        getInput().setHint(this.editHint);
        View clearBtn = getClearBtn();
        String str = this.initInputText;
        int i = 0;
        if (str == null || str.length() == 0) {
            i = 8;
        }
        clearBtn.setVisibility(i);
    }

    public final void setInputMaxLength(int i) {
        this.inputMaxLength = i;
    }

    @Override // com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.BaseGroupEditDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initParams();
    }

    public final void setCancelBtn(DuxTextView duxTextView) {
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.cancelBtn = duxTextView;
    }

    public final void setClearBtn(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.clearBtn = view;
    }

    public final void setDialogTitleTv(DuxTextView duxTextView) {
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.dialogTitleTv = duxTextView;
    }

    public final void setEditTitleContainer(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.editTitleContainer = view;
    }

    public final void setEditTitleTv(DuxTextView duxTextView) {
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.editTitleTv = duxTextView;
    }

    public final void setSaveBtn(DuxTextView duxTextView) {
        Intrinsics.checkNotNullParameter(duxTextView, "<set-?>");
        this.saveBtn = duxTextView;
    }

    public final void setCancelContent(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.cancelContent = value;
        if (value.length() > 0) {
            getCancelBtn().setText(value);
        }
    }

    public final void setDialogTitle(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.dialogTitle = value;
        if (value.length() > 0) {
            getDialogTitleTv().setText(value);
        }
    }

    public final void setEditHint(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.editHint = value;
        if (value.length() > 0) {
            getInput().setHint(value);
        }
    }

    public final void setSaveContent(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.saveContent = value;
        if (value.length() > 0) {
            getSaveBtn().setText(value);
        }
    }

    public final void setEditTitle(String editTitle) {
        Intrinsics.checkNotNullParameter(editTitle, "editTitle");
        if (editTitle.length() > 0) {
            C1707880uR5.LJFF(getEditTitleContainer());
            getEditTitleTv().setText(editTitle);
        } else {
            C1707880uR5.LIZLLL(getEditTitleContainer());
        }
    }

    public final void setInitInputText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.initInputText = value;
        if (IMExtensionsKt.isNonNullOrEmpty(value)) {
            getClearBtn().setVisibility(0);
            getInput().setText(value);
            getInput().setSelection(value.length());
            return;
        }
        getClearBtn().setVisibility(8);
    }
}
