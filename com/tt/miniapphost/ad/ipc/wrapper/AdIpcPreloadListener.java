package com.tt.miniapphost.ad.ipc.wrapper;

import X.C19HZ;
import com.tt.miniapphost.ad.ipc.AdIpcBridge;
import java.util.List;

/* loaded from: classes40.dex */
public class AdIpcPreloadListener implements C19HZ {
    public C19HZ mTarget;

    public interface Holder {
        public static final AdIpcPreloadListener INSTANCE = new AdIpcPreloadListener();
    }

    public static AdIpcPreloadListener mainProxy() {
        return Holder.INSTANCE;
    }

    public static C19HZ newChildProxy() {
        return new C19HZ() { // from class: com.tt.miniapphost.ad.ipc.wrapper.AdIpcPreloadListener.1
            @Override // com.ss.android.excitingvideo.IResourcePreloadListener
            public void preload(String str, List<String> list) {
                if (str != null && list != null) {
                    AdIpcBridge.preload(str, list);
                }
            }
        };
    }

    public void setTarget(C19HZ c19hz) {
        this.mTarget = c19hz;
    }

    @Override // com.ss.android.excitingvideo.IResourcePreloadListener
    public void preload(String str, List<String> list) {
        C19HZ c19hz;
        if (str != null && list != null && (c19hz = this.mTarget) != null) {
            c19hz.preload(str, list);
        }
    }
}
