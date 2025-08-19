package com.ss.android.ugc.aweme.lego.experiment;

import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

@ABKey("lego_resource_extra_thread_dynamic_config")
/* loaded from: classes21.dex */
public final class ResourceExtraThreadDynamicConfig {
    public static final ResourceExtraThreadDynamicConfig INSTANCE = new ResourceExtraThreadDynamicConfig();

    @Group(isDefault = true, value = "默认值")
    public static final ThreadDynamicConfig DEFAULT = new ThreadDynamicConfig();

    /* JADX WARN: Removed duplicated region for block: B:39:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0041 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadConfig> config$lego_release() {
        /*
            r18 = this;
            java.lang.String r4 = "java/lang/Exception"
            java.lang.String r3 = "config$lego_release"
            java.lang.String r2 = "c.s.a.u.aw.leg1.ex.res38"
            java.lang.String r1 = "1"
            com.bytedance.ies.abmock.ABManager r5 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Exception -> L1f
            r6 = 1
            java.lang.String r7 = "lego_resource_extra_thread_dynamic_config"
            r8 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<com.ss.android.ugc.aweme.lego.experiment.ThreadDynamicConfig> r9 = com.ss.android.ugc.aweme.lego.experiment.ThreadDynamicConfig.class
            com.ss.android.ugc.aweme.lego.experiment.ThreadDynamicConfig r10 = com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadDynamicConfig.DEFAULT     // Catch: java.lang.Exception -> L1f
            java.lang.Object r0 = r5.getValueSafely(r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L1f
            com.ss.android.ugc.aweme.lego.experiment.ThreadDynamicConfig r0 = (com.ss.android.ugc.aweme.lego.experiment.ThreadDynamicConfig) r0     // Catch: java.lang.Exception -> L1f
            if (r0 == 0) goto L25
            r10 = r0
            goto L25
        L1f:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r1)
            com.ss.android.ugc.aweme.lego.experiment.ThreadDynamicConfig r10 = com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadDynamicConfig.DEFAULT
        L25:
            java.util.List r0 = r10.getThreads()
            r17 = 0
            if (r0 == 0) goto Lbc
            com.google.gson.Gson r7 = new com.google.gson.Gson
            r7.<init>()
        L32:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.List r0 = r10.getThreads()
            if (r0 == 0) goto Lc0
            java.util.Iterator r11 = r0.iterator()
        L41:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lc0
            java.lang.Object r12 = r11.next()
            java.lang.String r12 = (java.lang.String) r12
            java.lang.String r0 = "|"
            java.lang.String[] r13 = new java.lang.String[]{r0}
            r14 = 0
            r16 = 6
            r15 = r14
            java.util.List r8 = kotlin.text.StringsKt.split$default(r12, r13, r14, r15, r16, r17)
            int r5 = r8.size()
            r0 = 2
            if (r5 != r0) goto L41
            r9 = 0
            java.lang.Object r0 = r8.get(r14)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L41
            X.02EM r10 = X.C02EM.LJ
            java.lang.StringBuilder r5 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "nbw_r_"
            r5.append(r0)
            java.lang.Object r0 = r8.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            r5.append(r0)
            r0 = 95
            r5.append(r0)
            r9 = 1
            java.lang.Object r0 = r8.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            r5.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r5)
            com.google.gson.JsonElement r5 = r10.LJ(r0)
            boolean r0 = r5 instanceof com.google.gson.JsonElement
            if (r0 == 0) goto L41
            if (r7 == 0) goto Lab
            java.lang.Class<com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadConfig> r0 = com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadConfig.class
            java.lang.Object r5 = r7.fromJson(r5, r0)     // Catch: java.lang.Exception -> La7
            com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadConfig r5 = (com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadConfig) r5     // Catch: java.lang.Exception -> La7
            goto Lad
        La7:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r4, r1)
        Lab:
            r5 = r17
        Lad:
            if (r5 == 0) goto L41
            java.lang.Object r0 = r8.get(r9)
            java.lang.String r0 = (java.lang.String) r0
            r5.setName(r0)
            r6.add(r5)
            goto L41
        Lbc:
            r7 = r17
            goto L32
        Lc0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.experiment.ResourceExtraThreadDynamicConfig.config$lego_release():java.util.List");
    }

    public final void update() {
        ArrayList arrayList = new ArrayList();
        for (ResourceExtraThreadConfig resourceExtraThreadConfig : config$lego_release()) {
            String name = resourceExtraThreadConfig.getName();
            if (name != null) {
                arrayList.add(name);
                Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(name);
                sb.append("_cpu_info");
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(StringBuilderCache.release(sb), resourceExtraThreadConfig.getCpuInfo());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(name);
                sb2.append("_cpu_info_after");
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong(StringBuilderCache.release(sb2), resourceExtraThreadConfig.getCpuInfoAfter());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(name);
                sb3.append("_session_start");
                kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeBoolean(StringBuilderCache.release(sb3), resourceExtraThreadConfig.getSessionStart());
                ResourceExtraThreadDynamicConfig resourceExtraThreadDynamicConfig = INSTANCE;
                Intrinsics.checkNotNull(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo);
                resourceExtraThreadDynamicConfig.updateSessionStrategy(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, name, resourceExtraThreadConfig.getSessionStrategy());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_lego_experiment", 1).storeStringArray("thread_schedule_config_threads", (String[]) arrayList.toArray(new String[0]));
    }

    private final void updateSessionStrategy(Keva keva, String str, SessionStrategy sessionStrategy) {
        if (sessionStrategy != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_session_strategy");
            keva.storeInt(StringBuilderCache.release(sb), 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_session_strategy_type");
            keva.storeInt(StringBuilderCache.release(sb2), sessionStrategy.getType());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("_session_strategy_items");
            keva.storeStringArray(StringBuilderCache.release(sb3), sessionStrategy.joinToStringArray());
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("_session_strategy");
        keva.storeInt(StringBuilderCache.release(sb4), 0);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("_session_strategy_type");
        keva.storeInt(StringBuilderCache.release(sb5), 0);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("_session_strategy_items");
        keva.storeStringArray(StringBuilderCache.release(sb6), new String[0]);
    }
}
