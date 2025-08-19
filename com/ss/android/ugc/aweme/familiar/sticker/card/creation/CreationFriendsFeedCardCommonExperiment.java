package com.ss.android.ugc.aweme.familiar.sticker.card.creation;

import X.C19382010lT;
import X.C20958082v;
import X.C775410UNc;
import X.InterfaceC2236921Ca7;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("awe_friends_feed_creation_card_config")
/* loaded from: classes33.dex */
public final class CreationFriendsFeedCardCommonExperiment implements InterfaceC2236921Ca7 {
    public static final CreationFriendsFeedCardCommonExperiment LIZ = new CreationFriendsFeedCardCommonExperiment();
    public static final C19382010lT LIZIZ;

    @Group(isDefault = true, value = "default")
    public static final Object LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;

    @Override // X.InterfaceC2236921Ca7
    public final int LJJIII() {
        return -1;
    }

    public final boolean LIZ() {
        return LIZIZ().LIZLLL();
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJIJ() {
        return LIZIZ().LJII();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJIJI() {
        return LIZIZ().LJ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final int LJIJJ() {
        return LIZIZ().LJIIIZ();
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJIL() {
        return LIZIZ().LJIIJ();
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
    public final Integer LJJ() {
        Integer numValueOf = Integer.valueOf(LIZIZ().LJIIIIZZ());
        if (numValueOf.intValue() <= 0) {
            return null;
        }
        return numValueOf;
    }

    static {
        C19382010lT c19382010lT = new C19382010lT(false, 1, 1.0f, 5, "5", -1, 3, 2.0f, 10.0f, -1.0f, 1.0f);
        LIZIZ = c19382010lT;
        LIZJ = new C20958082v().LIZ(c19382010lT);
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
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
    public static X.C19382010lT LIZIZ() {
        /*
            Method dump skipped, instructions count: 396
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.familiar.sticker.card.creation.CreationFriendsFeedCardCommonExperiment.LIZIZ():X.10lT");
    }

    @Override // X.InterfaceC2236921Ca7
    public final Integer LJIIZILJ(int i) {
        Lazy lazy = LJ;
        return (Integer) CollectionsKt___CollectionsKt.getOrNull((List) lazy.getValue(), i % ((List) lazy.getValue()).size());
    }

    @Override // X.InterfaceC2236921Ca7
    public final float LJIJJLI(Negative negative) {
        Intrinsics.checkNotNullParameter(negative, "negative");
        int i = C775410UNc.LIZ[negative.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return LIZIZ().LJI();
            }
            throw new NoWhenBranchMatchedException();
        }
        return LIZIZ().LJFF();
    }
}
