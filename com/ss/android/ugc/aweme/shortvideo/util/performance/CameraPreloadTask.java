package com.ss.android.ugc.aweme.shortvideo.util.performance;

import X.AbstractC702740Raf;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.PreloadVESoImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.ToolsPreloadConfig;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.performance.CameraPreloadTask;
import com.ss.android.ugc.aweme.shortvideo.util.performance.RecordNitaView;
import com.ss.android.ugc.aweme.toolbar.ToolbarOptimizeRecordMaxItemCount;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class CameraPreloadTask {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(638));
    public static List<AbstractC702740Raf> LIZIZ;
    public static volatile boolean LIZJ;

    public static void LIZIZ(final int i) {
        if (LIZJ) {
            return;
        }
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Executor) value).execute(new Runnable() { // from class: X.0Rag
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = CameraPreloadTask.LIZ;
                CameraPreloadTask.LIZJ = true;
                Lazy lazy2 = CameraPreloadTask.LIZ;
                if (CameraPreloadTask.LIZIZ == null) {
                    ArrayList arrayList = new ArrayList();
                    CameraPreloadTask.LIZIZ = arrayList;
                    arrayList.add(new AbstractC702740Raf() { // from class: X.0QuL
                        public static long LIZJ = -1;

                        @Override // X.AbstractC702740Raf
                        public final int LIZ() {
                            return ((Number) ToolsPreloadConfig.LIZLLL.getValue()).intValue();
                        }

                        @Override // X.AbstractC702740Raf
                        public final void LIZIZ(int i2) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long noDataConfig = 2000;
                            if (i2 == 3) {
                                noDataConfig = 2000 + ToolsPreloadConfig.LIZLLL().getNoDataConfig();
                            }
                            if (jCurrentTimeMillis - LIZJ > noDataConfig) {
                                LIZJ = jCurrentTimeMillis;
                                if (ToolsPreloadConfig.LIZIZ(false, false)) {
                                    Nita nita = Nita.INSTANCE;
                                    nita.getClass();
                                    if (!Nita.LJIIJJI(R.layout.__res_0x7f0d01a1, null, "RecordNitaViewTag")) {
                                        Nita.LJ(null, "RecordNitaViewTag");
                                        Nita.LJ(null, "ToolbarItemNitaViewTag");
                                        Nita.LJ(null, "ToolbarItemNitaViewTagV3");
                                        ToolsLogUtil.i(C1339120kqJ.LIZIZ, "RecordNitaInflate");
                                        nita.addNitaView(new RecordNitaView());
                                        nita.preCreateView("RecordNitaViewTag", 1, null);
                                        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0QuK
                                            @Override // com.bytedance.nita.api.INitaView
                                            public final int theme() {
                                                return 0;
                                            }

                                            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                                            public final String viewTag() {
                                                return "ToolbarItemNitaViewTagV3";
                                            }

                                            @Override // com.bytedance.nita.api.INitaView
                                            public final NitaSchdulerType schdulerType() {
                                                return NitaSchdulerType.AT_ONCE;
                                            }

                                            @Override // com.bytedance.nita.api.INitaView
                                            public final int[] layoutResIds() {
                                                return new int[]{R.layout.__res_0x7f0d02b8};
                                            }
                                        });
                                        nita.preCreateView("ToolbarItemNitaViewTagV3", ((Number) ToolbarOptimizeRecordMaxItemCount.LIZ.getValue()).intValue() + 2, null);
                                        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0QuJ
                                            @Override // com.bytedance.nita.api.INitaView
                                            public final int[] layoutResIds() {
                                                return new int[]{R.layout.__res_0x7f0d3772};
                                            }

                                            @Override // com.bytedance.nita.api.INitaView
                                            public final int theme() {
                                                return 0;
                                            }

                                            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
                                            public final String viewTag() {
                                                return "ToolbarItemNitaViewTag";
                                            }

                                            @Override // com.bytedance.nita.api.INitaView
                                            public final NitaSchdulerType schdulerType() {
                                                return NitaSchdulerType.AT_ONCE;
                                            }
                                        });
                                        nita.preCreateView("ToolbarItemNitaViewTag", 11, null);
                                    }
                                }
                            }
                        }
                    });
                    List<AbstractC702740Raf> list = CameraPreloadTask.LIZIZ;
                    if (list != null) {
                        ((ArrayList) list).add(new AbstractC702740Raf() { // from class: X.0Rah
                            @Override // X.AbstractC702740Raf
                            public final int LIZ() {
                                return ((Number) ToolsPreloadConfig.LJ.getValue()).intValue();
                            }

                            /* JADX WARN: Type inference failed for: r0v8, types: [T, kotlin.Unit] */
                            @Override // X.AbstractC702740Raf
                            public final void LIZIZ(int i2) {
                                CallScope callScope = new CallScope();
                                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                                if (!callScope.getHasMatched()) {
                                    callScope.getCallResult().value = Unit.INSTANCE;
                                }
                                callScope.getCallResult();
                                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                                C1G59.LJIILIIL(c530450KkS, "camera preLoad so start");
                                if (i2 <= 2 && ToolsPreloadConfig.LIZLLL().getShrinkPreloadVESDK() == 2) {
                                    C2317371Fga.LJ();
                                } else {
                                    PreloadVESoImpl.LJFF.getValue().preLoadVESo();
                                }
                                C1G59.LJIILIIL(c530450KkS, "camera preLoad so end");
                            }
                        });
                    }
                }
                int i2 = i;
                List<AbstractC702740Raf> list2 = CameraPreloadTask.LIZIZ;
                if (list2 != null) {
                    Iterator it = ((ArrayList) list2).iterator();
                    while (it.hasNext()) {
                        AbstractC702740Raf abstractC702740Raf = (AbstractC702740Raf) it.next();
                        if (!abstractC702740Raf.LIZIZ || !abstractC702740Raf.LIZ) {
                            if (abstractC702740Raf.LIZ() >= i2) {
                                abstractC702740Raf.LIZIZ = true;
                                abstractC702740Raf.LIZIZ(i2);
                            }
                        }
                    }
                }
                Lazy lazy3 = CameraPreloadTask.LIZ;
                CameraPreloadTask.LIZJ = false;
            }
        });
    }

    @JvmStatic
    public static final void LIZ(boolean z, int i, boolean z2, boolean z3, boolean z4) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke playCounts:");
        sb.append(i);
        sb.append(" backEnd:");
        sb.append(z2);
        sb.append(" touchShoot:");
        sb.append(z3);
        sb.append(" clickShoot:");
        sb.append(z4);
        StringBuilderCache.release(sb);
        if (z || i == 1) {
            return;
        }
        if (z2) {
            LIZIZ(3);
        } else if (z3) {
            LIZIZ(1);
        } else {
            if (!z4) {
                return;
            }
            LIZIZ(1);
        }
    }
}
