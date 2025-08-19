package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata;

import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.ugc.aweme.poi.POIModel;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes11.dex */
public interface PositionData extends Parcelable, Serializable {
    String getCity();

    String getLatitude();

    String getLongitude();

    String getPoiData();

    PoiIndirect getPoiIndirect();

    POIModel getPoiModel();

    HashMap<String, String> getPoiServerMobParam();

    void setCity(String str);

    void setLatitude(String str);

    void setLongitude(String str);

    void setPoiData(String str);

    void setPoiIndirect(PoiIndirect poiIndirect);

    void setPoiModel(POIModel pOIModel);

    void setPoiServerMobParam(HashMap<String, String> map);
}
