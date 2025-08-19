package com.ss.android.ugc.aweme.im.sdk.chatprofile.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.Selection;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ui.IMLengthCheckableEditLayout;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class IMLengthCheckableEditLayout extends ConstraintLayout {
    public Map<Integer, View> a;
    public int b;
    public String c;
    public String d;
    public Function1<? super Editable, Unit> e;
    public boolean f;

    public final Function1<Editable, Unit> getAfterTextChangedCallback() {
        return this.e;
    }

    public final boolean getAlwaysShowTextCount() {
        return this.f;
    }

    public final EditText getInputView() {
        return (EditText) D1(R.id.heu);
    }

    public final CharSequence getText() {
        return ((AppCompatEditText) D1(R.id.heu)).getText();
    }

    public final int getGapHeight() {
        if (D1(R.id.her).getVisibility() == 8) {
            return ((int) UIUtils.dip2Px(getContext(), 22.0f)) - (getHeight() - D1(R.id.heu).getBottom());
        }
        return (int) UIUtils.dip2Px(getContext(), 6.0f);
    }

    public final void setAfterTextChangedCallback(Function1<? super Editable, Unit> function1) {
        this.e = function1;
    }

    public final void setAlwaysShowTextCount(boolean z) {
        this.f = z;
    }

    public final void setHintRes(String str) {
        this.c = str;
    }

    public final void setMaxLength(int i) {
        this.b = i;
    }

    public final void setWarningContent(String str) {
        this.d = str;
    }

    public final void setText(CharSequence charSequence) {
        ((TextView) D1(R.id.heu)).setText(charSequence);
    }

    public final View D1(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.ui.IMLengthCheckableEditLayout", "com_ss_android_ugc_aweme_im_sdk_chatprofile_ui_IMLengthCheckableEditLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IMLengthCheckableEditLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMLengthCheckableEditLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.b = UserPublishActiveness.INVALID_VALUE;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04064c, R.attr.__res_0x7f0408f5, R.attr.__res_0x7f040efb});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.c = typedArrayObtainStyledAttributes.getString(0);
            this.b = typedArrayObtainStyledAttributes.getInteger(1, UserPublishActiveness.INVALID_VALUE);
            this.d = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
        }
        View.inflate(context, R.layout.__res_0x7f0d1b79, this);
        String str = this.c;
        if (!(str == null || str.length() == 0)) {
            ((TextView) D1(R.id.heu)).setHint(this.c);
        }
        ((TextView) D1(R.id.heu)).addTextChangedListener(new TextWatcher() { // from class: X.05LV
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                int length;
                String strValueOf;
                int length2 = 0;
                if (this.a.getAlwaysShowTextCount()) {
                    this.a.D1(R.id.her).setVisibility(0);
                    ((TextView) this.a.D1(R.id.her)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getResources(), R.color.__res_0x7f060198));
                    TextView textView = (TextView) this.a.D1(R.id.her);
                    StringBuilder sb = StringBuilderCache.get();
                    Editable text = ((AppCompatEditText) this.a.D1(R.id.heu)).getText();
                    if (text != null) {
                        length2 = text.length();
                    }
                    sb.append(length2);
                    sb.append('/');
                    sb.append(this.a.b);
                    textView.setText(StringBuilderCache.release(sb));
                } else {
                    IMLengthCheckableEditLayout iMLengthCheckableEditLayout = this.a;
                    Editable text2 = ((AppCompatEditText) iMLengthCheckableEditLayout.D1(R.id.heu)).getText();
                    if (text2 != null) {
                        length = text2.length();
                    } else {
                        length = 0;
                    }
                    int i2 = iMLengthCheckableEditLayout.b - length;
                    TextView textView2 = (TextView) iMLengthCheckableEditLayout.D1(R.id.her);
                    if (i2 <= 4) {
                        iMLengthCheckableEditLayout.D1(R.id.her).setVisibility(0);
                        ((TextView) iMLengthCheckableEditLayout.D1(R.id.her)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(iMLengthCheckableEditLayout.getResources(), R.color.__res_0x7f060156));
                        strValueOf = String.valueOf(i2);
                    } else if (i2 <= 9) {
                        iMLengthCheckableEditLayout.D1(R.id.her).setVisibility(0);
                        ((TextView) iMLengthCheckableEditLayout.D1(R.id.her)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(iMLengthCheckableEditLayout.getResources(), R.color.__res_0x7f060198));
                        strValueOf = String.valueOf(i2);
                    } else {
                        iMLengthCheckableEditLayout.D1(R.id.her).setVisibility(8);
                        strValueOf = "";
                    }
                    textView2.setText(strValueOf);
                }
                Function1<Editable, Unit> afterTextChangedCallback = this.a.getAfterTextChangedCallback();
                if (afterTextChangedCallback != null) {
                    afterTextChangedCallback.invoke(editable);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                IMLengthCheckableEditLayout iMLengthCheckableEditLayout = this.a;
                Editable text = ((AppCompatEditText) iMLengthCheckableEditLayout.D1(R.id.heu)).getText();
                if (text != null && text.length() > iMLengthCheckableEditLayout.b) {
                    C1745020vOz.LIZJ(iMLengthCheckableEditLayout.getContext(), iMLengthCheckableEditLayout.d, 12);
                    int selectionEnd = Selection.getSelectionEnd(text);
                    String strSubstring = text.toString().substring(0, iMLengthCheckableEditLayout.b);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    ((TextView) iMLengthCheckableEditLayout.D1(R.id.heu)).setText(strSubstring);
                    Editable text2 = ((AppCompatEditText) iMLengthCheckableEditLayout.D1(R.id.heu)).getText();
                    if (text2 != null) {
                        if (selectionEnd > text2.length()) {
                            selectionEnd = text2.length();
                        }
                        Selection.setSelection(text2, selectionEnd);
                    }
                }
            }
        });
        setFocusableInTouchMode(true);
        setFocusable(true);
    }
}
