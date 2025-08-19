package com.bytedance.bdp.serviceapi.defaults.map.model;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;
import com.ss.android.ugc.aweme.R;
import java.io.Serializable;

/* loaded from: classes23.dex */
public class BdpPoiInfo implements Serializable {
    public long distanceInMeter;
    public BdpLatLng latLng;
    public String poiAddress;
    public String poiName;

    public String toFriendlyDistanceString(Context context) {
        if (context != null && context.getResources() != null) {
            Resources resources = context.getResources();
            long j = this.distanceInMeter;
            if (j >= 1000) {
                return resources.getString(R.string.__res_0x7f110c8f, Float.valueOf(j / 1000.0f));
            }
            if (j >= 50) {
                return resources.getString(R.string.__res_0x7f110c90, Long.valueOf(j));
            }
            if (j >= 0) {
                return resources.getString(R.string.__res_0x7f110c91, 50);
            }
            return null;
        }
        return null;
    }
}
