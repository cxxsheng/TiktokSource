package com.bytedance.bdp.serviceapi.hostimpl.ui.listener;

import com.bytedance.bdp.serviceapi.defaults.map.model.BdpLocation;

/* loaded from: classes30.dex */
public interface BdpGetLocationCallback {
    void onFail(String str);

    void onSuccess(BdpLocation bdpLocation);
}
