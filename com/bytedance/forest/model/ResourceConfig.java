package com.bytedance.forest.model;

import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.postprocessor.ForestPostProcessor;

/* loaded from: classes26.dex */
public final class ResourceConfig {
    public final ForestPostProcessor<?> LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final Long LJ;
    public final boolean LJFF;
    public final NetWorker LJI;

    public final void setMaxAge(int i) {
        this.LIZIZ = i;
    }

    public ResourceConfig(String str, boolean z, Long l, boolean z2, NetWorker netWorker) {
        this.LIZJ = str;
        this.LIZLLL = z;
        this.LJ = l;
        this.LJFF = z2;
        this.LJI = netWorker;
    }

    public /* synthetic */ ResourceConfig(String str, boolean z, NetWorker netWorker, ForestPostProcessor forestPostProcessor, int i) {
        this(str, (i & 2) != 0 ? false : z, null, false, (i & 16) != 0 ? NetWorker.Downloader : netWorker, (i & 32) != 0 ? null : forestPostProcessor);
    }

    public ResourceConfig(String str, boolean z, Long l, boolean z2, NetWorker netWorker, ForestPostProcessor<?> forestPostProcessor) {
        this(str, z, l, z2, netWorker);
        this.LIZ = forestPostProcessor;
    }
}
