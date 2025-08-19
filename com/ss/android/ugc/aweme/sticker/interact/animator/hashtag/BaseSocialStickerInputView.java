package com.ss.android.ugc.aweme.sticker.interact.animator.hashtag;

import X.C0XNL;
import android.content.Context;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.interact.animator.SocialTouchableEditText;
import com.ss.android.ugc.aweme.sticker.interact.animator.hashtag.BaseSocialStickerInputView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "use MentionStickerEditComponent instead", replaceWith = @ReplaceWith(expression = "MentionStickerEditComponent", imports = {}))
/* loaded from: classes11.dex */
public abstract class BaseSocialStickerInputView<T> extends FrameLayout {
    public SocialTouchableEditText a;
    public TextView b;
    public T c;
    public Integer d;
    public int e;
    public final Lazy f;
    public int g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    public abstract SocialTouchableEditText LIZJ();

    public abstract TextView LIZLLL();

    public float LJ() {
        return 8.0f;
    }

    public float LJFF() {
        return 1.0f;
    }

    public int LJI() {
        return 28;
    }

    public int LJII() {
        return 16;
    }

    public abstract void LJIIIZ();

    public abstract String getContent();

    public abstract int getLayoutResId();

    public T getCurModel() {
        return this.c;
    }

    public Integer getInputHint() {
        return this.d;
    }

    private final float getGapToScreenEdge() {
        return ((Number) this.f.getValue()).floatValue();
    }

    public final float getIconToTextSizeRatio() {
        return ((Number) this.i.getValue()).floatValue();
    }

    public final SocialTouchableEditText getMEditTextView() {
        SocialTouchableEditText socialTouchableEditText = this.a;
        if (socialTouchableEditText != null) {
            return socialTouchableEditText;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mEditTextView");
        return null;
    }

    public final TextView getMIconView() {
        TextView textView = this.b;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mIconView");
        return null;
    }

    public final int getMaxTextSize() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final int getMinTextSize() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final int getMaxTextWidth() {
        int paddingLeft = getMIconView().getPaddingLeft();
        int paddingRight = getMIconView().getPaddingRight();
        int paddingLeft2 = getMEditTextView().getPaddingLeft();
        return this.e - (((paddingLeft + paddingRight) + paddingLeft2) + getMEditTextView().getPaddingRight());
    }

    public void LJIIIIZZ() {
        LayoutInflater.from(getContext()).inflate(getLayoutResId(), this);
        this.e = UIUtils.getScreenWidth(getContext()) - (((int) UIUtils.dip2Px(getContext(), getGapToScreenEdge())) * 2);
        setMEditTextView(LIZJ());
        setMIconView(LIZLLL());
        setTextSizeInSp(getMaxTextSize());
        getMEditTextView().addTextChangedListener(new TextWatcher(this) { // from class: X.0U2A
            public final /* synthetic */ BaseSocialStickerInputView<T> a;

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            {
                this.a = this;
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                if (!TextUtils.isEmpty(String.valueOf(this.a.getMEditTextView().getText()))) {
                    this.a.getMEditTextView().setHint("");
                    return;
                }
                Integer inputHint = this.a.getInputHint();
                if (inputHint == null) {
                    return;
                }
                BaseSocialStickerInputView<T> baseSocialStickerInputView = this.a;
                baseSocialStickerInputView.getMEditTextView().setHint(inputHint.intValue());
            }
        });
    }

    public void setCurModel(T t2) {
        this.c = t2;
    }

    public void setInputHint(Integer num) {
        this.d = num;
    }

    public final void setMEditTextView(SocialTouchableEditText socialTouchableEditText) {
        Intrinsics.checkNotNullParameter(socialTouchableEditText, "<set-?>");
        this.a = socialTouchableEditText;
    }

    public final void setMIconView(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.b = textView;
    }

    public void setIconSizeWithTextSizeInSp(float f) {
        getMIconView().setTextSize(f * getIconToTextSizeRatio());
    }

    private final void setTextSizeInSp(int i) {
        if (this.g != i) {
            this.g = i;
            float f = i;
            getMEditTextView().setTextSize(f);
            setIconSizeWithTextSizeInSp(f);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.int3.ani.has4.BaseSocialStickerInputView", "com_ss_android_ugc_aweme_sticker_interact_animator_hashtag_BaseSocialStickerInputView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSocialStickerInputView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18((BaseSocialStickerInputView) this, 328));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18((BaseSocialStickerInputView) this, 330));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18((BaseSocialStickerInputView) this, 329));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18((BaseSocialStickerInputView) this, 331));
        LJIIIIZZ();
    }

    public final void LIZ(boolean z) {
        String string;
        CharSequence text = getMIconView().getText();
        String string2 = null;
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        Editable text2 = getMEditTextView().getText();
        if (text2 != null) {
            string2 = text2.toString();
        }
        if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
            setTextSizeInSp(LIZIZ(string, string2));
            if (z) {
                TimonTransmit.android_view_View_post(getMEditTextView(), new Runnable(this) { // from class: X.0U2D
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ BaseSocialStickerInputView<T> a;

                    {
                        this.a = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.getMEditTextView().requestFocus();
                    }
                });
            }
        }
    }

    public int LIZIZ(String iconString, String textString) {
        Intrinsics.checkNotNullParameter(iconString, "iconString");
        Intrinsics.checkNotNullParameter(textString, "textString");
        TextPaint textPaint = new TextPaint(getMEditTextView().getPaint());
        TextPaint textPaint2 = new TextPaint(getMIconView().getPaint());
        int maxTextWidth = getMaxTextWidth();
        int maxTextSize = getMaxTextSize();
        int minTextSize = getMinTextSize();
        if (minTextSize <= maxTextSize) {
            while (true) {
                float fSp2px = UIUtils.sp2px(getContext(), maxTextSize);
                textPaint2.setTextSize(fSp2px);
                float fMeasureText = textPaint2.measureText(iconString);
                textPaint.setTextSize(fSp2px);
                if (fMeasureText + textPaint.measureText(textString) < maxTextWidth) {
                    return maxTextSize;
                }
                if (maxTextSize == minTextSize) {
                    break;
                }
                maxTextSize--;
            }
        }
        return getMinTextSize();
    }
}
