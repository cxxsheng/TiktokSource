package com.bytedance.locallife.tempo2.pipeline;

import X.AbstractC1869420ydd;
import X.C0NO1;
import X.C1869320ydT;
import X.C1869330ydU;
import X.C1869390yda;
import X.C1869440ydf;
import X.C1869460ydh;
import X.C1869470ydi;
import X.C1869690ye4;
import X.C1869750yeA;
import X.C1869810yeG;
import X.C1870040yed;
import X.C1870150yeo;
import X.C1870200yet;
import X.C1870220yev;
import X.C977350bQo;
import X.C996070bv0;
import X.C996100bv3;
import X.InterfaceC1869510ydm;
import X.InterfaceC1869760yeB;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Choreographer;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.pipeline.task.NotificationsTaskKt;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.utils.ThreadUtils;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS164S1200000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes32.dex */
public final class DefaultPipeLineController {
    public static final DefaultPipeLineController LIZ = new DefaultPipeLineController();

    public static void LIZLLL(String templateUrl, C1870200yet engine) {
        Intrinsics.checkNotNullParameter(templateUrl, "templateUrl");
        Intrinsics.checkNotNullParameter(engine, "engine");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        BuildersKt__Builders_commonKt.launch$default(engine.LJIILL, null, null, new DefaultPipeLineController$preloadTemplate$1(C1869330ydU.LIZ(engine, null, null, null, null, false, PreloadMode.PART, null, null), templateUrl, jElapsedRealtime, null), 3, null);
    }

    public static void LJFF(TempoView rootView, C1869440ydf updateRequest, Function2 function2) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(updateRequest, "updateRequest");
        if (rootView.getViewLoadConfig$tempo2_core_release() == null) {
            function2.invoke(null, new IllegalStateException("no load before"));
            return;
        }
        TempoTemplateCard tempoTemplateCard = rootView.getTempoTemplateCard();
        if (tempoTemplateCard == null) {
            function2.invoke(null, new IllegalStateException("no load or in load state now"));
            return;
        }
        Context context = rootView.getContext();
        C1869320ydT c1869320ydT = tempoTemplateCard.LIZJ;
        C1869390yda.LIZ("TempoUpdate", new ALambdaS311S0300000_37(rootView, tempoTemplateCard, updateRequest, 17));
        rootView.getTaskDispatcher().LIZ(new DefaultPipeLineController$update$2(updateRequest, tempoTemplateCard, context, rootView, c1869320ydT, function2, null), c1869320ydT.LIZLLL);
    }

    public static void LJ(C1869460ydh loadResource, TempoEngine tempoEngine, C1870040yed c1870040yed, int i) {
        InterfaceC1869760yeB c1869750yeA = c1870040yed;
        TempoEngine tempoEngine2 = tempoEngine;
        C1869320ydT c1869320ydTLIZ = null;
        if ((i & 2) != 0) {
            tempoEngine2 = null;
        }
        if ((i & 4) != 0) {
            c1869750yeA = null;
        }
        Intrinsics.checkNotNullParameter(loadResource, "loadResource");
        if (tempoEngine2 != null) {
            c1869320ydTLIZ = C1869330ydU.LIZ(tempoEngine2, null, null, null, null, false, PreloadMode.PART, null, null);
        }
        if (c1869750yeA == null) {
            if (c1869320ydTLIZ != null) {
                c1869750yeA = new C1869750yeA(c1869320ydTLIZ);
            } else {
                return;
            }
        }
        c1869750yeA.LIZ(new DefaultPipeLineController$preloadUntilProtoTree$1(loadResource, c1869750yeA, c1869320ydTLIZ, tempoEngine2, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.AbstractC1869420ydd r25, X.InterfaceC1869760yeB r26, X.C1869320ydT r27, com.bytedance.locallife.tempo2.engine.TempoEngine r28, kotlin.coroutines.Continuation<? super kotlin.Unit> r29) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController.LIZ(X.0ydd, X.0yeB, X.0ydT, com.bytedance.locallife.tempo2.engine.TempoEngine, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static boolean LIZIZ(String str, InterfaceC1869510ydm interfaceC1869510ydm, C1869320ydT c1869320ydT, TempoView tempoView, Function3 function3, C1869810yeG c1869810yeG) {
        if (interfaceC1869510ydm.isCancelled()) {
            C1869390yda.LIZ("TempoLoad", new ALambdaS164S1200000_37(c1869320ydT, interfaceC1869510ydm, str, 4));
            if (c1869320ydT.LJIIJ == PreloadMode.FULL) {
                c1869320ydT.LJFF.LJFF("is_cancelled", ProfileManager.VERSION);
                NotificationsTaskKt.LIZ(c1869320ydT, tempoView, null);
            }
            if (function3 != null) {
                function3.invoke(c1869320ydT, null, "directly_called_by_main_or_other_thread");
            }
            if (c1869810yeG != null) {
                c1869810yeG.LIZ();
                return true;
            }
            return true;
        }
        return false;
    }

    public static C1869470ydi LIZJ(AbstractC1869420ydd loadResource, long j, final TempoView rootView, Map data, Map globalProps, C996070bv0 viewLoadConfig, final C996100bv3 c996100bv3, C1869810yeG c1869810yeG, final Function2 function2) {
        C1870150yeo c1870150yeo;
        C1870150yeo c1870150yeo2;
        StretchTree stretchTree;
        String rootId;
        NodeHolder nodeHolder;
        View viewLJIILL;
        Intrinsics.checkNotNullParameter(loadResource, "loadResource");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(viewLoadConfig, "viewLoadConfig");
        C1869390yda.LIZ("TempoLoad", new ALambdaS562S0200000_37(viewLoadConfig, loadResource, 82));
        final C1869470ydi c1869470ydi = new C1869470ydi(loadResource);
        long jCurrentTimeMillis = System.currentTimeMillis();
        rootView.setLayoutRequestInteceptor(false);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (viewLoadConfig.LJII == null) {
            Set<Integer> set = C977350bQo.LIZ;
            C977350bQo.LIZ.add(Integer.valueOf(rootView.hashCode()));
            booleanRef.element = true;
        }
        final TempoTemplateCard tempoTemplateCard = rootView.getTempoTemplateCard();
        final long j2 = rootView.getLoadedCount().get();
        ConcurrentHashMap<String, NodeHolder> nodeHolderMap = rootView.getNodeHolderMap();
        Boolean boolValueOf = null;
        if (viewLoadConfig.LJ && viewLoadConfig.LJFF && tempoTemplateCard != null && (stretchTree = tempoTemplateCard.LJIIIIZZ) != null && (rootId = stretchTree.getRootId()) != null && (nodeHolder = nodeHolderMap.get(rootId)) != null && (viewLJIILL = nodeHolder.LJIILL()) != null) {
            viewLJIILL.setVisibility(4);
        }
        if (c996100bv3 != null) {
            if (c996100bv3.LJII == null) {
                if (c996100bv3 != null) {
                    TempoEngine tempoEngine = rootView.getTempoEngine();
                    if (tempoEngine != null && (c1870150yeo2 = tempoEngine.LJFF) != null) {
                        boolValueOf = Boolean.valueOf(c1870150yeo2.LIZ);
                    }
                    c996100bv3.LJII = boolValueOf;
                }
            } else if (Intrinsics.areEqual(c996100bv3.LJII, Boolean.TRUE)) {
                TempoEngine tempoEngine2 = rootView.getTempoEngine();
                if (tempoEngine2 != null && (c1870150yeo = tempoEngine2.LJFF) != null) {
                    boolValueOf = Boolean.valueOf(c1870150yeo.LIZ);
                }
                c996100bv3.LJII = boolValueOf;
            }
            if (Intrinsics.areEqual(c996100bv3.LJII, Boolean.TRUE) && c996100bv3.LJI && rootView.getChildCount() > 0) {
                rootView.H = Integer.valueOf(rootView.getWidth());
                rootView.I = Integer.valueOf(rootView.getHeight());
                rootView.setLayoutRequestInteceptor(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootView);
            }
        }
        rootView.getTaskDispatcher().LIZ(new DefaultPipeLineController$mainLoad$1(c1869810yeG, rootView, new Function3<C1869320ydT, List<? extends C1869690ye4>, String, Unit>() { // from class: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$load$mainLoadLogic$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C1869320ydT c1869320ydT, List<? extends C1869690ye4> list, String str) {
                PreloadMode preloadMode;
                boolean z;
                final C1869320ydT c1869320ydT2 = c1869320ydT;
                final List<? extends C1869690ye4> list2 = list;
                final String str2 = str;
                if (c1869320ydT2 != null) {
                    preloadMode = c1869320ydT2.LJIIJ;
                } else {
                    preloadMode = null;
                }
                if (preloadMode == PreloadMode.FULL) {
                    z = true;
                } else {
                    z = false;
                }
                final C996100bv3 c996100bv32 = c996100bv3;
                final Ref.BooleanRef booleanRef2 = booleanRef;
                final TempoView tempoView = rootView;
                final Function2<InterfaceC1869510ydm, C1869320ydT, Unit> function22 = function2;
                final C1869470ydi c1869470ydi2 = c1869470ydi;
                final TempoTemplateCard tempoTemplateCard2 = tempoTemplateCard;
                final long j3 = j2;
                ThreadUtils.Companion.LIZIZ(z, null, c996100bv32, new Function1<String, Unit>() { // from class: com.bytedance.locallife.tempo2.pipeline.DefaultPipeLineController$load$mainLoadLogic$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                        boolean z2 = booleanRef2.element;
                        TempoView tempoView2 = tempoView;
                        C1869320ydT c1869320ydT3 = c1869320ydT2;
                        Function2<InterfaceC1869510ydm, C1869320ydT, Unit> function23 = function22;
                        C1869470ydi c1869470ydi3 = c1869470ydi2;
                        String str4 = str2;
                        C996100bv3 c996100bv33 = c996100bv32;
                        TempoTemplateCard tempoTemplateCard3 = tempoTemplateCard2;
                        List<C1869690ye4> list3 = list2;
                        long j4 = j3;
                        if (z2) {
                            Set<Integer> set2 = C977350bQo.LIZ;
                            C977350bQo.LIZ.remove(Integer.valueOf(tempoView2.hashCode()));
                        }
                        if (c1869320ydT3 == null) {
                            if (function23 != null) {
                                function23.invoke(c1869470ydi3, null);
                            }
                        } else if (c1869320ydT3.LJIIJ != PreloadMode.FULL && !c1869470ydi3.LIZIZ) {
                            if (!Intrinsics.areEqual(str4, "next_frame_animation") && c996100bv33 != null && Intrinsics.areEqual(c996100bv33.LIZJ, Boolean.TRUE)) {
                                C1870220yev.LIZLLL().LJIIIIZZ();
                                C0NO1.LIZ.LIZ();
                            }
                            tempoView2.getTaskDispatcher().LIZ(new DefaultPipeLineController$scriptLoad$1(c1869470ydi3, function23, c1869320ydT3, tempoView2, tempoTemplateCard3, list3, j4, null), true);
                        } else if (function23 != null) {
                            function23.invoke(c1869470ydi3, c1869320ydT3);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return Unit.INSTANCE;
            }
        }, viewLoadConfig, jCurrentTimeMillis, j, c1869470ydi, loadResource, nodeHolderMap, data, globalProps, c996100bv3, tempoTemplateCard, null), viewLoadConfig.LJ);
        if (c996100bv3 != null && Intrinsics.areEqual(c996100bv3.LJ, Boolean.TRUE) && viewLoadConfig.LJII == null) {
            Set<Integer> set2 = C977350bQo.LIZ;
            if (!C977350bQo.LIZIZ && Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                C977350bQo.LIZIZ = true;
                new Ref.LongRef();
                new Ref.LongRef();
                new Ref.IntRef();
                Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0bxb
                    @Override // android.view.Choreographer.FrameCallback
                    public final void doFrame(long j3) {
                        C1870400yfD.LIZ.LIZIZ("next_frame_animation");
                        Set<Integer> loadingTempoViewSet = C977350bQo.LIZ;
                        Intrinsics.checkNotNullExpressionValue(loadingTempoViewSet, "loadingTempoViewSet");
                        if (!(!loadingTempoViewSet.isEmpty()) && C977350bQo.LIZIZ) {
                            C977350bQo.LIZIZ = false;
                        }
                        if (C977350bQo.LIZIZ) {
                            Choreographer.getInstance().postFrameCallback(this);
                        }
                    }
                });
            }
        }
        return c1869470ydi;
    }
}
