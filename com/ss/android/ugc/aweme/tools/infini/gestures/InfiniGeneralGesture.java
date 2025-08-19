package com.ss.android.ugc.aweme.tools.infini.gestures;

import X.C741210Svc;
import X.C741260Svh;
import X.InterpolatorC2348251GpI;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.ViewConfiguration;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class InfiniGeneralGesture extends C741260Svh {
    public final Context LIZJ;
    public final Listener LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public final InterpolatorC2348251GpI LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public float LJIILLIIL;
    public float LJIIZILJ;
    public ValueAnimator LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;

    public interface Listener {
        void LIZ();

        void LIZIZ();

        boolean LIZJ(float f, float f2);

        void LIZLLL(Direction direction);

        void LJ(Direction direction);

        void LJFF(Direction direction);

        boolean LJIJ();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class Direction {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ Direction[] $VALUES;
            public static final Direction BOTTOM;
            public static final Direction LEFT;
            public static final Direction RIGHT;
            public static final Direction TOP;

            public static EnumEntries<Direction> getEntries() {
                return $ENTRIES;
            }

            public static Direction[] values() {
                return (Direction[]) $VALUES.clone();
            }

            static {
                Direction direction = new Direction("LEFT", 0);
                LEFT = direction;
                Direction direction2 = new Direction("TOP", 1);
                TOP = direction2;
                Direction direction3 = new Direction("RIGHT", 2);
                RIGHT = direction3;
                Direction direction4 = new Direction("BOTTOM", 3);
                BOTTOM = direction4;
                Direction[] directionArr = {direction, direction2, direction3, direction4};
                $VALUES = directionArr;
                $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
            }

            public static Direction valueOf(String str) {
                return (Direction) Enum.valueOf(Direction.class, str);
            }

            public Direction(String str, int i) {
            }
        }
    }

    @Override // X.C741260Svh
    public final boolean LIZ(C741210Svc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.LIZLLL.LIZ();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x01bb  */
    @Override // X.C741260Svh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.C741210Svc r10) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.gestures.InfiniGeneralGesture.LIZIZ(X.0Svc):boolean");
    }

    public InfiniGeneralGesture(Context context, Listener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = context;
        this.LIZLLL = listener;
        this.LJ = true;
        this.LJIIIIZZ = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.LJIIIZ = InterpolatorC2348251GpI.LIZ;
        this.LJIIJ = 600L;
        this.LJIIJJI = ViewConfiguration.get(context).getScaledPagingTouchSlop();
        this.LJIIL = (int) (400 * context.getResources().getDisplayMetrics().density);
    }

    public final float LIZLLL(float f, int i, Listener.Direction direction) {
        boolean z;
        Intrinsics.checkNotNullParameter(direction, "direction");
        if (direction == Listener.Direction.LEFT) {
            z = true;
        } else {
            z = false;
        }
        float f2 = (f - 0.0f) / i;
        if (z) {
            return 1.0f - Math.abs(Math.min(f2, 0.0f));
        }
        return Math.max(f2, 0.0f);
    }

    public final long LIZJ(int i, int i2, int i3) {
        int iAbs;
        int iAbs2 = Math.abs(i3);
        float f = i;
        float f2 = i / 2;
        float fSin = f2 + (((float) Math.sin((Math.min(1.0f, (Math.abs(i2) * 1.0f) / f) - 0.5f) * 0.4712389f)) * f2);
        if (iAbs2 > 0) {
            iAbs = Math.round(1000 * Math.abs(fSin / iAbs2)) * 4;
        } else {
            iAbs = (int) (((Math.abs(i2) / f) + 1) * 100);
        }
        return Math.min(iAbs, this.LJIIJ);
    }
}
