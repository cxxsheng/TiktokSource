package com.ss.android.ugc.aweme.crossplatform;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.brickinter.ISearchMonitorService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes20.dex */
public final class SearchMonitorServiceImplDelegate implements ISearchMonitorService {
    public static volatile SearchMonitorServiceImplDelegate LIZIZ;
    public final /* synthetic */ SearchMonitorServiceImpl LIZ = SearchMonitorServiceImpl.INSTANCE;

    public static SearchMonitorServiceImplDelegate LIZIZ() {
        if (LIZIZ == null) {
            synchronized (SearchMonitorServiceImplDelegate.class) {
                if (LIZIZ == null) {
                    LIZIZ = new SearchMonitorServiceImplDelegate();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public final HashMap<String, Long> getComponentDidMountMap() {
        return this.LIZ.getComponentDidMountMap();
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public final HashMap<String, Long> getMonitorStartMap() {
        return this.LIZ.getMonitorStartMap();
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public final void monitorBridgeError(Exception e, String bridgeType) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(bridgeType, "bridgeType");
        this.LIZ.monitorBridgeError(e, bridgeType);
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public final void onSearchClicked() {
        this.LIZ.onSearchClicked();
    }

    @Override // com.ss.android.ugc.aweme.brickinter.ISearchMonitorService
    public final void onStartLoadIntermediatePage(boolean z) {
        this.LIZ.onStartLoadIntermediatePage(true);
    }

    public static ISearchMonitorService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchMonitorService.class, false);
        if (serviceFromMap != null) {
            return (ISearchMonitorService) serviceFromMap;
        }
        return LIZIZ();
    }
}
