package com.bytedance.ies.xelement.defaultimpl.player.impl;

import X.C11H9;
import X.C2349611GrU;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2200551Axe;
import X.InterfaceC2200631Axm;
import com.bytedance.ies.xelement.common.IPlayerConfig;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.common.ITransformer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class DefaultLynxAudioPlayerConfig implements IPlayerConfig {
    public InterfaceC2200551Axe activityMonitor;
    public C11H9 coverLoader;
    public int notificationSmallIconResId = -1;
    public HashMap<String, InterfaceC2200631Axm> pluginFactories = new HashMap<>();
    public ITransformer<InterfaceC2200501AxZ, C2349611GrU> transformer;

    public final InterfaceC2200551Axe getActivityMonitor() {
        return this.activityMonitor;
    }

    public final C11H9 getCoverLoader() {
        return this.coverLoader;
    }

    public final int getNotificationSmallIconResId() {
        return this.notificationSmallIconResId;
    }

    public final HashMap<String, InterfaceC2200631Axm> getPluginFactories() {
        return this.pluginFactories;
    }

    public final ITransformer<InterfaceC2200501AxZ, C2349611GrU> getTransformer() {
        return this.transformer;
    }

    public final void setActivityMonitor(InterfaceC2200551Axe interfaceC2200551Axe) {
        this.activityMonitor = interfaceC2200551Axe;
    }

    public final void setCoverLoader(C11H9 c11h9) {
        this.coverLoader = c11h9;
    }

    public final void setNotificationSmallIconResId(int i) {
        this.notificationSmallIconResId = i;
    }

    public final void setTransformer(ITransformer<InterfaceC2200501AxZ, C2349611GrU> iTransformer) {
        this.transformer = iTransformer;
    }

    public final void setPluginFactories(HashMap<String, InterfaceC2200631Axm> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.pluginFactories = map;
    }

    public final void addPlugin(String name, InterfaceC2200631Axm pluginFactory) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(pluginFactory, "pluginFactory");
        this.pluginFactories.put(name, pluginFactory);
    }
}
