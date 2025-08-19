package com.bytedance.locallife.tempo2.expose;

import X.C1759050vlc;
import X.C1759060vld;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1869800yeF;
import X.C1870410yfE;
import X.C1870670yfe;
import X.C1870680yff;
import X.C1874110ylC;
import X.InterfaceC1869540ydp;
import X.InterfaceC1870430yfG;
import X.InterfaceC1871030ygE;
import android.graphics.Rect;
import android.util.Pair;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ExposureManager {
    public final TempoTemplateCard LIZ;
    public final CopyOnWriteArrayList<NodeHolder> LIZIZ;
    public final Lazy LIZJ;
    public final TransmitHandler LIZLLL;
    public final C1870670yfe LJ;
    public final AtomicBoolean LJFF;
    public final AtomicBoolean LJI;
    public final ExposureManager$detachAction$1 LJII;
    public final ExposureManager$rootAttachListener$1 LJIIIIZZ;
    public final Rect LJIIIZ;

    public final void LIZ() {
        if (this.LJFF.compareAndSet(true, false)) {
            C1870410yfE c1870410yfE = (C1870410yfE) this.LIZJ.getValue();
            C1870670yfe listener = this.LJ;
            c1870410yfE.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            c1870410yfE.LIZLLL.remove(listener);
            if (c1870410yfE.LIZLLL.isEmpty()) {
                c1870410yfE.LIZJ = false;
                QmiHandler.removeCallbacks2(c1870410yfE.LJ, c1870410yfE.LJFF);
            }
        }
    }

    public final void LJ() {
        if (this.LJI.get() && (!this.LIZIZ.isEmpty()) && this.LJFF.compareAndSet(false, true)) {
            C1869390yda.LIZ("ExposureManagerLog", new ALambdaS868S0100000_37(this, 236));
            C1870410yfE c1870410yfE = (C1870410yfE) this.LIZJ.getValue();
            C1870670yfe listener = this.LJ;
            c1870410yfE.getClass();
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (!c1870410yfE.LIZIZ) {
                if (!c1870410yfE.LIZLLL.contains(listener)) {
                    c1870410yfE.LIZLLL.add(listener);
                }
                if (!c1870410yfE.LIZJ && !c1870410yfE.LIZJ) {
                    c1870410yfE.LIZJ = true;
                    c1870410yfE.LIZ(c1870410yfE.LIZ);
                }
            }
            final ALambdaS868S0100000_37 aLambdaS868S0100000_37 = new ALambdaS868S0100000_37(this, 237);
            this.LIZLLL.post(new Runnable() { // from class: X.0JaS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS868S0100000_37.invoke();
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL() {
        boolean z;
        InterfaceC1871030ygE interfaceC1871030ygE;
        StretchNode nodeData;
        final float fWidth;
        boolean z2;
        InterfaceC1869540ydp vmRuntime;
        char c;
        String instanceId;
        InterfaceC1871030ygE interfaceC1871030ygE2;
        StretchNode nodeData2;
        float f;
        InterfaceC1869540ydp vmRuntime2;
        char c2;
        String instanceId2;
        InterfaceC1871030ygE interfaceC1871030ygE3;
        StretchNode nodeData3;
        if (this.LIZIZ.isEmpty()) {
            LIZ();
            return;
        }
        String str = this.LIZ.LIZIZ;
        int i = 0;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LogMonitor logMonitor = this.LIZ.LIZJ.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("模版：");
            sb.append(this.LIZ.LIZJ.LJIIJJI);
            sb.append("带有精准曝光的Component，需要配置exposureUniqueId");
            logMonitor.logError("ExposureManager", 400, StringBuilderCache.release(sb), new Pair[0]);
            return;
        }
        Iterator<NodeHolder> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            final NodeHolder next = it.next();
            String str2 = next.LJ;
            if (str2 != null && str2.length() != 0) {
                final View viewLJIILL = next.LJIILL();
                if (viewLJIILL != 0) {
                    KeyEvent.Callback callbackLJIILL = next.LJIILL();
                    if ((callbackLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) callbackLJIILL) != null && (nodeData = interfaceC1871030ygE.getNodeData()) != null) {
                        List<C1759050vlc> exposureItems = nodeData.getExposureItems();
                        C1759060vld disExposureItem = nodeData.getDisExposureItem();
                        if (exposureItems != null && !exposureItems.isEmpty()) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(this.LIZ.LIZIZ);
                            sb2.append(':');
                            sb2.append(next.LJ);
                            C1870680yff c1870680yffLIZIZ = LIZIZ(next, StringBuilderCache.release(sb2));
                            float f2 = c1870680yffLIZIZ.LIZIZ;
                            if (viewLJIILL.getVisibility() == 0 && viewLJIILL.getGlobalVisibleRect(this.LJIIIZ)) {
                                fWidth = ((float) (((this.LJIIIZ.width() * this.LJIIIZ.height()) * 1.0d) / (viewLJIILL.getWidth() * viewLJIILL.getHeight()))) * 100.0f;
                            } else {
                                fWidth = 0.0f;
                            }
                            C1869390yda.LIZ("ExposureManagerDetailLog", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.expose.ExposureManager$tryExposure$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ String invoke() {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("curExposureRatio:");
                                    sb3.append(fWidth);
                                    sb3.append(",tempoKey:");
                                    sb3.append(next.LJ);
                                    sb3.append(",view:");
                                    sb3.append(viewLJIILL);
                                    return StringBuilderCache.release(sb3);
                                }
                            });
                            if (f2 == -1.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2 && fWidth <= 0.0f) {
                                if (disExposureItem != null) {
                                    C1869390yda.LIZ("ExposureManagerLog", new ALambdaS311S0300000_37(this, next, disExposureItem, 16));
                                    TempoView tempoView = next.LJIILIIL;
                                    if (tempoView != null && (vmRuntime2 = tempoView.getVmRuntime()) != null) {
                                        Object[] objArr = new Object[3];
                                        if ((viewLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE3 = (InterfaceC1871030ygE) viewLJIILL) != null && (nodeData3 = interfaceC1871030ygE3.getNodeData()) != null) {
                                            instanceId2 = nodeData3.getInstanceId();
                                            c2 = 0;
                                        } else {
                                            c2 = 0;
                                            instanceId2 = null;
                                        }
                                        objArr[c2] = instanceId2;
                                        objArr[1] = disExposureItem.LIZ;
                                        kotlin.Pair[] pairArr = new kotlin.Pair[2];
                                        pairArr[c2] = TuplesKt.to("ratio", Float.valueOf(fWidth));
                                        pairArr[1] = TuplesKt.to("tempoKey", next.LJ);
                                        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                                        Map<String, Object> mapLIZ = C1869800yeF.LIZ(next);
                                        if (mapLIZ != null) {
                                            mapMutableMapOf.put("nodeData", mapLIZ);
                                        }
                                        objArr[2] = mapMutableMapOf;
                                        vmRuntime2.LJII(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(objArr)));
                                    }
                                }
                                c1870680yffLIZIZ.LIZIZ = -1.0f;
                            } else {
                                float f3 = c1870680yffLIZIZ.LIZIZ;
                                float f4 = c1870680yffLIZIZ.LIZ;
                                if ((0.0f > f4 || f4 > f3) && fWidth > 0.0f && fWidth > f2) {
                                    final C1759050vlc c1759050vlc = null;
                                    for (C1759050vlc c1759050vlc2 : exposureItems) {
                                        float f5 = c1759050vlc2.LIZIZ;
                                        if (f5 > f2 && f5 <= fWidth) {
                                            if (c1759050vlc != null) {
                                                f = c1759050vlc.LIZIZ;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (f5 > f) {
                                                c1759050vlc = c1759050vlc2;
                                            }
                                        }
                                    }
                                    if (c1759050vlc != null) {
                                        C1869390yda.LIZ("ExposureManagerLog", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.expose.ExposureManager$tryExposure$1$4$1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ String invoke() {
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append(this.this$0.LIZ.LIZJ.LJIIJJI);
                                                sb3.append(":do ExposureAction,tempoKey:");
                                                sb3.append(next.LJ);
                                                sb3.append(",callbackName:");
                                                sb3.append(c1759050vlc.LIZ);
                                                sb3.append(",ratio:");
                                                sb3.append(fWidth);
                                                return StringBuilderCache.release(sb3);
                                            }
                                        });
                                        TempoView tempoView2 = next.LJIILIIL;
                                        if (tempoView2 != null && (vmRuntime = tempoView2.getVmRuntime()) != null) {
                                            Object[] objArr2 = new Object[3];
                                            if ((viewLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE2 = (InterfaceC1871030ygE) viewLJIILL) != null && (nodeData2 = interfaceC1871030ygE2.getNodeData()) != null) {
                                                instanceId = nodeData2.getInstanceId();
                                                c = 0;
                                            } else {
                                                c = 0;
                                                instanceId = null;
                                            }
                                            objArr2[c] = instanceId;
                                            objArr2[1] = c1759050vlc.LIZ;
                                            kotlin.Pair[] pairArr2 = new kotlin.Pair[2];
                                            pairArr2[c] = TuplesKt.to("ratio", Float.valueOf(fWidth));
                                            pairArr2[1] = TuplesKt.to("tempoKey", next.LJ);
                                            Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
                                            Map<String, Object> mapLIZ2 = C1869800yeF.LIZ(next);
                                            if (mapLIZ2 != null) {
                                                mapMutableMapOf2.put("nodeData", mapLIZ2);
                                            }
                                            objArr2[2] = mapMutableMapOf2;
                                            vmRuntime.LJII(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(objArr2)));
                                        }
                                        c1870680yffLIZIZ.LIZIZ = c1759050vlc.LIZIZ;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                LogMonitor logMonitor2 = this.LIZ.LIZJ.LJIIIIZZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("模版：");
                sb3.append(this.LIZ.LIZJ.LJIIJJI);
                sb3.append("带有精准曝光的Component，需要配置tempoKey");
                logMonitor2.logError("ExposureManager", 401, StringBuilderCache.release(sb3), new Pair[i]);
            }
            i = 0;
        }
    }

    public final void LJFF(NodeHolder nodeHolder) {
        Intrinsics.checkNotNullParameter(nodeHolder, "nodeHolder");
        if (this.LIZIZ.remove(nodeHolder)) {
            C1869390yda.LIZ("ExposureManagerLog", new ALambdaS562S0200000_37(this, nodeHolder, 81));
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.locallife.tempo2.expose.ExposureManager$rootAttachListener$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yfe] */
    /* JADX WARN: Type inference failed for: r0v9, types: [com.bytedance.locallife.tempo2.expose.ExposureManager$detachAction$1] */
    public ExposureManager(TempoTemplateCard tempoCard) {
        Intrinsics.checkNotNullParameter(tempoCard, "tempoCard");
        this.LIZ = tempoCard;
        this.LIZIZ = new CopyOnWriteArrayList<>();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS868S0100000_37(this, 239));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ExposureManager_<init>_handler");
        this.LIZLLL = transmitHandler;
        this.LJ = new InterfaceC1870430yfG() { // from class: X.0yfe
            @Override // X.InterfaceC1870430yfG
            public final void LIZ() {
                this.LIZ.LIZLLL();
            }
        };
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new AtomicBoolean(false);
        this.LJII = new Runnable() { // from class: com.bytedance.locallife.tempo2.expose.ExposureManager$detachAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                KeyEvent.Callback callbackLJIILL;
                InterfaceC1871030ygE interfaceC1871030ygE;
                StretchNode nodeData;
                InterfaceC1869540ydp vmRuntime;
                InterfaceC1871030ygE interfaceC1871030ygE2;
                StretchNode nodeData2;
                C1869390yda.LIZ("ExposureManagerLog", new ALambdaS868S0100000_37(this.a, 235));
                this.a.LJI.set(false);
                this.a.LIZ();
                ExposureManager exposureManager = this.a;
                if (!exposureManager.LIZIZ.isEmpty() && (str = exposureManager.LIZ.LIZIZ) != null && str.length() != 0) {
                    Iterator<NodeHolder> it = exposureManager.LIZIZ.iterator();
                    while (it.hasNext()) {
                        NodeHolder next = it.next();
                        String str2 = next.LJ;
                        if (str2 != null && str2.length() != 0 && (callbackLJIILL = next.LJIILL()) != null) {
                            KeyEvent.Callback callbackLJIILL2 = next.LJIILL();
                            String instanceId = null;
                            if ((callbackLJIILL2 instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) callbackLJIILL2) != null && (nodeData = interfaceC1871030ygE.getNodeData()) != null) {
                                List<C1759050vlc> exposureItems = nodeData.getExposureItems();
                                C1759060vld disExposureItem = nodeData.getDisExposureItem();
                                if ((exposureItems != null && !exposureItems.isEmpty()) || disExposureItem != null) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(exposureManager.LIZ.LIZIZ);
                                    sb.append(':');
                                    sb.append(next.LJ);
                                    C1870680yff c1870680yffLIZIZ = exposureManager.LIZIZ(next, StringBuilderCache.release(sb));
                                    if (disExposureItem != null) {
                                        C1869390yda.LIZ("ExposureManagerLog", new ALambdaS311S0300000_37(exposureManager, next, disExposureItem, 15));
                                        TempoView tempoView = next.LJIILIIL;
                                        if (tempoView != null && (vmRuntime = tempoView.getVmRuntime()) != null) {
                                            Object[] objArr = new Object[3];
                                            if ((callbackLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE2 = (InterfaceC1871030ygE) callbackLJIILL) != null && (nodeData2 = interfaceC1871030ygE2.getNodeData()) != null) {
                                                instanceId = nodeData2.getInstanceId();
                                            }
                                            objArr[0] = instanceId;
                                            objArr[1] = disExposureItem.LIZ;
                                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ratio", Float.valueOf(0.0f)), TuplesKt.to("tempoKey", next.LJ));
                                            Map<String, Object> mapLIZ = C1869800yeF.LIZ(next);
                                            if (mapLIZ != null) {
                                                mapMutableMapOf.put("nodeData", mapLIZ);
                                            }
                                            objArr[2] = mapMutableMapOf;
                                            vmRuntime.LJII(new C1874110ylC("Tempo", "invokeComponentMethod", CollectionsKt__CollectionsKt.listOf(objArr)));
                                        }
                                    }
                                    c1870680yffLIZIZ.LIZIZ = -1.0f;
                                }
                            }
                        }
                    }
                }
            }
        };
        this.LJIIIIZZ = new View.OnAttachStateChangeListener() { // from class: com.bytedance.locallife.tempo2.expose.ExposureManager$rootAttachListener$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ExposureManager exposureManager = this.a;
                exposureManager.LIZLLL.post(exposureManager.LJII);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                ExposureManager exposureManager = this.a;
                QmiHandler.removeCallbacks2(exposureManager.LIZLLL, exposureManager.LJII);
                if (this.a.LJI.compareAndSet(false, true)) {
                    C1869390yda.LIZ("ExposureManagerLog", new ALambdaS868S0100000_37(this.a, 238));
                    this.a.LJ();
                }
            }
        };
        this.LJIIIZ = new Rect();
    }

    public final void LIZJ(NodeHolder nodeHolder) {
        String str;
        boolean z;
        LogMonitor logMonitor;
        LogMonitor logMonitor2;
        Intrinsics.checkNotNullParameter(nodeHolder, "nodeHolder");
        C1869320ydT c1869320ydT = nodeHolder.LJFF;
        if (c1869320ydT != null) {
            str = c1869320ydT.LIZJ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1869320ydT c1869320ydT2 = nodeHolder.LJFF;
            if (c1869320ydT2 != null && (logMonitor2 = c1869320ydT2.LJIIIIZZ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("模版：");
                sb.append(this.LIZ.LIZJ.LJIIJJI);
                sb.append("带有精准曝光的Component，需要配置exposureUniqueId");
                logMonitor2.logError("ExposureManager", 400, StringBuilderCache.release(sb), new Pair[0]);
                return;
            }
            return;
        }
        String str2 = nodeHolder.LJ;
        if (str2 != null && str2.length() != 0) {
            if (!this.LIZIZ.contains(nodeHolder)) {
                this.LIZIZ.add(nodeHolder);
            }
            C1869390yda.LIZ("ExposureManagerLog", new ALambdaS562S0200000_37(this, nodeHolder, 80));
            LJ();
            return;
        }
        C1869320ydT c1869320ydT3 = nodeHolder.LJFF;
        if (c1869320ydT3 == null || (logMonitor = c1869320ydT3.LJIIIIZZ) == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("模版：");
        sb2.append(this.LIZ.LIZJ.LJIIJJI);
        sb2.append("带有精准曝光的Component，需要配置tempoKey");
        logMonitor.logError("ExposureManager", 401, StringBuilderCache.release(sb2), new Pair[0]);
    }

    public final C1870680yff LIZIZ(NodeHolder nodeHolder, String str) {
        InterfaceC1871030ygE interfaceC1871030ygE;
        StretchNode nodeData;
        List<C1759050vlc> exposureItems;
        C1870680yff c1870680yff = this.LIZ.LIZJ.LIZ.LJIIIZ.get(str);
        if (c1870680yff == null) {
            c1870680yff = new C1870680yff(0);
            KeyEvent.Callback callbackLJIILL = nodeHolder.LJIILL();
            Object next = null;
            if ((callbackLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) callbackLJIILL) != null && (nodeData = interfaceC1871030ygE.getNodeData()) != null && (exposureItems = nodeData.getExposureItems()) != null) {
                Iterator<T> it = exposureItems.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int i = ((C1759050vlc) next).LIZIZ;
                        do {
                            Object next2 = it.next();
                            int i2 = ((C1759050vlc) next2).LIZIZ;
                            if (i < i2) {
                                next = next2;
                                i = i2;
                            }
                        } while (it.hasNext());
                    }
                }
                if (((C1759050vlc) next) != null) {
                    c1870680yff.LIZ = r5.LIZIZ;
                }
            }
            this.LIZ.LIZJ.LIZ.LJIIIZ.put(str, c1870680yff);
        }
        return c1870680yff;
    }
}
