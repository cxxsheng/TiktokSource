package com.ss.android.ugc.aweme.rank.impl.recommend;

import X.C03I3;
import X.C13FI;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.pitaya.AdRankDepend;
import com.ss.android.ugc.aweme.rank.api.recommend.IRFRService;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class RFRServiceImpl implements IRFRService {
    public static volatile RFRServiceImpl LIZIZ;
    public final HashMap<String, WeakReference<C03I3>> LIZ = new HashMap<>();

    public static RFRServiceImpl LJIIIZ() {
        if (LIZIZ == null) {
            synchronized (RFRServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new RFRServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // X.InterfaceC1293370jeW
    public final void LJI() {
    }

    public static IRFRService LJIIIIZZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRFRService.class, false);
        if (serviceFromMap != null) {
            return (IRFRService) serviceFromMap;
        }
        return LJIIIZ();
    }

    @Override // X.InterfaceC1293370jeW
    public final String LIZIZ() {
        C03I3 c03i3;
        String strLIZIZ;
        WeakReference<C03I3> weakReference = this.LIZ.get("homepage_hot");
        if (weakReference == null || (c03i3 = weakReference.get()) == null || (strLIZIZ = c03i3.LIZIZ()) == null) {
            return "{}";
        }
        return strLIZIZ;
    }

    @Override // X.InterfaceC1293370jeW
    public final void LJ(String pitayaFeature) {
        C03I3 c03i3;
        Intrinsics.checkNotNullParameter(pitayaFeature, "pitayaFeature");
        WeakReference<C03I3> weakReference = this.LIZ.get("homepage_hot");
        if (weakReference != null && (c03i3 = weakReference.get()) != null) {
            c03i3.LJ(pitayaFeature);
        }
    }

    @Override // com.ss.android.ugc.aweme.rank.api.recommend.IRFRService
    public final C13FI LJFF(AdRankDepend depend) {
        Intrinsics.checkNotNullParameter(depend, "depend");
        C13FI c13fi = new C13FI(depend);
        this.LIZ.put("homepage_hot", new WeakReference<>(c13fi));
        return c13fi;
    }

    @Override // X.InterfaceC1293320jeR
    public final void LIZ(Integer num, List list) {
        C03I3 c03i3;
        WeakReference<C03I3> weakReference = this.LIZ.get("homepage_hot");
        if (weakReference != null && (c03i3 = weakReference.get()) != null) {
            c03i3.LIZ(num, list);
        }
    }

    @Override // X.InterfaceC1293320jeR
    public final void LJII(int i, int i2) {
        C03I3 c03i3;
        WeakReference<C03I3> weakReference = this.LIZ.get("homepage_hot");
        if (weakReference != null && (c03i3 = weakReference.get()) != null) {
            c03i3.LJII(i, i2);
        }
    }
}
