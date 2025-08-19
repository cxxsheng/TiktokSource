package com.ss.android.ugc.aweme.feed.long_press.play_control_modal.gesture;

import X.AbstractC1672610tWC;
import X.C1672560tW7;
import X.C1672680tWJ;
import X.InterfaceC1672660tWH;
import android.content.Context;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalMaxScrollThreshold;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalMinScrollThreshold;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes28.dex */
public final class LPModalGestureDetector implements View.OnTouchListener {
    public static final int k;
    public static final int l;
    public final InterfaceC1672660tWH a;
    public boolean b;
    public boolean c;
    public RectF d;
    public RectF e;
    public AbstractC1672610tWC f;
    public Area g;
    public float h;
    public float i;
    public MotionEvent j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Area {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Area[] $VALUES;
        public static final Area END;
        public static final Area NONE;
        public static final Area START;

        public static EnumEntries<Area> getEntries() {
            return $ENTRIES;
        }

        public static Area[] values() {
            return (Area[]) $VALUES.clone();
        }

        static {
            Area area = new Area("START", 0);
            START = area;
            Area area2 = new Area("END", 1);
            END = area2;
            Area area3 = new Area("NONE", 2);
            NONE = area3;
            Area[] areaArr = {area, area2, area3};
            $VALUES = areaArr;
            $ENTRIES = EnumEntriesKt.enumEntries(areaArr);
        }

        public static Area valueOf(String str) {
            return (Area) Enum.valueOf(Area.class, str);
        }

        public Area(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SwipeDirection {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SwipeDirection[] $VALUES;
        public static final SwipeDirection DOWN;
        public static final SwipeDirection NONE;
        public static final SwipeDirection UP;

        public static EnumEntries<SwipeDirection> getEntries() {
            return $ENTRIES;
        }

        public static SwipeDirection[] values() {
            return (SwipeDirection[]) $VALUES.clone();
        }

        static {
            SwipeDirection swipeDirection = new SwipeDirection("UP", 0);
            UP = swipeDirection;
            SwipeDirection swipeDirection2 = new SwipeDirection("DOWN", 1);
            DOWN = swipeDirection2;
            SwipeDirection swipeDirection3 = new SwipeDirection("NONE", 2);
            NONE = swipeDirection3;
            SwipeDirection[] swipeDirectionArr = {swipeDirection, swipeDirection2, swipeDirection3};
            $VALUES = swipeDirectionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(swipeDirectionArr);
        }

        public static SwipeDirection valueOf(String str) {
            return (SwipeDirection) Enum.valueOf(SwipeDirection.class, str);
        }

        public SwipeDirection(String str, int i) {
        }
    }

    static {
        Lazy lazy = LongPressPlayControlModalMinScrollThreshold.LIZ;
        k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) LongPressPlayControlModalMinScrollThreshold.LIZ.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        Lazy lazy2 = LongPressPlayControlModalMaxScrollThreshold.LIZ;
        l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) LongPressPlayControlModalMaxScrollThreshold.LIZ.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void LIZ(MotionEvent motionEvent) {
        this.h = motionEvent.getRawX();
        this.i = motionEvent.getRawY();
        this.f = C1672680tWJ.LIZ;
        this.g = Area.NONE;
    }

    public LPModalGestureDetector(Context context, C1672560tW7 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = callback;
        this.f = C1672680tWJ.LIZ;
        this.g = Area.NONE;
        this.h = -1.0f;
        this.i = -1.0f;
        ViewConfiguration.get(context).getScaledTouchSlop();
        context.getResources().getDisplayMetrics();
        context.getResources().getDisplayMetrics();
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x0111  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r6, android.view.MotionEvent r7) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press.play_control_modal.gesture.LPModalGestureDetector.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
