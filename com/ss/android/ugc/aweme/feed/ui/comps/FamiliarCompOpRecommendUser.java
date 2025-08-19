package com.ss.android.ugc.aweme.feed.ui.comps;

import X.C1023810cdk;
import X.C1023820cdl;
import X.C1023830cdm;
import X.C1025110cfq;
import X.C1682400tlz;
import X.InterfaceC1023790cdi;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes17.dex */
public final class FamiliarCompOpRecommendUser extends FamiliarAbsComp {
    @Override // com.ss.android.ugc.aweme.feed.ui.comps.FamiliarAbsComp
    public final boolean LJLJI() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FamiliarCompOpRecommendUser";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FamiliarCompOpRecommendUser(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Subscribe
    public final void onRecUserFeedAwemeChangeEvent(C1023810cdk c1023810cdk) {
        String str;
        InterfaceC1023790cdi interfaceC1023790cdiLIZJ;
        if (c1023810cdk != null) {
            str = c1023810cdk.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "homepage_familiar")) {
            return;
        }
        int i = 0;
        for (Aweme aweme : this.a.feedDataContext().v3()) {
            RelationService relationService = RelationService.INSTANCE;
            String recUserBigCardAwemeUniqueKey = relationService.getRecUserBigCardAwemeUniqueKey(aweme);
            if ((!StringsKt__StringsKt.isBlank(recUserBigCardAwemeUniqueKey)) && Intrinsics.areEqual(recUserBigCardAwemeUniqueKey, relationService.getRecUserBigCardAwemeUniqueKey(c1023810cdk.LIZ))) {
                if (i != -1 && (interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ()) != null) {
                    interfaceC1023790cdiLIZJ.gt0(c1023810cdk.LIZ, i, 1, FTFeedCRUDScene.FAMILIAR_COMP_OP_RECOMMEND_USER);
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Subscribe
    public final void onRecommendUserResponseArriveEvent(C1023820cdl event) {
        FamiliarFeed familiarFeedLJ;
        int iLJI;
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC1023790cdi interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ();
        if (interfaceC1023790cdiLIZJ != null) {
            FTFeedCRUDScene fTFeedCRUDScene = FTFeedCRUDScene.FAMILIAR_COMP_OP_RECOMMEND_USER;
            List<FamiliarFeed> listH60 = interfaceC1023790cdiLIZJ.H60(fTFeedCRUDScene);
            if (listH60 == null) {
                listH60 = CollectionsKt__CollectionsKt.emptyList();
            }
            if (!listH60.isEmpty() && !C1023830cdm.LIZ()) {
                C1682400tlz c1682400tlz = C1682400tlz.LIZ;
                if (!c1682400tlz.LJIIIIZZ(listH60) || (familiarFeedLJ = c1682400tlz.LJ()) == null || (iLJI = C1682400tlz.LJI(1, listH60, interfaceC1023790cdiLIZJ.j30())) == -1) {
                    return;
                }
                if (LJJLIL() >= iLJI) {
                    interfaceC1023790cdiLIZJ.rN(familiarFeedLJ.getAweme(), listH60.size(), 0, fTFeedCRUDScene);
                } else {
                    interfaceC1023790cdiLIZJ.rN(familiarFeedLJ.getAweme(), iLJI, 0, fTFeedCRUDScene);
                }
            }
        }
    }
}
