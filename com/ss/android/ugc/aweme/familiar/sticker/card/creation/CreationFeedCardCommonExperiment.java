package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import X.C19381910lS;
import X.C20958082v;
import X.C775400UNb;
import X.InterfaceC2236921Ca7;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("awe_feed_creation_card_config")
/* loaded from: classes33.dex */
public final class CreationFeedCardCommonExperiment implements InterfaceC2236921Ca7 {
    public static final CreationFeedCardCommonExperiment LIZ = new CreationFeedCardCommonExperiment();
    public static final C19381910lS LIZIZ;

    @Group(isDefault = true, value = "default")
    public static final Object LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    public final boolean LIZ() {
        return LIZIZ().LIZLLL();
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJIJ() {
        return LIZIZ().LJIIIIZZ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJIJI() {
        return LIZIZ().LJFF();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJIJJ() {
        return LIZIZ().LJIIJ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJIL() {
        return LIZIZ().LJIIJJI();
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJJI() {
        return LIZIZ().LIZJ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJJIFFI() {
        return ((List) LJ.getValue()).size();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJJII() {
        return LIZIZ().LIZIZ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJJIII() {
        return LIZIZ().LJ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final Integer LJJ() {
        Integer numValueOf = Integer.valueOf(LIZIZ().LJIIIZ());
        if (numValueOf.intValue() <= 0) {
            return null;
        }
        return numValueOf;
    }

    static {
        C19381910lS c19381910lS = new C19381910lS(false, 1, 1.0f, 2, 4, "1,2", -1, 3, 2.0f, 10.0f, -1.0f, 1.0f);
        LIZIZ = c19381910lS;
        LIZJ = new C20958082v().LIZ(c19381910lS);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(508));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(509));
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19381910lS LIZIZ() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFeedCardCommonExperiment.LIZIZ():X.10lS");
    }

    @Override // X.InterfaceC2236921Ca7
    public final Integer LJIIZILJ(int i) {
        Lazy lazy = LJ;
        return (Integer) CollectionsKt___CollectionsKt.getOrNull((List) lazy.getValue(), i % ((List) lazy.getValue()).size());
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJIJJLI(Negative negative) {
        Intrinsics.checkNotNullParameter(negative, "negative");
        int i = C775400UNb.LIZ[negative.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LIZIZ().LJII();
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZIZ().LJI();
    }
}
