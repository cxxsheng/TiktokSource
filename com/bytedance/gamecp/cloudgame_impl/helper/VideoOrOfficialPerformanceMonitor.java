package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1241;
import X.AnonymousClass1242;
import X.AnonymousClass1258;
import X.C197371123y;
import X.C847050X4q;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.gamecp.cloudgame_impl.activity.CloudGameActivity;
import com.bytedance.gamecp.cloudgame_impl.activity.PortraitCloudGameActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class VideoOrOfficialPerformanceMonitor extends AbstractC197420125v {
    public final Lazy c;
    public Integer d;
    public AnonymousClass1242 e;
    public GameOrientation f;
    public boolean g;
    public boolean h;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.d = null;
        this.e = null;
    }

    public final AnonymousClass1241 LJIILIIL() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (AnonymousClass1241) value;
    }

    @Override // X.AbstractC197420125v
    public final void LJIIIIZZ() {
        super.LJIIIIZZ();
        if (!this.g) {
            this.g = true;
            if (LJIILIIL().LIZJ()) {
                ThreadUtils.LIZ().postDelayed(new Runnable() { // from class: X.0ZMJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIILL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("report_moment", "first frame")), false);
                    }
                }, LJIILIIL().LJFF());
            }
        }
    }

    public final Map<String, Object> LJIIJJI() {
        String str;
        String str2;
        Pair[] pairArr = new Pair[2];
        AnonymousClass1242 anonymousClass1242 = this.e;
        String str3 = "";
        if (anonymousClass1242 == null || (str = anonymousClass1242.LIZ) == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("game_id", str);
        AnonymousClass1242 anonymousClass12422 = this.e;
        if (anonymousClass12422 != null && (str2 = anonymousClass12422.LIZIZ) != null) {
            str3 = str2;
        }
        pairArr[1] = TuplesKt.to("game_name", str3);
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoOrOfficialPerformanceMonitor(AnonymousClass1258 middleWire) {
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(242));
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(boolean r4) {
        /*
            r3 = this;
            java.lang.Integer r0 = r3.d
            r2 = 1
            if (r0 == 0) goto L1b
            int r1 = r0.intValue()
            boolean r0 = X.C197371123y.LIZJ(r1)
            if (r0 != 0) goto L15
            boolean r0 = X.C197371123y.LIZIZ(r1)
            if (r0 == 0) goto L1b
        L15:
            r0 = 1
        L16:
            if (r4 == 0) goto L1d
            if (r0 == 0) goto L1d
            return r2
        L1b:
            r0 = 0
            goto L16
        L1d:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.VideoOrOfficialPerformanceMonitor.LJIIJ(boolean):boolean");
    }

    @Override // X.AbstractC197420125v
    public final void LJI(boolean z) {
        if (z) {
            LJIILJJIL(LJIIJJI(), true);
            return;
        }
        LJIILJJIL(null, false);
        if (this.g) {
            return;
        }
        this.g = true;
        LJIILL(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("report_moment", "activity onStop")), false);
    }

    public final String LJIIL(String str) {
        Integer num = this.d;
        if (num != null) {
            int iIntValue = num.intValue();
            if (C197371123y.LIZJ(iIntValue)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video_");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            if (C197371123y.LIZIZ(iIntValue)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("official_");
                sb2.append(str);
                return StringBuilderCache.release(sb2);
            }
            return null;
        }
        return null;
    }

    @Override // X.AbstractC197420125v
    public final void LIZIZ(boolean z) {
        GameOrientation gameOrientation;
        String str;
        Integer num;
        String str2;
        this.d = Integer.valueOf(this.a.LJJIJ);
        AnonymousClass1258 anonymousClass1258 = this.a;
        this.e = new AnonymousClass1242(anonymousClass1258.LJJII, anonymousClass1258.LJJIIJ);
        this.f = this.a.LJJIIZ;
        if (!this.h) {
            this.h = true;
            LJIILL(LJIIJJI(), true);
            if (LJIIJ(LJIILIIL().LIZLLL()) && (gameOrientation = this.f) != null) {
                int i = C847050X4q.LIZ[gameOrientation.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        str = PortraitCloudGameActivity.d;
                    } else {
                        return;
                    }
                } else {
                    str = CloudGameActivity.c;
                }
                if (str != null && (num = this.d) != null) {
                    int iIntValue = num.intValue();
                    if (C197371123y.LIZJ(iIntValue)) {
                        str2 = "video_cloud_game";
                    } else if (!C197371123y.LIZIZ(iIntValue)) {
                        return;
                    } else {
                        str2 = "official_cloud_game";
                    }
                    HostProxy.getHostService().getHostMonitorService().updatePowerReportExtra(str, str2);
                }
            }
        }
    }

    public final void LJIILJJIL(Map map, boolean z) {
        String strLJIIL;
        if (!LJIIJ(LJIILIIL().LIZ()) || (strLJIIL = LJIIL("cloud_game_fluency")) == null) {
            return;
        }
        if (z) {
            HostProxy.getHostService().getHostMonitorService().startMonitorFluency(strLJIIL, map);
        } else {
            HostProxy.getHostService().getHostMonitorService().stopMonitorFluency(strLJIIL, map);
        }
    }

    public final void LJIILL(Map map, boolean z) {
        String strLJIIL;
        if (!LJIIJ(LJIILIIL().LIZJ()) || (strLJIIL = LJIIL("cloud_game_memory_delta")) == null) {
            return;
        }
        if (z) {
            HostProxy.getHostService().getHostMonitorService().startMonitorFluency(strLJIIL, map);
        } else {
            HostProxy.getHostService().getHostMonitorService().stopMonitorFluency(strLJIIL, map);
        }
    }
}
