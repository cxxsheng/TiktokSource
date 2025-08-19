package com.bytedance.ies.tools.prefetch;

import X.C02LB;
import X.C02N3;
import X.C02N7;
import X.C02N9;
import X.InterfaceC1161400gDf;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.SortedMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PrefetchProcessor extends BasePrefetchProcessor {
    public static final Companion Companion = new Companion();
    public static PrefetchProcessor defaultInstance;

    /* loaded from: classes19.dex */
    public static final class Companion implements IPrefetchProcessor {
        public final EnvConfigurator initDefault() {
            return new EnvConfigurator("default_business");
        }

        public final EnvConfigurator initWith(String str) {
            return new EnvConfigurator(str);
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetch(String str) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetch(str);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void updateConfig(IConfigProvider iConfigProvider) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.updateConfig(iConfigProvider);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public IPrefetchMethodStub createMethodStub(IPrefetchResultListener iPrefetchResultListener) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor == null) {
                Intrinsics.throwNpe();
            }
            return prefetchProcessor.createMethodStub(iPrefetchResultListener);
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public List<PrefetchProcess> getCacheByScheme(String str) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                return prefetchProcessor.getCacheByScheme(str);
            }
            return null;
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetchWithOccasion(String str, SortedMap<String, String> sortedMap) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetchWithOccasion(str, sortedMap);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetchWithScheme(String str, SortedMap<String, String> sortedMap) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetchWithScheme(str, sortedMap);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetchWithVariables(String str, SortedMap<String, ? extends Object> sortedMap) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetchWithVariables(str, sortedMap);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public PrefetchProcess get(PrefetchRequest prefetchRequest, ProcessListener processListener) {
            PrefetchProcess prefetchProcess;
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcess = prefetchProcessor.get(prefetchRequest, processListener);
                if (prefetchProcess == null) {
                }
                return prefetchProcess;
            }
            prefetchProcess = null;
            Intrinsics.throwNpe();
            return prefetchProcess;
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public PrefetchProcess getIgnoreCache(PrefetchRequest prefetchRequest, ProcessListener processListener) {
            PrefetchProcess prefetchProcess;
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcess = prefetchProcessor.get(prefetchRequest, processListener);
                if (prefetchProcess == null) {
                }
                return prefetchProcess;
            }
            prefetchProcess = null;
            Intrinsics.throwNpe();
            return prefetchProcess;
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetchWithOccasionAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetchWithOccasionAndConfig(str, sortedMap, collection);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetchWithSchemeAndConfig(String str, SortedMap<String, String> sortedMap, Collection<C02N3> collection) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetchWithSchemeAndConfig(str, sortedMap, collection);
            }
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchProcessor
        public void prefetchWithVariablesAndConfig(String str, SortedMap<String, ? extends Object> sortedMap, Collection<C02N3> collection) {
            PrefetchProcessor prefetchProcessor = PrefetchProcessor.defaultInstance;
            if (prefetchProcessor != null) {
                prefetchProcessor.prefetchWithVariablesAndConfig(str, sortedMap, collection);
            }
        }
    }

    public final void clearCache() {
        Set<String> setKeySet;
        InterfaceC1161400gDf handler = getHandler();
        C02N9 c02n9 = null;
        if (!(handler instanceof PrefetchHandler)) {
            handler = null;
        }
        PrefetchHandler prefetchHandler = (PrefetchHandler) handler;
        if (prefetchHandler != null) {
            C02N9 c02n92 = prefetchHandler.LIZ;
            if (c02n92 instanceof ProcessManager) {
                c02n9 = c02n92;
            }
            ProcessManager processManager = (ProcessManager) c02n9;
            if (processManager != null) {
                C02N7<String, PrefetchProcess> c02n7 = processManager.LIZ;
                synchronized (c02n7) {
                    setKeySet = c02n7.LIZ.keySet();
                    Intrinsics.checkExpressionValueIsNotNull(setKeySet, "map.keys");
                }
                Iterator<T> it = setKeySet.iterator();
                while (it.hasNext()) {
                    c02n7.LIZIZ(it.next());
                }
                ILocalStorage iLocalStorage = processManager.LIZJ;
                if (iLocalStorage != null) {
                    iLocalStorage.removeAll();
                }
            }
        }
    }

    public static final class EnvConfigurator extends BaseEnvConfigurator<PrefetchProcessor> {
        public EnvConfigurator(String str) {
            super(str);
        }

        @Override // com.bytedance.ies.tools.prefetch.BaseEnvConfigurator
        public PrefetchProcessor create(String str, InterfaceC1161400gDf interfaceC1161400gDf, C02LB c02lb) {
            PrefetchProcessor prefetchProcessor = new PrefetchProcessor(str, interfaceC1161400gDf, c02lb);
            if (Intrinsics.areEqual(prefetchProcessor.getBusiness(), "default_business")) {
                PrefetchProcessor.defaultInstance = prefetchProcessor;
            }
            return prefetchProcessor;
        }
    }

    public PrefetchProcessor(String str, InterfaceC1161400gDf interfaceC1161400gDf, C02LB c02lb) {
        super(str, interfaceC1161400gDf, c02lb);
    }
}
