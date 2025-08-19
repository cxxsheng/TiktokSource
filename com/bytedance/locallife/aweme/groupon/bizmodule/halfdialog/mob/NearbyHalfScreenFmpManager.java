package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob;

import X.C1001480c3j;
import X.C972830bJW;
import X.C989900bl3;
import X.C998300byb;
import X.C998380byj;
import android.net.Uri;
import bytekn.foundation.logger.Log;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.bubble.GrouponBsrSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.HalfStayDurationMob;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.subpage.NearbyOpenSubPageHandler;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbyHalfScreenFmpManager {
    public static final C972830bJW<NearbyHalfScreenFmpManager> LJIIJ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(63));
    public final NearbyPageType LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public StartState LJII;
    public C1001480c3j LJIIIIZZ;
    public final Lazy LJIIIZ;

    public final void LJI() {
        if (this.LIZ != NearbyPageType.TAB_GROUP_BUY) {
            return;
        }
        Log.INSTANCE.d("NearbyHalfScreenFmpManager", "reset:");
        C1001480c3j c1001480c3j = this.LJIIIIZZ;
        if (c1001480c3j != null) {
            c1001480c3j.LIZ();
        }
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
    }

    public final void LIZ() {
        NearbyHalfScreenStruct halfScreen;
        NearbyPageType nearbyPageType = this.LIZ;
        if (nearbyPageType != NearbyPageType.TAB_GROUP_BUY) {
            return;
        }
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(nearbyPageType);
        if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
            LJII();
            this.LJ = halfScreen.getContentUrl();
            String enterFrom = halfScreen.getEnterFrom();
            String str = "";
            if (enterFrom == null) {
                enterFrom = "";
            }
            this.LJFF = enterFrom;
            String enterMethod = halfScreen.getEnterMethod();
            if (enterMethod != null) {
                str = enterMethod;
            }
            this.LJI = str;
        }
        NearbyOpenSubPageHandler nearbyOpenSubPageHandlerLJIIJ = C989900bl3.LJIIJ(this.LIZ);
        if (nearbyOpenSubPageHandlerLJIIJ != null) {
            LJII();
            this.LJ = nearbyOpenSubPageHandlerLJIIJ.LIZLLL();
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateHalfContainer:");
        sb.append(this.LIZJ);
        log.d("NearbyHalfScreenFmpManager", StringBuilderCache.release(sb));
    }

    public final void LJII() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZIZ <= 0) {
            this.LJII = StartState.OTHER;
            this.LIZIZ = jCurrentTimeMillis;
            HalfStayDurationMob halfStayDurationMob = (HalfStayDurationMob) this.LJIIIZ.getValue();
            if (halfStayDurationMob != null) {
                StartState enterState = this.LJII;
                String enterFrom = this.LJFF;
                String enterMethod = this.LJI;
                Intrinsics.checkNotNullParameter(enterState, "enterState");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
                if (halfStayDurationMob.LIZIZ <= 0) {
                    halfStayDurationMob.LIZIZ = jCurrentTimeMillis;
                    halfStayDurationMob.LIZLLL = enterState;
                }
            }
        }
        if (this.LIZLLL <= 0) {
            this.LIZJ = jCurrentTimeMillis;
        }
        NearbyPageType pageType = this.LIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C998300byb.b = pageType;
    }

    public NearbyHalfScreenFmpManager(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LJFF = "";
        this.LJI = "";
        this.LJII = StartState.ON_CREATE;
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 72));
    }

    public final void LJFF(NearbyHalfType halfType) {
        Intrinsics.checkNotNullParameter(halfType, "halfType");
        NearbyPageType nearbyPageType = this.LIZ;
        NearbyPageType nearbyPageType2 = NearbyPageType.TAB_GROUP_BUY;
        if (nearbyPageType != nearbyPageType2) {
            return;
        }
        if (this.LIZIZ > 0 && this.LIZJ > 0) {
            this.LIZLLL = System.currentTimeMillis();
        }
        HalfStayDurationMob halfStayDurationMob = (HalfStayDurationMob) this.LJIIIZ.getValue();
        if (halfStayDurationMob != null) {
            long j = this.LIZLLL;
            if (halfStayDurationMob.LIZ == nearbyPageType2) {
                if (halfStayDurationMob.LIZIZ > 0) {
                    halfStayDurationMob.LIZJ = j;
                }
                halfStayDurationMob.LJII = halfType;
            }
        }
        C972830bJW<NearbySubPageMobHelper> c972830bJW = NearbySubPageMobHelper.LIZLLL;
        NearbySubPageMobHelper nearbySubPageMobHelperLIZ = C998380byj.LIZ(this.LIZ);
        if (nearbySubPageMobHelperLIZ != null) {
            nearbySubPageMobHelperLIZ.LIZIZ(null, null, true);
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("url:");
        sb.append(this.LJ);
        log.d("NearbyHalfScreenFmpManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onHalfContainerCreated:");
        sb2.append(this.LIZLLL);
        sb2.append(" halfType: ");
        sb2.append(halfType);
        log.d("NearbyHalfScreenFmpManager", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0c3m] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState r10) {
        /*
            r9 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = r9.LIZ
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            if (r1 != r0) goto Lae
            long r1 = r9.LIZJ
            r7 = 0
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 > 0) goto Lae
            long r1 = r9.LIZLLL
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 > 0) goto Lae
            long r3 = java.lang.System.currentTimeMillis()
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState r1 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState.ON_PRE_JUMP
            if (r10 == r1) goto L37
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState r0 = r9.LJII
            if (r0 == r1) goto L8c
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState.ON_CREATE
            if (r10 == r0) goto L37
            long r1 = r9.LIZIZ
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L37
            long r5 = r3 - r1
            r1 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 <= 0) goto L8c
        L37:
            r9.LJII = r10
            r9.LIZIZ = r3
            X.0c3j r0 = r9.LJIIIIZZ
            if (r0 == 0) goto L42
            r0.LIZ()
        L42:
            X.0c3j r2 = new X.0c3j
            X.0c3m r0 = new X.0c3m
            r0.<init>()
            r2.<init>(r0)
            r9.LJIIIIZZ = r2
            monitor-enter(r2)
            r0 = 0
            r2.b = r0     // Catch: java.lang.Throwable -> L6d
            X.0c3l r0 = r2.d     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L59
            r0.onStart()     // Catch: java.lang.Throwable -> L6d
        L59:
            long r5 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Throwable -> L6d
            r0 = 20000(0x4e20, double:9.8813E-320)
            long r5 = r5 + r0
            r2.a = r5     // Catch: java.lang.Throwable -> L6d
            com.bytedance.common.utility.collection.WeakHandler r1 = r2.c     // Catch: java.lang.Throwable -> L6d
            r0 = 1
            android.os.Message r0 = r1.obtainMessage(r0)     // Catch: java.lang.Throwable -> L6d
            r1.sendMessage(r0)     // Catch: java.lang.Throwable -> L6d
            goto L70
        L6d:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        L70:
            monitor-exit(r2)
            kotlin.Lazy r0 = r9.LJIIIZ
            java.lang.Object r6 = r0.getValue()
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.HalfStayDurationMob r6 = (com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.HalfStayDurationMob) r6
            if (r6 == 0) goto L8c
            com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState r5 = r9.LJII
            java.lang.String r0 = "enterState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            long r1 = r6.LIZIZ
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 > 0) goto L8c
            r6.LIZIZ = r3
            r6.LIZLLL = r5
        L8c:
            bytekn.foundation.logger.Log r4 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.String r3 = "NearbyHalfScreenFmpManager"
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onFmpStart:"
            r2.append(r0)
            r2.append(r10)
            java.lang.String r0 = ",updateStartTime:"
            r2.append(r0)
            long r0 = r9.LIZIZ
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            r4.d(r3, r0)
            return
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager.LIZLLL(com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.StartState):void");
    }

    public static void LJ(NearbyHalfScreenFmpManager nearbyHalfScreenFmpManager, final NearbyHalfType halfType) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(halfType, "halfType");
        final HalfStayDurationMob halfStayDurationMob = (HalfStayDurationMob) nearbyHalfScreenFmpManager.LJIIIZ.getValue();
        if (halfStayDurationMob != null && halfStayDurationMob.LIZ == NearbyPageType.TAB_GROUP_BUY && halfType == halfStayDurationMob.LJII && !halfStayDurationMob.LJIILJJIL) {
            halfStayDurationMob.LJIILJJIL = true;
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c3i
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("half_type", halfType.getValue());
                    C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
                    eventMapBuilderNewBuilder.appendParam("cache_mode", C973550bKg.LIZ(halfStayDurationMob.LJIILIIL, halfStayDurationMob.LJIIL));
                    eventMapBuilderNewBuilder.appendParam("groupon_suspend_type", C973550bKg.LIZ(halfStayDurationMob.LJIILL, halfStayDurationMob.LJIILLIIL));
                    long j = jCurrentTimeMillis;
                    HalfStayDurationMob halfStayDurationMob2 = halfStayDurationMob;
                    long j2 = halfStayDurationMob2.LIZIZ;
                    Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, j2, "total_stay_duration", eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, halfStayDurationMob2.LJI, "content_stay_duration", eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, halfStayDurationMob2.LIZJ, "container_start_duration", eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, halfStayDurationMob2.LJIIIIZZ, "diamond_render_gap", eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, halfStayDurationMob2.LJIIIZ, "diamond_fmp_gap", eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, halfStayDurationMob2.LJIIJ, "fulllink_fmp_gap", eventMapBuilderNewBuilder);
                    C1001490c3k.LIZ(j, halfStayDurationMob2.LJIIJJI, "feed_render_gap", eventMapBuilderNewBuilder);
                    eventMapBuilderNewBuilder.appendParam("enter_type", halfStayDurationMob2.LIZLLL.getState());
                    String str = halfStayDurationMob2.LJ;
                    if (str != null) {
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                    }
                    String str2 = halfStayDurationMob2.LJFF;
                    if (str2 != null) {
                        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
                    }
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNull(mapBuilder);
                    C1002310c54.LIZJ("nearby_half_stay_info", mapBuilder);
                    halfStayDurationMob.LIZIZ = 0L;
                }
            });
        }
    }

    public final void LIZIZ(final int i, long j) {
        String str;
        final long jCurrentTimeMillis;
        final String strRelease;
        boolean z;
        if (this.LIZ == NearbyPageType.TAB_GROUP_BUY && (str = this.LJ) != null && str.length() != 0) {
            long j2 = this.LIZIZ;
            if (j2 > 0) {
                long j3 = this.LIZLLL;
                if (j3 > 0) {
                    long j4 = this.LIZJ;
                    if (j4 > 0) {
                        if (j > j2 && j > j3 && j > j4) {
                            jCurrentTimeMillis = j;
                        } else {
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        Log log = Log.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onFmpEnd:");
                        sb.append(j);
                        log.d("NearbyHalfScreenFmpManager", StringBuilderCache.release(sb));
                        Uri uri = Uri.parse(this.LJ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(uri.getScheme());
                        sb2.append("://");
                        sb2.append(uri.getHost());
                        sb2.append(uri.getPath());
                        String strRelease2 = StringBuilderCache.release(sb2);
                        if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "lynxview", false, 2, (Object) null)) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(uri.getQueryParameter("channel"));
                            sb3.append('#');
                            sb3.append(uri.getQueryParameter("bundle"));
                            strRelease = StringBuilderCache.release(sb3);
                        } else if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "webview", false, 2, (Object) null)) {
                            Uri uri2 = Uri.parse(uri.getQueryParameter("url"));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append(uri2.getScheme());
                            sb4.append("://");
                            sb4.append(uri2.getHost());
                            sb4.append(uri2.getPath());
                            sb4.append("#half-webview");
                            strRelease = StringBuilderCache.release(sb4);
                        } else {
                            strRelease = strRelease2;
                        }
                        final String queryParameter = this.LJFF;
                        if (queryParameter.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "//poi/goodsdetail", false, 2, (Object) null)) {
                                queryParameter = uri.getQueryParameter("detail_enter_page");
                            } else {
                                queryParameter = uri.getQueryParameter("enter_from");
                            }
                        }
                        String queryParameter2 = this.LJI;
                        if (queryParameter2.length() == 0) {
                            if (StringsKt__StringsKt.contains$default((CharSequence) strRelease2, (CharSequence) "//poi/goodsdetail", false, 2, (Object) null)) {
                                queryParameter2 = uri.getQueryParameter("detail_enter_method");
                            } else {
                                queryParameter2 = uri.getQueryParameter("enter_method");
                            }
                        }
                        HalfStayDurationMob halfStayDurationMob = (HalfStayDurationMob) this.LJIIIZ.getValue();
                        if (halfStayDurationMob != null) {
                            halfStayDurationMob.LJ = queryParameter;
                            halfStayDurationMob.LJFF = queryParameter2;
                            halfStayDurationMob.LJI = jCurrentTimeMillis;
                        }
                        final String str2 = queryParameter2;
                        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0c3h
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String strLIZ;
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("page_name", strRelease);
                                long j5 = jCurrentTimeMillis;
                                NearbyHalfScreenFmpManager nearbyHalfScreenFmpManager = this;
                                int i2 = i;
                                String str3 = queryParameter;
                                String str4 = str2;
                                long j6 = nearbyHalfScreenFmpManager.LIZIZ;
                                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                                C1001490c3k.LIZ(j5, j6, "total_duration", eventMapBuilderNewBuilder);
                                C1001490c3k.LIZ(nearbyHalfScreenFmpManager.LIZJ, nearbyHalfScreenFmpManager.LIZIZ, "container_duration", eventMapBuilderNewBuilder);
                                C1001490c3k.LIZ(nearbyHalfScreenFmpManager.LIZLLL, nearbyHalfScreenFmpManager.LIZJ, "half_screen_duration", eventMapBuilderNewBuilder);
                                C1001490c3k.LIZ(j5, nearbyHalfScreenFmpManager.LIZLLL, "content_duration", eventMapBuilderNewBuilder);
                                eventMapBuilderNewBuilder.appendParam("enter_type", nearbyHalfScreenFmpManager.LJII.getState());
                                eventMapBuilderNewBuilder.appendParam("lynx_actual_fmp", i2);
                                if (str3 != null) {
                                    eventMapBuilderNewBuilder.appendParam("enter_from", str3);
                                }
                                if (str4 != null) {
                                    eventMapBuilderNewBuilder.appendParam("enter_method", str4);
                                }
                                C972830bJW<GrouponBsrSessionManager> c972830bJW = GrouponBsrSessionManager.LIZIZ;
                                GrouponBsrSessionManager grouponBsrSessionManagerLIZ = C975710bOA.LIZ(this.LIZ);
                                if (grouponBsrSessionManagerLIZ == null || (strLIZ = grouponBsrSessionManagerLIZ.LIZ(false)) == null) {
                                    strLIZ = "";
                                }
                                eventMapBuilderNewBuilder.appendParam("groupon_bsr_session_id", strLIZ);
                                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                                Log log2 = Log.INSTANCE;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("onFmpEnd:");
                                sb5.append(mapBuilder);
                                log2.d("NearbyHalfScreenFmpManager", StringBuilderCache.release(sb5));
                                Intrinsics.checkNotNull(mapBuilder);
                                C1002310c54.LIZJ("nearby_half_screen_fmp", mapBuilder);
                                this.LJI();
                            }
                        });
                    }
                }
            }
        }
    }
}
