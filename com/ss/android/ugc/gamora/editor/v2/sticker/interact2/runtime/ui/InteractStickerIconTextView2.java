package com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.ui;

import X.C0XNL;
import X.C1384540m1Z;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.InteractStickerBigFontOptSwitch;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.IconTextInputFilterHelper;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public abstract class InteractStickerIconTextView2 extends FrameLayout {
    public C1384540m1Z a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;

    public abstract Drawable getBackgroundDrawable();

    public abstract Drawable getIconDrawable();

    public abstract int getInputHint();

    public abstract int getTextHintResId();

    public abstract int[] getTextShaderColors();

    public abstract void setInputHint(int i);

    public final C1384540m1Z getStyle() {
        return this.a;
    }

    private final IconTextInputFilterHelper getInputFilterHelper() {
        return (IconTextInputFilterHelper) this.f.getValue();
    }

    private final int getMaxStickerWidth() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final String getContent() {
        return String.valueOf(getEditText().getText());
    }

    public final SocialTouchableEditText getEditText() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SocialTouchableEditText) value;
    }

    public final TextView getIconView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final LinearLayout getRootContainer() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final int getMaxTextWidth() {
        int paddingLeft = getIconView().getPaddingLeft();
        int paddingRight = getIconView().getPaddingRight();
        int paddingLeft2 = getEditText().getPaddingLeft();
        return getMaxStickerWidth() - (((paddingLeft + paddingRight) + paddingLeft2) + getEditText().getPaddingRight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        setTextSize(23);
        SocialTouchableEditText editText = getEditText();
        editText.setFilters(new InputFilter[]{getInputFilterHelper().LIZIZ.getValue(), getInputFilterHelper().LIZJ.getValue()});
        editText.setHint(getTextHintResId());
        LIZLLL(new C1384540m1Z(getIconDrawable().getIntrinsicHeight() / getIconDrawable().getIntrinsicWidth(), getIconDrawable(), getBackgroundDrawable(), null, 1, getTextShaderColors(), null));
        getEditText().addTextChangedListener(new TextWatcher() { // from class: X.0m1a
            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!TextUtils.isEmpty(String.valueOf(this.a.getEditText().getText()))) {
                    this.a.getEditText().setHint("");
                } else {
                    this.a.getEditText().setHint(this.a.getInputHint());
                }
            }
        });
    }

    public final void setStyle(C1384540m1Z c1384540m1Z) {
        this.a = c1384540m1Z;
    }

    public final void LIZJ(String str) {
        setText(str);
        LIZ(false);
    }

    public final void setShowInputFilterToast(boolean z) {
        getInputFilterHelper().LIZ = z;
    }

    public final void setTextSize(int i) {
        if (InteractStickerBigFontOptSwitch.INSTANCE.isOpen()) {
            getEditText().setTextSize(1, i);
        } else {
            getEditText().setTextSize(i);
        }
        setIconSize(i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.ru.ui.InteractStickerIconTextView2", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_runtime_ui_InteractStickerIconTextView2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(String str) {
        String string;
        int length;
        Editable text = getEditText().getText();
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, str)) {
            return;
        }
        getEditText().setText(str);
        SocialTouchableEditText editText = getEditText();
        Editable text2 = getEditText().getText();
        if (text2 != null) {
            length = text2.length();
        } else {
            length = 0;
        }
        editText.setSelection(length);
    }

    private final void setIconSize(int i) {
        float fSp2px;
        float fSp2px2;
        TextView iconView = getIconView();
        SpannableString spannableString = new SpannableString(" ");
        Drawable iconDrawable = getIconDrawable();
        float f = i * 0.7826087f;
        float intrinsicHeight = (getIconDrawable().getIntrinsicHeight() * f) / getIconDrawable().getIntrinsicWidth();
        InteractStickerBigFontOptSwitch interactStickerBigFontOptSwitch = InteractStickerBigFontOptSwitch.INSTANCE;
        if (interactStickerBigFontOptSwitch.isOpen()) {
            fSp2px = UIUtils.dip2Px(getContext(), f);
        } else {
            fSp2px = UIUtils.sp2px(getContext(), f);
        }
        int i2 = (int) fSp2px;
        if (interactStickerBigFontOptSwitch.isOpen()) {
            fSp2px2 = UIUtils.dip2Px(getContext(), intrinsicHeight);
        } else {
            fSp2px2 = UIUtils.sp2px(getContext(), intrinsicHeight);
        }
        iconDrawable.setBounds(0, 0, i2, (int) fSp2px2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(iconDrawable), 0, 1, 34);
        iconView.setText(spannableString);
        getIconView().setTextSize(f);
    }

    public final void LIZ(boolean z) {
        String string;
        char[] chars = Character.toChars(59648);
        Intrinsics.checkNotNullExpressionValue(chars, "toChars(...)");
        String str = new String(chars);
        Editable text = getEditText().getText();
        if (text != null && (string = text.toString()) != null) {
            TextPaint textPaint = new TextPaint(getEditText().getPaint());
            TextPaint textPaint2 = new TextPaint(getIconView().getPaint());
            int maxTextWidth = getMaxTextWidth();
            int i = 23;
            while (true) {
                float fSp2px = UIUtils.sp2px(getContext(), i);
                textPaint2.setTextSize(fSp2px);
                float fMeasureText = textPaint2.measureText(str);
                textPaint.setTextSize(fSp2px);
                if (fMeasureText + textPaint.measureText(string) < maxTextWidth) {
                    break;
                }
                i--;
                if (11 >= i) {
                    i = 12;
                    break;
                }
            }
            setTextSize(i);
            if (z) {
                TimonTransmit.android_view_View_post(getEditText(), new Runnable() { // from class: X.0m1b
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getEditText().requestFocus();
                    }
                });
            }
        }
    }

    public final void LIZLLL(C1384540m1Z c1384540m1Z) {
        if (c1384540m1Z != null && c1384540m1Z.LIZLLL != null) {
            this.a = c1384540m1Z;
            getRootContainer().setBackground(c1384540m1Z.LJ);
            getEditText().setTypeface(c1384540m1Z.LJFF, c1384540m1Z.LJI);
            if (c1384540m1Z.LJII != null) {
                getEditText().setShaderColors(c1384540m1Z.LJII);
            } else if (c1384540m1Z.LJIIIIZZ != null) {
                getEditText().setTextColor(c1384540m1Z.LJIIIIZZ.intValue());
            }
            setTextSize(c1384540m1Z.LIZ);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractStickerIconTextView2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractStickerIconTextView2(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1255));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1253));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 1252));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(context, 554));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(context, 1254));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fd9, this);
    }
}
