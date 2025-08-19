package com.ss.android.ugc.aweme.search.utils;

import X.C881390Yb8;
import X.C887370Ykm;
import X.InterfaceC887030YkE;
import X.RunnableC1228500hxt;
import X.RunnableC1228520hxv;
import X.RunnableC1228530hxw;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchTouchDelegate implements InterfaceC887030YkE {
    public static final Rect LJI = new Rect();
    public TouchDelegate LIZ;
    public View LIZIZ;
    public Rect LIZLLL;
    public final Rect LIZJ = new Rect();
    public final int[] LJ = new int[2];
    public final RunnableC1228520hxv LJFF = new RunnableC1228520hxv(this);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MoveType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MoveType[] $VALUES;
        public static final MoveType ALL_MOVE;
        public static final MoveType NO_MOVE;
        public static final MoveType X_MOVE;
        public static final MoveType Y_MOVE;

        public static EnumEntries<MoveType> getEntries() {
            return $ENTRIES;
        }

        public static MoveType[] values() {
            return (MoveType[]) $VALUES.clone();
        }

        static {
            MoveType moveType = new MoveType("NO_MOVE", 0);
            NO_MOVE = moveType;
            MoveType moveType2 = new MoveType("X_MOVE", 1);
            X_MOVE = moveType2;
            MoveType moveType3 = new MoveType("Y_MOVE", 2);
            Y_MOVE = moveType3;
            MoveType moveType4 = new MoveType("ALL_MOVE", 3);
            ALL_MOVE = moveType4;
            MoveType[] moveTypeArr = {moveType, moveType2, moveType3, moveType4};
            $VALUES = moveTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moveTypeArr);
        }

        public static MoveType valueOf(String str) {
            return (MoveType) Enum.valueOf(MoveType.class, str);
        }

        public MoveType(String str, int i) {
        }
    }

    @Override // X.InterfaceC887030YkE
    public final boolean LIZ(MotionEvent event, C887370Ykm view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.LIZ == null) {
            return false;
        }
        if (this.LIZLLL == null) {
            View view2 = this.LIZIZ;
            if (view2 == null) {
                return false;
            }
            int scaledTouchSlop = ViewConfiguration.get(view2.getContext()).getScaledTouchSlop();
            Rect rect = new Rect(this.LIZJ);
            int i = -scaledTouchSlop;
            rect.inset(i, i);
            this.LIZLLL = rect;
            int[] outTransformer = this.LJ;
            Intrinsics.checkNotNullParameter(outTransformer, "outTransformer");
            outTransformer[0] = 0;
            outTransformer[1] = 0;
            while (!Intrinsics.areEqual(view2.getParent(), view)) {
                outTransformer[0] = outTransformer[0] - view2.getLeft();
                outTransformer[1] = outTransformer[1] - view2.getTop();
                Object parent = view2.getParent();
                if (!(parent instanceof View) || (view2 = (View) parent) == null) {
                    break;
                }
            }
        }
        int x = ((int) event.getX()) + this.LJ[0];
        int y = ((int) event.getY()) + this.LJ[1];
        Rect rect2 = this.LIZLLL;
        if (rect2 == null) {
            return false;
        }
        return rect2.contains(x, y);
    }

    public static void LIZJ(SearchTouchDelegate searchTouchDelegate, View view, int i, int i2, View view2, String str, int i3) {
        String str2 = str;
        View viewLIZ = view2;
        if ((i3 & 8) != 0) {
            viewLIZ = C881390Yb8.LIZ(view);
        }
        if ((i3 & 16) != 0) {
            str2 = null;
        }
        searchTouchDelegate.getClass();
        if (view != null && viewLIZ != null) {
            TimonTransmit.android_view_View_post(view, new RunnableC1228530hxw(searchTouchDelegate, view, viewLIZ, i, i2, str2));
        }
    }

    public static void LIZIZ(SearchTouchDelegate searchTouchDelegate, View view, int i, int i2, int i3, int i4, View view2, MoveType moveType, boolean z, boolean z2, int i5) {
        boolean z3 = z2;
        boolean z4 = z;
        MoveType moveType2 = moveType;
        View viewLIZ = view2;
        if ((i5 & 32) != 0) {
            viewLIZ = C881390Yb8.LIZ(view);
        }
        if ((i5 & 64) != 0) {
            moveType2 = MoveType.NO_MOVE;
        }
        if ((i5 & 128) != 0) {
            z4 = false;
        }
        if ((i5 & 256) != 0) {
            z3 = true;
        }
        searchTouchDelegate.getClass();
        Intrinsics.checkNotNullParameter(moveType2, "moveType");
        if (view != null && viewLIZ != null) {
            if (i <= 0 && i2 <= 0 && i3 <= 0 && i4 <= 0) {
                return;
            }
            TimonTransmit.android_view_View_post(view, new RunnableC1228500hxt(searchTouchDelegate, view, viewLIZ, i, i2, i3, i4, null, moveType2, z4, z3, 64));
        }
    }
}
