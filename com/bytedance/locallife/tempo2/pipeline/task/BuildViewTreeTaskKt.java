package com.bytedance.locallife.tempo2.pipeline.task;

import X.AbstractC1870310yf4;
import X.C1237680iCh;
import X.C12ZY;
import X.C1868900ycn;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1869500ydl;
import X.C1869810yeG;
import X.C1869850yeK;
import X.C1869970yeW;
import X.C1869980yeX;
import X.C1870150yeo;
import X.C1870400yfD;
import X.C996100bv3;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870000yeZ;
import X.InterfaceC1870010yea;
import X.InterfaceC1870020yeb;
import X.InterfaceC1870340yf7;
import X.InterfaceC1870350yf8;
import X.InterfaceC1870800yfr;
import X.InterfaceC1870810yfs;
import X.RunnableC1869780yeD;
import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.basic.PreloadMode;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.locallife.tempo2.expose.ExposureManager;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.utils.ContextReplaceUtilsKt;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S01000000_37;
import kotlin.jvm.internal.ALambdaS260S0300000_37;
import kotlin.jvm.internal.ALambdaS2S0002100_35;
import kotlin.jvm.internal.ALambdaS305S0300000_31;
import kotlin.jvm.internal.ALambdaS483S0200000_10;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class BuildViewTreeTaskKt {
    public static final void LJII(Map<String, StretchNode> map, StretchNode stretchNode, Function1<? super StretchNode, Unit> function1) {
        if (stretchNode != null) {
            int size = stretchNode.getChildrenIdList().size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    LJII(map, map.get(stretchNode.getChildrenIdList().get(size)), function1);
                    if (i < 0) {
                        break;
                    } else {
                        size = i;
                    }
                }
            }
            function1.invoke(stretchNode);
        }
    }

    public static final void LJFF(LogMonitor logMonitor, String str, Object obj, Exception exc) {
        String strRelease;
        int i;
        String message;
        if (logMonitor == null) {
            return;
        }
        String str2 = "";
        if (exc == null) {
            strRelease = "";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(": ");
            sb.append(exc.getMessage());
            strRelease = StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(str, "style")) {
            i = -505;
        } else {
            i = -506;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("名称为[");
        sb2.append(obj);
        sb2.append("]的");
        sb2.append(str);
        sb2.append("对应的IValueSetCallBack处理失败");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        Pair<String, String>[] pairArr = new Pair[2];
        pairArr[0] = new Pair<>("name", obj.toString());
        if (exc != null && (message = exc.getMessage()) != null) {
            str2 = message;
        }
        pairArr[1] = new Pair<>(MiPushCommandMessage.KEY_REASON, str2);
        logMonitor.logLoadWarn(i, strRelease2, pairArr);
    }

    public static final void LJIIIIZZ(Context context, C1869320ydT c1869320ydT, String str, ConcurrentHashMap concurrentHashMap) {
        View viewLJIILL;
        if (c1869320ydT.LJIILLIIL) {
            long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
            NodeHolder nodeHolder = (NodeHolder) concurrentHashMap.get(str);
            ArrayList arrayList = new ArrayList(concurrentHashMap.size());
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                arrayList.add(((Map.Entry) it.next()).getValue());
            }
            Lazy lazy = ContextReplaceUtilsKt.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            AtomicInteger atomicInteger = new AtomicInteger(0);
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                NodeHolder nodeHolder2 = (NodeHolder) it2.next();
                if (!Intrinsics.areEqual(nodeHolder2.LIZ, context)) {
                    nodeHolder2.LIZ = context;
                }
            }
            if (nodeHolder != null && (viewLJIILL = nodeHolder.LJIILL()) != null) {
                if (viewLJIILL.getContext() instanceof C12ZY) {
                    Context context2 = viewLJIILL.getContext();
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type com.bytedance.locallife.tempo2.opt.preload.TempoContextWrapper");
                    C12ZY c12zy = (C12ZY) context2;
                    c12zy.getClass();
                    c12zy.LIZ = new WeakReference<>(context);
                }
                ContextReplaceUtilsKt.LIZJ(viewLJIILL, context, null, atomicInteger);
            }
            kotlin.Pair pair = TuplesKt.to(0, Integer.valueOf(atomicInteger.get()));
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            long jCurrentThreadTimeMillis2 = SystemClock.currentThreadTimeMillis() - jCurrentThreadTimeMillis;
            c1869320ydT.LJFF.LJFF("bvt_replace_context_cost", String.valueOf(jCurrentThreadTimeMillis2));
            c1869320ydT.LJFF.LJFF("bvt_rc_total_view_count", String.valueOf(iIntValue));
            c1869320ydT.LJFF.LJFF("bvt_rc_replaced_view_count", String.valueOf(iIntValue2));
            C1869390yda.LIZ("buildViewTreeTask", new ALambdaS2S0002100_35(jCurrentThreadTimeMillis2, iIntValue, iIntValue2, 0));
        }
    }

    public static final void LJI(C1869500ydl c1869500ydl, ConcurrentHashMap<String, NodeHolder> concurrentHashMap, HashMap<String, Boolean> map, boolean z, ExposureManager exposureManager) {
        if (c1869500ydl != null) {
            for (Object obj : c1869500ydl.LJ) {
                NodeHolder nodeHolder = concurrentHashMap.get(obj);
                if (nodeHolder != null && map.get(obj) == null) {
                    String str = nodeHolder.LJ;
                    if (str != null && str.length() != 0 && exposureManager != null) {
                        exposureManager.LJFF(nodeHolder);
                    }
                    nodeHolder.LJ();
                }
            }
            return;
        }
        if (!z) {
            for (Map.Entry<String, NodeHolder> entry : concurrentHashMap.entrySet()) {
                String key = entry.getKey();
                NodeHolder value = entry.getValue();
                if (map.get(key) == null) {
                    String str2 = value.LJ;
                    if (str2 != null && str2.length() != 0 && exposureManager != null) {
                        exposureManager.LJFF(value);
                    }
                    value.LJ();
                }
            }
        }
    }

    public static final void LIZIZ(String str, BaseProtoNode baseProtoNode, Map<String, ? extends Object> map, C1869980yeX c1869980yeX, NodeHolder nodeHolder, boolean z) {
        LogMonitor logMonitor;
        int i;
        C1868900ycn c1868900ycn;
        C1868900ycn c1868900ycn2;
        HashSet hashSet = new HashSet();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            String key = entry.getKey();
            c1869980yeX.getClass();
            Intrinsics.checkNotNullParameter(key, "key");
            C1869970yeW c1869970yeW = c1869980yeX.LIZIZ.get(key);
            if (c1869970yeW == null) {
                C1869320ydT c1869320ydT = nodeHolder.LJFF;
                if (c1869320ydT != null && (logMonitor = c1869320ydT.LJIIIIZZ) != null) {
                    if (Intrinsics.areEqual(str, "style")) {
                        i = -501;
                    } else {
                        i = -502;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("展开树中存在不支持的");
                    sb.append(str);
                    sb.append('[');
                    sb.append(entry.getKey());
                    sb.append(']');
                    logMonitor.logLoadWarn(i, StringBuilderCache.release(sb), new Pair<>("name", entry.getKey()));
                }
            } else {
                Object obj = c1869970yeW.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(hashSet, obj)) {
                    if (z) {
                        if (nodeHolder.LJIIJ.get(c1869970yeW.LIZJ) != NodeHolder.SetCallbackType.STATIC) {
                            LIZ(baseProtoNode, nodeHolder, str, obj, c1869970yeW, hashSet, map, true);
                            C1869320ydT c1869320ydT2 = nodeHolder.LJFF;
                            if (c1869320ydT2 != null && (c1868900ycn = c1869320ydT2.LJFF) != null) {
                                c1868900ycn.LJIIJJI++;
                            }
                        } else {
                            C1869320ydT c1869320ydT3 = nodeHolder.LJFF;
                            if (c1869320ydT3 != null && (c1868900ycn2 = c1869320ydT3.LJFF) != null) {
                                c1868900ycn2.LJIIJ++;
                            }
                        }
                    } else {
                        LIZ(baseProtoNode, nodeHolder, str, obj, c1869970yeW, hashSet, map, false);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0657  */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r18v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v5, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(com.bytedance.locallife.tempo2.TempoTemplateCard r22, com.bytedance.locallife.tempo2.node.StretchNode r23, com.bytedance.locallife.tempo2.view.holder.NodeHolder r24, com.bytedance.locallife.tempo2.view.holder.NodeHolder r25, com.bytedance.locallife.tempo2.TempoView r26, boolean r27) {
        /*
            Method dump skipped, instructions count: 1800
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt.LIZJ(com.bytedance.locallife.tempo2.TempoTemplateCard, com.bytedance.locallife.tempo2.node.StretchNode, com.bytedance.locallife.tempo2.view.holder.NodeHolder, com.bytedance.locallife.tempo2.view.holder.NodeHolder, com.bytedance.locallife.tempo2.TempoView, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0039 A[Catch: all -> 0x0083, TryCatch #0 {, blocks: (B:6:0x000e, B:10:0x001b, B:12:0x0021, B:13:0x0025, B:15:0x0031, B:28:0x0078, B:17:0x0039, B:19:0x0056, B:21:0x005e, B:23:0x0069, B:25:0x006d, B:27:0x0075, B:31:0x007f), top: B:37:0x000e }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.locallife.tempo2.view.holder.NodeHolder LJ(X.C1869320ydT r5, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.locallife.tempo2.view.holder.NodeHolder> r6, java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.locallife.tempo2.view.holder.NodeHolder> r7, com.bytedance.locallife.tempo2.node.StretchNode r8, X.AbstractC1870310yf4 r9, android.content.Context r10, kotlin.jvm.functions.Function1<? super com.bytedance.locallife.tempo2.pipeline.task.CreateFrom, kotlin.Unit> r11) {
        /*
            java.lang.String r0 = r8.getId()
            java.lang.Object r0 = r6.get(r0)
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r0 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r0
            if (r0 == 0) goto Ld
            return r0
        Ld:
            monitor-enter(r8)
            java.lang.String r2 = r8.getId()     // Catch: java.lang.Throwable -> L83
            java.lang.Object r3 = r6.get(r2)     // Catch: java.lang.Throwable -> L83
            if (r3 != 0) goto L7f
            r3 = 0
            if (r7 == 0) goto L39
            com.bytedance.locallife.tempo2.node.BaseProtoNode r0 = r8.getProtoNode()     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L37
            java.lang.String r1 = r0.getId()     // Catch: java.lang.Throwable -> L83
        L25:
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r7)     // Catch: java.lang.Throwable -> L83
            java.lang.Object r1 = r0.remove(r1)     // Catch: java.lang.Throwable -> L83
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r1 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r1     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L39
            com.bytedance.locallife.tempo2.pipeline.task.CreateFrom r0 = com.bytedance.locallife.tempo2.pipeline.task.CreateFrom.STATIC_ATTRS     // Catch: java.lang.Throwable -> L83
            r11.invoke(r0)     // Catch: java.lang.Throwable -> L83
            goto L78
        L37:
            r1 = r3
            goto L25
        L39:
            com.bytedance.locallife.tempo2.engine.TempoEngine r4 = r5.LIZ     // Catch: java.lang.Throwable -> L83
            java.lang.String r1 = r9.LIZ     // Catch: java.lang.Throwable -> L83
            r4.getClass()     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = "widgetName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L83
            X.0yeJ r0 = r4.LIZIZ     // Catch: java.lang.Throwable -> L83
            r0.getClass()     // Catch: java.lang.Throwable -> L83
            java.util.Map<java.lang.String, java.util.concurrent.ConcurrentLinkedQueue<com.bytedance.locallife.tempo2.view.holder.NodeHolder>> r0 = r0.LIZLLL     // Catch: java.lang.Throwable -> L83
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0     // Catch: java.lang.Throwable -> L83
            java.lang.Object r0 = r0.get(r1)     // Catch: java.lang.Throwable -> L83
            java.util.concurrent.ConcurrentLinkedQueue r0 = (java.util.concurrent.ConcurrentLinkedQueue) r0     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L5e
            java.lang.Object r1 = r0.poll()     // Catch: java.lang.Throwable -> L83
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r1 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r1     // Catch: java.lang.Throwable -> L83
            if (r1 != 0) goto L78
        L5e:
            com.bytedance.locallife.tempo2.pipeline.task.CreateFrom r0 = com.bytedance.locallife.tempo2.pipeline.task.CreateFrom.CREATE     // Catch: java.lang.Throwable -> L83
            r11.invoke(r0)     // Catch: java.lang.Throwable -> L83
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r1 = r9.LIZ(r10)     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L7f
            X.0b1O r0 = r5.LJIIL     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L78
            com.bytedance.locallife.tempo2.engine.TempoEngine r0 = r5.LIZ     // Catch: java.lang.Throwable -> L83
            X.0yeO r0 = r0.LJ     // Catch: java.lang.Throwable -> L83
            boolean r0 = r0.LJFF     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L78
            r1.LJIILIIL()     // Catch: java.lang.Throwable -> L83
        L78:
            java.lang.Object r3 = r6.putIfAbsent(r2, r1)     // Catch: java.lang.Throwable -> L83
            if (r3 != 0) goto L7f
            r3 = r1
        L7f:
            com.bytedance.locallife.tempo2.view.holder.NodeHolder r3 = (com.bytedance.locallife.tempo2.view.holder.NodeHolder) r3     // Catch: java.lang.Throwable -> L83
            monitor-exit(r8)
            return r3
        L83:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt.LJ(X.0ydT, java.util.concurrent.ConcurrentHashMap, java.util.concurrent.ConcurrentHashMap, com.bytedance.locallife.tempo2.node.StretchNode, X.0yf4, android.content.Context, kotlin.jvm.functions.Function1):com.bytedance.locallife.tempo2.view.holder.NodeHolder");
    }

    public static final void LIZ(BaseProtoNode baseProtoNode, NodeHolder viewHolder, String type, Object key, C1869970yeW configItem, HashSet<String> processedSet, Map<String, ? extends Object> stretchMap, boolean z) {
        LogMonitor logMonitor;
        int i;
        LogMonitor logMonitor2;
        LogMonitor logMonitor3;
        NodeHolder.SetCallbackType setCallbackType;
        LogMonitor logMonitor4;
        LogMonitor logMonitor5;
        NodeHolder.SetCallbackType setCallbackType2;
        NodeHolder.SetCallbackType setCallbackType3;
        NodeHolder.SetCallbackType setCallbackType4;
        LogMonitor logMonitor6;
        NodeHolder.SetCallbackType setCallbackType5;
        LogMonitor logMonitor7;
        NodeHolder.SetCallbackType setCallbackType6;
        LogMonitor logMonitor8;
        NodeHolder.SetCallbackType setCallbackType7;
        LogMonitor logMonitor9;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configItem, "configItem");
        Intrinsics.checkNotNullParameter(processedSet, "processedSet");
        Intrinsics.checkNotNullParameter(stretchMap, "stretchMap");
        Object obj = stretchMap.get(key);
        InterfaceC1870800yfr<? extends Object> interfaceC1870800yfr = configItem.LIZJ;
        LogMonitor logMonitor10 = null;
        if (interfaceC1870800yfr instanceof InterfaceC1870010yea) {
            C1869320ydT c1869320ydT = viewHolder.LJFF;
            if (obj != null && !(obj instanceof Integer)) {
                if (c1869320ydT != null) {
                    logMonitor9 = c1869320ydT.LJIIIIZZ;
                } else {
                    logMonitor9 = null;
                }
                LJFF(logMonitor9, type, key, null);
                return;
            }
            try {
                interfaceC1870800yfr.LIZ(obj, viewHolder);
                if (!z || viewHolder.LJIIJ.get(interfaceC1870800yfr) != null || baseProtoNode == null) {
                    return;
                }
                Boolean boolLIZJ = C1869850yeK.LIZJ(baseProtoNode, key, type, null);
                if (Intrinsics.areEqual(boolLIZJ, Boolean.TRUE)) {
                    setCallbackType7 = NodeHolder.SetCallbackType.DYNAMIC;
                } else if (!Intrinsics.areEqual(boolLIZJ, Boolean.FALSE)) {
                    return;
                } else {
                    setCallbackType7 = NodeHolder.SetCallbackType.STATIC;
                }
                if (setCallbackType7 == null) {
                    return;
                }
                viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType7);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                if (c1869320ydT != null) {
                    logMonitor10 = c1869320ydT.LJIIIIZZ;
                }
                LJFF(logMonitor10, type, key, e);
                return;
            }
        }
        if (interfaceC1870800yfr instanceof InterfaceC1870000yeZ) {
            C1869320ydT c1869320ydT2 = viewHolder.LJFF;
            if (obj != null && !(obj instanceof Double)) {
                if (c1869320ydT2 != null) {
                    logMonitor8 = c1869320ydT2.LJIIIIZZ;
                } else {
                    logMonitor8 = null;
                }
                LJFF(logMonitor8, type, key, null);
                return;
            }
            try {
                interfaceC1870800yfr.LIZ(obj, viewHolder);
                if (!z || viewHolder.LJIIJ.get(interfaceC1870800yfr) != null || baseProtoNode == null) {
                    return;
                }
                Boolean boolLIZJ2 = C1869850yeK.LIZJ(baseProtoNode, key, type, null);
                if (Intrinsics.areEqual(boolLIZJ2, Boolean.TRUE)) {
                    setCallbackType6 = NodeHolder.SetCallbackType.DYNAMIC;
                } else if (!Intrinsics.areEqual(boolLIZJ2, Boolean.FALSE)) {
                    return;
                } else {
                    setCallbackType6 = NodeHolder.SetCallbackType.STATIC;
                }
                if (setCallbackType6 == null) {
                    return;
                }
                viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType6);
                return;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                if (c1869320ydT2 != null) {
                    logMonitor10 = c1869320ydT2.LJIIIIZZ;
                }
                LJFF(logMonitor10, type, key, e2);
                return;
            }
        }
        if (interfaceC1870800yfr instanceof InterfaceC1870020yeb) {
            C1869320ydT c1869320ydT3 = viewHolder.LJFF;
            if (obj != null && !(obj instanceof String)) {
                if (c1869320ydT3 != null) {
                    logMonitor7 = c1869320ydT3.LJIIIIZZ;
                } else {
                    logMonitor7 = null;
                }
                LJFF(logMonitor7, type, key, null);
                return;
            }
            try {
                interfaceC1870800yfr.LIZ(obj, viewHolder);
                if (!z || viewHolder.LJIIJ.get(interfaceC1870800yfr) != null || baseProtoNode == null) {
                    return;
                }
                Boolean boolLIZJ3 = C1869850yeK.LIZJ(baseProtoNode, key, type, null);
                if (Intrinsics.areEqual(boolLIZJ3, Boolean.TRUE)) {
                    setCallbackType5 = NodeHolder.SetCallbackType.DYNAMIC;
                } else if (!Intrinsics.areEqual(boolLIZJ3, Boolean.FALSE)) {
                    return;
                } else {
                    setCallbackType5 = NodeHolder.SetCallbackType.STATIC;
                }
                if (setCallbackType5 == null) {
                    return;
                }
                viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType5);
                return;
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                if (c1869320ydT3 != null) {
                    logMonitor10 = c1869320ydT3.LJIIIIZZ;
                }
                LJFF(logMonitor10, type, key, e3);
                return;
            }
        }
        if (interfaceC1870800yfr instanceof InterfaceC1869990yeY) {
            C1869320ydT c1869320ydT4 = viewHolder.LJFF;
            if (obj != null && !(obj instanceof Boolean)) {
                if (c1869320ydT4 != null) {
                    logMonitor6 = c1869320ydT4.LJIIIIZZ;
                } else {
                    logMonitor6 = null;
                }
                LJFF(logMonitor6, type, key, null);
                return;
            }
            try {
                interfaceC1870800yfr.LIZ(obj, viewHolder);
                if (!z || viewHolder.LJIIJ.get(interfaceC1870800yfr) != null || baseProtoNode == null) {
                    return;
                }
                Boolean boolLIZJ4 = C1869850yeK.LIZJ(baseProtoNode, key, type, null);
                if (Intrinsics.areEqual(boolLIZJ4, Boolean.TRUE)) {
                    setCallbackType4 = NodeHolder.SetCallbackType.DYNAMIC;
                } else if (!Intrinsics.areEqual(boolLIZJ4, Boolean.FALSE)) {
                    return;
                } else {
                    setCallbackType4 = NodeHolder.SetCallbackType.STATIC;
                }
                if (setCallbackType4 == null) {
                    return;
                }
                viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType4);
                return;
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                if (c1869320ydT4 != null) {
                    logMonitor10 = c1869320ydT4.LJIIIIZZ;
                }
                LJFF(logMonitor10, type, key, e4);
                return;
            }
        }
        if (interfaceC1870800yfr instanceof InterfaceC1870810yfs) {
            C1869320ydT c1869320ydT5 = viewHolder.LJFF;
            try {
                interfaceC1870800yfr.LIZ(obj, viewHolder);
                if (!z || viewHolder.LJIIJ.get(interfaceC1870800yfr) != null || baseProtoNode == null) {
                    return;
                }
                Boolean boolLIZJ5 = C1869850yeK.LIZJ(baseProtoNode, key, type, null);
                if (Intrinsics.areEqual(boolLIZJ5, Boolean.TRUE)) {
                    setCallbackType3 = NodeHolder.SetCallbackType.DYNAMIC;
                } else if (!Intrinsics.areEqual(boolLIZJ5, Boolean.FALSE)) {
                    return;
                } else {
                    setCallbackType3 = NodeHolder.SetCallbackType.STATIC;
                }
                if (setCallbackType3 == null) {
                    return;
                }
                viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType3);
                return;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                if (c1869320ydT5 != null) {
                    logMonitor10 = c1869320ydT5.LJIIIIZZ;
                }
                LJFF(logMonitor10, type, key, e5);
                return;
            }
        }
        if (interfaceC1870800yfr instanceof InterfaceC1870340yf7) {
            C1869320ydT c1869320ydT6 = viewHolder.LJFF;
            String[] strArr = configItem.LIZIZ;
            if (strArr != null) {
                ArrayList arrayList = new ArrayList(strArr.length);
                for (String str : strArr) {
                    processedSet.add(str);
                    Object obj2 = stretchMap.get(str);
                    if (!(obj2 instanceof String)) {
                        obj2 = null;
                    }
                    arrayList.add(new kotlin.Pair(obj2, Boolean.valueOf(!stretchMap.containsKey(str))));
                }
                try {
                    interfaceC1870800yfr.LIZ(arrayList, viewHolder);
                    if (z && viewHolder.LJIIJ.get(interfaceC1870800yfr) == null && baseProtoNode != null) {
                        Boolean boolLIZJ6 = C1869850yeK.LIZJ(baseProtoNode, key, type, strArr);
                        if (Intrinsics.areEqual(boolLIZJ6, Boolean.TRUE)) {
                            setCallbackType2 = NodeHolder.SetCallbackType.DYNAMIC;
                        } else if (Intrinsics.areEqual(boolLIZJ6, Boolean.FALSE)) {
                            setCallbackType2 = NodeHolder.SetCallbackType.STATIC;
                        }
                        if (setCallbackType2 != null) {
                            viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType2);
                        }
                    }
                } catch (Exception e6) {
                    CatcherTrace.reportThrowable(e6, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                    if (c1869320ydT6 != null) {
                        logMonitor5 = c1869320ydT6.LJIIIIZZ;
                    } else {
                        logMonitor5 = null;
                    }
                    LJFF(logMonitor5, type, ArraysKt___ArraysKt.joinToString$default(strArr, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), e6);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            if (c1869320ydT6 != null) {
                logMonitor4 = c1869320ydT6.LJIIIIZZ;
            } else {
                logMonitor4 = null;
            }
            LJFF(logMonitor4, type, key, null);
            return;
        }
        if (interfaceC1870800yfr instanceof InterfaceC1870350yf8) {
            C1869320ydT c1869320ydT7 = viewHolder.LJFF;
            String[] strArr2 = configItem.LIZIZ;
            if (strArr2 != null) {
                ArrayList arrayList2 = new ArrayList(strArr2.length);
                for (String str2 : strArr2) {
                    processedSet.add(str2);
                    Object obj3 = stretchMap.get(str2);
                    if (!(obj3 instanceof Object)) {
                        obj3 = null;
                    }
                    arrayList2.add(new kotlin.Pair(obj3, Boolean.valueOf(!stretchMap.containsKey(str2))));
                }
                try {
                    interfaceC1870800yfr.LIZ(arrayList2, viewHolder);
                    if (z && viewHolder.LJIIJ.get(interfaceC1870800yfr) == null && baseProtoNode != null) {
                        Boolean boolLIZJ7 = C1869850yeK.LIZJ(baseProtoNode, key, type, strArr2);
                        if (Intrinsics.areEqual(boolLIZJ7, Boolean.TRUE)) {
                            setCallbackType = NodeHolder.SetCallbackType.DYNAMIC;
                        } else if (Intrinsics.areEqual(boolLIZJ7, Boolean.FALSE)) {
                            setCallbackType = NodeHolder.SetCallbackType.STATIC;
                        }
                        if (setCallbackType != null) {
                            viewHolder.LJIIJ.put(interfaceC1870800yfr, setCallbackType);
                        }
                    }
                } catch (Exception e7) {
                    CatcherTrace.reportThrowable(e7, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "applyAttrOrStyle", "java/lang/Exception", ProfileManager.VERSION);
                    if (c1869320ydT7 != null) {
                        logMonitor3 = c1869320ydT7.LJIIIIZZ;
                    } else {
                        logMonitor3 = null;
                    }
                    LJFF(logMonitor3, type, ArraysKt___ArraysKt.joinToString$default(strArr2, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), e7);
                }
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            if (c1869320ydT7 != null) {
                logMonitor2 = c1869320ydT7.LJIIIIZZ;
            } else {
                logMonitor2 = null;
            }
            LJFF(logMonitor2, type, key, null);
            return;
        }
        C1869320ydT c1869320ydT8 = viewHolder.LJFF;
        if (c1869320ydT8 == null || (logMonitor = c1869320ydT8.LJIIIIZZ) == null) {
            return;
        }
        if (Intrinsics.areEqual(type, "style")) {
            i = -503;
        } else {
            i = -504;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("名称为[");
        sb.append(key);
        sb.append("]的");
        sb.append(type);
        sb.append("未找到对应的IValueSetCallBack");
        logMonitor.logLoadWarn(i, StringBuilderCache.release(sb), new Pair<>("name", key.toString()));
    }

    public static ConcurrentHashMap LIZLLL(final Context context, final TempoTemplateCard tempoTemplateCard, TempoTemplateCard tempoTemplateCard2, final ConcurrentHashMap currentHoldersInView, final ConcurrentHashMap concurrentHashMap, final TempoView tempoView, C1869810yeG c1869810yeG, C1869500ydl c1869500ydl, C996100bv3 c996100bv3, int i) {
        Map<String, StretchNode> nodeMap;
        String rootId;
        final C1869320ydT c1869320ydT;
        int i2;
        boolean z;
        TempoEngine tempoEngine;
        TransmitThreadPoolExecutor transmitThreadPoolExecutor;
        int i3;
        C1870150yeo c1870150yeo;
        C996100bv3 c996100bv32 = c996100bv3;
        TempoTemplateCard tempoTemplateCard3 = tempoTemplateCard2;
        C1869500ydl c1869500ydl2 = c1869500ydl;
        if ((i & 4) != 0) {
            tempoTemplateCard3 = null;
        }
        if ((i & 64) != 0) {
            c1869810yeG = null;
        }
        if ((i & 128) != 0) {
            c1869500ydl2 = null;
        }
        if ((i & 256) != 0) {
            c996100bv32 = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(currentHoldersInView, "currentHoldersInView");
        Intrinsics.checkNotNullParameter(tempoView, "tempoView");
        if (tempoTemplateCard == null) {
            return null;
        }
        if (tempoTemplateCard.LIZJ.LJIIJ == PreloadMode.NONE) {
            tempoView.getClass();
            StretchTree stretchTree = tempoTemplateCard.LJIIIIZZ;
            if ((stretchTree == null || stretchTree.getHasExposureItems()) && !Intrinsics.areEqual(tempoTemplateCard, tempoView.i)) {
                ExposureManager exposureManager = tempoView.n;
                if (exposureManager != null) {
                    QmiHandler.removeCallbacksAndMessages2(exposureManager.LIZLLL, null);
                    tempoView.removeOnAttachStateChangeListener(exposureManager.LJIIIIZZ);
                    exposureManager.LIZIZ.clear();
                    exposureManager.LIZ();
                }
                ExposureManager exposureManager2 = new ExposureManager(tempoTemplateCard);
                tempoView.addOnAttachStateChangeListener(exposureManager2.LJIIIIZZ);
                if (tempoView.isAttachedToWindow()) {
                    exposureManager2.LJI.set(true);
                    exposureManager2.LJ();
                }
                tempoView.n = exposureManager2;
            }
        }
        C1869320ydT c1869320ydT2 = tempoTemplateCard.LIZJ;
        final HashMap map = new HashMap();
        StretchTree stretchTree2 = tempoTemplateCard.LJIIIIZZ;
        if (stretchTree2 == null) {
            return currentHoldersInView;
        }
        if (c1869500ydl2 == null || (nodeMap = c1869500ydl2.LIZIZ) == null) {
            nodeMap = stretchTree2.getNodeMap();
        }
        if (c1869500ydl2 == null || (rootId = c1869500ydl2.LIZJ) == null) {
            rootId = stretchTree2.getRootId();
        }
        C1868900ycn c1868900ycn = c1869320ydT2.LJFF;
        c1868900ycn.LJIIJJI = 0;
        c1868900ycn.LJIIJ = 0;
        if (tempoTemplateCard3 != null && tempoTemplateCard3.LIZLLL != null && !Intrinsics.areEqual(tempoTemplateCard3.LIZLLL.getUniqueID(), tempoTemplateCard.LIZLLL.getUniqueID())) {
            currentHoldersInView.clear();
        }
        final boolean zIsEmpty = currentHoldersInView.isEmpty();
        if (!zIsEmpty) {
            c1869320ydT2.LJFF.LIZLLL(8);
            ALambdaS562S0200000_37 aLambdaS562S0200000_37 = new ALambdaS562S0200000_37(nodeMap, (Map<String, StretchNode>) currentHoldersInView, (ConcurrentHashMap<String, NodeHolder>) 85);
            if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                synchronized (tempoView) {
                    aLambdaS562S0200000_37.invoke();
                }
            } else {
                aLambdaS562S0200000_37.invoke();
            }
        }
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.IntRef intRef2 = new Ref.IntRef();
        final StretchNode stretchNode = nodeMap.get(rootId);
        final ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(intRef, intRef2, 48);
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) && (tempoEngine = tempoView.getTempoEngine()) != null && tempoEngine.LJIIL != null && c996100bv32 != null && Intrinsics.areEqual(c996100bv32.LJII, Boolean.TRUE)) {
            TempoEngine tempoEngine2 = tempoView.getTempoEngine();
            if (tempoEngine2 != null) {
                transmitThreadPoolExecutor = tempoEngine2.LJIIL;
            } else {
                transmitThreadPoolExecutor = null;
            }
            Intrinsics.checkNotNull(transmitThreadPoolExecutor);
            String strValueOf = String.valueOf(tempoView.hashCode());
            TempoEngine tempoEngine3 = tempoView.getTempoEngine();
            if (tempoEngine3 != null && (c1870150yeo = tempoEngine3.LJFF) != null) {
                i3 = c1870150yeo.LIZIZ;
            } else {
                i3 = 1;
            }
            C1237680iCh c1237680iCh = new C1237680iCh(transmitThreadPoolExecutor, strValueOf, i3);
            c1869320ydT = c1869320ydT2;
            LJII(nodeMap, stretchNode, new ALambdaS1S01000000_37(c1237680iCh, (C1237680iCh) c1869320ydT, (C1869320ydT) currentHoldersInView, (ConcurrentHashMap<String, NodeHolder>) concurrentHashMap, (ConcurrentHashMap<String, NodeHolder>) context, (Context) aLambdaS510S0200000_37, (Function1<? super CreateFrom, Unit>) map, (HashMap<String, Boolean>) tempoTemplateCard, (TempoTemplateCard) tempoView, (TempoView) nodeMap, (Map<String, StretchNode>) 1));
            if (c1869810yeG != null) {
                try {
                    c1869810yeG.LIZ();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "buildViewTree", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            c1237680iCh.LIZJ();
            if (c1869810yeG != null) {
                c1869810yeG.LIZIZ();
            }
            final Map<String, StretchNode> map2 = nodeMap;
            final String str = rootId;
            final C1869500ydl c1869500ydl3 = c1869500ydl2;
            Runnable runnable = new Runnable() { // from class: com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt$buildViewTree$nodeLifeCycleRunnable$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Map<String, StretchNode> map3 = map2;
                    BuildViewTreeTaskKt.LJII(map3, stretchNode, new ALambdaS260S0300000_37((ConcurrentHashMap) currentHoldersInView, (ConcurrentHashMap<String, NodeHolder>) c1869320ydT, (C1869320ydT) map3, (Map<String, StretchNode>) 15));
                    BuildViewTreeTaskKt.LJIIIIZZ(context, c1869320ydT, str, currentHoldersInView);
                    BuildViewTreeTaskKt.LJI(c1869500ydl3, currentHoldersInView, map, zIsEmpty, tempoView.getExposureManager());
                }
            };
            if (tempoView.a && tempoView.getChildCount() > 0) {
                i2 = 1;
                CountDownLatch countDownLatch = new CountDownLatch(1);
                C1870400yfD c1870400yfD = C1870400yfD.LIZ;
                ALambdaS483S0200000_10 aLambdaS483S0200000_10 = new ALambdaS483S0200000_10(runnable, countDownLatch, 2);
                Unit unit = null;
                C1870400yfD.LIZJ(new RunnableC1869780yeD(null, aLambdaS483S0200000_10), c996100bv32.LJIIIIZZ);
                if (c1869810yeG != null) {
                    try {
                        c1869810yeG.LIZ();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.pip1.ta.BuildViewTreeTaskKt", "buildViewTree", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                countDownLatch.await();
                if (c1869810yeG != null) {
                    c1869810yeG.LIZIZ();
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } else {
                i2 = 1;
                runnable.run();
            }
        } else {
            c1869320ydT = c1869320ydT2;
            i2 = 1;
            final Map<String, StretchNode> map3 = nodeMap;
            LJII(nodeMap, stretchNode, new Function1<StretchNode, Unit>() { // from class: com.bytedance.locallife.tempo2.pipeline.task.BuildViewTreeTaskKt$buildViewTree$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(StretchNode stretchNode2) {
                    AbstractC1870310yf4 abstractC1870310yf4LIZLLL;
                    NodeHolder nodeHolderLJ;
                    StretchNode stretchNode3;
                    StretchNode currentStretchNode = stretchNode2;
                    Intrinsics.checkNotNullParameter(currentStretchNode, "currentStretchNode");
                    String id = currentStretchNode.getId();
                    if (!currentStretchNode.getLazyBuildView() && (abstractC1870310yf4LIZLLL = c1869320ydT.LIZ.LIZLLL(currentStretchNode.getTagName())) != null && (nodeHolderLJ = BuildViewTreeTaskKt.LJ(c1869320ydT, currentHoldersInView, concurrentHashMap, currentStretchNode, abstractC1870310yf4LIZLLL, context, aLambdaS510S0200000_37)) != null) {
                        currentHoldersInView.put(id, nodeHolderLJ);
                        map.put(id, Boolean.TRUE);
                        String parentId = currentStretchNode.getParentId();
                        NodeHolder nodeHolder = null;
                        if (parentId != null && (stretchNode3 = map3.get(parentId)) != null) {
                            AbstractC1870310yf4 abstractC1870310yf4LIZLLL2 = c1869320ydT.LIZ.LIZLLL(stretchNode3.getTagName());
                            if (abstractC1870310yf4LIZLLL2 != null) {
                                NodeHolder nodeHolderLJ2 = BuildViewTreeTaskKt.LJ(c1869320ydT, currentHoldersInView, concurrentHashMap, stretchNode3, abstractC1870310yf4LIZLLL2, context, aLambdaS510S0200000_37);
                                if (nodeHolderLJ2 != null) {
                                    C1869320ydT c1869320ydT3 = c1869320ydT;
                                    TempoView tempoView2 = tempoView;
                                    ConcurrentHashMap<String, NodeHolder> concurrentHashMap2 = currentHoldersInView;
                                    nodeHolderLJ2.LIZJ(c1869320ydT3, tempoView2);
                                    concurrentHashMap2.put(stretchNode3.getId(), nodeHolderLJ2);
                                    nodeHolder = nodeHolderLJ2;
                                }
                                BuildViewTreeTaskKt.LIZJ(tempoTemplateCard, currentStretchNode, nodeHolderLJ, nodeHolder, tempoView, true);
                            }
                        } else {
                            BuildViewTreeTaskKt.LIZJ(tempoTemplateCard, currentStretchNode, nodeHolderLJ, nodeHolder, tempoView, true);
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
            LJIIIIZZ(context, c1869320ydT, rootId, currentHoldersInView);
            LJI(c1869500ydl2, currentHoldersInView, map, zIsEmpty, tempoView.getExposureManager());
        }
        c1869320ydT.LJFF.LJFF("tempo_static_hit_rate", String.valueOf(intRef2.element / nodeMap.size()));
        c1869320ydT.LJFF.LJFF("tempo_view_holder_count", String.valueOf(nodeMap.size()));
        C1868900ycn c1868900ycn2 = c1869320ydT.LJFF;
        if (tempoTemplateCard3 == null) {
            z = true;
        } else {
            z = false;
        }
        double size = nodeMap.size();
        double d = (size - intRef.element) / size;
        c1868900ycn2.getClass();
        if (!Double.isNaN(d)) {
            if (!z) {
                i2 = 2;
            }
            c1868900ycn2.LJ = i2;
            c1868900ycn2.LIZLLL = d;
        }
        c1869320ydT.LJIIIIZZ.logLoadDebug(new ALambdaS305S0300000_31(tempoView, (TempoView) nodeMap, (Map<String, StretchNode>) intRef, (Ref.IntRef) 10));
        return currentHoldersInView;
    }
}
