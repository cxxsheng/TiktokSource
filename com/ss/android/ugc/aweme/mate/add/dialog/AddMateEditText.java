package com.ss.android.ugc.aweme.mate.add.dialog;

import X.C05AE;
import X.C0XNL;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMateEditText;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AddMateEditText extends FrameLayout {
    public final EditText a;
    public final AppCompatImageView b;
    public int c;
    public boolean d;
    public Function0<Unit> e;
    public final String f;

    public final EditText getInputView() {
        RelationLog.i(this.f, "getInputView called");
        return this.a;
    }

    public final String getHint() {
        String string;
        CharSequence hint;
        EditText editText = this.a;
        if (editText != null && (hint = editText.getHint()) != null) {
            string = hint.toString();
        } else {
            string = null;
        }
        String str = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHint called, hint: ");
        sb.append(string);
        RelationLog.i(str, StringBuilderCache.release(sb));
        return string;
    }

    public final String getText() {
        String string;
        Editable text;
        EditText editText = this.a;
        if (editText != null && (text = editText.getText()) != null) {
            string = text.toString();
        } else {
            string = null;
        }
        String str = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getText called, text: ");
        sb.append(string);
        RelationLog.i(str, StringBuilderCache.release(sb));
        return string;
    }

    public final void setOnFocusAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        RelationLog.i(this.f, "setOnFocusAction called");
        this.e = action;
    }

    public final void setMaxLength(int i) {
        String str = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMaxLength called, maxLength: ");
        sb.append(i);
        RelationLog.i(str, StringBuilderCache.release(sb));
        this.c = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.add25.di.AddMateEditText", "com_ss_android_ugc_aweme_mate_add_dialog_AddMateEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setHint(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String str = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setHint called, content: ");
        sb.append(content);
        RelationLog.i(str, StringBuilderCache.release(sb));
        EditText editText = this.a;
        if (editText != null) {
            editText.setHint(content);
        }
    }

    public final void setText(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        String str = this.f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setText called, content: ");
        sb.append(content);
        RelationLog.i(str, StringBuilderCache.release(sb));
        EditText editText = this.a;
        if (editText != null) {
            editText.setText(content);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddMateEditText(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = 20;
        this.f = "Social_Friends_AddMateEditText";
        RelationLog.i("Social_Friends_AddMateEditText", "init called");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d12d9, this);
        final EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jec);
        this.a = editText;
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lw__res_0x7f0a5079);
        this.b = appCompatImageView;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(appCompatImageView, this, 777));
            C05AE.LIZ(appCompatImageView, "清除");
        }
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.05hT
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    String str = this.a.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("afterTextChanged called, s: ");
                    sb.append((Object) editable);
                    RelationLog.i(str, StringBuilderCache.release(sb));
                    AppCompatImageView appCompatImageView2 = this.a.b;
                    if (appCompatImageView2 != null) {
                        boolean z = false;
                        if (editable != null && editable.length() != 0 && this.a.d) {
                            z = true;
                        }
                        ViewExtentionKt.LIZIZ(appCompatImageView2, z);
                    }
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    String str = this.a.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onTextChanged called, s: ");
                    sb.append((Object) charSequence);
                    sb.append(", start: ");
                    sb.append(i);
                    sb.append(", before: ");
                    sb.append(i2);
                    sb.append(", count: ");
                    sb.append(i3);
                    RelationLog.i(str, StringBuilderCache.release(sb));
                    Editable text = editText.getText();
                    int length = text.length();
                    AddMateEditText addMateEditText = this.a;
                    if (length > addMateEditText.c) {
                        String str2 = addMateEditText.f;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onTextChanged text length ");
                        sb2.append(length);
                        sb2.append(" exceeds maxLength ");
                        sb2.append(this.a.c);
                        RelationLog.i(str2, StringBuilderCache.release(sb2));
                        DuxToast.showText(context, "输入超过字符上限");
                        int selectionEnd = Selection.getSelectionEnd(text);
                        int length2 = 0;
                        String strSubstring = text.toString().substring(0, this.a.c);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        editText.setText(strSubstring);
                        Editable text2 = editText.getText();
                        if (text2 != null) {
                            length2 = text2.length();
                        }
                        if (selectionEnd > length2) {
                            selectionEnd = length2;
                        }
                        Selection.setSelection(text2, selectionEnd);
                    }
                }
            });
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.05hU
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    String str = this.a.f;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFocusChange called, hasFocus: ");
                    sb.append(z);
                    RelationLog.i(str, StringBuilderCache.release(sb));
                    AddMateEditText addMateEditText = this.a;
                    addMateEditText.d = z;
                    AppCompatImageView appCompatImageView2 = addMateEditText.b;
                    if (appCompatImageView2 != null) {
                        Editable text = addMateEditText.a.getText();
                        boolean z2 = true;
                        if (text == null || text.length() <= 0 || !z) {
                            z2 = false;
                        }
                        ViewExtentionKt.LIZIZ(appCompatImageView2, z2);
                    }
                    if (z) {
                        RelationLog.i(this.a.f, "onFocusChange view has focus");
                        Function0<Unit> function0 = this.a.e;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        AddMateEditText addMateEditText2 = this.a;
                        RelationLog.i(addMateEditText2.f, "setSelection called");
                        EditText editText2 = addMateEditText2.a;
                        if (editText2 != null) {
                            editText2.setSelection(editText2.length());
                        }
                        KeyboardUtils.openKeyboardImplicit(view);
                    }
                }
            });
        }
    }
}
