package com.bytedance.minigame.merge.service.plug.maplocate.amap.locate;

import com.byted.mgl.merge.service.model.BdpLocation;
import com.byted.mgl.merge.service.model.BdpLocator;

/* loaded from: classes30.dex */
public interface InnerLocator {
    BdpLocation getLastKnownLocation();

    void setLocationChangeListener(BdpLocator.ILocationListener iLocationListener);

    void startLocate(boolean z);

    void stopLocate();
}
