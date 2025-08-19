package com.ss.android.ugc.aweme.profile.ui;

import X.C0XNL;
import X.C817210Vuu;
import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MultiAccountNoticeView extends DmtTextView {
    public Mode a;
    public Size b;
    public int c;

    public final int getCurrentNoticeCount() {
        return this.c;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode ONE;
        public static final Mode TWO;

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode mode = new Mode("ONE", 0);
            ONE = mode;
            Mode mode2 = new Mode("TWO", 1);
            TWO = mode2;
            Mode[] modeArr = {mode, mode2};
            $VALUES = modeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Size {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Size[] $VALUES;
        public static final Size BIG;
        public static final Size NORMAL;
        public static final Size SMALL;
        public static final Size XSMALL;

        public static EnumEntries<Size> getEntries() {
            return $ENTRIES;
        }

        public static Size[] values() {
            return (Size[]) $VALUES.clone();
        }

        static {
            Size size = new Size("NORMAL", 0);
            NORMAL = size;
            Size size2 = new Size("SMALL", 1);
            SMALL = size2;
            Size size3 = new Size("BIG", 2);
            BIG = size3;
            Size size4 = new Size("XSMALL", 3);
            XSMALL = size4;
            Size[] sizeArr = {size, size2, size3, size4};
            $VALUES = sizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sizeArr);
        }

        public static Size valueOf(String str) {
            return (Size) Enum.valueOf(Size.class, str);
        }

        public Size(String str, int i) {
        }
    }

    public final float getDisplayTextSize() {
        int i = C817210Vuu.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return 12.0f;
            }
            return 11.0f;
        }
        return 10.0f;
    }

    public final float getDisplayNoticeSize() {
        int i = C817210Vuu.LIZ[this.b.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return 18.0f;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return 20.0f;
            }
            return 16.0f;
        }
        return 14.0f;
    }

    public final void setCurrentNoticeCount(int i) {
        this.c = i;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
    }

    public final void setNoticeSize(Size size) {
        Intrinsics.checkNotNullParameter(size, "size");
        this.b = size;
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.MultiAccountNoticeView", "com_ss_android_ugc_aweme_profile_ui_MultiAccountNoticeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setNoticeCount(int i) {
        String strValueOf;
        this.c = i;
        if (i <= 0) {
            setVisibility(8);
        } else if (i < 10) {
            setVisibility(0);
            this.a = Mode.ONE;
            setText(String.valueOf(i));
        } else {
            setVisibility(0);
            this.a = Mode.TWO;
            if (i <= 99) {
                strValueOf = String.valueOf(i);
            } else {
                strValueOf = "99";
            }
            setText(strValueOf);
        }
        requestLayout();
        invalidate();
    }

    public MultiAccountNoticeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = Mode.ONE;
        this.b = Size.NORMAL;
        setGravity(17);
        setTypeface(Typeface.DEFAULT_BOLD);
        setIncludeFontPadding(false);
        setTextSize(1, getDisplayTextSize());
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
    }

    @Override // com.bytedance.ies.dmt.ui.widget.DmtTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        String string;
        float fDip2Px;
        setTextSize(1, getDisplayTextSize());
        int i3 = C817210Vuu.LIZIZ[this.a.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                int iDip2Px = (int) UIUtils.dip2Px(getContext(), getDisplayNoticeSize());
                if (getText() instanceof String) {
                    string = (String) getText();
                } else {
                    string = getText().toString();
                }
                int iMeasureText = (int) getPaint().measureText(string);
                if (this.b == Size.BIG) {
                    fDip2Px = UIUtils.dip2Px(getContext(), 11.0f);
                } else {
                    fDip2Px = UIUtils.dip2Px(getContext(), 8.0f);
                }
                int i4 = iMeasureText + ((int) fDip2Px);
                if (i4 < iDip2Px) {
                    i4 = iDip2Px;
                }
                setMeasuredDimension(i4, iDip2Px);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        int iDip2Px2 = (int) UIUtils.dip2Px(getContext(), getDisplayNoticeSize());
        setMeasuredDimension(iDip2Px2, iDip2Px2);
    }
}
