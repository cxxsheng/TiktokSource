package com.bytedance.minigame.merge.cpapi.impl.minigame.handler.uc;

/* loaded from: classes43.dex */
public class UcManager {
    public UcEventListener eventListeners;

    public static class Holder {
        public static UcManager INSTANCE = new UcManager();
    }

    public static UcManager getInst() {
        return Holder.INSTANCE;
    }

    public UcEventListener getUcEventListener() {
        return this.eventListeners;
    }

    public UcManager() {
    }

    public void setUcEventListener(UcEventListener ucEventListener) {
        this.eventListeners = ucEventListener;
    }
}
