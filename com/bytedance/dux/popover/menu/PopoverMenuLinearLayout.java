package com.bytedance.dux.popover.menu;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class PopoverMenuLinearLayout extends LinearLayout {
    public float a;
    public Index b;
    public Function2<? super Boolean, ? super Integer, Unit> c;
    public int d;
    public boolean e;
    public boolean f;

    public final boolean getForceDark() {
        return this.e;
    }

    public final boolean getForceLight() {
        return this.f;
    }

    public final Index getIndexPos() {
        return this.b;
    }

    public final Function2<Boolean, Integer, Unit> getNotifyPressedCallback() {
        return this.c;
    }

    public final float getPressedCornerRadius() {
        return this.a;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Index {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Index[] $VALUES;
        public static final Index FIRST;
        public static final Index LAST;
        public static final Index ONLY_ONE;
        public static final Index OTHER;

        public static EnumEntries<Index> getEntries() {
            return $ENTRIES;
        }

        public static Index[] values() {
            return (Index[]) $VALUES.clone();
        }

        static {
            Index index = new Index("FIRST", 0);
            FIRST = index;
            Index index2 = new Index("LAST", 1);
            LAST = index2;
            Index index3 = new Index("OTHER", 2);
            OTHER = index3;
            Index index4 = new Index("ONLY_ONE", 3);
            ONLY_ONE = index4;
            Index[] indexArr = {index, index2, index3, index4};
            $VALUES = indexArr;
            $ENTRIES = EnumEntriesKt.enumEntries(indexArr);
        }

        public static Index valueOf(String str) {
            return (Index) Enum.valueOf(Index.class, str);
        }

        public Index(String str, int i) {
        }
    }

    public final void setNotifyPressedCallback(Function2<? super Boolean, ? super Integer, Unit> function2) {
        this.c = function2;
    }

    public final void setPressedCornerRadius(float f) {
        this.a = f;
    }

    public final void setIndexPos(Index index) {
        Intrinsics.checkNotNullParameter(index, "<set-?>");
        this.b = index;
    }

    public final void setForceDark(boolean z) {
        if (z) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF45474F");
        } else {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060046);
        }
        this.e = z;
    }

    public final void setForceLight(boolean z) {
        if (z) {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF3F3F4");
        } else {
            this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060046);
        }
        this.f = z;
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
                CatcherTrace.reportThrowable(e, "c.b.du.pop.men.PopoverMenuLinearLayout", "com_bytedance_dux_popover_menu_PopoverMenuLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        Function2<? super Boolean, ? super Integer, Unit> function2 = this.c;
        if (function2 != null) {
            function2.invoke(Boolean.valueOf(z), Integer.valueOf(this.d));
        }
        if (z) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(this.d);
            Index index = this.b;
            if (index == Index.FIRST) {
                float f = this.a;
                gradientDrawable.setCornerRadii(new float[]{f, f, f, f, 0.0f, 0.0f, 0.0f, 0.0f});
            } else if (index == Index.LAST) {
                float f2 = this.a;
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, f2, f2, f2, f2});
            } else if (index == Index.ONLY_ONE) {
                float f3 = this.a;
                gradientDrawable.setCornerRadii(new float[]{f3, f3, f3, f3, f3, f3, f3, f3});
            }
            setBackground(gradientDrawable);
            return;
        }
        setBackgroundColor(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopoverMenuLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = DuxPopoverLayout.D;
        this.b = Index.OTHER;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060046);
    }
}
