package com.ss.android.ugc.aweme.setting.ui;

import X.C1261570ipE;
import X.C818860VxZ;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.ImageButton;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.setting.ui.EditChatBlockWordsDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class EditChatBlockWordsDialog extends Dialog {
    public List<String> currentWords;
    public DmtEditText etWord;
    public Function1<? super String, Unit> onWordSubmittedListener;
    public String submittedWord;
    public DmtButton tvSubmit;

    public void com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final List<String> getCurrentWords() {
        return this.currentWords;
    }

    public final Function1<String, Unit> getOnWordSubmittedListener() {
        return this.onWordSubmittedListener;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        Function1<? super String, Unit> function1;
        super.dismiss();
        KeyboardUtils.dismissKeyboard(this.etWord);
        String str = this.submittedWord;
        if (str != null && (function1 = this.onWordSubmittedListener) != null) {
            function1.invoke(str);
        }
    }

    private final void initView() {
        this.tvSubmit = (DmtButton) findViewById(R.id.c_b);
        this.etWord = (DmtEditText) findViewById(R.id.hx9);
        View viewFindViewById = findViewById(R.id.cancel_btn);
        final ImageButton imageButton = (ImageButton) findViewById(R.id.btn_clear);
        setSubmitEnabled(false);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3783));
        }
        if (imageButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new ACListenerS40S0100000_2(this, 3784));
        }
        DmtButton dmtButton = this.tvSubmit;
        if (dmtButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, new ACListenerS40S0100000_2(this, 3785));
        }
        DmtEditText dmtEditText = this.etWord;
        if (dmtEditText != null) {
            dmtEditText.addTextChangedListener(new TextWatcher() { // from class: X.04t8
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String string;
                    boolean z;
                    if (editable == null || (string = editable.toString()) == null) {
                        string = "";
                    }
                    EditChatBlockWordsDialog editChatBlockWordsDialog = this.a;
                    int length = string.length();
                    int i = 0;
                    if (1 <= length && length < 9 && StringsKt__StringsKt.trim((CharSequence) string).toString().length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    editChatBlockWordsDialog.setSubmitEnabled(z);
                    ImageButton imageButton2 = imageButton;
                    if (imageButton2 != null) {
                        if (string.length() == 0) {
                            i = 8;
                        }
                        imageButton2.setVisibility(i);
                    }
                }
            });
            dmtEditText.requestFocus();
            TimonTransmit.android_view_View_postDelayed(dmtEditText, new Runnable() { // from class: X.04oN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    KeyboardUtils.openKeyboardImplicit(this.a.etWord);
                }
            }, 200L);
        }
    }

    public final void setOnWordSubmittedListener(Function1<? super String, Unit> function1) {
        this.onWordSubmittedListener = function1;
    }

    public final void setCurrentWords(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.currentWords = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditChatBlockWordsDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.currentWords = CollectionsKt__CollectionsKt.emptyList();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(EditChatBlockWordsDialog editChatBlockWordsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(editChatBlockWordsDialog, false);
        }
        editChatBlockWordsDialog.com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(EditChatBlockWordsDialog editChatBlockWordsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(editChatBlockWordsDialog, true);
        }
        editChatBlockWordsDialog.com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(EditChatBlockWordsDialog editChatBlockWordsDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(editChatBlockWordsDialog, false);
        }
        editChatBlockWordsDialog.com_ss_android_ugc_aweme_setting_ui_EditChatBlockWordsDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d32a3);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setLayout(-1, -2);
            window.setGravity(1);
        }
        initView();
    }

    public final void setSubmitEnabled(boolean z) {
        if (z) {
            DmtButton dmtButton = this.tvSubmit;
            if (dmtButton != null) {
                dmtButton.setEnabled(true);
            }
            DmtButton dmtButton2 = this.tvSubmit;
            if (dmtButton2 != null) {
                dmtButton2.setAlpha(1.0f);
                return;
            }
            return;
        }
        DmtButton dmtButton3 = this.tvSubmit;
        if (dmtButton3 != null) {
            dmtButton3.setEnabled(false);
        }
        DmtButton dmtButton4 = this.tvSubmit;
        if (dmtButton4 == null) {
            return;
        }
        dmtButton4.setAlpha(0.34f);
    }
}
