package com.bytedance.sdk.openadsdk.live;

import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdEvent;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes3.dex */
public class yv extends com.bytedance.sdk.openadsdk.downloadnew.yv implements Serializable {
    public static final yv yv = new yv();

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public void subscribe(TTAdEvent tTAdEvent) {
    }

    public void yv(ITTLiveTokenInjectionAuth iTTLiveTokenInjectionAuth) {
    }

    public static yv yv() {
        return yv;
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T callMethod(Class<T> cls, int i, Map<String, Object> map) {
        return (T) super.callMethod(cls, i, map);
    }

    @Override // com.bytedance.sdk.openadsdk.downloadnew.yv, com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T getObj(Class<T> cls, int i, Map<String, Object> map) {
        return (T) super.getObj(cls, i, map);
    }
}
