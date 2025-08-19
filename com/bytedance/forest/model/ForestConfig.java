package com.bytedance.forest.model;

import X.C1529550pnS;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes26.dex */
public final class ForestConfig {
    public NetWorker LIZ;
    public Function3<? super Integer, ? super String, ? super Map<String, ? extends Object>, Unit> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final String LJII;
    public GeckoConfig LJIIIIZZ;
    public final Map<String, GeckoConfig> LJIIIZ;

    @Deprecated(message = "prefixList is useless. Forest do not support global prefix injection anymore.")
    public ForestConfig() {
        throw null;
    }

    public final GeckoConfig getGeckoConfig() {
        return this.LJIIIIZZ;
    }

    public final String toString() {
        String str;
        Long lValueOf;
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{[host]=");
        sb.append(this.LJII);
        sb.append(",[region]=");
        GeckoConfig geckoConfig = this.LJIIIIZZ;
        String str3 = null;
        if (geckoConfig != null) {
            str = geckoConfig.LJI;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(',');
        sb.append("[appId]=");
        GeckoConfig geckoConfig2 = this.LJIIIIZZ;
        if (geckoConfig2 != null) {
            lValueOf = Long.valueOf(geckoConfig2.LIZLLL);
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(",[appVersion]=");
        GeckoConfig geckoConfig3 = this.LJIIIIZZ;
        if (geckoConfig3 != null) {
            str2 = geckoConfig3.LJ;
        } else {
            str2 = null;
        }
        sb.append(str2);
        sb.append(",[did]=");
        GeckoConfig geckoConfig4 = this.LJIIIIZZ;
        if (geckoConfig4 != null) {
            str3 = geckoConfig4.LJFF;
        }
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public final void setEnableCDNCache(boolean z) {
        this.LJI = z;
    }

    public final void setEnableMemoryCache(boolean z) {
        this.LJFF = z;
    }

    public final void setEnableNegotiation(boolean z) {
        this.LJ = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r5 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.forest.model.GeckoConfig LIZ(java.lang.String r15) {
        /*
            r14 = this;
            java.util.Map<java.lang.String, com.bytedance.forest.model.GeckoConfig> r1 = r14.LJIIIZ
            java.lang.String r4 = ""
            if (r15 == 0) goto L94
            r0 = r15
        L7:
            java.lang.Object r5 = r1.get(r0)
            com.bytedance.forest.model.GeckoConfig r5 = (com.bytedance.forest.model.GeckoConfig) r5
            if (r5 != 0) goto L2a
            com.bytedance.forest.utils.LoaderUtils r0 = com.bytedance.forest.utils.LoaderUtils.INSTANCE
            boolean r0 = r0.isNotNullOrEmpty(r15)
            r1 = 0
            if (r0 == 0) goto L2b
            com.bytedance.forest.model.GeckoConfig r0 = r14.LJIIIIZZ
            if (r0 == 0) goto L20
            java.lang.String r1 = r0.getAccessKey()
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r1)
            if (r0 == 0) goto L2b
            com.bytedance.forest.model.GeckoConfig r5 = r14.LJIIIIZZ
            if (r5 == 0) goto L97
        L2a:
            return r5
        L2b:
            X.0pq6 r0 = com.bytedance.forest.model.GeckoConfig.LJIIIZ
            if (r15 != 0) goto L30
            r15 = r4
        L30:
            r0.getClass()
            kotlin.Lazy r3 = com.bytedance.forest.model.GeckoConfig.LJIIIIZZ
            java.lang.Object r0 = r3.getValue()
            java.util.Map r0 = (java.util.Map) r0
            java.lang.Object r5 = r0.get(r15)
            com.bytedance.forest.model.GeckoConfig r5 = (com.bytedance.forest.model.GeckoConfig) r5
            if (r5 != 0) goto L2a
            com.bytedance.geckox.GeckoClientManager r0 = com.bytedance.geckox.GeckoClientManager.INSTANCE
            com.bytedance.geckox.GeckoClient r0 = r0.getGeckoClientFromRegister(r15)
            if (r0 == 0) goto L97
            com.bytedance.geckox.GeckoConfig r2 = r0.getConfig()
            com.bytedance.forest.model.GeckoConfig r5 = new com.bytedance.forest.model.GeckoConfig
            java.lang.String r0 = "configRegistry"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)
            java.lang.String r8 = r2.getAccessKey()
            if (r8 != 0) goto L5d
            r8 = r4
        L5d:
            java.io.File r1 = r2.getResRootDir()
            java.lang.String r0 = "configRegistry.resRootDir"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)
            java.lang.String r9 = r1.getAbsolutePath()
            if (r9 != 0) goto L6d
            r9 = r4
        L6d:
            r13 = 0
            long r6 = r2.getAppId()
            java.lang.String r10 = r2.getAppVersion()
            if (r10 != 0) goto L79
            r10 = r4
        L79:
            java.lang.String r11 = r2.getDeviceId()
            if (r11 != 0) goto L80
            r11 = r4
        L80:
            java.lang.String r12 = r2.getRegion()
            if (r12 != 0) goto L87
            r12 = r4
        L87:
            r5.<init>(r6, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r3.getValue()
            java.util.Map r0 = (java.util.Map) r0
            r0.put(r15, r5)
            return r5
        L94:
            r0 = r4
            goto L7
        L97:
            com.bytedance.forest.model.GeckoConfig r5 = r14.LJIIIIZZ
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.forest.model.ForestConfig.LIZ(java.lang.String):com.bytedance.forest.model.GeckoConfig");
    }

    public ForestConfig(String str, GeckoConfig geckoConfig, Map<String, GeckoConfig> map) {
        this.LJII = str;
        this.LJIIIIZZ = geckoConfig;
        this.LJIIIZ = map;
        NetWorker netWorker = C1529550pnS.LIZ;
        this.LIZ = C1529550pnS.LIZ;
        this.LIZJ = 10485760;
        this.LIZLLL = 4194304;
        this.LJ = false;
        this.LJFF = false;
        this.LJI = C1529550pnS.LIZIZ;
    }

    public /* synthetic */ ForestConfig(String str, GeckoConfig geckoConfig, Map map, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : geckoConfig, (i & 4) != 0 ? new LinkedHashMap() : map);
    }
}
