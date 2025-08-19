package com.bytedance.locallife.tempo2.pipeline;

import X.C0IO1;
import X.C1869320ydT;
import X.C1869390yda;
import X.C1869690ye4;
import X.C1869700ye5;
import X.C1869790yeE;
import X.C1869800yeF;
import X.C1869810yeG;
import X.C1869920yeR;
import X.C1869940yeT;
import X.C1869970yeW;
import X.C1869980yeX;
import X.C1871320ygh;
import X.C961590b1O;
import X.InterfaceC1869870yeM;
import X.InterfaceC1869900yeP;
import X.InterfaceC1869990yeY;
import X.InterfaceC1870000yeZ;
import X.InterfaceC1870010yea;
import X.InterfaceC1870020yeb;
import X.InterfaceC1870030yec;
import X.InterfaceC1870340yf7;
import X.InterfaceC1870800yfr;
import android.content.res.Resources;
import android.util.Pair;
import anet.channel.util.ErrorConstant;
import com.bytedance.locallife.tempo2.basic.UpdateType;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoComponentNode;
import com.bytedance.locallife.tempo2.node.ProtoIfNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoRepeatNode;
import com.bytedance.locallife.tempo2.node.ProtoVarNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.pipeline.task.PreCreateNodeView;
import com.bytedance.locallife.tempo2.tree.ProtoTree;
import com.bytedance.locallife.tempo2.tree.StretchTree;
import com.bytedance.locallife.tempo2.tree.TreeStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS130S1000000_37;
import kotlin.jvm.internal.ALambdaS164S1200000_37;
import kotlin.jvm.internal.ALambdaS20S1500000_37;
import kotlin.jvm.internal.ALambdaS311S0300000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS94S0210000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes32.dex */
public final class StretchTreeBuilder {
    public static final /* synthetic */ int LJIJJLI = 0;
    public final Map<String, Object> LIZ;
    public final Map<String, Object> LIZIZ;
    public final String LIZJ;
    public final C1869320ydT LIZLLL;
    public final StretchTree LJ;
    public final ProtoTree LJFF;
    public final ConcurrentHashMap<String, C1869700ye5> LJI;
    public final PreCreateNodeView LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final ExecutorService LJIIJ;
    public final C1869810yeG LJIIJJI;
    public final AtomicLong LJIIL;
    public final AtomicInteger LJIILIIL;
    public final AtomicInteger LJIILJJIL;
    public final List<Future<?>> LJIILL;
    public volatile boolean LJIILLIIL;
    public final C1869940yeT LJIIZILJ;
    public final ConcurrentHashMap<String, String> LJIJ;
    public final ConcurrentHashMap<String, StretchNode> LJIJI;
    public final List<C1869690ye4> LJIJJ;

    /* JADX WARN: Removed duplicated region for block: B:77:0x0242  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1869500ydl LIZ() throws java.util.concurrent.ExecutionException, org.json.JSONException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.InterruptedException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder.LIZ():X.0ydl");
    }

    public final void LJII(StretchNode stretchNode) {
        this.LJIJI.put(stretchNode.getId(), stretchNode);
        Iterator<T> it = stretchNode.getChildrenIdList().iterator();
        while (it.hasNext()) {
            StretchNode stretchNode2 = this.LJ.getNodeMap().get(it.next());
            if (stretchNode2 != null) {
                LJII(stretchNode2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJI(java.lang.String r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r10 = this;
            long r8 = java.lang.System.nanoTime()
            r7 = 0
            r6 = 0
            if (r11 == 0) goto L68
            X.0ydT r0 = r10.LIZLLL
            com.bytedance.locallife.tempo2.engine.TempoEngine r0 = r0.LIZ
            kotlin.Lazy r0 = r0.LJI
            java.lang.Object r3 = r0.getValue()
            X.0yeL r3 = (X.C1869860yeL) r3
            kotlin.jvm.internal.ALambdaS921S0100000_37 r5 = new kotlin.jvm.internal.ALambdaS921S0100000_37
            r0 = 279(0x117, float:3.91E-43)
            r5.<init>(r10, r0)
            r3.getClass()
            java.lang.String r0 = "dataSource"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto L68
            X.0yeS r0 = r3.LIZ     // Catch: java.lang.Throwable -> L54
            X.1GIV r1 = r0.find(r11)     // Catch: java.lang.Throwable -> L54
            if (r1 != 0) goto L43
            com.bytedance.locallife.tempo2.expr.api.parser.TempoExprParser r1 = r3.LJ     // Catch: java.lang.Throwable -> L54
            X.0yeQ r0 = r3.LJFF     // Catch: java.lang.Throwable -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L54
            X.1GIV r1 = com.bytedance.locallife.tempo2.expr.api.parser.TempoExprParser.LIZIZ(r11, r0)     // Catch: java.lang.Throwable -> L54
            X.0yeS r0 = r3.LIZ     // Catch: java.lang.Throwable -> L54
            r0.LIZ(r11, r1)     // Catch: java.lang.Throwable -> L54
            r2 = 0
            goto L44
        L43:
            r2 = 1
        L44:
            android.util.Pair r4 = new android.util.Pair     // Catch: java.lang.Throwable -> L54
            X.0zKU r0 = r3.LIZLLL     // Catch: java.lang.Throwable -> L54
            java.lang.Object r1 = X.C1GIT.LIZ(r1, r12, r0)     // Catch: java.lang.Throwable -> L54
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Throwable -> L54
            r4.<init>(r1, r0)     // Catch: java.lang.Throwable -> L54
            goto L69
        L54:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.tempo2.expr.im.TempoExprContext"
            java.lang.String r2 = "evaluate"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            X.0b3i r0 = new X.0b3i
            r0.<init>(r11, r4)
            r5.invoke(r0)
        L68:
            r4 = r6
        L69:
            long r0 = java.lang.System.nanoTime()
            long r0 = r0 - r8
            X.0yeT r3 = r10.LJIIZILJ
            if (r4 == 0) goto La4
            java.lang.Object r2 = r4.second
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L76:
            if (r2 == 0) goto L7c
            boolean r7 = r2.booleanValue()
        L7c:
            com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder r2 = r3.LIZ
            java.util.concurrent.atomic.AtomicInteger r2 = r2.LJIILIIL
            r2.incrementAndGet()
            com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder r2 = r3.LIZ
            java.util.concurrent.atomic.AtomicLong r2 = r2.LJIIL
            r2.addAndGet(r0)
            if (r7 == 0) goto L93
            com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder r0 = r3.LIZ
            java.util.concurrent.atomic.AtomicInteger r0 = r0.LJIILJJIL
            r0.incrementAndGet()
        L93:
            if (r4 == 0) goto L97
            java.lang.Object r6 = r4.first
        L97:
            kotlin.jvm.internal.ALambdaS183S1100000_7 r1 = new kotlin.jvm.internal.ALambdaS183S1100000_7
            r0 = 37
            r1.<init>(r11, r6, r0)
            java.lang.String r0 = "ExpressionLog"
            X.C1869390yda.LIZ(r0, r1)
            return r6
        La4:
            r2 = r6
            goto L76
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder.LJI(java.lang.String, java.util.Map):java.lang.Object");
    }

    public static void LJIIIIZZ(LogMonitor logMonitor, String str, Collection collection) {
        if (logMonitor != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("原型树中不存在id为");
            sb.append(str);
            sb.append("的Node，原型树中的Node id有");
            sb.append(collection);
            logMonitor.logLoadWarn(-400, StringBuilderCache.release(sb), new Pair<>("miss_node_id", str), new Pair<>("exist_node_id", collection.toString()));
        }
    }

    public final void LJIIL(List list, Map map, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            StretchNode stretchNode = (StretchNode) map.remove(it.next());
            if (stretchNode != null) {
                ((ArrayList) list2).add(stretchNode.getId());
                if (stretchNode.isComponentRoot() && !this.LJIJI.containsKey(stretchNode.getId())) {
                    this.LJIJJ.add(new C1869690ye4(UpdateType.DELETE, stretchNode.getInstanceId(), stretchNode.getComponentName(), null, null, null, null));
                    this.LJI.remove(stretchNode.getInstanceId());
                }
                LJIIL(stretchNode.getChildrenIdList(), map, list2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.bytedance.locallife.tempo2.node.BaseProtoNode r11, com.bytedance.locallife.tempo2.node.StretchNode r12, java.util.Map r13) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 757
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder.LJIIJ(com.bytedance.locallife.tempo2.node.BaseProtoNode, com.bytedance.locallife.tempo2.node.StretchNode, java.util.Map):boolean");
    }

    public final void LJIIJJI(String str, C1869980yeX c1869980yeX, Map<String, ? extends Object> map, Map<String, Object> map2) {
        int i;
        kotlin.Pair pair;
        int i2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String key = (String) entry.getKey();
            Object value = entry.getValue();
            if (!linkedHashSet.contains(key)) {
                c1869980yeX.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                C1869970yeW c1869970yeW = c1869980yeX.LIZIZ.get(key);
                if (c1869970yeW == null) {
                    map2.put(key, value);
                } else {
                    InterfaceC1870800yfr<? extends Object> interfaceC1870800yfr = c1869970yeW.LIZJ;
                    InterfaceC1870030yec interfaceC1870030yec = c1869970yeW.LIZLLL;
                    if (interfaceC1870030yec == null) {
                        if (interfaceC1870800yfr instanceof InterfaceC1870010yea) {
                            Double dLIZ = C0IO1.LIZ(String.valueOf(value));
                            if (dLIZ != null) {
                                value = Integer.valueOf((int) dLIZ.doubleValue());
                            } else {
                                value = null;
                            }
                        } else if (interfaceC1870800yfr instanceof InterfaceC1870000yeZ) {
                            value = C0IO1.LIZ(String.valueOf(value));
                        } else if (!(interfaceC1870800yfr instanceof InterfaceC1870020yeb) && !(interfaceC1870800yfr instanceof InterfaceC1870340yf7)) {
                            if (interfaceC1870800yfr instanceof InterfaceC1869990yeY) {
                                value = Boolean.valueOf(C1871320ygh.LIZ(value));
                            }
                        } else if (value == null || (value = value.toString()) == null) {
                            value = "";
                        }
                        map2.put(key, value);
                    } else if (interfaceC1870030yec instanceof InterfaceC1869870yeM) {
                        map2.put(key, ((InterfaceC1869870yeM) interfaceC1870030yec).LIZIZ(this.LIZLLL, key, value));
                    } else if (interfaceC1870030yec instanceof InterfaceC1869900yeP) {
                        String[] strArr = c1869970yeW.LIZIZ;
                        if (strArr == null) {
                            LogMonitor logMonitor = this.LIZLLL.LJIIIIZZ;
                            if (Intrinsics.areEqual(str, "style")) {
                                i = -406;
                            } else {
                                i = ErrorConstant.ERROR_OPEN_CONNECTION_NULL;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("名称为");
                            sb.append(key);
                            sb.append((char) 30340);
                            sb.append(str);
                            sb.append("对应的PreDataProcess预处理失败");
                            logMonitor.logLoadWarn(i, StringBuilderCache.release(sb), new Pair<>("name", key));
                        } else {
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            ArrayList arrayList = new ArrayList(strArr.length);
                            for (String str2 : strArr) {
                                linkedHashSet.add(str2);
                                if (map.containsKey(str2)) {
                                    Object obj = linkedHashMap.get(str2);
                                    linkedHashMap2.put(str2, obj);
                                    pair = TuplesKt.to(str2, obj);
                                } else {
                                    pair = TuplesKt.to(str2, null);
                                }
                                arrayList.add(pair);
                            }
                            ((InterfaceC1869900yeP) interfaceC1870030yec).LIZ(this.LIZLLL, arrayList);
                            map2.putAll(linkedHashMap2);
                        }
                    } else {
                        LogMonitor logMonitor2 = this.LIZLLL.LJIIIIZZ;
                        if (Intrinsics.areEqual(str, "style")) {
                            i2 = -404;
                        } else {
                            i2 = -405;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("名称为");
                        sb2.append(key);
                        sb2.append((char) 30340);
                        sb2.append(str);
                        sb2.append("未找到对应的PreDataProcess");
                        logMonitor2.logLoadWarn(i2, StringBuilderCache.release(sb2), new Pair<>("name", key));
                    }
                }
            }
        }
    }

    public final void LJFF(String str, TreeStruct treeStruct, Map<String, Object> map, StretchNode stretchNode, C1869920yeR c1869920yeR) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        this.LJIJI.put(stretchNode.getId(), stretchNode);
        C1869390yda.LIZ("StretchDetailLog", new ALambdaS868S0100000_37(stretchNode, 248));
        LogMonitor logMonitor = this.LIZLLL.LJIIIIZZ;
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(treeStruct.getPostOrderArray()); -1 < lastIndex; lastIndex--) {
            String str2 = treeStruct.getPostOrderArray().get(lastIndex);
            if (!Intrinsics.areEqual(str2, treeStruct.getRootNodeId())) {
                ProtoNode protoNode = treeStruct.getNodeMap().get(str2);
                if (protoNode == null) {
                    LJIIIIZZ(logMonitor, str2, treeStruct.getNodeMap().keySet());
                } else {
                    LJIIIZ(str, stretchNode.getInstanceId(), protoNode, treeStruct, stretchNode.getNodeContext(), map, c1869920yeR, false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.locallife.tempo2.node.StretchNode LIZJ(java.lang.String r21, com.bytedance.locallife.tempo2.node.BaseProtoNode r22, java.lang.String r23, java.lang.String r24, com.bytedance.locallife.tempo2.tree.TreeStruct r25, java.util.Map<java.lang.String, java.lang.Object> r26, java.lang.String r27, java.util.Map<java.lang.String, java.lang.Object> r28) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.res.Resources.NotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            r20 = this;
            r13 = r22
            java.lang.String r1 = r13.getId()
            java.lang.String r0 = r25.getRootNodeId()
            boolean r17 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.bytedance.locallife.tempo2.node.StretchNode r12 = new com.bytedance.locallife.tempo2.node.StretchNode
            r18 = r27
            r16 = r26
            r15 = r24
            r14 = r23
            r19 = r21
            r12.<init>(r13, r14, r15, r16, r17, r18, r19)
            r7 = r20
            X.0ydT r0 = r7.LIZLLL
            com.bytedance.locallife.tempo2.engine.TempoEngine r1 = r0.LIZ
            java.lang.String r0 = r13.getTagName()
            X.0yf4 r0 = r1.LIZLLL(r0)
            java.lang.String r9 = "name"
            r10 = 93
            java.lang.String r2 = "原型树中存在不支持的widget类型["
            r8 = -401(0xfffffffffffffe6f, float:NaN)
            r5 = 0
            r11 = 0
            r6 = 1
            if (r0 != 0) goto L62
            X.0ydT r0 = r7.LIZLLL
            com.bytedance.locallife.tempo2.log.LogMonitor r4 = r0.LJIIIIZZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            java.lang.String r0 = r13.getTagName()
            r1.append(r0)
            r1.append(r10)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            android.util.Pair[] r2 = new android.util.Pair[r6]
            android.util.Pair r1 = new android.util.Pair
            java.lang.String r0 = r13.getTagName()
            r1.<init>(r9, r0)
            r2[r11] = r1
            r4.logLoadWarn(r8, r3, r2)
            return r5
        L62:
            boolean r0 = kotlin.text.StringsKt.isBlank(r15)
            r0 = r0 ^ 1
            if (r0 == 0) goto L77
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.locallife.tempo2.node.StretchNode> r0 = r7.LJIJI
            java.lang.Object r0 = r0.get(r15)
            com.bytedance.locallife.tempo2.node.StretchNode r0 = (com.bytedance.locallife.tempo2.node.StretchNode) r0
            if (r0 == 0) goto L77
            r0.addChild(r12)
        L77:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.locallife.tempo2.node.StretchNode> r1 = r7.LJIJI
            java.lang.String r0 = r12.getParentId()
            java.lang.Object r5 = r1.get(r0)
            com.bytedance.locallife.tempo2.node.StretchNode r5 = (com.bytedance.locallife.tempo2.node.StretchNode) r5
            if (r5 == 0) goto Lbf
            X.0ydT r1 = r7.LIZLLL
            java.lang.String r4 = r5.getTagName()
            com.bytedance.locallife.tempo2.engine.TempoEngine r0 = r1.LIZ
            X.0yf4 r0 = r0.LIZLLL(r4)
            if (r0 != 0) goto Lc5
            com.bytedance.locallife.tempo2.log.LogMonitor r3 = r1.LJIIIIZZ
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            r0.append(r10)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            android.util.Pair[] r1 = new android.util.Pair[r6]
            android.util.Pair r0 = new android.util.Pair
            if (r4 != 0) goto Lae
            java.lang.String r4 = ""
        Lae:
            r0.<init>(r9, r4)
            r1[r11] = r0
            r3.logLoadWarn(r8, r2, r1)
        Lb6:
            boolean r0 = r5.getLazyBuildView()
            if (r0 != r6) goto Lbf
        Lbc:
            r12.setLazyBuildView(r6)
        Lbf:
            r0 = r28
            r7.LJIIJ(r13, r12, r0)
            return r12
        Lc5:
            boolean r0 = r0.LIZIZ()
            if (r0 == r6) goto Lbc
            if (r5 == 0) goto Lbf
            goto Lb6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder.LIZJ(java.lang.String, com.bytedance.locallife.tempo2.node.BaseProtoNode, java.lang.String, java.lang.String, com.bytedance.locallife.tempo2.tree.TreeStruct, java.util.Map, java.lang.String, java.util.Map):com.bytedance.locallife.tempo2.node.StretchNode");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v66, types: [T, java.util.List] */
    public final void LJIIIZ(String str, String str2, ProtoNode protoNode, TreeStruct treeStruct, Map<String, Object> map, Map<String, Object> map2, C1869920yeR c1869920yeR, boolean z) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        T tRelease;
        T forStr;
        int size;
        int size2;
        Object conditionStr;
        String strRelease;
        Map<String, Object> map3;
        Map<String, Object> map4;
        Future<?> futureSubmit;
        Future<?> futureSubmit2;
        LogMonitor logMonitor = this.LIZLLL.LJIIIIZZ;
        String str3 = "";
        if (protoNode instanceof ProtoComponentNode) {
            ProtoComponentNode protoComponentNode = (ProtoComponentNode) protoNode;
            final String componentName = protoComponentNode.getComponentName();
            C1869390yda.LIZ("StretchDetailLog", new ALambdaS164S1200000_37(protoNode, c1869920yeR, componentName, 5));
            TreeStruct treeStruct2 = this.LJFF.getSubTrees().get(protoComponentNode.getComponentName());
            if (treeStruct2 == null) {
                C1869320ydT c1869320ydT = this.LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("build ComponentTree[");
                sb.append(componentName);
                sb.append("] failed,treeStruct is null,id:");
                sb.append(protoNode.getId());
                C1869800yeF.LJ(c1869320ydT, -518, StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1869920yeR.LIZ);
            sb2.append('_');
            sb2.append(protoNode.getId());
            C1869920yeR c1869920yeR2 = new C1869920yeR(StringBuilderCache.release(sb2), "");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(treeStruct2.getRootNodeId());
            sb3.append(c1869920yeR2.LIZ);
            final String strRelease2 = StringBuilderCache.release(sb3);
            StretchNode stretchNode = this.LJ.getNodeMap().get(strRelease2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(protoComponentNode.getPropsMap());
            for (Map.Entry<String, String> entry : protoComponentNode.getDynamicPropsMaps().entrySet()) {
                linkedHashMap.put(entry.getKey(), LJI(entry.getValue(), map2));
            }
            Map mapLIZ = C1869790yeE.LIZ(linkedHashMap, treeStruct2.getDefaultProps());
            if (z) {
                StringBuilder sb4 = StringBuilderCache.get();
                String superNodeId = protoNode.getSuperNodeId();
                if (superNodeId != null) {
                    str3 = superNodeId;
                }
                sb4.append(str3);
                sb4.append(c1869920yeR.LIZIZ);
                strRelease = StringBuilderCache.release(sb4);
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                String superNodeId2 = protoNode.getSuperNodeId();
                if (superNodeId2 != null) {
                    str3 = superNodeId2;
                }
                sb5.append(str3);
                sb5.append(c1869920yeR.LIZ);
                strRelease = StringBuilderCache.release(sb5);
            }
            String str4 = this.LJIJ.get(strRelease);
            if (str4 != null) {
                strRelease = str4;
            }
            Intrinsics.checkNotNullExpressionValue(strRelease, "if (isRepeatBodyRoot) {\n… it\n                    }");
            if (stretchNode == null) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                Map mapLIZ2 = C1869790yeE.LIZ(mapLIZ, treeStruct2.getDefaultData());
                Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(map2);
                mutableMap.put("props", mapLIZ);
                mutableMap.put("data", mapLIZ2);
                String componentName2 = protoComponentNode.getComponentName();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(componentName2);
                sb6.append('-');
                sb6.append(UUID.randomUUID());
                String strRelease3 = StringBuilderCache.release(sb6);
                ProtoNode protoNode2 = treeStruct2.getNodeMap().get(treeStruct2.getRootNodeId());
                if (!(protoNode2 instanceof BaseProtoNode)) {
                    C1869320ydT c1869320ydT2 = this.LIZLLL;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("rootProtoNode type of [");
                    sb7.append(componentName);
                    sb7.append("] is ");
                    sb7.append(C1869790yeE.LIZIZ(protoNode2));
                    sb7.append('!');
                    C1869800yeF.LJ(c1869320ydT2, -512, StringBuilderCache.release(sb7));
                    return;
                }
                BaseProtoNode baseProtoNodeClone = ((BaseProtoNode) protoNode2).clone();
                baseProtoNodeClone.setIndexOfPostOrder(protoNode.getIndexOfPostOrder());
                StretchNode stretchNodeLIZJ = LIZJ(componentName, baseProtoNodeClone, strRelease2, strRelease, treeStruct2, map, strRelease3, mutableMap);
                if (stretchNodeLIZJ == null) {
                    C1869320ydT c1869320ydT3 = this.LIZLLL;
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append("build root node failed of [");
                    sb8.append(protoComponentNode.getComponentName());
                    sb8.append("],id:");
                    sb8.append(baseProtoNodeClone.getId());
                    C1869800yeF.LJ(c1869320ydT3, -517, StringBuilderCache.release(sb8));
                    return;
                }
                this.LJI.put(strRelease3, new C1869700ye5(componentName, strRelease2, mapLIZ, mapLIZ2));
                this.LJIJJ.add(new C1869690ye4(UpdateType.ADD, strRelease3, componentName, null, null, mapLIZ, mapLIZ2));
                C1869390yda.LIZ("StretchDetailLog", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder$openNode$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("no preRootNode for ");
                        sb9.append(strRelease2);
                        sb9.append(" of ");
                        sb9.append(componentName);
                        sb9.append(",build root duration:");
                        sb9.append(System.currentTimeMillis() - jCurrentTimeMillis);
                        return StringBuilderCache.release(sb9);
                    }
                });
                final ALambdaS20S1500000_37 aLambdaS20S1500000_37 = new ALambdaS20S1500000_37(this, (StretchTreeBuilder) componentName, (String) treeStruct2, (TreeStruct) mutableMap, (Map<String, Object>) stretchNodeLIZJ, (StretchNode) c1869920yeR2, (C1869920yeR) 4);
                if (treeStruct2.getNodeMap().size() > 5 && this.LJIIJ != null) {
                    ExecutorService executorService = this.LJIIJ;
                    if (executorService != null && (futureSubmit2 = executorService.submit(new Runnable() { // from class: X.0JaX
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            aLambdaS20S1500000_37.invoke();
                        }
                    })) != null) {
                        this.LJIILL.add(futureSubmit2);
                        C1869390yda.LIZ("StretchDetailLog", new ALambdaS130S1000000_37(componentName, 4));
                        return;
                    }
                    return;
                }
                aLambdaS20S1500000_37.invoke();
                return;
            }
            String instanceId = stretchNode.getInstanceId();
            C1869700ye5 c1869700ye5 = this.LJI.get(instanceId);
            if (c1869700ye5 != null) {
                map3 = c1869700ye5.LIZJ;
            } else {
                map3 = null;
            }
            StretchNode stretchNode2 = this.LJIJI.get(stretchNode.getParentId());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean zAreEqual = Intrinsics.areEqual(mapLIZ, map3);
            final long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (zAreEqual) {
                C1869390yda.LIZ("StretchDetailLog", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder$openNode$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ String invoke() {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("has preRootNode for ");
                        sb9.append(strRelease2);
                        sb9.append(" of ");
                        sb9.append(componentName);
                        sb9.append(",same props,just reuse,compare props duration:");
                        sb9.append(jCurrentTimeMillis3);
                        sb9.append(' ');
                        return StringBuilderCache.release(sb9);
                    }
                });
                StretchNode stretchNodeCloneNode = stretchNode.cloneNode(true);
                if (stretchNode2 != null) {
                    stretchNode2.addChild(stretchNodeCloneNode);
                }
                LJII(stretchNodeCloneNode);
                return;
            }
            final long jCurrentTimeMillis4 = System.currentTimeMillis();
            Map mapLIZ3 = C1869790yeE.LIZ(mapLIZ, treeStruct2.getDefaultData());
            if (c1869700ye5 != null) {
                map4 = c1869700ye5.LIZLLL;
            } else {
                map4 = null;
            }
            Map<String, Object> mutableMap2 = MapsKt__MapsKt.toMutableMap(map2);
            mutableMap2.put("props", mapLIZ);
            mutableMap2.put("data", mapLIZ3);
            ProtoNode protoNode3 = treeStruct2.getNodeMap().get(treeStruct2.getRootNodeId());
            if (!(protoNode3 instanceof BaseProtoNode)) {
                C1869320ydT c1869320ydT4 = this.LIZLLL;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("rootProtoNode type of [");
                sb9.append(componentName);
                sb9.append("] is ");
                sb9.append(C1869790yeE.LIZIZ(protoNode3));
                sb9.append('!');
                C1869800yeF.LJ(c1869320ydT4, -512, StringBuilderCache.release(sb9));
                return;
            }
            BaseProtoNode baseProtoNodeClone2 = ((BaseProtoNode) protoNode3).clone();
            baseProtoNodeClone2.setIndexOfPostOrder(protoNode.getIndexOfPostOrder());
            StretchNode stretchNodeLIZJ2 = LIZJ(componentName, baseProtoNodeClone2, strRelease2, strRelease, treeStruct2, map, instanceId, mutableMap2);
            if (stretchNodeLIZJ2 == null) {
                C1869320ydT c1869320ydT5 = this.LIZLLL;
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("build root node failed of [");
                sb10.append(protoComponentNode.getComponentName());
                sb10.append("],id:");
                sb10.append(protoNode.getId());
                C1869800yeF.LJ(c1869320ydT5, -517, StringBuilderCache.release(sb10));
                return;
            }
            this.LJI.put(instanceId, new C1869700ye5(componentName, strRelease2, mapLIZ, mapLIZ3));
            this.LJIJJ.add(new C1869690ye4(UpdateType.UPDATE_PROPS, instanceId, componentName, map3, map4, mapLIZ, mapLIZ3));
            C1869390yda.LIZ("StretchDetailLog", new Function0<String>() { // from class: com.bytedance.locallife.tempo2.pipeline.StretchTreeBuilder$openNode$6
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append("has preRootNode for ");
                    sb11.append(strRelease2);
                    sb11.append(" of ");
                    sb11.append(componentName);
                    sb11.append(",different props,compare duration:");
                    sb11.append(jCurrentTimeMillis3);
                    sb11.append(".build root duration:");
                    sb11.append(System.currentTimeMillis() - jCurrentTimeMillis4);
                    return StringBuilderCache.release(sb11);
                }
            });
            final ALambdaS20S1500000_37 aLambdaS20S1500000_372 = new ALambdaS20S1500000_37(this, (StretchTreeBuilder) componentName, (String) treeStruct2, (TreeStruct) mutableMap2, (Map<String, Object>) stretchNodeLIZJ2, (StretchNode) c1869920yeR2, (C1869920yeR) 5);
            if (treeStruct2.getNodeMap().size() > 5 && this.LJIIJ != null) {
                ExecutorService executorService2 = this.LJIIJ;
                if (executorService2 == null || (futureSubmit = executorService2.submit(new Runnable() { // from class: X.0JaY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS20S1500000_372.invoke();
                    }
                })) == null) {
                    return;
                }
                C1869390yda.LIZ("StretchDetailLog", new ALambdaS130S1000000_37(componentName, 5));
                this.LJIILL.add(futureSubmit);
                return;
            }
            aLambdaS20S1500000_372.invoke();
            return;
        }
        if (protoNode instanceof ProtoIfNode) {
            ProtoIfNode protoIfNode = (ProtoIfNode) protoNode;
            if (protoIfNode.isScript()) {
                conditionStr = LJI(protoIfNode.getConditionStr(), map2);
            } else {
                conditionStr = protoIfNode.getConditionStr();
            }
            boolean zLIZ = C1871320ygh.LIZ(conditionStr);
            C1869390yda.LIZ("StretchDetailLog", new ALambdaS94S0210000_37(zLIZ, protoNode, c1869920yeR, 2));
            if (zLIZ) {
                LIZLLL(protoIfNode, treeStruct, logMonitor, str, str2, map, map2, c1869920yeR, z);
                C961590b1O c961590b1O = this.LIZLLL.LJIIL;
                if (c961590b1O != null && c961590b1O.LIZ != null) {
                    LIZIZ(protoIfNode, treeStruct, logMonitor, str, str2, map, map2, c1869920yeR, z);
                    return;
                }
                return;
            }
            C961590b1O c961590b1O2 = this.LIZLLL.LJIIL;
            if (c961590b1O2 != null && c961590b1O2.LIZ != null) {
                LIZLLL(protoIfNode, treeStruct, logMonitor, str, str2, map, map2, c1869920yeR, z);
            }
            LIZIZ(protoIfNode, treeStruct, logMonitor, str, str2, map, map2, c1869920yeR, z);
            return;
        }
        if (protoNode instanceof ProtoRepeatNode) {
            ProtoRepeatNode protoRepeatNode = (ProtoRepeatNode) protoNode;
            if (protoRepeatNode.isScript()) {
                forStr = LJI(protoRepeatNode.getForStr(), map2);
            } else {
                forStr = protoRepeatNode.getForStr();
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (forStr instanceof Object[]) {
                objectRef.element = ArraysKt___ArraysKt.toList((Object[]) forStr);
            } else if (forStr instanceof List) {
                objectRef.element = forStr;
            }
            C1869390yda.LIZ("StretchDetailLog", new ALambdaS311S0300000_37(objectRef, (Ref.ObjectRef<List<?>>) protoNode, (ProtoNode) c1869920yeR, (C1869920yeR) 18));
            LJ((List) objectRef.element, protoRepeatNode, map, treeStruct, logMonitor, str, str2, map2, c1869920yeR);
            C961590b1O c961590b1O3 = this.LIZLLL.LJIIL;
            if (c961590b1O3 != null && c961590b1O3.LIZ != null) {
                List list = (List) objectRef.element;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                int i = this.LIZLLL.LJIIL.LIZ.LIZ;
                if (size < i) {
                    List list2 = (List) objectRef.element;
                    if (list2 != null) {
                        size2 = list2.size();
                    } else {
                        size2 = 0;
                    }
                    int i2 = i - size2;
                    ArrayList arrayList = new ArrayList(i2);
                    for (int i3 = 0; i3 < i2; i3++) {
                        arrayList.add(null);
                    }
                    LJ(arrayList, protoRepeatNode, map, treeStruct, logMonitor, str, str2, map2, c1869920yeR);
                    return;
                }
                return;
            }
            return;
        }
        if (protoNode instanceof ProtoVarNode) {
            ProtoVarNode protoVarNode = (ProtoVarNode) protoNode;
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.putAll(protoVarNode.getVarMap());
            for (Map.Entry<String, String> entry2 : protoVarNode.getDynamicVarMap().entrySet()) {
                linkedHashMap2.put(entry2.getKey(), LJI(entry2.getValue(), map2));
            }
            C1869390yda.LIZ("StretchDetailLog", new ALambdaS562S0200000_37((Map) linkedHashMap2, (Map<String, ? extends Object>) protoNode, (ProtoNode) 83));
            for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(protoVarNode.getBodyPostOrderArray()); -1 < lastIndex; lastIndex--) {
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.putAll(map);
                linkedHashMap3.putAll(linkedHashMap2);
                String str5 = protoVarNode.getBodyPostOrderArray().get(lastIndex);
                ProtoNode protoNode4 = treeStruct.getNodeMap().get(str5);
                if (protoNode4 == null) {
                    LJIIIIZZ(logMonitor, str5, treeStruct.getNodeMap().keySet());
                } else {
                    map2.putAll(linkedHashMap3);
                    LJIIIZ(str, str2, protoNode4, treeStruct, linkedHashMap3, map2, c1869920yeR, z);
                }
            }
            return;
        }
        if (protoNode instanceof BaseProtoNode) {
            BaseProtoNode baseProtoNode = (BaseProtoNode) protoNode;
            boolean zAreEqual2 = Intrinsics.areEqual("block", baseProtoNode.getTagName());
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            if (z) {
                StringBuilder sb11 = StringBuilderCache.get();
                String superNodeId3 = protoNode.getSuperNodeId();
                if (superNodeId3 != null) {
                    str3 = superNodeId3;
                }
                sb11.append(str3);
                sb11.append(c1869920yeR.LIZIZ);
                tRelease = StringBuilderCache.release(sb11);
            } else {
                StringBuilder sb12 = StringBuilderCache.get();
                String superNodeId4 = protoNode.getSuperNodeId();
                if (superNodeId4 != null) {
                    str3 = superNodeId4;
                }
                sb12.append(str3);
                sb12.append(c1869920yeR.LIZ);
                tRelease = StringBuilderCache.release(sb12);
            }
            objectRef2.element = tRelease;
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append(protoNode.getId());
            sb13.append(c1869920yeR.LIZ);
            String strRelease4 = StringBuilderCache.release(sb13);
            if (zAreEqual2) {
                ConcurrentHashMap<String, String> concurrentHashMap = this.LJIJ;
                Object obj = concurrentHashMap.get(objectRef2.element);
                if (obj == null) {
                    obj = objectRef2.element;
                }
                Intrinsics.checkNotNullExpressionValue(obj, "block2RealIdMap[superNodeId] ?: superNodeId");
                concurrentHashMap.put(strRelease4, obj);
                C1869390yda.LIZ("StretchDetailLog", new ALambdaS311S0300000_37(protoNode, (ProtoNode) objectRef2, (Ref.ObjectRef<String>) c1869920yeR, (C1869920yeR) 19));
                return;
            }
            String str6 = this.LJIJ.get(objectRef2.element);
            T t2 = str6;
            if (str6 == null) {
                t2 = objectRef2.element;
            }
            objectRef2.element = t2;
            C1869390yda.LIZ("StretchDetailLog", new ALambdaS311S0300000_37(protoNode, (ProtoNode) objectRef2, (Ref.ObjectRef<String>) c1869920yeR, (C1869920yeR) 20));
            StretchNode stretchNodeLIZJ3 = LIZJ(str, baseProtoNode, strRelease4, (String) objectRef2.element, treeStruct, map, str2, map2);
            if (stretchNodeLIZJ3 != null) {
                this.LJIJI.put(stretchNodeLIZJ3.getId(), stretchNodeLIZJ3);
            }
        }
    }

    public final void LIZIZ(ProtoIfNode protoIfNode, TreeStruct treeStruct, LogMonitor logMonitor, String str, String str2, Map<String, Object> map, Map<String, Object> map2, C1869920yeR c1869920yeR, boolean z) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(protoIfNode.getAlternatePostOrderArray()); -1 < lastIndex; lastIndex--) {
            String str3 = protoIfNode.getAlternatePostOrderArray().get(lastIndex);
            ProtoNode protoNode = treeStruct.getNodeMap().get(str3);
            if (protoNode == null) {
                LJIIIIZZ(logMonitor, str3, treeStruct.getNodeMap().keySet());
            } else {
                LJIIIZ(str, str2, protoNode, treeStruct, map, map2, c1869920yeR, z);
            }
        }
    }

    public final void LIZLLL(ProtoIfNode protoIfNode, TreeStruct treeStruct, LogMonitor logMonitor, String str, String str2, Map<String, Object> map, Map<String, Object> map2, C1869920yeR c1869920yeR, boolean z) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(protoIfNode.getConsequentPostOrderArray()); -1 < lastIndex; lastIndex--) {
            String str3 = protoIfNode.getConsequentPostOrderArray().get(lastIndex);
            ProtoNode protoNode = treeStruct.getNodeMap().get(str3);
            if (protoNode == null) {
                LJIIIIZZ(logMonitor, str3, treeStruct.getNodeMap().keySet());
            } else {
                LJIIIZ(str, str2, protoNode, treeStruct, map, map2, c1869920yeR, z);
            }
        }
    }

    public final void LJ(List<?> list, ProtoRepeatNode protoRepeatNode, Map<String, Object> map, TreeStruct treeStruct, LogMonitor logMonitor, String str, String str2, Map<String, Object> map2, C1869920yeR c1869920yeR) throws JSONException, IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        if (list != null) {
            for (int size = list.size() - 1; -1 < size; size--) {
                Object obj = list.get(size);
                for (int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(protoRepeatNode.getBodyPostOrderArray()); -1 < lastIndex; lastIndex--) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.putAll(map);
                    if (obj != null) {
                        linkedHashMap.put(protoRepeatNode.getItemName(), obj);
                    }
                    linkedHashMap.put(protoRepeatNode.getIndexName(), Integer.valueOf(size));
                    String str3 = protoRepeatNode.getBodyPostOrderArray().get(lastIndex);
                    boolean zAreEqual = Intrinsics.areEqual(protoRepeatNode.getBodyRootNodeId(), str3);
                    ProtoNode protoNode = treeStruct.getNodeMap().get(str3);
                    if (protoNode == null) {
                        LJIIIIZZ(logMonitor, str3, treeStruct.getNodeMap().keySet());
                    } else {
                        map2.putAll(linkedHashMap);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c1869920yeR.LIZ);
                        sb.append("_data_");
                        sb.append(size);
                        LJIIIZ(str, str2, protoNode, treeStruct, linkedHashMap, map2, new C1869920yeR(StringBuilderCache.release(sb), c1869920yeR.LIZ), zAreEqual);
                    }
                }
            }
        }
    }

    public StretchTreeBuilder(Map<String, ? extends Object> input, Map<String, ? extends Object> globalProps, String instanceId, C1869320ydT loadConfig, StretchTree preStretchTree, ProtoTree protoTree, ConcurrentHashMap<String, C1869700ye5> componentMap, PreCreateNodeView preCreateNodeView, boolean z, boolean z2, ExecutorService executorService, C1869810yeG c1869810yeG) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Intrinsics.checkNotNullParameter(instanceId, "instanceId");
        Intrinsics.checkNotNullParameter(loadConfig, "loadConfig");
        Intrinsics.checkNotNullParameter(preStretchTree, "preStretchTree");
        Intrinsics.checkNotNullParameter(protoTree, "protoTree");
        Intrinsics.checkNotNullParameter(componentMap, "componentMap");
        this.LIZ = input;
        this.LIZIZ = globalProps;
        this.LIZJ = instanceId;
        this.LIZLLL = loadConfig;
        this.LJ = preStretchTree;
        this.LJFF = protoTree;
        this.LJI = componentMap;
        this.LJII = preCreateNodeView;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = executorService;
        this.LJIIJJI = c1869810yeG;
        this.LJIIL = new AtomicLong(0L);
        this.LJIILIIL = new AtomicInteger(0);
        this.LJIILJJIL = new AtomicInteger(0);
        this.LJIILL = Collections.synchronizedList(new ArrayList());
        this.LJIIZILJ = new C1869940yeT(this);
        this.LJIJ = new ConcurrentHashMap<>();
        this.LJIJI = new ConcurrentHashMap<>();
        this.LJIJJ = Collections.synchronizedList(new ArrayList());
    }
}
