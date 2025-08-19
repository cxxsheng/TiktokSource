package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C1760190vnS;
import X.C1760210vnU;
import X.C1788920wXn;
import X.C1788930wXo;
import X.C1853500yDx;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel;
import com.ss.android.ugc.aweme.usercenter.model.RequestType;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterReportParams;
import com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ColorRingUCService implements IUCBusinessService {
    public static volatile ColorRingUCService LIZ;

    public static ColorRingUCService LIZJ() {
        if (LIZ == null) {
            synchronized (ColorRingUCService.class) {
                if (LIZ == null) {
                    LIZ = new ColorRingUCService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService
    public final ApiTable LIZIZ() {
        return ApiTable.ColorRing;
    }

    @Override // com.ss.android.ugc.aweme.usercenter.service.IUCBusinessService
    public final void LIZ(RequestType type, Map<String, Object> params) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(params, "params");
        params.put("moment_version", Integer.valueOf(C1788920wXn.LIZ.LIZ(MomentVersionScene.PATH_UC_COLOR_RING_REQUEST)));
        params.put("is_complete_cf_obd", Boolean.valueOf(CloseFriendsRelationService.LIZIZ.LIZLLL()));
        if (type == RequestType.Report) {
            List<C1788930wXo> listLJIILLIIL = C1853500yDx.LIZIZ.LJIILLIIL();
            int i = 10;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIILLIIL, 10));
            for (C1788930wXo c1788930wXo : listLJIILLIIL) {
                ColorRingIdlModel colorRingIdlModel = new ColorRingIdlModel();
                colorRingIdlModel.setUid(c1788930wXo.LIZ);
                List<C1760210vnU> list = c1788930wXo.LIZIZ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, i));
                for (C1760210vnU c1760210vnU : list) {
                    arrayList2.add(new C1760190vnS(c1760210vnU.LIZ, c1760210vnU.LIZJ, c1760210vnU.LIZIZ, 0, null, null, null, null));
                }
                colorRingIdlModel.setItems(arrayList2);
                arrayList.add(new UserCenterReportParams(colorRingIdlModel));
                i = 10;
            }
            params.put("client_datas", arrayList);
        }
        if (type != RequestType.Plan) {
            params.put("recent_cfs", FamiliarTabService.INSTANCE.repetitionService().LJIJJ());
            params.put("boarding_timestamp", Long.valueOf(CloseFriendsRelationService.LIZIZ.getOnboardingTimeStamp()));
        }
    }
}
