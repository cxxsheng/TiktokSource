package com.bytedance.ies.bullet.core;

import X.C1527330pjs;
import X.C1547000qFb;
import com.bytedance.ies.bullet.service.base.CacheType;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.monitor.task.LoaderTasksPerfMetric;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.lynx.tasm.TemplateData;
import java.util.Map;

/* loaded from: classes26.dex */
public class BulletContainerContext {
    public boolean LIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public CacheType LJ;
    public C1547000qFb LJFF;
    public String LJI;
    public Map<String, ? extends Object> LJII;
    public Map<String, ? extends Object> LJIIIIZZ;
    public TemplateData LJIIIZ;
    public Object LJIIJ;
    public IBulletViewProvider.IBulletTitleBarProvider LJIIJJI;
    public IViewService LJIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public C1527330pjs LJIIZILJ;
    public Boolean LIZIZ = Boolean.FALSE;
    public final LoaderTasksPerfMetric LJIILIIL = new LoaderTasksPerfMetric();
    public String LJIILLIIL = "cancel";

    public final CacheType getCacheType() {
        return this.LJ;
    }

    public final Map<String, Object> getGlobalProps() {
        return this.LJII;
    }

    public final boolean isPreCreate() {
        return this.LIZJ;
    }

    public final Boolean isPreload() {
        return this.LIZIZ;
    }

    public final void setCacheType(CacheType cacheType) {
        this.LJ = cacheType;
    }

    public final void setGlobalProps(Map<String, ? extends Object> map) {
        this.LJII = map;
    }

    public final void setPreCreate(boolean z) {
        this.LIZJ = z;
    }

    public final void setPreload(Boolean bool) {
        this.LIZIZ = bool;
    }
}
