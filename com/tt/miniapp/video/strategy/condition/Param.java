package com.tt.miniapp.video.strategy.condition;

import com.tt.miniapp.video.feature.FeatureContext;
import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class Param {
    public Logger _logger;
    public final List<IFeatureSupplier<?>> customFeatures;
    public FeatureCollector featureCollector;
    public final FeatureContext featureContext;
    public final Map<String, IFeatureSupplier<?>> featureMap;
    public final List<String> priorityConfig;

    public interface FeatureCollector {
        void collect(String str, List<String> list);
    }

    public interface Logger {
        void log(String str);
    }

    public final Logger getLogger() {
        return this._logger;
    }

    public final void setFeatureCollector(FeatureCollector collector) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        this.featureCollector = collector;
    }

    public final void setLogger(Logger logger) {
        Intrinsics.checkNotNullParameter(logger, "logger");
        this._logger = logger;
    }

    public final int calculatePriority(List<String> keys) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(keys, "keys");
        Iterator<T> it = keys.iterator();
        int i = 0;
        while (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(this.priorityConfig.indexOf(it.next()));
            if (numValueOf.intValue() != -1) {
                iIntValue = numValueOf.intValue() + 1;
            } else {
                iIntValue = 0;
            }
            i += iIntValue;
        }
        return i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r2 != 0) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040 A[PHI: r1
      0x0040: PHI (r1v3 java.lang.Object) = (r1v2 java.lang.Object), (r1v7 java.lang.Object) binds: [B:14:0x003e, B:10:0x002c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.tt.miniapp.video.strategy.condition.Param$FeatureCollector] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List, java.util.List<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<java.lang.String> get(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.List<com.tt.miniapp.video.feature.supplier.IFeatureSupplier<?>> r0 = r5.customFeatures
            r4 = 0
            if (r0 == 0) goto L2e
            java.util.Iterator r3 = r0.iterator()
            r1 = r4
        Lf:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L2c
            java.lang.Object r2 = r3.next()
            com.tt.miniapp.video.feature.supplier.IFeatureSupplier r2 = (com.tt.miniapp.video.feature.supplier.IFeatureSupplier) r2
            java.lang.String r0 = r2.getKey()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto Lf
            com.tt.miniapp.video.feature.FeatureContext r0 = r5.featureContext
            java.lang.Object r1 = r2.get(r0)
            goto Lf
        L2c:
            if (r1 != 0) goto L40
        L2e:
            java.util.Map<java.lang.String, com.tt.miniapp.video.feature.supplier.IFeatureSupplier<?>> r0 = r5.featureMap
            java.lang.Object r1 = r0.get(r6)
            com.tt.miniapp.video.feature.supplier.IFeatureSupplier r1 = (com.tt.miniapp.video.feature.supplier.IFeatureSupplier) r1
            if (r1 == 0) goto L79
            com.tt.miniapp.video.feature.FeatureContext r0 = r5.featureContext
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L79
        L40:
            boolean r0 = r1 instanceof java.util.List
            if (r0 == 0) goto L67
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L55:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L71
            java.lang.Object r0 = r1.next()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r2.add(r0)
            goto L55
        L67:
            java.lang.String r0 = r1.toString()
            java.util.List r2 = kotlin.collections.CollectionsKt.listOf(r0)
            if (r2 == 0) goto L79
        L71:
            com.tt.miniapp.video.strategy.condition.Param$FeatureCollector r0 = r5.featureCollector
            if (r0 == 0) goto L78
            r0.collect(r6, r2)
        L78:
            return r2
        L79:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.strategy.condition.Param.get(java.lang.String):java.util.List");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Param(Map<String, ? extends IFeatureSupplier<?>> featureMap, List<? extends IFeatureSupplier<?>> list, FeatureContext featureContext, List<String> priorityConfig) {
        Intrinsics.checkNotNullParameter(featureMap, "featureMap");
        Intrinsics.checkNotNullParameter(featureContext, "featureContext");
        Intrinsics.checkNotNullParameter(priorityConfig, "priorityConfig");
        this.featureMap = featureMap;
        this.customFeatures = list;
        this.featureContext = featureContext;
        this.priorityConfig = priorityConfig;
    }
}
