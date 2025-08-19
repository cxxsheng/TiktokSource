package com.bytedance.forest.model;

import com.bytedance.forest.pollyfill.NetWorker;
import java.util.List;
import java.util.Map;

/* loaded from: classes26.dex */
public final class PreloadConfig {
    public String LIZ;
    public String LIZIZ;
    public final ResourceConfig LIZJ;
    public final PreloadType LIZLLL;
    public final Map<String, List<ResourceConfig>> LJ;

    public PreloadConfig(PreloadType preloadType, Map map) {
        this(null, preloadType, map, true, false, NetWorker.Downloader);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreloadConfig(ResourceConfig resourceConfig, PreloadType preloadType, Map<String, ? extends List<ResourceConfig>> map) {
        this.LIZJ = resourceConfig;
        this.LIZLLL = preloadType;
        this.LJ = map;
    }

    public PreloadConfig(String str, PreloadType preloadType, Map<String, ? extends List<ResourceConfig>> map, boolean z, boolean z2, NetWorker netWorker) {
        ResourceConfig resourceConfig;
        if (str != null && str.length() != 0) {
            resourceConfig = new ResourceConfig(str, z, (Long) null, z2, netWorker);
        } else {
            resourceConfig = null;
        }
        this(resourceConfig, preloadType, map);
    }
}
