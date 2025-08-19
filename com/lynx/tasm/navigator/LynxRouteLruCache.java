package com.lynx.tasm.navigator;

import android.util.LruCache;
import com.lynx.tasm.LynxView;

/* loaded from: classes46.dex */
public class LynxRouteLruCache extends LruCache<LynxRoute, LynxView> {
    public LynxRouteCacheListener listener;

    public interface LynxRouteCacheListener {
        void onLynxViewEvicted(LynxView lynxView);

        void onLynxViewRecreated(LynxRoute lynxRoute, LynxViewCreationListener lynxViewCreationListener);
    }

    @Override // android.util.LruCache
    public LynxView create(LynxRoute lynxRoute) {
        return null;
    }

    public LynxRouteLruCache(int i, LynxRouteCacheListener lynxRouteCacheListener) {
        super(i);
        this.listener = lynxRouteCacheListener;
    }

    public final void get(LynxRoute lynxRoute, LynxViewCreationListener lynxViewCreationListener) {
        LynxView lynxView = get(lynxRoute);
        if (lynxView != null) {
            lynxViewCreationListener.onReady(lynxView);
        } else {
            this.listener.onLynxViewRecreated(lynxRoute, lynxViewCreationListener);
        }
    }

    @Override // android.util.LruCache
    public void entryRemoved(boolean z, LynxRoute lynxRoute, LynxView lynxView, LynxView lynxView2) {
        LynxRouteCacheListener lynxRouteCacheListener;
        if (z && (lynxRouteCacheListener = this.listener) != null) {
            lynxRouteCacheListener.onLynxViewEvicted(lynxView);
        }
    }
}
