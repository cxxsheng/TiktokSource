package com.bytedance.ies.xelement.input;

import X.C2293351Eiw;
import X.C2293631EjO;
import android.content.Context;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.text.method.SingleLineTransformationMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.heytap.mcssdk.constant.MessageConstant;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.event.LynxDetailEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LynxInputView extends LynxBaseInputView {
    public static final C2293631EjO Companion = new Object() { // from class: X.1EjO
    };
    public C2293351Eiw mEditText;

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public int customTextAlignSetting(int i) {
        return 16;
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void applyCompatNumberType() {
        C2293351Eiw c2293351Eiw = null;
        if (getMCompatNumberType()) {
            C2293351Eiw c2293351Eiw2 = this.mEditText;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw2 = null;
            }
            if (c2293351Eiw2.getInputType() == 12290) {
                C2293351Eiw c2293351Eiw3 = this.mEditText;
                if (c2293351Eiw3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                } else {
                    c2293351Eiw = c2293351Eiw3;
                }
                c2293351Eiw.setInputType(2);
                return;
            }
            return;
        }
        C2293351Eiw c2293351Eiw4 = this.mEditText;
        if (c2293351Eiw4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw4 = null;
        }
        if (c2293351Eiw4.getInputType() != 2) {
            return;
        }
        C2293351Eiw c2293351Eiw5 = this.mEditText;
        if (c2293351Eiw5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw5;
        }
        c2293351Eiw.setInputType(MessageConstant.CommandId.COMMAND_UNREGISTER);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxInputView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void customConfig(EditText editText) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        editText.setLines(1);
        editText.setSingleLine(true);
        editText.setHorizontallyScrolling(true);
    }

    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView, com.lynx.tasm.behavior.ui.LynxUI
    public C2293351Eiw createView(Context context) {
        C2293351Eiw c2293351EiwCreateView = super.createView(context);
        this.mEditText = c2293351EiwCreateView;
        if (c2293351EiwCreateView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351EiwCreateView = null;
        }
        c2293351EiwCreateView.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1EjK
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                return LynxInputView.m507createView$lambda2$lambda1(this.a, textView, i, keyEvent);
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c2293351EiwCreateView, null);
        c2293351EiwCreateView.setImeOptions(6);
        C2293351Eiw c2293351Eiw = this.mEditText;
        if (c2293351Eiw == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            return null;
        }
        return c2293351Eiw;
    }

    @LynxProp(defaultBoolean = false, name = "password")
    public final void setIsPassword(boolean z) {
        C2293351Eiw c2293351Eiw = null;
        if (z) {
            C2293351Eiw c2293351Eiw2 = this.mEditText;
            if (c2293351Eiw2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw2 = null;
            }
            int selectionStart = c2293351Eiw2.getSelectionStart();
            C2293351Eiw c2293351Eiw3 = this.mEditText;
            if (c2293351Eiw3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw3 = null;
            }
            c2293351Eiw3.setInputType(128);
            C2293351Eiw c2293351Eiw4 = this.mEditText;
            if (c2293351Eiw4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                c2293351Eiw4 = null;
            }
            c2293351Eiw4.setTransformationMethod(PasswordTransformationMethod.getInstance());
            C2293351Eiw c2293351Eiw5 = this.mEditText;
            if (c2293351Eiw5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            } else {
                c2293351Eiw = c2293351Eiw5;
            }
            c2293351Eiw.setSelection(selectionStart);
            return;
        }
        C2293351Eiw c2293351Eiw6 = this.mEditText;
        if (c2293351Eiw6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw6 = null;
        }
        int selectionStart2 = c2293351Eiw6.getSelectionStart();
        C2293351Eiw c2293351Eiw7 = this.mEditText;
        if (c2293351Eiw7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw7 = null;
        }
        c2293351Eiw7.setInputType(getMInputTypeStash());
        C2293351Eiw c2293351Eiw8 = this.mEditText;
        if (c2293351Eiw8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
            c2293351Eiw8 = null;
        }
        c2293351Eiw8.setTransformationMethod(SingleLineTransformationMethod.getInstance());
        C2293351Eiw c2293351Eiw9 = this.mEditText;
        if (c2293351Eiw9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mEditText");
        } else {
            c2293351Eiw = c2293351Eiw9;
        }
        c2293351Eiw.setSelection(selectionStart2);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.ies.xelement.input.LynxBaseInputView
    public void customInputTypeSetting(EditText editText, String str) {
        Intrinsics.checkNotNullParameter(editText, "editText");
        if (str != null) {
            switch (str.hashCode()) {
                case -1034364087:
                    if (str.equals("number")) {
                        if (getMCompatNumberType()) {
                            editText.setInputType(2);
                            break;
                        } else {
                            editText.setInputType(MessageConstant.CommandId.COMMAND_UNREGISTER);
                            break;
                        }
                    }
                    break;
                case 114715:
                    if (str.equals("tel")) {
                        editText.setInputType(3);
                        break;
                    }
                    break;
                case 3556653:
                    if (str.equals("text")) {
                        editText.setInputType(1);
                        break;
                    }
                    break;
                case 95582509:
                    if (str.equals("digit")) {
                        editText.setInputType(8194);
                        break;
                    }
                    break;
                case 96619420:
                    if (str.equals("email")) {
                        editText.setInputType(32);
                        break;
                    }
                    break;
                case 1216985755:
                    if (str.equals("password")) {
                        editText.setInputType(128);
                        break;
                    }
                    break;
            }
        }
        int selectionStart = editText.getSelectionStart();
        if (!Intrinsics.areEqual(str, "password")) {
            editText.setTransformationMethod(SingleLineTransformationMethod.getInstance());
        } else {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
        editText.setSelection(selectionStart);
    }

    /* renamed from: createView$lambda-2$lambda-1, reason: not valid java name */
    public static final boolean m507createView$lambda2$lambda1(LynxInputView this$0, TextView textView, int i, KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (i == 0 || i == 2 || i == 3 || i == 4 || i == 5 || i == 6) {
            if (this$0.getMIsBindConfirm()) {
                EventEmitter eventEmitter = this$0.getLynxContext().getEventEmitter();
                LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(this$0.getSign(), "confirm");
                C2293351Eiw c2293351Eiw = this$0.mEditText;
                String string = null;
                if (c2293351Eiw == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mEditText");
                    c2293351Eiw = null;
                }
                Editable text = c2293351Eiw.getText();
                if (text != null) {
                    string = text.toString();
                }
                lynxDetailEvent.addDetail("value", string);
                eventEmitter.sendCustomEvent(lynxDetailEvent);
            }
            if (i != 5) {
                this$0.setFocus(false);
                return true;
            }
        }
        return false;
    }
}
