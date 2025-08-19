package com.ss.android.ugc.aweme.goldbooster.module;

import X.C419801dR;
import com.ss.android.ugc.aweme.campaign_impl.CampaignBaseServiceImpl;
import com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class GoldBoosterBottomModuleExtension implements IExtendBottomActionUIModuleExtension {
    public static volatile GoldBoosterBottomModuleExtension LIZ;

    public static GoldBoosterBottomModuleExtension LIZLLL() {
        if (LIZ == null) {
            synchronized (GoldBoosterBottomModuleExtension.class) {
                if (LIZ == null) {
                    LIZ = new GoldBoosterBottomModuleExtension();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZIZ(String str) {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZ(String str) {
        ArrayList arrayList = new ArrayList();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.extend.IExtendBottomActionUIModuleExtension
    public final List LIZJ(String str) {
        QUIModule qUIModuleLJ;
        ArrayList arrayList = new ArrayList();
        if (!C419801dR.LIZ(38, str) && (qUIModuleLJ = CampaignBaseServiceImpl.LJFF().LJ()) != null) {
            arrayList.add(qUIModuleLJ);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return arrayList;
    }
}
