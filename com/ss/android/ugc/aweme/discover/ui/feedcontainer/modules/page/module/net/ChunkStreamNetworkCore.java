package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import X.AbstractC1184590gp4;
import X.C012B;
import X.C085R;
import X.C0Z0P;
import X.C0Z16;
import X.C0Z4L;
import X.C1184690gpE;
import X.C1184710gpG;
import X.C1184720gpH;
import X.C1196770h8i;
import X.C1894850zIe;
import X.C1894860zIf;
import X.C1IR8;
import X.C895490Yxs;
import X.C898510Z6o;
import X.C898980Z8j;
import X.HandlerC1196810h8m;
import X.InterfaceC1183870gnu;
import X.InterfaceC1184650gpA;
import X.InterfaceC896750Yzu;
import Y.AContinuationS0S0900000_26;
import Y.AContinuationS16S0200100_26;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.Chunk2LoadingOptExperiment;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class ChunkStreamNetworkCore<T extends C1IR8> extends AbstractC1184590gp4<T> {
    public static final TransmitThreadPoolExecutor LJII;
    public final C1196770h8i<C1184710gpG<T>> LJFF;
    public final Set<C085R<C1184720gpH<T>>> LJI;

    public static final class ChunkStateMachineImpl<T extends C1IR8> extends ChunkStateMachine<T> {
        public final ChunkStreamNetworkCore<T> LJ;
        public final RequestType LJFF;
        public final Map<String, Object> LJI;
        public final SearchResultShowEvent LJII;
        public final String LJIIIIZZ;
        public C1184690gpE LJIIIZ;
        public C1894850zIe LJIIJ;
        public Task<?> LJIIJJI;
        public T LJIIL;
        public int LJIILIIL;
        public boolean LJIILJJIL;
        public boolean LJIILL;

        public final C1184690gpE LJIILLIIL() {
            C1184690gpE c1184690gpE = this.LJIIIZ;
            if (c1184690gpE != null) {
                return c1184690gpE;
            }
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_EXTRA);
            return null;
        }

        public final boolean LJIIZILJ() {
            Task<?> task = this.LJIIJJI;
            if (task != null && task.isCancelled()) {
                return true;
            }
            C1894850zIe c1894850zIe = this.LJIIJ;
            if (c1894850zIe != null && c1894850zIe.LIZIZ()) {
                return true;
            }
            return false;
        }

        public final void LJIJI(ChunkMetrics chunkMetrics) {
            chunkMetrics.LJ = System.currentTimeMillis();
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine, com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
        public final /* bridge */ /* synthetic */ void onNext(Object obj) {
            onNext((C1IR8) obj);
        }

        public static void LJIJ(C1IR8 c1ir8) {
            if (c1ir8 instanceof C898510Z6o) {
                ((C898510Z6o) c1ir8).LIZIZ().LJIIIIZZ = System.currentTimeMillis();
            }
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LIZLLL(T data) {
            boolean z;
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onBusinessDataReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onBusinessDataReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            C1196770h8i<C1184710gpG<T>> c1196770h8i = this.LJ.LJFF;
            C1184710gpG c1184710gpG = new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_BUSINESS_DATA_RECEIVED, data, LJIILLIIL());
            if (this.LJIILL) {
                z = true;
            } else {
                z = this.LJIILJJIL;
            }
            c1196770h8i.LIZJ(c1184710gpG, new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 9), z);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJ(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onForecastPatchReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onForecastPatchReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_patch";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            C1196770h8i.LJI(this.LJ.LJFF, new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_PATCH_DATA_RECEIVED, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 10), 2);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJFF(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onForecastReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onForecastReceived");
            this.LJIILJJIL = false;
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_forecast";
                this.LJIILL = c898510Z6o.LJIIJ();
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            C1196770h8i.LJI(this.LJ.LJFF, new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_FORECAST_DATA_RECEIVED, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 11), 2);
            this.LJIIL = data;
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJI(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onGlobalDataReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onGlobalDataReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
                if (c898510Z6o.LJ() == null && c898510Z6o.LJI() == null) {
                    CachalotALog.LIZJ(this.LJIIIIZZ, "dynamicTabData or loadingCopywriting is null at onGlobalDataReceived", null);
                    return;
                }
                CachalotALog.LJ(this.LJIIIIZZ, "post global data chunk");
                this.LJ.LJFF.LIZJ(new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_GLOBAL_DATA_RECEIVED, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 12), this.LJIILJJIL);
            }
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIIIIZZ(Throwable th) {
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChunkStateMachineImpl.onHandleFailed ");
                sb.append(Log.getStackTraceString(th));
                searchResultShowEvent.LIZ(StringBuilderCache.release(sb));
            }
            String str = this.LJIIIIZZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ChunkStateMachineImpl.onHandleFailed ");
            sb2.append(Log.getStackTraceString(th));
            CachalotALog.LJ(str, StringBuilderCache.release(sb2));
            if (LJIIZILJ()) {
                return;
            }
            ChunkStreamNetworkCore<T> chunkStreamNetworkCore = this.LJ;
            chunkStreamNetworkCore.LIZJ = null;
            this.LJIIL = null;
            chunkStreamNetworkCore.LIZLLL.LIZJ(new C0Z16(this.LJFF, LoadState.ERROR, ResponseType.CHUNK_STREAM, LJIILLIIL().LIZ, LJIILLIIL().LIZIZ, LJIILLIIL().LIZJ, null, th, 64), AFLambdaS324S0000000_26.get$arr$(238), this.LJIILJJIL);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIIJ(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onMissSignalReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onMissSignalReceived");
            this.LJIILJJIL = true;
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_miss_ack";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            C1196770h8i.LJI(this.LJ.LJFF, new C1184710gpG(this.LJFF, ChunkStreamSignal.FORECAST_MISS, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 15), 2);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIIL(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onRealDataReceivedAfterHit");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onRealDataReceivedAfterHit");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            this.LJ.LJFF.LIZJ(new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 16), this.LJIILJJIL);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIILIIL(T t2) {
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onRealDataReceivedAfterMiss");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onRealDataReceivedAfterMiss");
            if (t2 instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) t2;
                LJIJI(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            C1184710gpG c1184710gpG = new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS, t2, LJIILLIIL());
            this.LJ.LIZLLL.LIZJ(new C0Z16(this.LJFF, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LJIILLIIL().LIZ, LJIILLIIL().LIZIZ, LJIILLIIL().LIZJ, c1184710gpG, null, 128), AFLambdaS324S0000000_26.get$arr$(238), this.LJIILJJIL);
            this.LJ.LJFF.LIZJ(c1184710gpG, new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) t2, 17), this.LJIILJJIL);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIILJJIL(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onSequentialRealDataReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onSequentialRealDataReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            this.LJ.LJFF.LIZJ(new C1184710gpG(this.LJFF, ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 18), this.LJIILJJIL);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJII(boolean z) {
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onHandleComplete");
            }
            String str = this.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChunkStateMachineImpl.onHandleComplete, illegalState: ");
            sb.append(z);
            CachalotALog.LJ(str, StringBuilderCache.release(sb));
            if (LJIIZILJ()) {
                return;
            }
            ChunkStreamNetworkCore<T> chunkStreamNetworkCore = this.LJ;
            chunkStreamNetworkCore.LIZJ = null;
            this.LJIIL = null;
            if (z) {
                chunkStreamNetworkCore.LIZLLL.LIZJ(new C0Z16(this.LJFF, LoadState.ERROR, ResponseType.CHUNK_STREAM, LJIILLIIL().LIZ, LJIILLIIL().LIZIZ, LJIILLIIL().LIZJ, null, new ChunkStreamEndAtIllegalStateException(), 64), AFLambdaS324S0000000_26.get$arr$(238), this.LJIILJJIL);
            }
            this.LJ.LIZLLL.LIZJ(new C0Z16(this.LJFF, LoadState.FINISH, ResponseType.CHUNK_STREAM, LJIILLIIL().LIZ, LJIILLIIL().LIZIZ, LJIILLIIL().LIZJ, null, null, 192), AFLambdaS324S0000000_26.get$arr$(238), this.LJIILJJIL);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIIIZ(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onHitSignalReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onHitSignalReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJI(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_hit_ack";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            RequestType requestType = this.LJFF;
            ChunkStreamSignal chunkStreamSignal = ChunkStreamSignal.FORECAST_HIT;
            C1184710gpG c1184710gpG = new C1184710gpG(requestType, chunkStreamSignal, this.LJIIL, LJIILLIIL());
            if (((Boolean) Chunk2LoadingOptExperiment.LIZ.getValue()).booleanValue()) {
                C1196770h8i.LJI(this.LJ.LJFF, new C1184710gpG(this.LJFF, chunkStreamSignal, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 13), 2);
                C1196770h8i.LJ(this.LJ.LIZLLL, new C0Z16(this.LJFF, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LJIILLIIL().LIZ, LJIILLIIL().LIZIZ, LJIILLIIL().LIZJ, c1184710gpG, null, 128));
            } else {
                C1196770h8i.LJI(this.LJ.LIZLLL, new C0Z16(this.LJFF, LoadState.SUCCESS, ResponseType.CHUNK_STREAM, LJIILLIIL().LIZ, LJIILLIIL().LIZIZ, LJIILLIIL().LIZJ, c1184710gpG, null, 128), null, 6);
                C1196770h8i.LJI(this.LJ.LJFF, new C1184710gpG(this.LJFF, chunkStreamSignal, data, LJIILLIIL()), new ALambdaS551S0200000_26(this, (ChunkStateMachineImpl<int>) data, 14), 2);
            }
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        /* renamed from: LJIIJJI */
        public final void onNext(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (LJIIZILJ()) {
                return;
            }
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onNext");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onNext");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                int i = this.LJIILIIL;
                this.LJIILIIL = i + 1;
                ChunkMetrics chunkMetrics = new ChunkMetrics(i, c898510Z6o.LJIIIZ(), c898510Z6o.ack(), System.currentTimeMillis());
                String strValueOf = String.valueOf(i);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c898510Z6o.e = strValueOf;
                c898510Z6o.d = chunkMetrics;
                c898510Z6o.f = this.LJI;
            }
            if (C895490Yxs.LIZ) {
                Iterator<C085R<C1184720gpH<T>>> it = this.LJ.LJI.iterator();
                while (it.hasNext()) {
                    it.next().onChanged(new C1184710gpG(this.LJFF, ChunkStreamSignal.RAW, data, LJIILLIIL()));
                }
            }
            super.onNext(data);
            if (!C895490Yxs.LIZ) {
                Iterator<C085R<C1184720gpH<T>>> it2 = this.LJ.LJI.iterator();
                while (it2.hasNext()) {
                    it2.next().onChanged(new C1184710gpG(this.LJFF, ChunkStreamSignal.RAW, data, LJIILLIIL()));
                }
            }
        }

        public ChunkStateMachineImpl(ChunkStreamNetworkCore<T> core, RequestType requestType, Map<String, ? extends Object> requestParams, SearchResultShowEvent searchResultShowEvent) {
            Intrinsics.checkNotNullParameter(core, "core");
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            this.LJ = core;
            this.LJFF = requestType;
            this.LJI = requestParams;
            this.LJII = searchResultShowEvent;
            this.LJIIIIZZ = "ChunkStreamNetworkCore";
            this.LJIILJJIL = true;
        }
    }

    static {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        if (C012B.LIZ) {
            transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, (Runtime.getRuntime().availableProcessors() * 2) + 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        } else {
            transmitThreadPoolExecutor = null;
        }
        LJII = transmitThreadPoolExecutor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChunkStreamNetworkCore(InterfaceC896750Yzu api) {
        super(api, ResponseType.CHUNK_STREAM);
        Intrinsics.checkNotNullParameter(api, "api");
        this.LJFF = new C1196770h8i<>();
        this.LJI = new LinkedHashSet();
    }

    @Override // X.InterfaceC1184600gp5
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, final Observer<C1184720gpH<T>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (observer instanceof C085R) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0h8o
                public final /* synthetic */ ChunkStreamNetworkCore<T> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJI.remove(observer);
                }

                {
                    this.a = this;
                }
            });
            this.LJI.add(observer);
        } else {
            this.LJFF.LIZ(lifecycleOwner, observer);
        }
    }

    @Override // X.AbstractC1184590gp4, X.InterfaceC1184600gp5
    public final Pair<Task<?>, C1184690gpE> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p, Set<? extends C0Z4L> paramInterceptors, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, Set<? extends InterfaceC1183870gnu> requestTaskPrefetchers, SearchResultShowEvent searchResultShowEvent) {
        C1894860zIf c1894860zIfLIZ;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(requestTaskPrefetchers, "requestTaskPrefetchers");
        final ChunkStateMachineImpl chunkStateMachineImpl = new ChunkStateMachineImpl(this, requestType, params, searchResultShowEvent);
        chunkStateMachineImpl.LJIILL(1);
        HandlerC1196810h8m handlerC1196810h8m = C1196770h8i.LJI;
        handlerC1196810h8m.getClass();
        C1894860zIf c1894860zIfLIZ2 = null;
        CachalotALog.LJII("PriorityHandler", "reset handler!!", null);
        synchronized (handlerC1196810h8m) {
            ((ArrayList) handlerC1196810h8m.s).clear();
            handlerC1196810h8m.r = true;
            QmiHandler.removeCallbacksAndMessages2(handlerC1196810h8m, null);
        }
        if (searchResultShowEvent != null) {
            searchResultShowEvent.LIZ("ChunkStreamNetworkCore.doRequest");
        }
        CachalotALog.LJ("ChunkStreamNetworkCore", "ChunkStreamNetworkCore.doRequest");
        Pair<Task<?>, C1184690gpE> pairLIZ = super.LIZ(requestType, params, c0z0p, paramInterceptors, responseHandlers, requestTaskPrefetchers, searchResultShowEvent);
        Task<?> first = pairLIZ.getFirst();
        C1184690gpE second = pairLIZ.getSecond();
        Intrinsics.checkNotNullParameter(second, "<set-?>");
        chunkStateMachineImpl.LJIIIZ = second;
        chunkStateMachineImpl.LJIIJJI = first;
        C1894850zIe c1894850zIe = chunkStateMachineImpl.LJIIJ;
        if (c1894850zIe != null) {
            c1894850zIe.LIZ().LIZIZ(new Runnable() { // from class: X.0h8q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    chunkStateMachineImpl.LIZJ();
                }
            });
        }
        long j = C898980Z8j.LIZ;
        Executor executor = LJII;
        if (executor == null) {
            executor = Task.BACKGROUND_EXECUTOR;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type bolts.Task<com.bytedance.android.chunkstreamprediction.network.ChunkDataStream<T of com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCore>>");
        AContinuationS16S0200100_26 aContinuationS16S0200100_26 = new AContinuationS16S0200100_26(j, objectRef, executor, 0);
        C1894850zIe c1894850zIe2 = this.LIZJ;
        if (c1894850zIe2 != null) {
            c1894860zIfLIZ2 = c1894850zIe2.LIZ();
        }
        Task<TContinuationResult> taskContinueWith = first.continueWith(aContinuationS16S0200100_26, c1894860zIfLIZ2);
        AContinuationS0S0900000_26 aContinuationS0S0900000_26 = new AContinuationS0S0900000_26(objectRef, searchResultShowEvent, this, requestType, params, c0z0p, second, first, chunkStateMachineImpl, 0);
        C1894850zIe c1894850zIe3 = this.LIZJ;
        if (c1894850zIe3 != null) {
            c1894860zIfLIZ = c1894850zIe3.LIZ();
        } else {
            c1894860zIfLIZ = null;
        }
        taskContinueWith.continueWith(aContinuationS0S0900000_26, executor, c1894860zIfLIZ);
        return new Pair<>(first, second);
    }
}
