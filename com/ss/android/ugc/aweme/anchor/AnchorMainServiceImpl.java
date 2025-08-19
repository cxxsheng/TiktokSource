package com.ss.android.ugc.aweme.anchor;

import X.C106W;
import X.C192324105v;
import X.C192325105w;
import X.C192326105x;
import X.C19283410Pl;
import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.anchor.api.model.AnchorCell;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class AnchorMainServiceImpl implements AnchorMainService {
    public static volatile AnchorMainServiceImpl LIZ;

    public static AnchorMainServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (AnchorMainServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AnchorMainServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static AnchorMainService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AnchorMainService.class, false);
        if (serviceFromMap != null) {
            return (AnchorMainService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.anchor.AnchorMainService
    public final C192326105x LIZIZ(C106W c106w, String fragmentType) {
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        return new C192326105x(c106w, fragmentType);
    }

    @Override // com.ss.android.ugc.aweme.anchor.AnchorMainService
    public final C192324105v LIZLLL(C106W c106w, String fragmentType) {
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        return new C192324105v(c106w, fragmentType);
    }

    @Override // com.ss.android.ugc.aweme.anchor.AnchorMainService
    public final C192325105w LJ(C106W c106w, String fragmentType) {
        Intrinsics.checkNotNullParameter(fragmentType, "fragmentType");
        return new C192325105w(c106w, fragmentType);
    }

    @Override // com.ss.android.ugc.aweme.anchor.AnchorMainService
    public final void LIZ(AnchorCell cell, C106W c106w, int i) {
        Intrinsics.checkNotNullParameter(cell, "cell");
        C19283410Pl.LIZ.getClass();
        C19283410Pl.LJFF(cell, c106w, "enter_page", i, null, true);
    }

    @Override // com.ss.android.ugc.aweme.anchor.AnchorMainService
    public final void LIZJ(Context context, AnchorCell cell, C106W c106w, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cell, "cell");
        C19283410Pl.LIZ.getClass();
        C19283410Pl.LIZLLL(context, cell, c106w, "enter_page", i, null, true);
    }
}
