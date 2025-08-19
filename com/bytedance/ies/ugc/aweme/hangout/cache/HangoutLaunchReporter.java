package com.bytedance.ies.ugc.aweme.hangout.cache;

import X.C105Y;
import X.C1123020fDl;
import X.C14L6;
import X.C14L9;
import X.C14MK;
import X.C1BKR;
import X.C997103oM;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class HangoutLaunchReporter implements C14L9 {
    public static final C14L6 LJIJJLI = new C14L6();
    public static final HashMap<String, C14L9> LJIL = new HashMap<>();
    public static Long LJJ;
    public final String LIZ;
    public final long LIZIZ = SystemClock.elapsedRealtime();
    public int LIZJ = -1;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public int LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public final boolean LJIJJ;

    @Override // X.C14L9
    public final void LIZ() {
        if (this.LJIIJ > 0) {
            return;
        }
        this.LJIIJ = SystemClock.elapsedRealtime();
    }

    public final void LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish report ");
        sb.append(this.LIZ);
        C105Y.LIZ(this, StringBuilderCache.release(sb));
        LJIL.remove(this.LIZ);
    }

    public final void LJIIJJI() {
        try {
            try {
                LJIIJ();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.ca.han14", "r", "java/lang/Exception", ProfileManager.VERSION);
            }
        } finally {
            LJIIIZ();
        }
    }

    public final void LJIIJ() {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("cache_load_count", this.LJIIZILJ);
        eventMapBuilderNewBuilder.appendParam("cache_total_duration", LJIIIIZZ(this.LIZIZ, this.LJII, this.LJIILJJIL));
        eventMapBuilderNewBuilder.appendParam("cache_request_duration", LJIIIIZZ(this.LJI, this.LJII));
        eventMapBuilderNewBuilder.appendParam("cache_cover_duration", LJIIIIZZ(this.LJIILIIL, this.LJIILJJIL));
        eventMapBuilderNewBuilder.appendParam("net_total_duration", LJIIIIZZ(this.LIZIZ, this.LJIIIZ, this.LJIILLIIL));
        eventMapBuilderNewBuilder.appendParam("net_request_duration", LJIIIIZZ(this.LJIIIIZZ, this.LJIIIZ));
        eventMapBuilderNewBuilder.appendParam("user_perceptive_net_request_duration", LJIIIIZZ(this.LIZIZ, this.LJIIIZ));
        Long l = LJJ;
        if (l != null) {
            eventMapBuilderNewBuilder.appendParam("preload_earlier_duration", LJIIIIZZ(l.longValue(), this.LJIIIIZZ));
            LJJ = null;
        }
        eventMapBuilderNewBuilder.appendParam("net_cover_duration", LJIIIIZZ(this.LJIILL, this.LJIILLIIL));
        eventMapBuilderNewBuilder.appendParam("cache_item_count", this.LJFF);
        eventMapBuilderNewBuilder.appendParam("transition_duration", LJIIIIZZ(this.LIZIZ, this.LJIIJ));
        eventMapBuilderNewBuilder.appendParam("waiting_duration", LJIIIIZZ(this.LJIIJ, this.LJIILJJIL, this.LJIILLIIL));
        eventMapBuilderNewBuilder.appendParam("is_appearing", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("stay_duration", LJIIIIZZ(this.LJIIJJI, this.LJIIL));
        eventMapBuilderNewBuilder.appendParam("item_count", this.LJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", C1BKR.LIZIZ.getEventType());
        eventMapBuilderNewBuilder.appendParam("enter_method", C14MK.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("elapse_since_launch", LJIIIIZZ(C997103oM.LIZ.LJIIIIZZ, System.currentTimeMillis()));
        if (this.LJIJJ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cold_launch", str);
        final Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        C105Y.LIZIZ(this, new Function0<String>() { // from class: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter$mobLaunchMonitor$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mobLaunchMonitor: map=");
                sb.append(mapBuilder);
                return StringBuilderCache.release(sb);
            }
        });
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hangout_launch_monitor", mapBuilder, "com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter", "com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter", "mobLaunchMonitor", "()V", "0");
    }

    @Override // X.C14L9
    public final void LIZLLL(boolean z) {
        if (z) {
            this.LIZLLL = 1;
            if (this.LJIIJJI > 0) {
                return;
            }
            this.LJIIJJI = SystemClock.elapsedRealtime();
            return;
        }
        this.LIZLLL = 0;
        if (this.LJIIL > 0) {
            return;
        }
        this.LJIIL = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    @Override // X.C14L9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r6) {
        /*
            r5 = this;
            if (r6 == 0) goto L14
            boolean r1 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LJII(r6)
            r0 = 1
            if (r1 != r0) goto L14
        L9:
            r3 = 0
            if (r0 == 0) goto L1d
            long r1 = r5.LJI
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L16
            return
        L14:
            r0 = 0
            goto L9
        L16:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r5.LJI = r0
            return
        L1d:
            long r1 = r5.LJIIIIZZ
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 <= 0) goto L27
            X.C14L6.LIZ()
            return
        L27:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r5.LJIIIIZZ = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter.LJI(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    @Override // X.C14L9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r4) {
        /*
            r3 = this;
            boolean r0 = X.C1123020fDl.LIZ()
            r2 = 0
            r1 = 1
            if (r0 == 0) goto L27
            int r0 = X.C1123020fDl.LIZLLL
            if (r0 >= 0) goto L27
            if (r4 == 0) goto L36
            boolean r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LJII(r4)
            if (r0 != 0) goto L29
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            if (r0 == 0) goto L27
            int r0 = r0.intValue()
            X.C1123020fDl.LIZLLL = r0
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
            X.C1123020fDl.LJ = r1
            X.C1123020fDl.LIZIZ()
        L27:
            if (r4 == 0) goto L36
        L29:
            boolean r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LJII(r4)
            if (r0 != r1) goto L36
            long r0 = android.os.SystemClock.elapsedRealtime()
            r3.LJII = r0
            return
        L36:
            r3.LIZJ = r1
            long r0 = android.os.SystemClock.elapsedRealtime()
            r3.LJIIIZ = r0
            int r0 = r3.LJ
            if (r0 <= 0) goto L48
            int r1 = r3.LJIIZILJ
            int r0 = r3.LJIJI
            if (r1 < r0) goto L4b
        L48:
            r3.LJIIJJI()
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter.LJFF(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam):void");
    }

    @Override // X.C14L9
    public final void LIZIZ(int i, boolean z) {
        LJII(i, z);
    }

    @Override // X.C14L9
    public final void LJ(int i, boolean z) {
        LJII(i, z);
    }

    public HangoutLaunchReporter(String str, Bundle bundle) {
        String string;
        this.LIZ = str;
        if (bundle != null) {
            string = bundle.getString("is_cold_launch");
        } else {
            string = null;
        }
        this.LJIJJ = Intrinsics.areEqual(string, ProfileManager.VERSION);
    }

    public static long LJIIIIZZ(long j, long... jArr) {
        long j2;
        long jMax = -1;
        for (long j3 : jArr) {
            if (j > 0 && j3 > 0 && j3 >= j) {
                j2 = j3 - j;
            } else {
                j2 = -1;
            }
            jMax = Math.max(jMax, j2);
        }
        return jMax;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0015, code lost:
    
        r0 = 0;
     */
    @Override // X.C14L9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam r9, com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse r10) {
        /*
            r8 = this;
            boolean r0 = X.C1123020fDl.LIZ()
            r4 = 0
            r3 = 4
            if (r0 == 0) goto L41
            int r0 = X.C1123020fDl.LIZLLL
            r1 = 0
            if (r0 >= 0) goto L41
            if (r9 == 0) goto L41
            boolean r0 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LJII(r9)
            if (r0 != 0) goto L41
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            if (r0 == 0) goto L41
            int r0 = r0.intValue()
            X.C1123020fDl.LIZLLL = r0
            int r0 = X.C1123020fDl.LJFF
            if (r0 > 0) goto L41
            if (r10 == 0) goto L35
            java.util.List r0 = r10.getFeedList()
            if (r0 == 0) goto L35
            int r0 = r0.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L35:
            int r0 = X.C0G0D.LJI(r1)
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)
            X.C1123020fDl.LJFF = r0
            com.bytedance.ies.ugc.aweme.category.utils.LogLevel r0 = com.bytedance.ies.ugc.aweme.category.utils.LogLevel.VERBOSE
        L41:
            boolean r7 = com.bytedance.ies.ugc.aweme.hangout.utils.HangoutUtilsKt.LJII(r9)
            r5 = 0
            if (r7 == 0) goto L61
            long r0 = r8.LJI
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 > 0) goto L57
            if (r9 == 0) goto L5e
            long r0 = r9.getRequestStartTime()
        L55:
            r8.LJI = r0
        L57:
            long r1 = r8.LJII
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L80
            return
        L5e:
            long r0 = r8.LJIIJ
            goto L55
        L61:
            long r0 = r8.LJIIIIZZ
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 > 0) goto L6f
            if (r9 == 0) goto L76
            long r0 = r9.getRequestStartTime()
        L6d:
            r8.LJIIIIZZ = r0
        L6f:
            long r1 = r8.LJIIIZ
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto L79
            return
        L76:
            long r0 = r8.LJIIJ
            goto L6d
        L79:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r8.LJIIIZ = r0
            goto L94
        L80:
            long r0 = android.os.SystemClock.elapsedRealtime()
            r8.LJII = r0
            if (r10 == 0) goto Lce
            java.util.List r0 = r10.getFeedList()
            if (r0 == 0) goto Lce
            int r0 = r0.size()
        L92:
            r8.LJFF = r0
        L94:
            if (r10 == 0) goto Lcc
            java.util.List r0 = r10.getFeedList()
            if (r0 == 0) goto Lcc
            int r0 = r0.size()
        La0:
            r8.LJ = r0
            if (r0 <= 0) goto Ld0
            if (r7 != 0) goto La8
            r8.LIZJ = r4
        La8:
            int r0 = kotlin.ranges.RangesKt.coerceAtMost(r0, r3)
            if (r0 < 0) goto Lbe
            r8.LJIJI = r0
            if (r7 == 0) goto Lbf
            long r1 = r8.LJIILIIL
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto Lbe
            long r0 = android.os.SystemClock.elapsedRealtime()
            r8.LJIILIIL = r0
        Lbe:
            return
        Lbf:
            long r1 = r8.LJIILL
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 > 0) goto Lbe
            long r0 = android.os.SystemClock.elapsedRealtime()
            r8.LJIILL = r0
            return
        Lcc:
            r0 = 0
            goto La0
        Lce:
            r0 = 0
            goto L92
        Ld0:
            if (r7 != 0) goto Lde
            r0 = 2
            r8.LIZJ = r0
            int r1 = r8.LJIIZILJ
            int r0 = r8.LJIJI
            if (r1 < r0) goto Lde
            r8.LJIIJJI()
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.cache.HangoutLaunchReporter.LIZJ(com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam, com.bytedance.ies.ugc.aweme.hangout.feed.bean.HangoutFeedListResponse):void");
    }

    public final void LJII(int i, boolean z) {
        int i2;
        if (C1123020fDl.LIZ() && (i2 = C1123020fDl.LJFF) > 0 && i >= 0 && i < i2) {
            LogLevel logLevel = LogLevel.VERBOSE;
            int i3 = C1123020fDl.LJI + 1;
            C1123020fDl.LJI = i3;
            if (i3 >= C1123020fDl.LJFF) {
                C1123020fDl.LIZIZ();
            }
        }
        int i4 = this.LJIJI;
        if (i4 > 0 && i < i4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkImageNeedReport: position=");
            sb.append(i);
            sb.append(", isCache=");
            sb.append(z);
            sb.append(", cacheImageTotal=");
            sb.append(this.LJIIZILJ);
            sb.append(", netImageTotal=");
            sb.append(this.LJIJ);
            C105Y.LIZ(this, StringBuilderCache.release(sb));
            if (z) {
                int i5 = this.LJIIZILJ + 1;
                this.LJIIZILJ = i5;
                if (i5 <= this.LJIJI) {
                    this.LJIILJJIL = SystemClock.elapsedRealtime();
                }
                if (this.LJIIZILJ >= this.LJIJI) {
                    int i6 = this.LIZJ;
                    if (i6 == 1 || i6 == 2) {
                        LJIIJJI();
                        return;
                    }
                    return;
                }
                return;
            }
            int i7 = this.LJIJ + 1;
            this.LJIJ = i7;
            if (i7 < this.LJIJI) {
                return;
            }
            this.LJIILLIIL = SystemClock.elapsedRealtime();
            LJIIJJI();
        }
    }
}
