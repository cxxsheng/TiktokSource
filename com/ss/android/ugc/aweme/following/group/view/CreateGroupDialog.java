package com.ss.android.ugc.aweme.following.group.view;

import X.C1302704wY;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatDialog;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class CreateGroupDialog extends AppCompatDialog {
    public static final C1302704wY Companion = new Object() { // from class: X.04wY
    };
    public Function1<? super String, Unit> callback;
    public String defaultInput;
    public Button mBtnCancel;
    public ImageButton mBtnClear;
    public Button mBtnConfirm;
    public Context mContext;
    public String mEnterFrom;
    public EditText mInput;
    public String mPreviousPage;
    public View mRootView;
    public DmtTextView mTitle;
    public int titleType;

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        hideKeyboard();
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        super.dismiss();
    }

    private final void hideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            EditText editText = this.mInput;
            Intrinsics.checkNotNull(editText);
            inputMethodManager.hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }
    }

    public final void showKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(this.mInput, 1);
        }
    }

    private final String getTitle() {
        int i = this.titleType;
        if (i != 0) {
            if (i != 1) {
                String string = getContext().getString(R.string.__res_0x7f116f00);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = getContext().getString(R.string.__res_0x7f116efa);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        String string3 = getContext().getString(R.string.__res_0x7f116f00);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        return string3;
    }

    public final void setTitleType(int i) {
        this.titleType = i;
    }

    public final void setCallback(Function1<? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void setDefaultInput(String defaultInput) {
        Intrinsics.checkNotNullParameter(defaultInput, "defaultInput");
        this.defaultInput = defaultInput;
    }

    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.mEnterFrom = enterFrom;
    }

    public final void setPreviousPage(String previousPage) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.mPreviousPage = previousPage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateGroupDialog(Context mContext) {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mRootView = LayoutInflater.from(mContext).inflate(R.layout.__res_0x7f0d2a5a, (ViewGroup) null);
        this.defaultInput = "";
        this.mEnterFrom = "";
        this.mPreviousPage = "";
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Editable text;
        super.onCreate(bundle);
        supportRequestWindowFeature(1);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-2, -2);
        Window window2 = getWindow();
        Intrinsics.checkNotNull(window2);
        int i = 0;
        window2.setBackgroundDrawable(new ColorDrawable(0));
        View view = this.mRootView;
        if (view != null) {
            setContentView(view);
            this.mTitle = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._12e_res_0x7f0ab639);
            this.mInput = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hxc);
            this.mBtnCancel = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b5b);
            this.mBtnConfirm = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5y);
            this.mBtnClear = (ImageButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btn_clear);
        }
        Button button = this.mBtnCancel;
        if (button != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS40S0100000_2(this, 2215));
        }
        Button button2 = this.mBtnConfirm;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS40S0100000_2(this, 2216));
        }
        EditText editText = this.mInput;
        if (editText != null) {
            editText.setText(new SpannableStringBuilder(this.defaultInput));
            editText.setSelection(this.defaultInput.length());
            editText.addTextChangedListener(new SimpleTextWatcher() { // from class: X.05LZ
                @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
                public final void afterTextChanged(Editable s) {
                    String strSubstring;
                    Intrinsics.checkNotNullParameter(s, "s");
                    int i2 = 0;
                    if (Character.codePointCount(s, 0, s.length()) > 12) {
                        DuxToast.showText(this.a.mContext, R.string.__res_0x7f116edc);
                        int selectionEnd = Selection.getSelectionEnd(s);
                        String string = s.toString();
                        String strSubstring2 = "";
                        if (selectionEnd == 0) {
                            strSubstring = "";
                        } else {
                            strSubstring = string.substring(0, selectionEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        if (selectionEnd != string.length()) {
                            strSubstring2 = string.substring(selectionEnd);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        }
                        int iCodePointCount = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
                        StringBuilder sb = new StringBuilder();
                        int i3 = 12 - iCodePointCount;
                        for (int i4 = 0; i4 < i3; i4++) {
                            sb.append(Character.toChars(Character.codePointAt(strSubstring, sb.length())));
                        }
                        sb.append(strSubstring2);
                        EditText editText2 = this.a.mInput;
                        if (editText2 != null) {
                            editText2.setText(sb.toString());
                            Selection.setSelection(editText2.getText(), Math.min(editText2.length() - strSubstring2.length(), editText2.length()));
                        }
                    }
                    ImageButton imageButton = this.a.mBtnClear;
                    if (imageButton != null) {
                        if (s.length() == 0) {
                            i2 = 4;
                        }
                        imageButton.setVisibility(i2);
                    }
                }
            });
        }
        ImageButton imageButton = this.mBtnClear;
        if (imageButton != null) {
            EditText editText2 = this.mInput;
            if (editText2 == null || (text = editText2.getText()) == null || text.length() <= 0) {
                i = 4;
            }
            imageButton.setVisibility(i);
        }
        ImageButton imageButton2 = this.mBtnClear;
        if (imageButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton2, new ACListenerS40S0100000_2(this, 2217));
        }
        DmtTextView dmtTextView = this.mTitle;
        if (dmtTextView != null) {
            dmtTextView.setText(getTitle());
        }
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.05kA
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Task.delay(100L).continueWith(new AContinuationS658S0100000_2(this.a, 10), Task.UI_THREAD_EXECUTOR);
            }
        });
    }
}
