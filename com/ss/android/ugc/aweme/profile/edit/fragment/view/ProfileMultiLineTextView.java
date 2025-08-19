package com.ss.android.ugc.aweme.profile.edit.fragment.view;

import X.C0XNL;
import X.C1880890yw8;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class ProfileMultiLineTextView extends DuxTextView {
    public Integer i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ExplicitLayoutAlignment {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ExplicitLayoutAlignment[] $VALUES;
        public static final ExplicitLayoutAlignment CENTER;
        public static final ExplicitLayoutAlignment LEFT;
        public static final ExplicitLayoutAlignment MIXED;
        public static final ExplicitLayoutAlignment RIGHT;

        public static EnumEntries<ExplicitLayoutAlignment> getEntries() {
            return $ENTRIES;
        }

        public static ExplicitLayoutAlignment[] values() {
            return (ExplicitLayoutAlignment[]) $VALUES.clone();
        }

        static {
            ExplicitLayoutAlignment explicitLayoutAlignment = new ExplicitLayoutAlignment("LEFT", 0);
            LEFT = explicitLayoutAlignment;
            ExplicitLayoutAlignment explicitLayoutAlignment2 = new ExplicitLayoutAlignment("CENTER", 1);
            CENTER = explicitLayoutAlignment2;
            ExplicitLayoutAlignment explicitLayoutAlignment3 = new ExplicitLayoutAlignment("RIGHT", 2);
            RIGHT = explicitLayoutAlignment3;
            ExplicitLayoutAlignment explicitLayoutAlignment4 = new ExplicitLayoutAlignment("MIXED", 3);
            MIXED = explicitLayoutAlignment4;
            ExplicitLayoutAlignment[] explicitLayoutAlignmentArr = {explicitLayoutAlignment, explicitLayoutAlignment2, explicitLayoutAlignment3, explicitLayoutAlignment4};
            $VALUES = explicitLayoutAlignmentArr;
            $ENTRIES = EnumEntriesKt.enumEntries(explicitLayoutAlignmentArr);
        }

        public static ExplicitLayoutAlignment valueOf(String str) {
            return (ExplicitLayoutAlignment) Enum.valueOf(ExplicitLayoutAlignment.class, str);
        }

        public ExplicitLayoutAlignment(String str, int i) {
        }
    }

    @Override // android.widget.TextView
    public int getCompoundPaddingRight() {
        Integer num = this.i;
        if (num != null) {
            return num.intValue();
        }
        return super.getCompoundPaddingRight();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileMultiLineTextView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static float LJIL(Layout layout) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
        Iterator<Integer> it = intRangeUntil.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(layout.getLineWidth(((IntIterator) it).nextInt())));
        }
        Float fM2307maxOrNull = CollectionsKt___CollectionsKt.m2307maxOrNull((Iterable<Float>) arrayList);
        if (fM2307maxOrNull != null) {
            return fM2307maxOrNull.floatValue();
        }
        return 0.0f;
    }

    @Override // com.bytedance.dux.text.DuxTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.v.ProfileMultiLineTextView", "com_ss_android_ugc_aweme_profile_edit_fragment_view_ProfileMultiLineTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        ExplicitLayoutAlignment explicitLayoutAlignment;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (getLayout() != null && getLayout().getLineCount() >= 2) {
            Layout layout = getLayout();
            Intrinsics.checkNotNullExpressionValue(layout, "getLayout(...)");
            if (layout.getAlignment() == Layout.Alignment.ALIGN_CENTER) {
                explicitLayoutAlignment = ExplicitLayoutAlignment.CENTER;
            } else {
                explicitLayoutAlignment = ExplicitLayoutAlignment.MIXED;
            }
            if (explicitLayoutAlignment == ExplicitLayoutAlignment.MIXED) {
                super.onDraw(canvas);
                return;
            }
            int width = getLayout().getWidth();
            Intrinsics.checkNotNullExpressionValue(getLayout(), "getLayout(...)");
            int iCeil = (int) Math.ceil(LJIL(r0));
            if (width == iCeil) {
                super.onDraw(canvas);
                return;
            }
            int i = C1880890yw8.LIZ[explicitLayoutAlignment.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    super.onDraw(canvas);
                    return;
                }
                int i2 = (-(width - iCeil)) / 2;
                ALambdaS921S0100000_37 aLambdaS921S0100000_37 = new ALambdaS921S0100000_37(this, 449);
                this.i = Integer.valueOf(i2);
                canvas.save();
                canvas.translate(i2, 0.0f);
                aLambdaS921S0100000_37.invoke(canvas);
                this.i = null;
                canvas.restore();
                return;
            }
            int i3 = -(width - iCeil);
            ALambdaS921S0100000_37 aLambdaS921S0100000_372 = new ALambdaS921S0100000_37(this, 448);
            this.i = Integer.valueOf(i3);
            canvas.save();
            canvas.translate(i3, 0.0f);
            aLambdaS921S0100000_372.invoke(canvas);
            this.i = null;
            canvas.restore();
            return;
        }
        super.onDraw(canvas);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getLayout() != null && getLayout().getLineCount() >= 2) {
            Intrinsics.checkNotNullExpressionValue(getLayout(), "getLayout(...)");
            setMeasuredDimension(getMeasuredWidth() - (getLayout().getWidth() - ((int) Math.ceil(LJIL(r1)))), getMeasuredHeight());
        }
    }
}
