package com.minigame.merge.option.net;

import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;

/* loaded from: classes4.dex */
public class TmaRequest extends BdpRequest {
    public TmaRequest(String str) {
        setUrl(str);
        setMethod("GET");
    }
}
