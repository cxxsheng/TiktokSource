package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import X.AbstractC1184590gp4;
import X.C012B;
import X.C085R;
import X.C0Z0P;
import X.C0Z16;
import X.C0Z4L;
import X.C1108570eqS;
import X.C1108590eqU;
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
import X.InterfaceC1183870gnu;
import X.InterfaceC1184650gpA;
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
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamAfterMissPriorityEnhanceExp;
import com.ss.android.ugc.aweme.discover.absettings.ChunkStreamSequentialDataPriorityLowerExp;
import com.ss.android.ugc.aweme.discover.metrics.ChunkMetrics;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCoreNew;
import com.ss.android.ugc.aweme.search.handler.PriorityHandlerNew;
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
import kotlin.jvm.internal.ALambdaS86S0210000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes20.dex */
public final class ChunkStreamNetworkCoreNew<T extends C1IR8> extends AbstractC1184590gp4<T> {
    public static final TransmitThreadPoolExecutor LJIIIIZZ;
    public final C1108590eqU<C1184710gpG<T>> LJFF;
    public final Set<C085R<C1184720gpH<T>>> LJI;
    public ChunkStateMachineImplNew LJII;

    public static final class ChunkStateMachineImplNew<T extends C1IR8> extends ChunkStateMachine<T> {
        public final ChunkStreamNetworkCoreNew<T> LJ;
        public final RequestType LJFF;
        public final Map<String, Object> LJI;
        public final SearchResultShowEvent LJII;
        public final String LJIIIIZZ;
        public C1184690gpE LJIIIZ;
        public T LJIIJ;
        public int LJIIJJI;

        public final C1184690gpE LJIILLIIL() {
            C1184690gpE c1184690gpE = this.LJIIIZ;
            if (c1184690gpE != null) {
                return c1184690gpE;
            }
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_EXTRA);
            return null;
        }

        public final void LJIJJ(ChunkMetrics chunkMetrics) {
            chunkMetrics.LJ = System.currentTimeMillis();
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine, com.bytedance.android.chunkstreamprediction.network.ChunkDataObserver
        public final /* bridge */ /* synthetic */ void onNext(Object obj) {
            onNext((C1IR8) obj);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LIZLLL(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onBusinessDataReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onBusinessDataReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJJ(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            LJIJ(ChunkStreamSignal.ON_BUSINESS_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.SLOW, false);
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
                LJIJJ(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            LJIJ(ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_HIT, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.SLOW, false);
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
                LJIJJ(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_patch";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            LJIJ(ChunkStreamSignal.ON_PATCH_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.FAST, false);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJFF(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onForecastReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onForecastReceived");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJJ(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_forecast";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            this.LJIIJ = data;
            LJIJ(ChunkStreamSignal.ON_FORECAST_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.FAST, false);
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
                LJIJJ(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
                if (c898510Z6o.LJ() == null && c898510Z6o.LJI() == null) {
                    CachalotALog.LIZJ(this.LJIIIIZZ, "dynamicTabData or loadingCopywriting is null at onGlobalDataReceived", null);
                } else {
                    CachalotALog.LJ(this.LJIIIIZZ, "post global data chunk");
                    LJIJ(ChunkStreamSignal.ON_GLOBAL_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.NORMAL, false);
                }
            }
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
            this.LJ.LIZJ = null;
            this.LJIIJ = null;
            if (z) {
                LJIIZILJ(LoadState.ERROR, ChunkStreamSignal.ERROR, null, LJIILLIIL(), new ChunkStreamEndAtIllegalStateException());
            }
            LJIIZILJ(LoadState.FINISH, ChunkStreamSignal.FINISH, null, LJIILLIIL(), null);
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
            this.LJ.LIZJ = null;
            this.LJIIJ = null;
            LJIIZILJ(LoadState.ERROR, ChunkStreamSignal.ERROR, null, LJIILLIIL(), null);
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
                LJIJJ(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_hit_ack";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            ChunkStreamSignal chunkStreamSignal = ChunkStreamSignal.FORECAST_HIT;
            LJIJ(chunkStreamSignal, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.FAST, true);
            LJIIZILJ(LoadState.SUCCESS, chunkStreamSignal, this.LJIIJ, LJIILLIIL(), null);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIIJ(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onMissSignalReceived");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onMissSignalReceived");
            this.LJIIJ = null;
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJJ(c898510Z6o.LIZIZ());
                ChunkMetrics chunkMetricsLIZIZ = c898510Z6o.LIZIZ();
                chunkMetricsLIZIZ.getClass();
                chunkMetricsLIZIZ.LJIJJ = "type_miss_ack";
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            LJIJ(ChunkStreamSignal.FORECAST_MISS, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.FAST, false);
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        public final void LJIILIIL(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onRealDataReceivedAfterMiss");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onRealDataReceivedAfterMiss");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                LJIJJ(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            if (((Boolean) ChunkStreamAfterMissPriorityEnhanceExp.LIZ.getValue()).booleanValue()) {
                LJIJ(ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.FAST, true);
            } else {
                LJIJ(ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.NORMAL, true);
            }
            LJIIZILJ(LoadState.SUCCESS, ChunkStreamSignal.ON_REAL_DATA_RECEIVED_AFTER_MISS, data, LJIILLIIL(), null);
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
                LJIJJ(c898510Z6o.LIZIZ());
                SearchResultShowEvent searchResultShowEvent2 = this.LJII;
                if (searchResultShowEvent2 != null) {
                    searchResultShowEvent2.LIZIZ(c898510Z6o.LIZIZ());
                }
            }
            if (((Boolean) ChunkStreamSequentialDataPriorityLowerExp.LIZ.getValue()).booleanValue()) {
                LJIJ(ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.SLOW, false);
            } else if (this.LJIIJ == null) {
                LJIJ(ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.NORMAL, false);
            } else {
                LJIJ(ChunkStreamSignal.ON_SEQUENTIAL_REAL_DATA_RECEIVED, data, LJIILLIIL(), PriorityHandlerNew.EmergencyLevel.SLOW, false);
            }
        }

        @Override // com.bytedance.android.chunkstreamprediction.statemachine.ChunkStateMachine
        /* renamed from: LJIIJJI */
        public final void onNext(T data) {
            Intrinsics.checkNotNullParameter(data, "data");
            if (this.isDeprecated) {
                return;
            }
            SearchResultShowEvent searchResultShowEvent = this.LJII;
            if (searchResultShowEvent != null) {
                searchResultShowEvent.LIZ("ChunkStateMachineImpl.onNext");
            }
            CachalotALog.LJ(this.LJIIIIZZ, "ChunkStateMachineImpl.onNext");
            if (data instanceof C898510Z6o) {
                C898510Z6o c898510Z6o = (C898510Z6o) data;
                int i = this.LJIIJJI;
                this.LJIIJJI = i + 1;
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

        public ChunkStateMachineImplNew(ChunkStreamNetworkCoreNew<T> core, RequestType requestType, Map<String, ? extends Object> requestParams, SearchResultShowEvent searchResultShowEvent) {
            Intrinsics.checkNotNullParameter(core, "core");
            Intrinsics.checkNotNullParameter(requestType, "requestType");
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            this.LJ = core;
            this.LJFF = requestType;
            this.LJI = requestParams;
            this.LJII = searchResultShowEvent;
            this.LJIIIIZZ = "ChunkStateMachineImplNew";
        }

        public final void LJIIZILJ(LoadState loadState, ChunkStreamSignal chunkStreamSignal, C1IR8 c1ir8, C1184690gpE c1184690gpE, ChunkStreamEndAtIllegalStateException chunkStreamEndAtIllegalStateException) {
            C1196770h8i<C0Z16> c1196770h8i = this.LJ.LIZLLL;
            RequestType requestType = this.LJFF;
            C1196770h8i.LJ(c1196770h8i, new C0Z16(requestType, loadState, ResponseType.CHUNK_STREAM, c1184690gpE.LIZ, c1184690gpE.LIZIZ, c1184690gpE.LIZJ, new C1184710gpG(requestType, chunkStreamSignal, c1ir8, c1184690gpE), chunkStreamEndAtIllegalStateException));
        }

        public final void LJIJ(ChunkStreamSignal chunkStreamSignal, T t2, C1184690gpE c1184690gpE, PriorityHandlerNew.EmergencyLevel emergencyLevel, boolean z) {
            final C1108590eqU<C1184710gpG<T>> c1108590eqU = this.LJ.LJFF;
            final C1184710gpG c1184710gpG = new C1184710gpG(this.LJFF, chunkStreamSignal, t2, c1184690gpE);
            final ALambdaS86S0210000_26 aLambdaS86S0210000_26 = new ALambdaS86S0210000_26((C1IR8) t2, z, (boolean) this, (ChunkStateMachineImplNew<boolean>) 0);
            c1108590eqU.getClass();
            Intrinsics.checkNotNullParameter(emergencyLevel, "emergencyLevel");
            PriorityHandlerNew priorityHandlerNew = c1108590eqU.LIZIZ;
            Runnable runnable = new Runnable() { // from class: X.0eqT
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
                @Override // java.lang.Runnable
                public final void run() {
                    C1108590eqU<Object> c1108590eqU2 = c1108590eqU;
                    ?? r2 = c1184710gpG;
                    c1108590eqU2.LIZJ = r2;
                    Iterator<Observer<Object>> it = c1108590eqU2.LIZ.iterator();
                    while (it.hasNext()) {
                        it.next().onChanged(r2);
                    }
                    aLambdaS86S0210000_26.invoke();
                }
            };
            priorityHandlerNew.getClass();
            int iIdentityHashCode = System.identityHashCode(runnable);
            if (emergencyLevel == PriorityHandlerNew.EmergencyLevel.FAST) {
                synchronized (priorityHandlerNew) {
                    if (priorityHandlerNew.r) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isFirstRun, enqueue ");
                        sb.append(iIdentityHashCode);
                        sb.append(", normal schedule FLUSH_FAST_TASKS ");
                        sb.append(priorityHandlerNew.w);
                        CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb));
                        priorityHandlerNew.r = false;
                        ((ArrayList) priorityHandlerNew.f12134t).add(runnable);
                        priorityHandlerNew.post(priorityHandlerNew.v);
                    } else if (((ArrayList) priorityHandlerNew.f12134t).isEmpty()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("fastTaskList is empty, enqueue ");
                        sb2.append(iIdentityHashCode);
                        sb2.append(", fast schedule FLUSH_FAST_TASKS ");
                        sb2.append(priorityHandlerNew.w);
                        CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb2));
                        ((ArrayList) priorityHandlerNew.f12134t).add(runnable);
                        QmiHandler.postAtFrontOfQueue2(priorityHandlerNew, priorityHandlerNew.v);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("fastTaskList is not empty, enqueue ");
                        sb3.append(iIdentityHashCode);
                        CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb3));
                        ((ArrayList) priorityHandlerNew.f12134t).add(runnable);
                    }
                }
                return;
            }
            if (emergencyLevel == PriorityHandlerNew.EmergencyLevel.SLOW) {
                synchronized (priorityHandlerNew) {
                    if (priorityHandlerNew.s) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("should pend slow task, enqueue ");
                        sb4.append(iIdentityHashCode);
                        CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb4));
                        ((ArrayList) priorityHandlerNew.u).add(runnable);
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("should not pend slow tasks, normal post ");
                        sb5.append(iIdentityHashCode);
                        CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb5));
                        priorityHandlerNew.post(runnable);
                    }
                }
                return;
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("normal post ");
            sb6.append(iIdentityHashCode);
            CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb6));
            priorityHandlerNew.post(runnable);
        }
    }

    static {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        if (C012B.LIZ) {
            transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(1, (Runtime.getRuntime().availableProcessors() * 2) + 1, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        } else {
            transmitThreadPoolExecutor = null;
        }
        LJIIIIZZ = transmitThreadPoolExecutor;
    }

    @Override // X.AbstractC1184590gp4, X.InterfaceC1184600gp5
    public final void cancel() {
        LIZLLL();
        ChunkStateMachineImplNew chunkStateMachineImplNew = this.LJII;
        if (chunkStateMachineImplNew != null) {
            chunkStateMachineImplNew.LIZJ();
        }
        PriorityHandlerNew priorityHandlerNew = this.LJFF.LIZIZ;
        synchronized (priorityHandlerNew) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset handler, slowTaskList.size: ");
            sb.append(((ArrayList) priorityHandlerNew.u).size());
            sb.append(", fastTaskList.size: ");
            sb.append(((ArrayList) priorityHandlerNew.f12134t).size());
            CachalotALog.LJII("PriorityHandler", StringBuilderCache.release(sb), null);
            ((ArrayList) priorityHandlerNew.u).clear();
            ((ArrayList) priorityHandlerNew.f12134t).clear();
            priorityHandlerNew.s = true;
            priorityHandlerNew.r = true;
            QmiHandler.removeCallbacksAndMessages2(priorityHandlerNew, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChunkStreamNetworkCoreNew(CachalotRefactorNetworkModule$chunkStreamNetworkCore$1$chunkNetworkApi$1 api) {
        super(api, ResponseType.CHUNK_STREAM);
        Intrinsics.checkNotNullParameter(api, "api");
        this.LJFF = new C1108590eqU<>();
        this.LJI = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1184600gp5
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, final Observer<C1184720gpH<T>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (observer instanceof C085R) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0h8p
                public final /* synthetic */ ChunkStreamNetworkCoreNew<T> a;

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
            return;
        }
        C1108590eqU<C1184710gpG<T>> c1108590eqU = this.LJFF;
        c1108590eqU.getClass();
        c1108590eqU.LIZ.add(new C1108570eqS(lifecycleOwner, observer, c1108590eqU));
        C1184710gpG<T> c1184710gpG = c1108590eqU.LIZJ;
        if (c1184710gpG == null) {
            return;
        }
        Intrinsics.checkNotNull(c1184710gpG);
        observer.onChanged(c1184710gpG);
    }

    @Override // X.AbstractC1184590gp4, X.InterfaceC1184600gp5
    public final Pair<Task<?>, C1184690gpE> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p, Set<? extends C0Z4L> paramInterceptors, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, Set<? extends InterfaceC1183870gnu> requestTaskPrefetchers, SearchResultShowEvent searchResultShowEvent) {
        C1894860zIf c1894860zIfLIZ;
        C1894860zIf c1894860zIfLIZ2;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(requestTaskPrefetchers, "requestTaskPrefetchers");
        CachalotALog.LJ("ChunkStreamNetworkCoreNew", "ChunkStreamNetworkCore.doRequest");
        if (searchResultShowEvent != null) {
            searchResultShowEvent.LIZ("ChunkStreamNetworkCore.doRequest");
        }
        Pair<Task<?>, C1184690gpE> pairLIZ = super.LIZ(requestType, params, c0z0p, paramInterceptors, responseHandlers, requestTaskPrefetchers, searchResultShowEvent);
        Task<?> first = pairLIZ.getFirst();
        C1184690gpE second = pairLIZ.getSecond();
        ChunkStateMachineImplNew chunkStateMachineImplNew = new ChunkStateMachineImplNew(this, requestType, params, searchResultShowEvent);
        chunkStateMachineImplNew.LJIILL(1);
        Intrinsics.checkNotNullParameter(second, "<set-?>");
        chunkStateMachineImplNew.LJIIIZ = second;
        this.LJII = chunkStateMachineImplNew;
        long j = C898980Z8j.LIZ;
        Executor executor = LJIIIIZZ;
        if (executor == null) {
            executor = Task.BACKGROUND_EXECUTOR;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type bolts.Task<com.bytedance.android.chunkstreamprediction.network.ChunkDataStream<T of com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCoreNew>>");
        AContinuationS16S0200100_26 aContinuationS16S0200100_26 = new AContinuationS16S0200100_26(j, objectRef, executor, 1);
        C1894850zIe c1894850zIe = second.LJ;
        if (c1894850zIe != null) {
            c1894860zIfLIZ = c1894850zIe.LIZ();
        } else {
            c1894860zIfLIZ = null;
        }
        Task<TContinuationResult> taskContinueWith = first.continueWith(aContinuationS16S0200100_26, c1894860zIfLIZ);
        AContinuationS0S0900000_26 aContinuationS0S0900000_26 = new AContinuationS0S0900000_26(objectRef, searchResultShowEvent, this, requestType, params, c0z0p, second, first, chunkStateMachineImplNew, 1);
        C1894850zIe c1894850zIe2 = second.LJ;
        if (c1894850zIe2 != null) {
            c1894860zIfLIZ2 = c1894850zIe2.LIZ();
        } else {
            c1894860zIfLIZ2 = null;
        }
        taskContinueWith.continueWith(aContinuationS0S0900000_26, executor, c1894860zIfLIZ2);
        return new Pair<>(first, second);
    }
}
