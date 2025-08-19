package com.bytedance.sdk.openadsdk.yv;

import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.pangle.Zeus;
import com.bytedance.sdk.openadsdk.TTAdBridge;
import com.bytedance.sdk.openadsdk.TTAdEvent;
import com.bytedance.sdk.openadsdk.TTAppContextHolder;
import com.bytedance.sdk.openadsdk.api.plugin.aq;
import com.bytedance.sdk.openadsdk.yv.yv;
import java.util.Map;

/* loaded from: classes3.dex */
public final class fo implements Bridge, TTAdBridge {
    public static volatile fo yv;
    public yv fo = new yv();

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public String call(int i, Bundle bundle) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T getObj(Class<T> cls) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T getObj(Class<T> cls, int i, Map<String, Object> map) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void init(Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void removeObj(Object obj) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void setObj(Object obj) {
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void unsubscribe(TTAdEvent tTAdEvent) {
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        return null;
    }

    public Application.ActivityLifecycleCallbacks fo() {
        return this.fo;
    }

    public static final fo yv() {
        if (yv == null) {
            synchronized (fo.class) {
                if (yv == null) {
                    yv = new fo();
                }
            }
        }
        return yv;
    }

    private void yv(final EventListener eventListener) {
        this.fo.yv(new yv.InterfaceC0129yv() { // from class: com.bytedance.sdk.openadsdk.yv.fo.2
            @Override // com.bytedance.sdk.openadsdk.yv.yv.InterfaceC0129yv
            public void fo() {
                eventListener.onEvent(1, null);
            }

            @Override // com.bytedance.sdk.openadsdk.yv.yv.InterfaceC0129yv
            public void yv() {
                eventListener.onEvent(0, null);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public void subscribe(final TTAdEvent tTAdEvent) {
        this.fo.yv(new yv.InterfaceC0129yv() { // from class: com.bytedance.sdk.openadsdk.yv.fo.1
            @Override // com.bytedance.sdk.openadsdk.yv.yv.InterfaceC0129yv
            public void fo() {
                tTAdEvent.onEvent(1, null);
            }

            @Override // com.bytedance.sdk.openadsdk.yv.yv.InterfaceC0129yv
            public void yv() {
                tTAdEvent.onEvent(0, null);
            }
        });
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.CharSequence, java.lang.String] */
    @Override // com.bytedance.sdk.openadsdk.TTAdBridge
    public <T> T callMethod(Class<T> cls, int i, Map<String, Object> map) {
        switch (i) {
            case 2:
                return (T) this.fo.yv();
            case 3:
                return (T) TTAppContextHolder.getContext();
            case 4:
                return (T) Zeus.getPlugin("com.byted.csj.ext").mClassLoader;
            case 5:
                return (T) Boolean.valueOf(Zeus.loadPlugin("com.byted.csj.ext"));
            case 6:
                return (T) Boolean.valueOf(Zeus.isPluginInstalled("com.byted.csj.ext"));
            case 7:
                return (T) Boolean.valueOf(Zeus.isPluginLoaded("com.byted.csj.ext"));
            case 8:
                ?? r1 = (T) aq.yv("com.byted.csj.ext");
                if (TextUtils.isEmpty(r1)) {
                    return "0.0.0.0";
                }
                return r1;
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.CharSequence, java.lang.String] */
    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        switch (i) {
            case 2:
                return (T) this.fo.yv();
            case 3:
                return (T) TTAppContextHolder.getContext();
            case 4:
                return (T) Zeus.getPlugin(valueSet.stringValue(0)).mClassLoader;
            case 5:
                return (T) Boolean.valueOf(Zeus.loadPlugin(valueSet.stringValue(0)));
            case 6:
                return (T) Boolean.valueOf(Zeus.isPluginInstalled(valueSet.stringValue(0)));
            case 7:
                return (T) Boolean.valueOf(Zeus.isPluginLoaded(valueSet.stringValue(0)));
            case 8:
                ?? r1 = (T) aq.yv(valueSet.stringValue(0));
                if (TextUtils.isEmpty(r1)) {
                    return "0.0.0.0";
                }
                return r1;
            case 9:
                Object objObjectValue = valueSet.objectValue(0, Object.class);
                if (objObjectValue instanceof TTAdEvent) {
                    subscribe((TTAdEvent) objObjectValue);
                    return null;
                }
                if (!(objObjectValue instanceof EventListener)) {
                    return null;
                }
                yv((EventListener) objObjectValue);
                return null;
            default:
                return null;
        }
    }
}
