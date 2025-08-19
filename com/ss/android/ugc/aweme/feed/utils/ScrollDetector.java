package com.ss.android.ugc.aweme.feed.utils;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class ScrollDetector {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;
    public Direction LJIIIZ;
    public final float LJIIJ;
    public double LJIIJJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction DOWN;
        public static final Direction LEFT;
        public static final Direction NONE;
        public static final Direction RIGHT;
        public static final Direction UP;

        public static EnumEntries<Direction> getEntries() {
            return $ENTRIES;
        }

        public final boolean isDownScroll() {
            if (this == DOWN) {
                return true;
            }
            return false;
        }

        public final boolean isLeftScroll() {
            if (this == LEFT) {
                return true;
            }
            return false;
        }

        public final boolean isRightScroll() {
            if (this == RIGHT) {
                return true;
            }
            return false;
        }

        public final boolean isScroll() {
            if (this != NONE) {
                return true;
            }
            return false;
        }

        public final boolean isUpScroll() {
            if (this == UP) {
                return true;
            }
            return false;
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }

        public final boolean isHorizontalScroll() {
            if (this != LEFT && this != RIGHT) {
                return false;
            }
            return true;
        }

        public final boolean isVerticalScroll() {
            if (this != UP && this != DOWN) {
                return false;
            }
            return true;
        }

        static {
            Direction direction = new Direction("NONE", 0);
            NONE = direction;
            Direction direction2 = new Direction("DOWN", 1);
            DOWN = direction2;
            Direction direction3 = new Direction("UP", 2);
            UP = direction3;
            Direction direction4 = new Direction("LEFT", 3);
            LEFT = direction4;
            Direction direction5 = new Direction("RIGHT", 4);
            RIGHT = direction5;
            Direction[] directionArr = {direction, direction2, direction3, direction4, direction5};
            $VALUES = directionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public Direction(String str, int i) {
        }
    }

    public final void onTouchEvent(MotionEvent motionEvent) {
        float x;
        Float fValueOf;
        float y;
        Float fValueOf2;
        int action;
        Integer numValueOf = null;
        if (this.LIZ) {
            if (motionEvent != null) {
                x = motionEvent.getRawX();
                fValueOf = Float.valueOf(x);
            }
            fValueOf = null;
        } else {
            if (motionEvent != null) {
                x = motionEvent.getX();
                fValueOf = Float.valueOf(x);
            }
            fValueOf = null;
        }
        if (this.LIZ) {
            if (motionEvent != null) {
                y = motionEvent.getRawY();
                fValueOf2 = Float.valueOf(y);
            }
            fValueOf2 = null;
        } else {
            if (motionEvent != null) {
                y = motionEvent.getY();
                fValueOf2 = Float.valueOf(y);
            }
            fValueOf2 = null;
        }
        if (fValueOf != null && !Float.isNaN(fValueOf.floatValue()) && fValueOf2 != null && !Float.isNaN(fValueOf2.floatValue())) {
            if (this.LIZIZ) {
                if (motionEvent != null) {
                    action = motionEvent.getActionMasked();
                    numValueOf = Integer.valueOf(action);
                }
            } else if (motionEvent != null) {
                action = motionEvent.getAction();
                numValueOf = Integer.valueOf(action);
            }
            onTouchEvent(numValueOf, fValueOf.floatValue(), fValueOf2.floatValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTouchEvent(java.lang.Integer r8, float r9, float r10) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.utils.ScrollDetector.onTouchEvent(java.lang.Integer, float, float):void");
    }

    public ScrollDetector(String scene, Context context, boolean z, int i) {
        boolean z2;
        boolean z3;
        float scaledTouchSlop;
        context = (i & 2) != 0 ? null : context;
        z = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z4 = (i & 32) != 0;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = -1.0f;
        this.LJFF = -1.0f;
        this.LJIIIIZZ = -1.0f;
        this.LJIIIZ = Direction.NONE;
        if (context != null) {
            scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        } else {
            scaledTouchSlop = 8.0f;
        }
        this.LJIIJ = scaledTouchSlop;
        this.LJIIJJI = 1.0d;
    }
}
