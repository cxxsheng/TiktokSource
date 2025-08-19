package com.ss.android.ugc.aweme.xiaoyi;

import X.C0LTI;
import X.C13EX;
import X.C13EY;
import X.C20030713Iw;
import X.InterfaceC463880I0x;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.xiaoyi.report.DonationReportHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes36.dex */
public final class DonationCenterImpl implements CoroutineScope {
    public static final DonationCenterImpl a = new DonationCenterImpl();
    public static final CoroutineDispatcher b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault();
    public static final CompletableJob c = JobKt__JobKt.Job$default((Job) null, 1, (Object) null);
    public static final DonationServiceImpl d = DonationServiceImpl.LIZ;
    public static final CopyOnWriteArrayList<C0LTI> e = new CopyOnWriteArrayList<>();
    public static Map<Integer, Float> f = new LinkedHashMap();
    public static Map<Integer, Float> g = new LinkedHashMap();
    public static Map<String, Integer> h = new LinkedHashMap();
    public static long i;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return b;
    }

    static {
        DonationProviderRegister donationProviderRegisterLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(DonationProviderRegister.class, false);
        if (serviceFromMap != null) {
            donationProviderRegisterLIZ = (DonationProviderRegister) serviceFromMap;
        } else {
            donationProviderRegisterLIZ = DonationProviderRegisterImpl.LIZ();
        }
        donationProviderRegisterLIZ.register();
    }

    public static void LJFF(C0LTI provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        CopyOnWriteArrayList<C0LTI> copyOnWriteArrayList = e;
        if (copyOnWriteArrayList.contains(provider)) {
            return;
        }
        copyOnWriteArrayList.add(provider);
    }

    public final void LIZLLL(final C20030713Iw cardShowParams) throws JSONException {
        Intrinsics.checkNotNullParameter(cardShowParams, "cardShowParams");
        if (DeepLinkServiceImpl.LIZ().enableFeedRequestCache()) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0IF0
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:25:0x00b7  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r17 = this;
                        com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl r0 = com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl.a
                        r0 = r17
                        X.13Iw r0 = r1
                        java.lang.String r6 = "tryCacheAweme"
                        java.lang.String r5 = "c.s.a.u.aw.xia.DonationCenterImpl"
                        java.lang.String r4 = "xiaoyi_donation"
                        java.lang.String r3 = "1"
                        java.lang.String r2 = "tryCacheAweme, videoId: "
                        java.lang.String r10 = r0.LIZJ
                        int r0 = r10.length()
                        r8 = 1
                        r12 = 0
                        if (r0 <= 0) goto Ld0
                        java.lang.String r0 = "-1"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
                        if (r0 != 0) goto Ld0
                        com.ss.android.ugc.aweme.DetailFeedService r9 = com.ss.android.ugc.aweme.DetailFeedServiceImpl.LIZ()     // Catch: java.lang.Throwable -> L3b
                        java.lang.String r11 = "sys_suggestion"
                        java.lang.String r13 = "0"
                        java.lang.String r15 = "1"
                        java.lang.String r16 = ""
                        r14 = r12
                        com.ss.android.ugc.aweme.feed.model.Aweme r7 = r9.queryAweme(r10, r11, r12, r13, r14, r15, r16)     // Catch: java.lang.Throwable -> L3b
                        kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L3b
                        goto L48
                    L3b:
                        r1 = move-exception
                        java.lang.String r0 = "java/lang/Throwable"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r5, r6, r0, r3)     // Catch: java.lang.Exception -> L84
                        java.lang.Object r7 = kotlin.ResultKt.createFailure(r1)     // Catch: java.lang.Exception -> L84
                        kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Exception -> L84
                    L48:
                        boolean r0 = kotlin.Result.m1872isFailureimpl(r7)     // Catch: java.lang.Exception -> L84
                        if (r0 == 0) goto L4f
                        r7 = 0
                    L4f:
                        com.ss.android.ugc.aweme.feed.model.Aweme r7 = (com.ss.android.ugc.aweme.feed.model.Aweme) r7     // Catch: java.lang.Exception -> L84
                        java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L84
                        r1.<init>(r2)     // Catch: java.lang.Exception -> L84
                        r1.append(r10)     // Catch: java.lang.Exception -> L84
                        java.lang.String r0 = ", aweme:"
                        r1.append(r0)     // Catch: java.lang.Exception -> L84
                        r1.append(r7)     // Catch: java.lang.Exception -> L84
                        java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L84
                        com.ss.android.agilelogger.ALog.i(r4, r0)     // Catch: java.lang.Exception -> L84
                        if (r7 == 0) goto L82
                        java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Exception -> L84
                        r1.<init>()     // Catch: java.lang.Exception -> L84
                        r1.add(r7)     // Catch: java.lang.Exception -> L84
                        com.ss.android.ugc.aweme.service.FeedCacheCenter r0 = com.ss.android.ugc.aweme.cache.FeedCacheCenterService.LIZIZ()     // Catch: java.lang.Exception -> L84
                        if (r0 == 0) goto L7b
                        r0.LJFF(r1)     // Catch: java.lang.Exception -> L84
                    L7b:
                        java.lang.String r0 = "tryCacheAweme success"
                        com.ss.android.agilelogger.ALog.i(r4, r0)     // Catch: java.lang.Exception -> L87
                        goto La5
                    L82:
                        r8 = 0
                        goto La5
                    L84:
                        r2 = move-exception
                        r8 = 0
                        goto L88
                    L87:
                        r2 = move-exception
                    L88:
                        java.lang.String r0 = "java/lang/Exception"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r5, r6, r0, r3)
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "tryCacheAweme error: "
                        r1.append(r0)
                        java.lang.String r0 = r2.getMessage()
                        r1.append(r0)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        com.ss.android.agilelogger.ALog.e(r4, r0)
                    La5:
                        java.lang.String r4 = "sys_suggestion_cache_event"
                        com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
                        java.lang.String r1 = "scene"
                        java.lang.String r0 = "xiaoyi_suggestion"
                        r2.appendParam(r1, r0)
                        if (r8 != 0) goto Lb9
                        java.lang.String r3 = "0"
                    Lb9:
                        java.lang.String r0 = "is_success"
                        r2.appendParam(r0, r3)
                        java.util.Map r5 = r2.builder()
                        java.lang.String r6 = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl"
                        java.lang.String r7 = "com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl"
                        java.lang.String r8 = "tryCacheAweme"
                        java.lang.String r9 = "(Lcom/ss/android/ugc/aweme/xiaoyi/CardShowParams;)V"
                        java.lang.String r10 = "0"
                        com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
                    Ld0:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0IF0.run():void");
                }
            });
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("group_id", cardShowParams.LIZJ);
        linkedHashMap.put("author_id", cardShowParams.LIZLLL);
        linkedHashMap.put("contribution_id", cardShowParams.LIZIZ);
        linkedHashMap.put("user_touch", "user_touch");
        linkedHashMap.put("donation_timing", cardShowParams.LJ);
        linkedHashMap.put("content_type", String.valueOf(cardShowParams.LIZ.getOrder()));
        DonationReportHelper.LIZJ("huawei_xiaoyi_suggestion_donation_show", linkedHashMap);
    }

    public final void LJ(InterfaceC463880I0x trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        long jCurrentTimeMillis = System.currentTimeMillis() - i;
        long j = 600000;
        long longValue = SettingsManager.getInstance().getLongValue("xiaiyi_donate_trigger_interval", 600000L);
        if (longValue != 0) {
            j = longValue;
        }
        if (jCurrentTimeMillis < j) {
            return;
        }
        i = System.currentTimeMillis();
        if (SettingsManager.getInstance().getBooleanValue("xiaoyi_donation_from_server_exp", false)) {
            DonationCenterForServer donationCenterForServer = DonationCenterForServer.LIZ;
            CopyOnWriteArrayList<C0LTI> donationProviders = e;
            DonationServiceImpl donationService = d;
            donationCenterForServer.getClass();
            Intrinsics.checkNotNullParameter(donationProviders, "donationProviders");
            Intrinsics.checkNotNullParameter(this, "scope");
            Intrinsics.checkNotNullParameter(donationService, "donationService");
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new DonationCenterForServer$onTriggerDonation$1(donationProviders, trigger, donationService, null), 3, null);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new DonationCenterImpl$onTriggerDonation$1(trigger, null), 3, null);
    }

    public final JSONArray LIZJ(FeatureType featureType) {
        C0LTI next;
        Intrinsics.checkNotNullParameter(featureType, "featureType");
        Lazy lazy = DonationInfoStore.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva kevaLIZ = DonationInfoStore.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(featureType.getTypeKey());
        sb.append("_count_date");
        long j = kevaLIZ.getLong(StringBuilderCache.release(sb), 0L);
        long jLIZJ = DonationInfoStore.LIZJ();
        if (j < jLIZJ) {
            Keva kevaLIZ2 = DonationInfoStore.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(featureType.getTypeKey());
            sb2.append("_count_date");
            kevaLIZ2.storeLong(StringBuilderCache.release(sb2), jLIZJ);
            Keva kevaLIZ3 = DonationInfoStore.LIZ();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(featureType.getTypeKey());
            sb3.append("_count");
            kevaLIZ3.storeInt(StringBuilderCache.release(sb3), 1);
        } else {
            long j2 = DonationInfoStore.LIZ().getLong("last_donation_time", 0L);
            Keva kevaLIZ4 = DonationInfoStore.LIZ();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(featureType.getTypeKey());
            sb4.append("_count");
            int i2 = kevaLIZ4.getInt(StringBuilderCache.release(sb4), 0);
            int i3 = ((int) ((jCurrentTimeMillis - j2) / 7200000)) + 1;
            if (i3 <= 0) {
                Keva kevaLIZ5 = DonationInfoStore.LIZ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(featureType.getTypeKey());
                sb5.append("_count");
                kevaLIZ5.storeInt(StringBuilderCache.release(sb5), i2 + 1);
            } else {
                Keva kevaLIZ6 = DonationInfoStore.LIZ();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(featureType.getTypeKey());
                sb6.append("_count");
                kevaLIZ6.storeInt(StringBuilderCache.release(sb6), Math.max(i3, i2));
            }
        }
        C13EY.LIZ.getClass();
        C13EX.LIZ().LIZ();
        Iterator<C0LTI> it = e.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZLLL() == featureType) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0LTI c0lti = next;
        if (c0lti == null) {
            return null;
        }
        return c0lti.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(java.util.concurrent.ConcurrentHashMap<X.C0LTI, java.lang.Boolean> r13, X.InterfaceC463880I0x r14, kotlinx.coroutines.CoroutineScope r15, kotlin.coroutines.Continuation<? super java.lang.Boolean> r16) {
        /*
            r12 = this;
            r3 = r16
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$1
            if (r0 == 0) goto L50
            r5 = r3
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$1 r5 = (com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$1) r5
            int r2 = r5.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L50
            int r2 = r2 - r1
            r5.label = r2
        L14:
            java.lang.Object r4 = r5.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r2 = 1
            if (r0 == 0) goto L2f
            if (r0 != r2) goto L56
            java.lang.Object r1 = r5.L$0
            kotlin.jvm.internal.Ref$BooleanRef r1 = (kotlin.jvm.internal.Ref.BooleanRef) r1
            kotlin.ResultKt.throwOnFailure(r4)
        L28:
            boolean r0 = r1.element
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            return r0
        L2f:
            kotlin.ResultKt.throwOnFailure(r4)
            kotlin.jvm.internal.Ref$BooleanRef r1 = new kotlin.jvm.internal.Ref$BooleanRef
            r1.<init>()
            r7 = 0
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$job$1 r9 = new com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$job$1
            r9.<init>(r14, r13, r1, r7)
            r10 = 3
            r6 = r15
            r8 = r7
            r11 = r7
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r6, r7, r8, r9, r10, r11)
            r5.L$0 = r1
            r5.label = r2
            java.lang.Object r0 = r0.join(r5)
            if (r0 != r3) goto L28
            return r3
        L50:
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$1 r5 = new com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$checkUpdate$1
            r5.<init>(r12, r3)
            goto L14
        L56:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl.LIZ(java.util.concurrent.ConcurrentHashMap, X.0I0x, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.InterfaceC463880I0x r18, boolean r19, java.util.Map<X.C0LTI, java.lang.Boolean> r20, kotlinx.coroutines.CoroutineScope r21, kotlin.coroutines.Continuation<? super java.util.List<X.C20030613Iv>> r22) {
        /*
            r17 = this;
            r3 = r22
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$1
            if (r0 == 0) goto L58
            r4 = r3
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$1 r4 = (com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L58
            int r2 = r2 - r1
            r4.label = r2
        L14:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r1 = 1
            if (r0 == 0) goto L2d
            if (r0 != r1) goto L60
            java.lang.Object r9 = r4.L$0
            com.ss.android.ugc.effectmanager.common.ConcurrentHashSet r9 = (com.ss.android.ugc.effectmanager.common.ConcurrentHashSet) r9
            kotlin.ResultKt.throwOnFailure(r3)
        L28:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r9)
            return r0
        L2d:
            kotlin.ResultKt.throwOnFailure(r3)
            com.ss.android.ugc.effectmanager.common.ConcurrentHashSet r9 = new com.ss.android.ugc.effectmanager.common.ConcurrentHashSet
            r9.<init>()
            r10 = 0
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$job$1 r5 = new com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$job$1
            r6 = r20
            r7 = r19
            r8 = r18
            r5.<init>(r6, r7, r8, r9, r10)
            r15 = 3
            r11 = r21
            r12 = r10
            r13 = r10
            r14 = r5
            r16 = r10
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
            r4.L$0 = r9
            r4.label = r1
            java.lang.Object r0 = r0.join(r4)
            if (r0 != r2) goto L28
            return r2
        L58:
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$1 r4 = new com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl$getSlices$1
            r0 = r17
            r4.<init>(r0, r3)
            goto L14
        L60:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xiaoyi.DonationCenterImpl.LIZIZ(X.0I0x, boolean, java.util.Map, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
