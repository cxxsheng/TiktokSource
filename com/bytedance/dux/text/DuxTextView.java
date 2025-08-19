package com.bytedance.dux.text;

import X.C0XNL;
import X.C1AA7;
import X.C1EI9;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.widget.TextViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.dux.utils.EmojiTextViewHelper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS351S0000000_53;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class DuxTextView extends AppCompatTextView {
    public static final Integer[] g = {Integer.valueOf(R.style.__res_0x7f12042c), Integer.valueOf(R.style.__res_0x7f12042e), Integer.valueOf(R.style.__res_0x7f120430), Integer.valueOf(R.style.__res_0x7f120432), Integer.valueOf(R.style.__res_0x7f120434), Integer.valueOf(R.style.__res_0x7f120436), Integer.valueOf(R.style.__res_0x7f120438), Integer.valueOf(R.style.__res_0x7f12043a), Integer.valueOf(R.style.__res_0x7f12043b), Integer.valueOf(R.style.__res_0x7f12043d), Integer.valueOf(R.style.__res_0x7f12042d), Integer.valueOf(R.style.__res_0x7f12042f), Integer.valueOf(R.style.__res_0x7f120431), Integer.valueOf(R.style.__res_0x7f120433), Integer.valueOf(R.style.__res_0x7f120435), Integer.valueOf(R.style.__res_0x7f120437), Integer.valueOf(R.style.__res_0x7f120439), Integer.valueOf(R.style.__res_0x7f12020f), Integer.valueOf(R.style.__res_0x7f12043c), Integer.valueOf(R.style.__res_0x7f12043e)};
    public static final Lazy<TextSpec[]> h = LazyKt__LazyJVMKt.lazy(AFLambdaS351S0000000_53.get$arr$(90));
    public float a;
    public boolean b;
    public EmojiTextViewHelper c;
    public boolean d;
    public boolean e;
    public boolean f;

    public final float getMaxAlpha() {
        return this.a;
    }

    public final boolean getSForceLTR() {
        return this.b;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes50.dex */
    public static final class TextSpec {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TextSpec[] $VALUES;
        public static final TextSpec H0;
        public static final TextSpec H0S;
        public static final TextSpec H1;
        public static final TextSpec H1S;
        public static final TextSpec H2;
        public static final TextSpec H2S;
        public static final TextSpec H3;
        public static final TextSpec H3S;
        public static final TextSpec H4;
        public static final TextSpec H4S;
        public static final TextSpec P1;
        public static final TextSpec P1S;
        public static final TextSpec P2;
        public static final TextSpec P2S;
        public static final TextSpec P3;
        public static final TextSpec P3S;
        public static final TextSpec T1;
        public static final TextSpec T1S;
        public static final TextSpec T2;
        public static final TextSpec T2S;

        public static EnumEntries<TextSpec> getEntries() {
            return $ENTRIES;
        }

        public static TextSpec[] values() {
            return (TextSpec[]) $VALUES.clone();
        }

        public final int getTextStyle() {
            Integer[] numArr = DuxTextView.g;
            return C1AA7.LIZ(ordinal());
        }

        static {
            TextSpec textSpec = new TextSpec("H0", 0);
            H0 = textSpec;
            TextSpec textSpec2 = new TextSpec("H1", 1);
            H1 = textSpec2;
            TextSpec textSpec3 = new TextSpec("H2", 2);
            H2 = textSpec3;
            TextSpec textSpec4 = new TextSpec("H3", 3);
            H3 = textSpec4;
            TextSpec textSpec5 = new TextSpec("H4", 4);
            H4 = textSpec5;
            TextSpec textSpec6 = new TextSpec("P1", 5);
            P1 = textSpec6;
            TextSpec textSpec7 = new TextSpec("P2", 6);
            P2 = textSpec7;
            TextSpec textSpec8 = new TextSpec("P3", 7);
            P3 = textSpec8;
            TextSpec textSpec9 = new TextSpec("T1", 8);
            T1 = textSpec9;
            TextSpec textSpec10 = new TextSpec("T2", 9);
            T2 = textSpec10;
            TextSpec textSpec11 = new TextSpec("H0S", 10);
            H0S = textSpec11;
            TextSpec textSpec12 = new TextSpec("H1S", 11);
            H1S = textSpec12;
            TextSpec textSpec13 = new TextSpec("H2S", 12);
            H2S = textSpec13;
            TextSpec textSpec14 = new TextSpec("H3S", 13);
            H3S = textSpec14;
            TextSpec textSpec15 = new TextSpec("H4S", 14);
            H4S = textSpec15;
            TextSpec textSpec16 = new TextSpec("P1S", 15);
            P1S = textSpec16;
            TextSpec textSpec17 = new TextSpec("P2S", 16);
            P2S = textSpec17;
            TextSpec textSpec18 = new TextSpec("P3S", 17);
            P3S = textSpec18;
            TextSpec textSpec19 = new TextSpec("T1S", 18);
            T1S = textSpec19;
            TextSpec textSpec20 = new TextSpec("T2S", 19);
            T2S = textSpec20;
            TextSpec[] textSpecArr = {textSpec, textSpec2, textSpec3, textSpec4, textSpec5, textSpec6, textSpec7, textSpec8, textSpec9, textSpec10, textSpec11, textSpec12, textSpec13, textSpec14, textSpec15, textSpec16, textSpec17, textSpec18, textSpec19, textSpec20};
            $VALUES = textSpecArr;
            $ENTRIES = EnumEntriesKt.enumEntries(textSpecArr);
        }

        public static TextSpec valueOf(String str) {
            return (TextSpec) Enum.valueOf(TextSpec.class, str);
        }

        public TextSpec(String str, int i) {
        }
    }

    private final EmojiTextViewHelper getEmojiViewHelper() {
        EmojiTextViewHelper emojiTextViewHelper = this.c;
        if (emojiTextViewHelper == null) {
            EmojiTextViewHelper emojiTextViewHelper2 = new EmojiTextViewHelper(this);
            this.c = emojiTextViewHelper2;
            return emojiTextViewHelper2;
        }
        return emojiTextViewHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean hasOverlappingRendering() {
        if (this.f) {
            return this.e;
        }
        return super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public final AccessibilityNodeInfo createAccessibilityNodeInfo() {
        try {
            return super.createAccessibilityNodeInfo();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.tex.dux2", "caccnodi", "java/lang/Exception", ProfileManager.VERSION);
            C1EI9.LIZIZ("DuxTextView", "createAccessibilityNodeInfo Exception.", e);
            return null;
        }
    }

    @Override // android.view.View
    public int getLayoutDirection() {
        Lazy<Boolean> lazy = DuxConfig.LJII;
        if ((lazy == null || lazy.getValue().booleanValue()) && this.b) {
            return 0;
        }
        return super.getLayoutDirection();
    }

    @Override // android.view.View
    public int getTextDirection() {
        Lazy<Boolean> lazy = DuxConfig.LJII;
        if ((lazy == null || lazy.getValue().booleanValue()) && this.b) {
            return 3;
        }
        return super.getTextDirection();
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean performLongClick() {
        try {
            return super.performLongClick();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.du.tex.dux2", "per1loncl", "java/lang/Exception", ProfileManager.VERSION);
            getText();
            return false;
        }
    }

    public final void LJIJJ() {
        if (this.d) {
            return;
        }
        this.d = true;
        float textSize = getTextSize();
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
        if (f > 1.15f) {
            textSize = (textSize / f) * 1.15f;
        }
        setTextSize(0, textSize);
    }

    public final void setMaxAlpha(float f) {
        this.a = f;
    }

    public final void setSForceLTR(boolean z) {
        this.b = z;
    }

    @Override // android.widget.TextView
    @Deprecated(message = "Text size is not recommended", replaceWith = @ReplaceWith(expression = "setTextSpec()", imports = {}))
    public void setTextSize(float f) {
        super.setTextSize(f);
    }

    public final void setEnableParseEmoji(boolean z) {
        getEmojiViewHelper().LIZJ(z);
    }

    public final void setAlphaMax(float f) {
        this.a = f;
        float alpha = getAlpha();
        float f2 = this.a;
        if (alpha > f2) {
            setAlpha(f2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxTextView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View
    public void setAlpha(float f) {
        float f2 = this.a;
        if (f2 > 0.0f && f > f2) {
            super.setAlpha(f2);
        } else {
            super.setAlpha(f);
        }
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter[] inputFilterArrLIZIZ = getEmojiViewHelper().LIZIZ(inputFilterArr);
        if (inputFilterArrLIZIZ != null && inputFilterArrLIZIZ.length != 0) {
            super.setFilters(inputFilterArrLIZIZ);
        } else {
            super.setFilters(inputFilterArr);
        }
    }

    public final void setTextSpec(int i) {
        TextSpec textSpec;
        if (i >= 0 && i < h.getValue().length && (textSpec = h.getValue()[i]) != null) {
            setTextSpec(textSpec);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.du.tex.dux2", "com_bytedance_dux_text_DuxTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setTextSpec(TextSpec spec) {
        Intrinsics.checkNotNullParameter(spec, "spec");
        TextViewCompat.setTextAppearance(this, C1AA7.LIZ(spec.ordinal()));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        try {
            super.onVisibilityChanged(changedView, i);
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.du.tex.dux2", "ovis1cha1", "java/lang/NullPointerException", ProfileManager.VERSION);
            C1EI9.LIZIZ("DuxTextView", "onVisibilityChanged", e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DuxTextView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1.0f;
        this.b = true;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0405f5, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040c25}, i, 0);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            int i2 = typedArrayObtainStyledAttributes.getInt(2, -1);
            this.b = typedArrayObtainStyledAttributes.getBoolean(0, true);
            this.d = typedArrayObtainStyledAttributes.getBoolean(1, false);
            typedArrayObtainStyledAttributes.recycle();
            if (i2 != -1) {
                int iLIZ = C1AA7.LIZ(i2);
                TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iLIZ, new int[]{android.R.attr.textSize, android.R.attr.typeface, android.R.attr.textStyle, android.R.attr.textColor, android.R.attr.textColorHint, android.R.attr.textColorLink, android.R.attr.shadowColor, android.R.attr.shadowDx, android.R.attr.shadowDy, android.R.attr.shadowRadius, android.R.attr.fontFamily, android.R.attr.textFontWeight, R.attr.__res_0x7f0404ad, R.attr.fontFamily, R.attr.textAllCaps, R.attr.__res_0x7f040b9a});
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
                try {
                    setTextSize(0, typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, 0));
                    typedArrayObtainStyledAttributes2.recycle();
                    typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iLIZ, new int[]{android.R.attr.textAppearance, R.attr.autoSizeMaxTextSize, R.attr.autoSizeMinTextSize, R.attr.__res_0x7f0400c0, R.attr.autoSizeStepGranularity, R.attr.autoSizeTextType, R.attr.__res_0x7f0403f4, R.attr.__res_0x7f0403f5, R.attr.__res_0x7f04040e, R.attr.__res_0x7f040432, R.attr.__res_0x7f040435, R.attr.__res_0x7f040439, R.attr.__res_0x7f04043e, R.attr.__res_0x7f04043f, R.attr.__res_0x7f0404ad, R.attr.fontFamily, R.attr.__res_0x7f0404e6, R.attr.__res_0x7f04067d, R.attr.__res_0x7f04076f, R.attr.textAllCaps, R.attr.__res_0x7f040b9a});
                    Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes2, "obtainStyledAttributes(...)");
                    try {
                        try {
                            setLineHeight(typedArrayObtainStyledAttributes2.getDimensionPixelSize(18, 0));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.du.tex.dux2", "<i", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    } finally {
                    }
                } finally {
                }
            }
            if (this.d) {
                float textSize = getTextSize();
                float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale;
                setTextSize(0, f > 1.15f ? (textSize / f) * 1.15f : textSize);
            }
        }
    }
}
