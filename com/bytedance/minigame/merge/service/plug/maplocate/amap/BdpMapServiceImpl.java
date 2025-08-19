package com.bytedance.minigame.merge.service.plug.maplocate.amap;

import android.content.Context;
import com.byted.mgl.merge.service.api.location.BdpMapService;
import com.byted.mgl.merge.service.model.BdpLocator;
import com.byted.mgl.merge.service.model.BdpMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.service.plug.maplocate.amap.locate.TmaLocateInstance;
import com.bytedance.minigame.merge.service.plug.maplocate.amap.map2d.Tma2DMapInstance;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;

/* loaded from: classes30.dex */
public class BdpMapServiceImpl implements BdpMapService {
    @Override // com.byted.mgl.merge.service.api.location.BdpMapService
    public BdpMap createMapInstance() {
        try {
            return new Tma2DMapInstance();
        } catch (NoClassDefFoundError e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.se.plu1.map1.am.bdp83", "cmains1", "java/lang/NoClassDefFoundError", ProfileManager.VERSION);
            AppBrandLogger.i("BdpMapServiceImpl", "createMapInstance fail");
            return null;
        }
    }

    @Override // com.byted.mgl.merge.service.api.location.BdpMapService
    public BdpLocator createLocateInstance(Context context) {
        return new TmaLocateInstance(context);
    }
}
