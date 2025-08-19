package com.bytedance.sdk.openadsdk.api;

import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;

/* loaded from: classes35.dex */
public class yv {
    public EventListener yv;

    public boolean yv() {
        if (this.yv == null) {
            return true;
        }
        return false;
    }

    public void yv(int i) {
        yv(i, null);
    }

    public void yv(int i, Result result) {
        if (!yv()) {
            this.yv.onEvent(i, result);
        }
    }
}
