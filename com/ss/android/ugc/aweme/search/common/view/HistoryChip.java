package com.ss.android.ugc.aweme.search.common.view;

import X.C0OBD;
import X.C0OBI;
import X.C0XNL;
import X.C938603ev;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.common.view.HistoryChip;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class HistoryChip extends LinearLayout {
    public static final int e = (int) C938603ev.LIZ(5);
    public static final ColorStateList f;
    public static final float g;
    public static final int h;
    public static final int i;
    public final int a;
    public TextView b;
    public ImageView c;
    public C0OBI d;

    public final C0OBI getHistory() {
        return this.d;
    }

    public final int getPosition() {
        return this.a;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style ICON;
        public static final Style TEXT;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("ICON", 0);
            ICON = style;
            Style style2 = new Style("TEXT", 1);
            TEXT = style2;
            Style[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }

    static {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-15329245);
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        f = colorStateListValueOf;
        g = C938603ev.LIZ(8);
        h = (int) C938603ev.LIZ(6);
        i = (int) C938603ev.LIZ(12);
    }

    private final void setImageResource(int i2) {
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setImageResource(i2);
        }
    }

    public final void setHistory(C0OBI c0obi) {
        String str;
        this.d = c0obi;
        TextView textView = this.b;
        if (textView != null) {
            if (c0obi != null) {
                str = c0obi.LIZLLL;
            } else {
                str = null;
            }
            textView.setText(str);
        }
    }

    public final void setImageDrawable(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setImageDrawable(drawable);
        }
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.v.HistoryChip", "com_ss_android_ugc_aweme_search_common_view_HistoryChip_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryChip(Context context, Style style, int i2) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(style, "style");
        this.a = i2;
        setOrientation(0);
        int i3 = C0OBD.LIZ[style.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                TextView textView = new TextView(getContext());
                this.b = textView;
                textView.setCompoundDrawablePadding(e);
                TextView textView2 = this.b;
                if (textView2 != null) {
                    textView2.setTextColor(f);
                }
                TextView textView3 = this.b;
                if (textView3 != null) {
                    textView3.setMaxLines(1);
                }
                TextView textView4 = this.b;
                if (textView4 != null) {
                    textView4.setTextSize(2, 15.0f);
                }
                TextView textView5 = this.b;
                if (textView5 != null) {
                    textView5.setEllipsize(TextUtils.TruncateAt.END);
                }
                TextView textView6 = this.b;
                if (textView6 != null) {
                    int i4 = i;
                    int i5 = h;
                    textView6.setPadding(i4, i5, i4, i5);
                }
                TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0OBC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view;
                        TextView textView7;
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                        layoutParams.gravity = 17;
                        HistoryChip historyChip = this.a;
                        historyChip.addView(historyChip.b, layoutParams);
                        ViewParent parent = this.a.getParent();
                        Object parent2 = null;
                        if (parent != null) {
                            parent2 = parent.getParent();
                        }
                        if ((parent2 instanceof View) && (view = (View) parent2) != null && (textView7 = this.a.b) != null) {
                            textView7.setMaxWidth(view.getWidth() - (HistoryChip.e * 2));
                        }
                    }
                });
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ImageView imageView = new ImageView(getContext());
        this.c = imageView;
        imageView.setImageResource(R.drawable.__res_0x7f085590);
        ImageView imageView2 = this.c;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        final LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        int i6 = e;
        layoutParams.setMargins(i6, i6, i6, i6);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0OBE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HistoryChip historyChip = this.a;
                historyChip.addView(historyChip.c, layoutParams);
            }
        });
    }
}
