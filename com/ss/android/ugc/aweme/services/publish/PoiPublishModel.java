package com.ss.android.ugc.aweme.services.publish;

import com.ss.ugc.aweme.poi.POIModel;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public interface PoiPublishModel {
    Map<String, String> getExtraParams();

    String getLatitude();

    String getLongitude();

    Map<String, String> getMobParams();

    POIModel getPoiModel();

    HashMap<String, String> getServerMobParams();
}
