package com.tt.miniapp.map.model;

import com.bytedance.bdp.service.plug.map.model.BdpCoordinateTransformUtil;
import com.bytedance.bdp.service.plug.map.model.BdpLatLng;

/* loaded from: classes30.dex */
public class ThirdMapModel {
    public String name;
    public BdpLatLng point;

    public String getName() {
        return this.name;
    }

    public BdpLatLng getPoint() {
        return this.point;
    }

    public ThirdMapModel toBD09() {
        BdpLatLng bdpLatLng = this.point;
        double[] dArrGcj02tobd09 = BdpCoordinateTransformUtil.gcj02tobd09(bdpLatLng.longitude, bdpLatLng.latitude);
        return new ThirdMapModel(this.name, new BdpLatLng(dArrGcj02tobd09[1], dArrGcj02tobd09[0]));
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setPoint(BdpLatLng bdpLatLng) {
        this.point = bdpLatLng;
    }

    public ThirdMapModel(String str, BdpLatLng bdpLatLng) {
        this.name = str;
        this.point = bdpLatLng;
    }
}
