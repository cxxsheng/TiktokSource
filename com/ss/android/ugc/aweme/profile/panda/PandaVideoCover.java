package com.ss.android.ugc.aweme.profile.panda;

import X.C10TV;
import X.C1352600lC3;
import X.C1354560lFD;
import X.C19295410Ub;
import X.C19296310Uk;
import Y.AObjectS175S0100000_38;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PandaVideoCover extends C10TV {
    public ViewGroup e;
    public C19296310Uk g;
    public C1354560lFD i;
    public boolean j;
    public boolean k;
    public final String d = "PandaVideoCover";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 566));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 565));

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.e;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction DOWN;
        public static final Direction UP;

        public static EnumEntries<Direction> getEntries() {
            return $ENTRIES;
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }

        static {
            Direction direction = new Direction("UP", 0);
            UP = direction;
            Direction direction2 = new Direction("DOWN", 1);
            DOWN = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public Direction(String str, int i) {
        }
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        View view;
        C19296310Uk c19296310Uk = this.g;
        if (c19296310Uk != null) {
            c19296310Uk.LJIIJ(LJJJIL());
        }
        this.g = null;
        C19295410Ub c19295410Ub = (C19295410Ub) LJJIJ(C19295410Ub.class);
        if (c19295410Ub != null && (view = c19295410Ub.s) != null) {
            UtilityKotlinExtentionsKt.LJ(view, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x011f  */
    @Override // X.C10TV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJZ(com.ss.android.ugc.aweme.profile.model.User r23) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.PandaVideoCover.LJJJZ(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNull(viewGroup);
        this.e = viewGroup;
        BasePandaFragment basePandaFragmentLJJJIL = LJJJIL();
        if (basePandaFragmentLJJJIL != null && basePandaFragmentLJJJIL.getHost() != null) {
            BasePandaFragment basePandaFragmentLJJJIL2 = LJJJIL();
            Intrinsics.checkNotNull(basePandaFragmentLJJJIL2);
            this.i = C1352600lC3.LIZ(basePandaFragmentLJJJIL2);
        }
        LJJLIIJ(new AObjectS175S0100000_38(this, 138));
        return viewGroup;
    }
}
