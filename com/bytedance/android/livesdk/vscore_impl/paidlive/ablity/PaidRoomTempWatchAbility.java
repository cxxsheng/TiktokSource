package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity;

import X.C07OB;
import X.C07U0;
import X.C07U5;
import X.C07UR;
import X.C07UW;
import X.C07V8;
import X.C07VL;
import X.C07VN;
import X.C1621630sBy;
import X.C1915807Vp;
import X.C21234017wV;
import X.C289860BHp;
import X.C289910BHu;
import X.C929640aBr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import Y.AActionS571S0100000_3;
import Y.AConsumerS91S0100000_3;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class PaidRoomTempWatchAbility implements C07UW {
    public final IPaidSceneScope a;
    public final String b;
    public final Lazy c;
    public final NextLiveData<Integer> d;
    public final Lazy e;
    public Number f;
    public long g;
    public Disposable h;
    public C07VL i;
    public C07U0 j;
    public C07V8 k;
    public String l;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07UW
    public final NextLiveData<Integer> qb0() {
        return this.d;
    }

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        LIZ("onStop");
    }

    @Override // X.C07UW
    public final void cZ() {
        C07VL c07vl = this.i;
        if (c07vl != null && c07vl.LJII && c07vl.LJIIIIZZ != null) {
            if (c07vl != null) {
                C07U5 sceneContext = this.a.getSceneContext();
                ((InterfaceC1162304Zu) sceneContext.o.LIZ(sceneContext, C07U5.y[13])).setValue(Boolean.TRUE);
                C07V8 c07v8 = c07vl.LJIIIIZZ;
                if (c07v8 != null) {
                    c07v8.FJ0(true);
                    return;
                }
                return;
            }
            return;
        }
        LIZ("forceUpdateConversionCardVisibility failed");
    }

    @Override // X.C07UW
    public final void mx0() {
        C07U0 c07u0;
        Disposable disposable;
        C07VL c07vl = this.i;
        if (c07vl != null && c07vl.LIZIZ && ((disposable = this.h) == null || disposable.isDisposed())) {
            return;
        }
        LIZ("stop timing!");
        C07VL c07vl2 = this.i;
        if (c07vl2 != null) {
            if (c07vl2.LJIIIZ && (c07u0 = this.j) != null) {
                c07u0.ji0();
            }
            if (c07vl2.LJII && this.k != null) {
                C07U5 sceneContext = this.a.getSceneContext();
                ((InterfaceC1162304Zu) sceneContext.o.LIZ(sceneContext, C07U5.y[13])).setValue(Boolean.FALSE);
                C07V8 c07v8 = this.k;
                if (c07v8 != null) {
                    c07v8.FJ0(false);
                }
                C07V8 c07v82 = this.k;
                if (c07v82 != null) {
                    c07v82.reset();
                }
            }
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        LIZIZ(0);
    }

    public final void LIZ(String str) {
        String str2 = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(str);
        ALogger.d(str2, StringBuilderCache.release(sb));
    }

    public final void LIZIZ(int i) {
        C07UR c07ur;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTempWatchStateChange: ");
        sb.append(this.d.getValue());
        sb.append(" ->");
        sb.append(i);
        LIZ(StringBuilderCache.release(sb));
        this.d.setValue(Integer.valueOf(i));
        C07VL c07vl = this.i;
        if (c07vl != null && (c07ur = c07vl.LIZ) != null && i == 2) {
            C07UR.LIZJ(c07ur, new C07VN());
        }
    }

    public PaidRoomTempWatchAbility(IPaidSceneScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidRoomTempWatchAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(scope.getSceneEnum());
        sb.append("][");
        sb.append(scope.getPaidSceneViewEntry());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(375));
        NextLiveData<Integer> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0);
        this.d = nextLiveData;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 396));
        this.f = 0;
        this.g = 10L;
        this.l = "";
    }

    @Override // X.C07UW
    public final void nt(long j) {
        long j2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCurWatchDuration:");
        sb.append(j);
        sb.append(" from outside,current:");
        sb.append(this.f.longValue());
        LIZ(StringBuilderCache.release(sb));
        if (this.a.getSceneContext().bl1().getValue().booleanValue()) {
            Long lValueOf = Long.valueOf(j);
            this.f = lValueOf;
            C07VL c07vl = this.i;
            if (c07vl != null) {
                j2 = c07vl.LJFF;
            } else {
                j2 = 180;
            }
            this.g = j2 - lValueOf.longValue();
            return;
        }
        C07VL c07vl2 = this.i;
        if (c07vl2 != null && j - this.f.longValue() > 5) {
            Long lValueOf2 = Long.valueOf(j);
            this.f = lValueOf2;
            this.g = c07vl2.LJFF - lValueOf2.longValue();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update remainWatchDuration to ");
            sb2.append(this.g);
            LIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.C07UW
    public final void RB(C07VL c07vl) {
        boolean z;
        long j;
        Long lValueOf;
        long j2;
        long jMax;
        if (c07vl == null) {
            return;
        }
        Integer value = this.d.getValue();
        if (value != null && value.intValue() == 1) {
            return;
        }
        LIZ("startTempWatch");
        this.d.setValue(1);
        this.i = c07vl;
        if (c07vl.LJIIIZ) {
            if (this.j == null) {
                this.j = c07vl.LJIIJ;
            }
            C07U0 c07u0 = this.j;
            if (c07u0 != null) {
                c07u0.fC0(true);
            }
        }
        if (c07vl.LJII) {
            if (this.k == null) {
                this.k = c07vl.LJIIIIZZ;
            }
            C07V8 c07v8 = this.k;
            if (c07v8 != null) {
                c07v8.FJ0(true);
            }
        }
        if (!c07vl.LIZIZ) {
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_START_TEMP_WATCH, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("need_time_count", "false")), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
            return;
        }
        C07VL c07vl2 = this.i;
        if (c07vl2 != null && c07vl2.LIZJ) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (this.a.getSceneContext().bl1().getValue().booleanValue()) {
                ALogger.w(this.b, "debug Mode on, only use durationMap");
                HashMap map = (HashMap) this.e.getValue();
                Intrinsics.checkNotNullExpressionValue(map, "<get-durationMap>(...)");
                String str = c07vl.LJ;
                Object obj = map.get(str);
                if (obj == null) {
                    obj = 0;
                    map.put(str, obj);
                }
                jMax = ((Number) obj).longValue();
            } else {
                C07VL c07vl3 = this.i;
                if (c07vl3 != null) {
                    j2 = c07vl3.LJI;
                } else {
                    j2 = 0;
                }
                HashMap map2 = (HashMap) this.e.getValue();
                Intrinsics.checkNotNullExpressionValue(map2, "<get-durationMap>(...)");
                String str2 = c07vl.LJ;
                Object obj2 = map2.get(str2);
                if (obj2 == null) {
                    obj2 = 0;
                    map2.put(str2, obj2);
                }
                jMax = Math.max(j2, ((Number) obj2).longValue());
            }
            lValueOf = Long.valueOf(jMax);
        } else {
            if (c07vl2 != null) {
                j = c07vl2.LJI;
            } else {
                j = 0;
            }
            lValueOf = Long.valueOf(j);
        }
        this.f = lValueOf;
        long jLongValue = c07vl.LJFF - lValueOf.longValue();
        this.g = jLongValue;
        if (1 <= jLongValue && jLongValue < 10) {
            jLongValue = 10;
        }
        this.g = jLongValue;
        if (jLongValue <= 0) {
            l71(null);
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
        this.h = Observable.interval(0L, 1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 904), 591), new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 905), 591), new AActionS571S0100000_3(this, 18));
        if (!Intrinsics.areEqual(this.l, c07vl.LJ)) {
            l71(Long.valueOf(this.g));
            this.l = c07vl.LJ;
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_START_TEMP_WATCH, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("need_time_count", "true"), TuplesKt.to("cur_watch_duration", this.f.toString()), TuplesKt.to("max_duration", String.valueOf(c07vl.LJFF)), TuplesKt.to("remain_watch_duration", String.valueOf(this.g))), null, this.a.getPaidSceneViewEntry().name(), this.a.getSceneEnum().name(), 4, null);
    }

    @Override // X.C07UW
    public final void l71(Long l) {
        C07V8 c07v8;
        C07U0 c07u0;
        C07V8 c07v82;
        C07U0 c07u02;
        long j;
        VideoContext videoContext;
        ILivePlayerClient iLivePlayerClientInvoke;
        C07OB roomContext;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("timing! remainDuration: ");
        sb.append(l);
        LIZ(StringBuilderCache.release(sb));
        if (!C21234017wV.LIZIZ(this.a)) {
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            this.h = null;
            LIZ("timing! wtf scope has not enter, dispose");
            return;
        }
        if (!NetworkUtils.LJ(C1621630sBy.LJI())) {
            LIZ("netWork is not Avaliable");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("timing! currentTempWatchConfig: ");
        sb2.append(this.i);
        LIZ(StringBuilderCache.release(sb2));
        C07VL c07vl = this.i;
        if (c07vl != null) {
            if (l == null) {
                if ((!c07vl.LIZLLL || (((iLivePlayerClientInvoke = this.a.getPaidScopeDataProvider().getPlayerClient().invoke()) != null && (eventHub = iLivePlayerClientInvoke.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) || (this.a.getPaidSceneViewEntry().isInRoom() && (roomContext = this.a.getPaidScopeDataProvider().getRoomContext()) != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1))) && ((videoContext = this.a.getPaidScopeDataProvider().getVideoContext()) == null || !videoContext.isPaused())) {
                    this.g--;
                    this.f = Long.valueOf(this.f.longValue() + 1);
                }
            } else {
                this.g = l.longValue();
                this.f = Long.valueOf(c07vl.LJFF - l.longValue());
            }
            HashMap map = (HashMap) this.e.getValue();
            Intrinsics.checkNotNullExpressionValue(map, "<get-durationMap>(...)");
            map.put(c07vl.LJ, this.f);
            C289860BHp c289860BHp = (C289860BHp) this.c.getValue();
            Object value2 = this.e.getValue();
            c289860BHp.getClass();
            C289910BHu.LJ(c289860BHp, value2);
            if (!this.a.getSceneContext().isCleared()) {
                InterfaceC1162204Zt<Triple<Long, Long, Long>> interfaceC1162204ZtHl1 = this.a.getSceneContext().hl1();
                Long lValueOf = Long.valueOf(this.f.longValue());
                C07VL c07vl2 = this.i;
                if (c07vl2 != null) {
                    j = c07vl2.LJFF;
                } else {
                    j = 0;
                }
                interfaceC1162204ZtHl1.setValue(new Triple<>(lValueOf, Long.valueOf(j), Long.valueOf(this.g)));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("timing! current total duration : ");
            sb3.append(this.f);
            sb3.append(" , remainWatchDuration , local remainWatchDuration :");
            sb3.append(this.g);
            sb3.append(", sceneContext:");
            sb3.append(this.a.getSceneContext());
            LIZ(StringBuilderCache.release(sb3));
            long j2 = this.g;
            if (j2 <= 0) {
                if (c07vl.LJIIIZ && (c07u02 = this.j) != null) {
                    c07u02.ji0();
                }
                if (c07vl.LJII && (c07v82 = this.k) != null) {
                    c07v82.FJ0(false);
                }
                LIZIZ(2);
                return;
            }
            if (c07vl.LJIIIZ && (c07u0 = this.j) != null) {
                c07u0.mf(j2);
            }
            if (c07vl.LJII && (c07v8 = this.k) != null) {
                c07v8.FJ0(true);
                C07V8 c07v83 = this.k;
                if (c07v83 != null) {
                    c07v83.mf(this.g);
                }
            }
            C07UR c07ur = c07vl.LIZ;
            if (c07ur == null) {
                return;
            }
            C07UR.LIZJ(c07ur, new C07VN());
        }
    }
}
