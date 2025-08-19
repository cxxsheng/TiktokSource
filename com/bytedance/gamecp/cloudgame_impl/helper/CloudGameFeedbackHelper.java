package com.bytedance.gamecp.cloudgame_impl.helper;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C12AD;
import X.C1904840zYl;
import X.C197347123a;
import X.C197415125q;
import X.C197423125y;
import X.C197437126m;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiConsumer;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CloudGameFeedbackHelper extends AbstractC197420125v implements BiConsumer<Integer, Integer> {
    public final /* synthetic */ C1904840zYl c;
    public final C12AD d;
    public boolean e;
    public boolean f;
    public boolean g;
    public Disposable h;
    public long i;
    public final C197437126m j;
    public final int k;
    public final ArrayDeque<Float> l;

    /* renamed from: m, reason: collision with root package name */
    public long f7534m;
    public long n;
    public boolean o;
    public int p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f7535t;
    public boolean u;
    public final ArrayDeque<C197415125q> v;
    public final ArrayDeque<C197423125y> w;
    public final AtomicInteger x;

    @Override // X.AbstractC197420125v
    public final void LJFF() {
        this.e = false;
        this.g = false;
        this.x.set(0);
        this.f7534m = 0L;
        this.n = 0L;
        this.o = false;
        this.q = false;
        this.s = false;
        this.f7535t = 0;
        this.u = false;
        this.w.clear();
        this.v.clear();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c.LIZIZ();
    }

    public final void onTouchEvent() {
        int iIntValue;
        int iIntValue2;
        long jIntValue;
        if (!this.e) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.i;
        long j2 = jCurrentTimeMillis - j;
        if (j != -1) {
            Integer numLJ = this.j.LJ();
            if (numLJ != null) {
                iIntValue = numLJ.intValue();
            } else {
                iIntValue = 100;
            }
            if (j2 > iIntValue) {
                Integer numLIZLLL = this.j.LIZLLL();
                if (numLIZLLL != null) {
                    iIntValue2 = numLIZLLL.intValue();
                } else {
                    iIntValue2 = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                }
                if (j2 <= iIntValue2) {
                    C197347123a.LIZLLL("CloudGameFeedbackHelper", "检测到2s内用户操作");
                    this.f = true;
                    Disposable disposable = this.h;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    Integer numLIZLLL2 = this.j.LIZLLL();
                    if (numLIZLLL2 != null) {
                        jIntValue = numLIZLLL2.intValue();
                    } else {
                        jIntValue = 2000;
                    }
                    this.h = CloudGameFeedbackHelperKt.LIZ(jIntValue, TimeUnit.MILLISECONDS, new ALambdaS870S0100000_39(this, 207));
                }
            }
        }
        this.i = jCurrentTimeMillis;
    }

    public final Map<String, Object> LJIIJ() {
        int i;
        int i2;
        long j;
        Pair[] pairArr = new Pair[10];
        int i3 = 0;
        pairArr[0] = TuplesKt.to("current_play_time", Long.valueOf(System.currentTimeMillis() - this.n));
        if (!this.q) {
            i = 0;
        } else {
            i = this.r;
        }
        pairArr[1] = TuplesKt.to("last_login_error_code", Integer.valueOf(i));
        if (!this.o) {
            i2 = 0;
        } else {
            i2 = this.p;
        }
        pairArr[2] = TuplesKt.to("last_launch_error_code", Integer.valueOf(i2));
        pairArr[3] = TuplesKt.to("detect_period", this.j.LJFF());
        long j2 = this.f7534m;
        if (j2 == 0) {
            j = -1;
        } else {
            j = j2 - this.n;
        }
        pairArr[4] = TuplesKt.to("current_start_time", Long.valueOf(j));
        pairArr[5] = TuplesKt.to("detect_black_screen", Boolean.valueOf(this.s));
        pairArr[6] = TuplesKt.to("performance_data", this.w);
        pairArr[7] = TuplesKt.to("fps_zero_count", Integer.valueOf(this.x.get()));
        pairArr[8] = TuplesKt.to("battery_temp", Double.valueOf(this.a.LJIIIZ.f7540m));
        pairArr[9] = TuplesKt.to("battery_capacity", Integer.valueOf(this.a.LJIIIZ.n));
        Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Iterator<C197423125y> it = this.w.iterator();
        while (it.hasNext()) {
            C197423125y next = it.next();
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C197423125y c197423125y = next;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stutter_ratio_");
            sb.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb), c197423125y.LJIIIIZZ());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("bit_rate_");
            sb2.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb2), c197423125y.LIZ());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("has_go_back_");
            sb3.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb3), Boolean.valueOf(c197423125y.LIZJ()));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("network_level_");
            sb4.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb4), c197423125y.LJ());
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("loss_rate_");
            sb5.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb5), Float.valueOf(c197423125y.LIZLLL()));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("rtt_");
            sb6.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb6), c197423125y.LJI());
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("decode_fps_");
            sb7.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb7), Integer.valueOf(c197423125y.LIZIZ()));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("render_fps_");
            sb8.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb8), Integer.valueOf(c197423125y.LJFF()));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("tx_cellular_KBitrate_");
            sb9.append(i3);
            mapMutableMapOf.put(StringBuilderCache.release(sb9), Integer.valueOf(c197423125y.LJII()));
            i3 = i4;
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(final int r25) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper.LJIIJJI(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0299  */
    @Override // X.AbstractC197420125v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPerformanceEvent(X.C197415125q r23) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper.onPerformanceEvent(X.125q):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudGameFeedbackHelper(AnonymousClass1258 middleWire, ResolutionStrategyHelper listener) {
        int iIntValue;
        int iIntValue2;
        super(middleWire);
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.c = new C1904840zYl();
        this.d = listener;
        this.i = -1L;
        C197437126m value = new SettingKey<C197437126m>() { // from class: X.0zzf
            {
                new C197437126m(0, 3, 1, 604800, Float.valueOf(0.25f), 1000, 30, Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), 100, 4, 5);
                new C197437126m(0, 3, 1, 604800, Float.valueOf(0.25f), 1000, 30, Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), 100, 4, 5);
            }
        }.getValue();
        this.j = value;
        Integer numLIZ = value.LIZ();
        if (numLIZ != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 30;
        }
        int i = (iIntValue / 2) + 1;
        this.k = i;
        this.l = new ArrayDeque<>(i);
        this.v = new ArrayDeque<>();
        Integer numLJI = value.LJI();
        if (numLJI != null) {
            iIntValue2 = numLJI.intValue();
        } else {
            iIntValue2 = 5;
        }
        this.w = new ArrayDeque<>(iIntValue2);
        this.x = new AtomicInteger(0);
    }

    @Override // io.reactivex.functions.BiConsumer
    public final void accept(Integer num, Integer num2) {
        boolean z;
        Integer num3 = num;
        if (this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("黑屏检测：");
            if (num3 != null && num3.intValue() == 1) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            C197347123a.LIZLLL("CloudGameFeedbackHelper", StringBuilderCache.release(sb));
            if (num3 != null && num3.intValue() == 1) {
                C197347123a.LIZLLL("CloudGameFeedbackHelper", "首次检测到黑屏");
                Disposable disposableLIZ = CloudGameFeedbackHelperKt.LIZ(1000L, TimeUnit.MILLISECONDS, new ALambdaS564S0200000_39(this, (CloudGameFeedbackHelper) new ALambdaS870S0100000_39(this, 205), (Function0<Unit>) 55));
                Intrinsics.checkNotNullParameter(disposableLIZ, "<this>");
                this.c.LIZ(disposableLIZ);
            }
        }
    }
}
