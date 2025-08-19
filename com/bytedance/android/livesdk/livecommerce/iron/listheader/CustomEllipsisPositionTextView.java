package com.bytedance.android.livesdk.livecommerce.iron.listheader;

import X.C0XNL;
import X.C291630BOk;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CustomEllipsisPositionTextView extends AppCompatTextView {
    public String a;
    public Integer b;
    public Integer c;
    public String d;
    public EllipsisMode e;
    public boolean f;

    public String getEllipsisText() {
        return this.a;
    }

    public final boolean getNeedCompat() {
        return this.f;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EllipsisMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EllipsisMode[] $VALUES;
        public static final EllipsisMode BACKWARD;
        public static final EllipsisMode FORWARD;
        public static final EllipsisMode NONE;
        public static final EllipsisMode NORMAL;

        public static EnumEntries<EllipsisMode> getEntries() {
            return $ENTRIES;
        }

        public static EllipsisMode[] values() {
            return (EllipsisMode[]) $VALUES.clone();
        }

        static {
            EllipsisMode ellipsisMode = new EllipsisMode("NONE", 0);
            NONE = ellipsisMode;
            EllipsisMode ellipsisMode2 = new EllipsisMode("NORMAL", 1);
            NORMAL = ellipsisMode2;
            EllipsisMode ellipsisMode3 = new EllipsisMode("FORWARD", 2);
            FORWARD = ellipsisMode3;
            EllipsisMode ellipsisMode4 = new EllipsisMode("BACKWARD", 3);
            BACKWARD = ellipsisMode4;
            EllipsisMode[] ellipsisModeArr = {ellipsisMode, ellipsisMode2, ellipsisMode3, ellipsisMode4};
            $VALUES = ellipsisModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(ellipsisModeArr);
        }

        public static EllipsisMode valueOf(String str) {
            return (EllipsisMode) Enum.valueOf(EllipsisMode.class, str);
        }

        public EllipsisMode(String str, int i) {
        }
    }

    public final void setNeedCompat(boolean z) {
        this.f = z;
    }

    public void setEllipsisText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.a = str;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.lis7.CustomEllipsisPositionTextView", "com_bytedance_android_livesdk_livecommerce_iron_listheader_CustomEllipsisPositionTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomEllipsisPositionTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJIL(int i, String str) {
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CustomEllipsisTextView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("measuredText=");
        sb.append(str);
        sb.append(", viewWidth=");
        sb.append(i);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        setText(str);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomEllipsisPositionTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "…";
        this.e = EllipsisMode.NONE;
    }

    public final void LJIJJ(int i, String str, boolean z, boolean z2) {
        boolean z3;
        String strRelease;
        setEllipsize(null);
        float fMeasureText = getPaint().measureText(str);
        float f = i;
        if (fMeasureText <= f) {
            if (z2) {
                i = Math.min((int) fMeasureText, i);
            }
            LJIL(i, str);
            return;
        }
        while (true) {
            if (str.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (!z3) {
                break;
            }
            TextPaint paint = getPaint();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((char) 8230);
            if (paint.measureText(StringBuilderCache.release(sb)) <= f) {
                break;
            }
            if (z) {
                str = str.substring(0, str.length() - 1);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            } else {
                str = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
            }
        }
        if (str.length() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append((char) 8230);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        float fMeasureText2 = getPaint().measureText(strRelease);
        if (z2) {
            i = Math.min((int) fMeasureText2, i);
        }
        LJIL(i, strRelease);
    }

    public final void LJIJJLI(int i, int i2, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.b = Integer.valueOf(i);
        this.d = text;
        this.c = Integer.valueOf(i2);
        this.e = EllipsisMode.BACKWARD;
        if (i2 <= 0) {
            LJIL(0, text);
            return;
        }
        float fMeasureText = getPaint().measureText(text);
        if (i < 0) {
            if (this.f) {
                LJIJJ(i2, text, false, z);
                return;
            }
            setEllipsize(TextUtils.TruncateAt.START);
            if (z) {
                i2 = Math.min((int) fMeasureText, i2);
            }
            LJIL(i2, text);
            return;
        }
        if (i > text.length()) {
            if (this.f) {
                LJIJJ(i2, text, true, z);
                return;
            }
            setEllipsize(TextUtils.TruncateAt.END);
            if (z) {
                i2 = Math.min((int) fMeasureText, i2);
            }
            LJIL(i2, text);
            return;
        }
        setEllipsize(null);
        float f = i2;
        if (fMeasureText <= f) {
            if (z) {
                i2 = -2;
            }
            LJIL(i2, text);
            return;
        }
        int length = (text.length() - i) - 1;
        String strSubstring = text.substring(text.length() - i, text.length());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strRelease = text;
        while (true) {
            if (fMeasureText > f) {
                if (length >= 0) {
                    String strSubstring2 = text.substring(0, length);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring2);
                    sb.append(getEllipsisText());
                    sb.append(strSubstring);
                    strRelease = StringBuilderCache.release(sb);
                    fMeasureText = getPaint().measureText(strRelease);
                    length--;
                } else {
                    setEllipsize(TextUtils.TruncateAt.START);
                    break;
                }
            } else {
                text = strRelease;
                break;
            }
        }
        if (z) {
            i2 = Math.min((int) fMeasureText, i2);
        }
        LJIL(i2, text);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int i5 = C291630BOk.LIZ[this.e.ordinal()];
        if (i5 != 1) {
            if (i5 != 2) {
                super.onSizeChanged(i, i2, i3, i4);
                return;
            }
            String str = this.d;
            Integer num = this.b;
            Integer num2 = this.c;
            if (str == null || num == null || num2 == null) {
                return;
            }
            num2.intValue();
            LJIJJLI(num.intValue(), i, str, false);
            return;
        }
        String str2 = this.d;
        Integer num3 = this.b;
        Integer num4 = this.c;
        if (str2 == null || num3 == null || num4 == null) {
            return;
        }
        num4.intValue();
        int iIntValue = num3.intValue();
        this.b = Integer.valueOf(iIntValue);
        this.d = str2;
        this.c = Integer.valueOf(i);
        this.e = EllipsisMode.FORWARD;
        if (i <= 0) {
            LJIL(0, str2);
        }
        float fMeasureText = getPaint().measureText(str2);
        if (iIntValue < 0) {
            if (this.f) {
                LJIJJ(i, str2, false, false);
                return;
            } else {
                setEllipsize(TextUtils.TruncateAt.START);
                LJIL(i, str2);
                return;
            }
        }
        if (iIntValue >= str2.length()) {
            if (this.f) {
                LJIJJ(i, str2, true, false);
                return;
            } else {
                setEllipsize(TextUtils.TruncateAt.END);
                LJIL(i, str2);
                return;
            }
        }
        setEllipsize(null);
        float f = i;
        if (fMeasureText <= f) {
            LJIL(i, str2);
            return;
        }
        String strSubstring = str2.substring(0, iIntValue);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strRelease = str2;
        while (true) {
            if (fMeasureText > f) {
                if (iIntValue < str2.length()) {
                    iIntValue++;
                    String strSubstring2 = str2.substring(iIntValue, str2.length());
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring);
                    sb.append(getEllipsisText());
                    sb.append(strSubstring2);
                    strRelease = StringBuilderCache.release(sb);
                    fMeasureText = getPaint().measureText(strRelease);
                } else {
                    setEllipsize(TextUtils.TruncateAt.END);
                    break;
                }
            } else {
                str2 = strRelease;
                break;
            }
        }
        LJIL(i, str2);
    }
}
