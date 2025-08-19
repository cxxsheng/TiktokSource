package com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.api;

import X.C1027790ckA;
import X.C14EF;
import X.C14EJ;
import X.C14EO;
import X.C1681220tk5;
import X.C20274414Ep;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.FeedTabGuideManager;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.datamanager.FeedTabGuideDataManager;
import com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi;
import com.ss.ugc.aweme.LabelData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedTabGuideApiImpl implements IFeedTabGuideApi {
    public static volatile FeedTabGuideApiImpl LIZ;

    public static FeedTabGuideApiImpl LJIIIZ() {
        if (LIZ == null) {
            synchronized (FeedTabGuideApiImpl.class) {
                if (LIZ == null) {
                    LIZ = new FeedTabGuideApiImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final C14EO LJI() {
        InterfaceC1791130wbM interfaceC1791130wbM = FeedTabGuideDataManager.LIZ;
        return C14EJ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZ(C1027790ckA data) {
        Intrinsics.checkNotNullParameter(data, "data");
        FeedTabGuideManager.LIZLLL.LIZ(data);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZLLL(C14EF processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ((ArrayList) C1681220tk5.LIZ).remove(processor);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZJ(C14EF processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        ArrayList arrayList = (ArrayList) C1681220tk5.LIZ;
        if (!arrayList.contains(processor)) {
            arrayList.add(processor);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJFF(String componentId) {
        InterfaceC1791130wbM interfaceC1791130wbM;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        InterfaceC1791130wbM interfaceC1791130wbM2 = FeedTabGuideDataManager.LIZ;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) ((LinkedHashMap) FeedTabGuideDataManager.LIZJ).get(componentId);
        if (interfaceC1790950wb4 != null && (interfaceC1791130wbM = FeedTabGuideDataManager.LIZ) != null) {
            interfaceC1791130wbM.M7(interfaceC1790950wb4);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJII(String componentId) {
        InterfaceC1791130wbM interfaceC1791130wbM;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        InterfaceC1791130wbM interfaceC1791130wbM2 = FeedTabGuideDataManager.LIZ;
        Map<String, InterfaceC1790950wb4> map = FeedTabGuideDataManager.LIZJ;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) ((LinkedHashMap) map).get(componentId);
        if (interfaceC1790950wb4 != null && (interfaceC1791130wbM = FeedTabGuideDataManager.LIZ) != null) {
            interfaceC1791130wbM.z9(interfaceC1790950wb4);
        }
        map.remove(componentId);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJIIIIZZ(String componentId) {
        InterfaceC1791130wbM interfaceC1791130wbM;
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        InterfaceC1791130wbM interfaceC1791130wbM2 = FeedTabGuideDataManager.LIZ;
        InterfaceC1790950wb4 interfaceC1790950wb4 = (InterfaceC1790950wb4) ((LinkedHashMap) FeedTabGuideDataManager.LIZJ).get(componentId);
        if (interfaceC1790950wb4 != null && (interfaceC1791130wbM = FeedTabGuideDataManager.LIZ) != null) {
            interfaceC1791130wbM.ka(interfaceC1790950wb4);
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LJ(String componentId, Function1<? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        FeedTabGuideDataManager.LIZLLL(componentId, callback);
    }

    @Override // com.ss.android.ugc.aweme.homepage.feedtabguide.IFeedTabGuideApi
    public final void LIZIZ(C20274414Ep templateTagProduceParam, LabelData labelData) {
        Intrinsics.checkNotNullParameter(templateTagProduceParam, "templateTagProduceParam");
        if (templateTagProduceParam instanceof C20274414Ep) {
            FeedTabGuideManager.LIZ.LIZLLL(templateTagProduceParam.LIZIZ, labelData);
        }
    }
}
