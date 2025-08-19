package com.bytedance.minigame.merge.appbase.locate.map;

import com.byted.mgl.merge.service.model.BdpLatLng;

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
