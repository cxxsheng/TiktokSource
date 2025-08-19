package com.ss.android.ugc.aweme.rank.impl.feature;

import X.AnonymousClass0394;
import X.C20013513Cg;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.rank.api.ab.CommerceFeatureRuleConfig;
import com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService;
import java.util.List;
import java.util.Map;

/* loaded from: classes12.dex */
public final class AdFeatureServiceImpl implements IAdFeatureService {
    public static volatile AdFeatureServiceImpl LIZ;

    public static AdFeatureServiceImpl LJFF() {
        if (LIZ == null) {
            synchronized (AdFeatureServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdFeatureServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService
    public final void LIZIZ() {
        AdFeatureDelegate adFeatureDelegate = AdFeatureDelegate.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService
    public final void LIZLLL() {
        C20013513Cg c20013513Cg = C20013513Cg.LIZ;
    }

    public static IAdFeatureService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdFeatureService.class, false);
        if (serviceFromMap != null) {
            return (IAdFeatureService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.rank.api.feature.IAdFeatureService
    public final boolean LIZ(String str, String str2) {
        List<String> list;
        if (str == null || str.length() == 0 || str2 == null || str2.length() == 0) {
            return false;
        }
        AnonymousClass0394 anonymousClass0394 = CommerceFeatureRuleConfig.LIZ;
        Map<String, List<String>> mapLIZ = ((AnonymousClass0394) CommerceFeatureRuleConfig.LIZIZ.getValue()).LIZ();
        if (mapLIZ == null || (list = mapLIZ.get(str)) == null) {
            return false;
        }
        return list.contains(str2);
    }
}
