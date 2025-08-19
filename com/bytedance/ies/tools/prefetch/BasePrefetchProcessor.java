package com.bytedance.ies.tools.prefetch;

import X.C02LB;
import X.C02N3;
import X.InterfaceC1161400gDf;
import java.util.Collection;
import java.util.List;
import java.util.SortedMap;

/* loaded from: classes19.dex */
public abstract class BasePrefetchProcessor implements IPrefetchProcessor {
    public final String business;
    public final C02LB configManager;
    public boolean enabled = true;
    public final InterfaceC1161400gDf handler;

    public String getBusiness() {
        return this.business;
    }

    public C02LB getConfigManager() {
        return this.configManager;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public InterfaceC1161400gDf getHandler() {
        return this.handler;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public IPrefetchMethodStub createMethodStub(IPrefetchResultListener iPrefetchResultListener) {
        return new PrefetchMethodStub(this, iPrefetchResultListener);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void updateConfig(IConfigProvider iConfigProvider) {
        getConfigManager().updateConfig(iConfigProvider);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public List<PrefetchProcess> getCacheByScheme(String str) {
        if (this.enabled) {
            return getHandler().getCacheByScheme(str);
        }
        return null;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetch(String str) {
        if (this.enabled) {
            getHandler().prefetch(str);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public PrefetchProcess getIgnoreCache(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        return getHandler().LIZJ(prefetchRequest);
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetchWithOccasion(String str, SortedMap<String, String> sortedMap) {
        if (this.enabled) {
            getHandler().prefetchWithOccasion(str, sortedMap);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetchWithScheme(String str, SortedMap<String, String> sortedMap) {
        if (this.enabled) {
            getHandler().prefetchWithScheme(str, sortedMap);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetchWithVariables(String str, SortedMap<String, ? extends Object> sortedMap) {
        if (this.enabled) {
            getHandler().prefetchWithVariables(str, sortedMap);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public PrefetchProcess get(PrefetchRequest prefetchRequest, ProcessListener processListener) {
        if (this.enabled) {
            return getHandler().LIZIZ(prefetchRequest);
        }
        return getHandler().LIZJ(prefetchRequest);
    }

    public BasePrefetchProcessor(String str, InterfaceC1161400gDf interfaceC1161400gDf, C02LB c02lb) {
        this.business = str;
        this.handler = interfaceC1161400gDf;
        this.configManager = c02lb;
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetchWithOccasionAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
        if (this.enabled) {
            getHandler().prefetchWithOccasionAndConfig(str, sortedMap, collection);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetchWithSchemeAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
        if (this.enabled) {
            getHandler().prefetchWithSchemeAndConfig(str, sortedMap, collection);
        }
    }

    @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
    public void prefetchWithVariablesAndConfig(String str, SortedMap<String, ? extends Object> sortedMap, Collection<C02N3> collection) {
        if (this.enabled) {
            getHandler().prefetchWithVariablesAndConfig(str, sortedMap, collection);
        }
    }
}
