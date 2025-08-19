package com.bytedance.locallife.dito.core.manager;

import X.C1906240zb1;
import X.C1908940zfN;
import X.C1909650zgW;
import X.C1910330zhc;
import X.C1910350zhe;
import X.C1912220zkf;
import X.C1912520zl9;
import X.C1912680zlP;
import X.C1916390zrO;
import X.InterfaceC1908820zfB;
import X.InterfaceC1910370zhg;
import X.InterfaceC1910380zhh;
import X.InterfaceC1911820zk1;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPage;
import com.bytedance.locallife.dito.log.error.DATA_CONTAINER_UPDATE_CONTAINER_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_CONTAINER_UPDATE_TREE_NODE_NULL;
import com.bytedance.locallife.dito.log.error.DATA_CONTAINER_UPDATE_TYPE_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_NODE_NOT_COMPONENT_TYPE;
import com.bytedance.locallife.dito.log.error.DATA_NODE_UPDATE_TREE_NODE_NULL;
import com.bytedance.locallife.dito.log.error.DATA_NODE_UPDATE_TYPE_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_PROVIDER_NOT_REGISTER;
import com.bytedance.locallife.dito.log.error.DATA_REFRESH_CONTAINER_TYPE_ERROR;
import com.bytedance.locallife.dito.log.error.DATA_REFRESH_LAYOUT_EMPTY;
import com.bytedance.locallife.dito.log.error.DATA_REFRESH_NODES_EMPTY;
import com.bytedance.locallife.dito.log.error.DATA_REFRESH_TREE_MAP_EMPTY;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.view.VisibleState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS156S0400000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class DitoDataManager {
    public final DitoViewModel LIZ;
    public final List<InterfaceC1910380zhh> LIZIZ;
    public final Lazy LIZJ;
    public final boolean LIZLLL;

    public DitoDataManager(DitoViewModel ditoViewModel) {
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.LIZ = ditoViewModel;
        this.LIZIZ = arrayList;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(242));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((InterfaceC1910380zhh) it.next()).LIZ(this.LIZ);
        }
        Dito dito = Dito.LIZ;
        this.LIZLLL = C1912680zlP.LJIIJ().getUseDitoNodeMerge();
    }

    public final List LJFF(C1910330zhc c1910330zhc, boolean z) {
        DitoNode ditoNode;
        DitoNode ditoNode2;
        ArrayList arrayList = new ArrayList();
        if ((z && (ditoNode2 = c1910330zhc.LIZ) != null && ditoNode2.isViewStubAndNotInflated(C1912220zkf.LJIIIIZZ(this.LIZ))) || c1910330zhc.LJ == VisibleState.GONE || (ditoNode = c1910330zhc.LIZ) == null) {
            return arrayList;
        }
        if (Intrinsics.areEqual(ditoNode.getType(), "component")) {
            arrayList.add(c1910330zhc);
        } else {
            Iterator<C1910330zhc> it = c1910330zhc.LIZLLL.iterator();
            while (it.hasNext()) {
                arrayList.addAll(LJFF(it.next(), z));
            }
        }
        return arrayList;
    }

    public static List LIZ(List oldModelList, List newModelList) {
        List list;
        String str;
        Intrinsics.checkNotNullParameter(oldModelList, "oldModelList");
        Intrinsics.checkNotNullParameter(newModelList, "newModelList");
        ArrayList arrayList = new ArrayList();
        if (oldModelList.size() > newModelList.size()) {
            str = "remove";
            list = newModelList;
        } else if (oldModelList.size() < newModelList.size()) {
            list = oldModelList;
            str = "loadMore";
        } else {
            list = oldModelList;
            str = "update";
        }
        int size = list.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            if (!Intrinsics.areEqual(oldModelList.get(i2), newModelList.get(i2))) {
                if (i == -1) {
                    i = i2;
                }
            } else if (i != -1) {
                DitoUpdateData ditoUpdateData = new DitoUpdateData("body", "update", i, i2 - i);
                arrayList.add(ditoUpdateData);
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getFinalUpdateData: ");
                sb.append(ditoUpdateData);
                c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
                i = -1;
            }
        }
        if (i != -1) {
            DitoUpdateData ditoUpdateData2 = new DitoUpdateData("body", "update", i, list.size() - i);
            arrayList.add(ditoUpdateData2);
            C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getFinalUpdateData: ");
            sb2.append(ditoUpdateData2);
            c1916390zrO2.i("dito_log", StringBuilderCache.release(sb2));
        }
        if (Intrinsics.areEqual(str, "loadMore")) {
            DitoUpdateData ditoUpdateData3 = new DitoUpdateData("body", str, list.size(), Math.abs(oldModelList.size() - newModelList.size()));
            C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getFinalUpdateData: ");
            sb3.append(ditoUpdateData3);
            c1916390zrO3.i("dito_log", StringBuilderCache.release(sb3));
            arrayList.add(ditoUpdateData3);
        }
        return arrayList;
    }

    public final BaseDitoModel<?> LIZLLL(C1910330zhc treeNode, boolean z) {
        String subType;
        String subType2;
        DitoNode ditoNode;
        Intrinsics.checkNotNullParameter(treeNode, "treeNode");
        if (z && (ditoNode = treeNode.LIZ) != null && ditoNode.isViewStubAndNotInflated(C1912220zkf.LJIIIIZZ(this.LIZ))) {
            DitoNode ditoNode2 = treeNode.LIZ;
            if ((ditoNode2 != null && !ditoNode2.isInflateViewStubAfterFmp()) || this.LIZ.g.LJJLIIIJJI().getValue() == null) {
                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getModelFromProviders return null cause viewStub: ");
                sb.append(treeNode.LIZIZ);
                c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
            }
            return null;
        }
        Iterator it = ((List) this.LIZ.h.LIZIZ.LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            BaseDitoModel<?> baseDitoModelLIZJ = ((InterfaceC1908820zfB) it.next()).LIZJ(this.LIZ, treeNode);
            if (baseDitoModelLIZJ != null) {
                if (Intrinsics.areEqual(this.LIZ.LJIILLIIL(), "goods_detail_page")) {
                    if (Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
                        this.LIZ.h.LJ(baseDitoModelLIZJ);
                        return baseDitoModelLIZJ;
                    }
                    C1912220zkf.LJIILJJIL(this.LIZ, 0L, new ALambdaS562S0200000_37(this, (DitoDataManager) baseDitoModelLIZJ, (BaseDitoModel<?>) 74));
                    return baseDitoModelLIZJ;
                }
                this.LIZ.h.LJ(baseDitoModelLIZJ);
                return baseDitoModelLIZJ;
            }
        }
        DitoViewModel ditoViewModel = this.LIZ;
        DATA_PROVIDER_NOT_REGISTER data_provider_not_register = DATA_PROVIDER_NOT_REGISTER.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        DitoNode ditoNode3 = treeNode.LIZ;
        if (ditoNode3 != null) {
            subType = ditoNode3.getSubType();
        } else {
            subType = null;
        }
        sb2.append(subType);
        sb2.append("未注册");
        String strRelease = StringBuilderCache.release(sb2);
        Pair[] pairArr = new Pair[2];
        DitoNode ditoNode4 = treeNode.LIZ;
        if (ditoNode4 != null) {
            subType2 = ditoNode4.getSubType();
        } else {
            subType2 = null;
        }
        pairArr[0] = TuplesKt.to("node_sub_type", subType2);
        pairArr[1] = TuplesKt.to("node_tag", treeNode.LIZIZ);
        C1912220zkf.LJIIJ(ditoViewModel, data_provider_not_register, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
        return null;
    }

    public final synchronized C1909650zgW LIZIZ(DitoPage ditoNode, Map<String, C1910330zhc> treeMap, Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> containerModelMap) {
        List<DitoUpdateData> listEmptyList;
        boolean z;
        Intrinsics.checkNotNullParameter(ditoNode, "ditoNode");
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Intrinsics.checkNotNullParameter(containerModelMap, "containerModelMap");
        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        if (ditoNode.hasRoot()) {
            LJI(ditoNode, treeMap, containerModelMap);
            z = true;
        } else {
            listEmptyList = LJIIIIZZ(ditoNode.getLayout(), ditoNode.getNodes(), treeMap, containerModelMap);
            z = false;
        }
        return new C1909650zgW(ditoNode, z, listEmptyList);
    }

    public static IndexedValue LIZJ(DitoDataManager ditoDataManager, C1910330zhc oldTreeNode, List modelList) {
        IndexedValue indexedValue;
        Object next;
        Object next2;
        Dito dito = Dito.LIZ;
        boolean fixDitoTreeNodeInsertBug = C1912680zlP.LJIIJ().getFixDitoTreeNodeInsertBug();
        ditoDataManager.getClass();
        Intrinsics.checkNotNullParameter(oldTreeNode, "oldTreeNode");
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        if (fixDitoTreeNodeInsertBug) {
            indexedValue = null;
            while (true) {
                C1910330zhc c1910330zhcLJ = C1910330zhc.LJ(oldTreeNode, null, true, 3);
                if (c1910330zhcLJ == null) {
                    oldTreeNode = C1910330zhc.LJIILJJIL(oldTreeNode, null, 3);
                    if (oldTreeNode == null) {
                        break;
                    }
                } else {
                    Iterator it = CollectionsKt___CollectionsKt.withIndex(modelList).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next2).getValue()).LIZIZ, c1910330zhcLJ)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    indexedValue = (IndexedValue) next2;
                    oldTreeNode = C1910330zhc.LJIILJJIL(c1910330zhcLJ, null, 3);
                    if (oldTreeNode == null || indexedValue != null) {
                        break;
                    }
                }
            }
        } else {
            indexedValue = null;
            while (true) {
                C1910330zhc c1910330zhcLJ2 = C1910330zhc.LJ(oldTreeNode, null, false, 7);
                if (c1910330zhcLJ2 == null) {
                    oldTreeNode = C1910330zhc.LJIILJJIL(oldTreeNode, null, 3);
                    if (oldTreeNode == null) {
                        return indexedValue;
                    }
                } else {
                    Iterator it2 = CollectionsKt___CollectionsKt.withIndex(modelList).iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next = it2.next();
                            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ, c1910330zhcLJ2)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    indexedValue = (IndexedValue) next;
                    oldTreeNode = C1910330zhc.LJIILIIL(c1910330zhcLJ2);
                    if (oldTreeNode == null || indexedValue != null) {
                        break;
                    }
                }
            }
        }
        return indexedValue;
    }

    public final void LJI(DitoPage ditoPage, Map<String, C1910330zhc> treeMap, Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> containerModelMap) {
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Intrinsics.checkNotNullParameter(containerModelMap, "containerModelMap");
        if (ditoPage == null) {
            return;
        }
        Map<String, List<String>> layout = ditoPage.getLayout();
        if (layout != null && !layout.isEmpty()) {
            Map<String, DitoNode> nodes = ditoPage.getNodes();
            if (nodes != null && !nodes.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                LinkedHashMap linkedHashMap2 = (LinkedHashMap) treeMap;
                linkedHashMap2.clear();
                this.LIZ.g.LJJIIJZLJL().setValue(new C1908940zfN());
                Map mapLIZ = C1910350zhe.LIZ(new C1910330zhc((DitoNode) null, "root", (C1910330zhc) null, 8), ditoPage.getLayout(), ditoPage.getNodes(), linkedHashMap);
                this.LIZ.g.LJJIIJZLJL().setValue(new C1908940zfN(null, null, false));
                this.LIZ.g.LJJIIZ().setValue(new C1908940zfN());
                if (mapLIZ.isEmpty()) {
                    C1912220zkf.LJIIJ(this.LIZ, DATA_REFRESH_TREE_MAP_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
                }
                linkedHashMap2.putAll(mapLIZ);
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) containerModelMap;
                for (CopyOnWriteArrayList copyOnWriteArrayList : linkedHashMap3.values()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((BaseDitoModel) it.next()).LJII();
                    }
                    copyOnWriteArrayList.clear();
                }
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    CopyOnWriteArrayList copyOnWriteArrayList2 = (CopyOnWriteArrayList) linkedHashMap3.get(entry.getKey());
                    if (copyOnWriteArrayList2 == null) {
                        DitoViewModel ditoViewModel = this.LIZ;
                        DATA_REFRESH_CONTAINER_TYPE_ERROR data_refresh_container_type_error = DATA_REFRESH_CONTAINER_TYPE_ERROR.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append((String) entry.getKey());
                        sb.append(" 不是内置容器key");
                        C1912220zkf.LJIIJ(ditoViewModel, data_refresh_container_type_error, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", entry.getKey())), null, null);
                    } else {
                        C1910330zhc c1910330zhc = (C1910330zhc) entry.getValue();
                        entry.getKey();
                        copyOnWriteArrayList2.addAll(LJ(this, c1910330zhc, false, 24));
                    }
                }
                this.LIZ.g.LJJIIZ().setValue(new C1908940zfN(null, null, false));
                return;
            }
            C1912220zkf.LJIIJ(this.LIZ, DATA_REFRESH_NODES_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
            return;
        }
        C1912220zkf.LJIIJ(this.LIZ, DATA_REFRESH_LAYOUT_EMPTY.LIZ, null, new LinkedHashMap(), null, null);
    }

    public static List LJ(DitoDataManager ditoDataManager, C1910330zhc c1910330zhc, boolean z, int i) {
        DitoNode ditoNode;
        DitoNode ditoNode2;
        if ((i & 16) != 0) {
            z = true;
        }
        ditoDataManager.getClass();
        ArrayList arrayList = new ArrayList();
        if ((!z || (ditoNode2 = c1910330zhc.LIZ) == null || !ditoNode2.isViewStubAndNotInflated(C1912220zkf.LJIIIIZZ(ditoDataManager.LIZ))) && c1910330zhc.LJ != VisibleState.GONE && (ditoNode = c1910330zhc.LIZ) != null) {
            if (Intrinsics.areEqual(ditoNode.getType(), "component")) {
                BaseDitoModel<?> baseDitoModelLIZLLL = ditoDataManager.LIZLLL(c1910330zhc, true);
                if (baseDitoModelLIZLLL != null) {
                    arrayList.add(baseDitoModelLIZLLL);
                    return arrayList;
                }
            } else {
                Iterator<C1910330zhc> it = c1910330zhc.LIZLLL.iterator();
                while (it.hasNext()) {
                    arrayList.addAll(LJ(ditoDataManager, it.next(), z, 8));
                }
            }
        }
        return arrayList;
    }

    public static DitoUpdateData LJII(DitoDataManager ditoDataManager, List modelList, C1910330zhc oldTreeNode, Map treeMap) {
        Object obj;
        Object next;
        int index;
        ditoDataManager.getClass();
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        Intrinsics.checkNotNullParameter(oldTreeNode, "oldTreeNode");
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Iterator it = CollectionsKt___CollectionsKt.withIndex(modelList).iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ.LIZ(oldTreeNode)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IndexedValue indexedValue = (IndexedValue) next;
        int index2 = -1;
        if (indexedValue == null || (index = indexedValue.getIndex()) == -1) {
            return null;
        }
        if (oldTreeNode.LJIIZILJ()) {
            index2 = index;
        } else {
            for (Object obj2 : CollectionsKt___CollectionsKt.withIndex(modelList)) {
                if (((BaseDitoModel) ((IndexedValue) obj2).getValue()).LIZIZ.LIZ(oldTreeNode)) {
                    obj = obj2;
                }
            }
            IndexedValue indexedValue2 = (IndexedValue) obj;
            if (indexedValue2 != null) {
                index2 = indexedValue2.getIndex();
            }
        }
        C1910330zhc.LIZIZ(treeMap, oldTreeNode);
        if (index <= index2) {
            int i = index2;
            while (true) {
                ((BaseDitoModel) modelList.remove(i)).LJII();
                if (i == index) {
                    break;
                }
                i--;
            }
        }
        DitoUpdateData ditoUpdateData = new DitoUpdateData(C1910330zhc.LJIIIIZZ(oldTreeNode), "remove", index, (index2 - index) + 1);
        C1916390zrO.LIZ.i("dito_log", "updateData: " + ditoUpdateData);
        return ditoUpdateData;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final List<DitoUpdateData> LJIIIIZZ(Map<String, ? extends List<String>> map, Map<String, DitoNode> map2, Map<String, C1910330zhc> treeMap, Map<String, CopyOnWriteArrayList<BaseDitoModel<?>>> containerModelMap) {
        CopyOnWriteArrayList copyOnWriteArrayList;
        String subType;
        String type;
        BaseDitoModel<?> baseDitoModelLIZLLL;
        Object next;
        int index;
        BaseDitoModel<?> baseDitoModelLIZLLL2;
        Object next2;
        List<C1910330zhc> list;
        C1912520zl9 config;
        InterfaceC1910370zhg interfaceC1910370zhg;
        InterfaceC1911820zk1 interfaceC1911820zk1LIZ;
        InterfaceC1910370zhg interfaceC1910370zhg2;
        List<C1910330zhc> list2;
        List<C1910330zhc> list3;
        Intrinsics.checkNotNullParameter(treeMap, "treeMap");
        Intrinsics.checkNotNullParameter(containerModelMap, "containerModelMap");
        C1916390zrO.LIZ.i("dito_log", "--------------------------------- 开始处理数据 ---------------------------------");
        ArrayList arrayList = new ArrayList();
        if (map2 == null) {
            return arrayList;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (map != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<Map.Entry<String, ? extends List<String>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Iterator<String> it2 = it.next().getValue().iterator();
                while (it2.hasNext()) {
                    linkedHashSet.add(it2.next());
                }
            }
            for (Map.Entry<String, ? extends List<String>> entry : map.entrySet()) {
                if (!linkedHashSet.contains(entry.getKey())) {
                    arrayList2.add(entry.getKey());
                    linkedHashSet.add(entry.getKey());
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                String str = (String) it3.next();
                LinkedHashMap linkedHashMap = (LinkedHashMap) treeMap;
                C1910330zhc c1910330zhc = (C1910330zhc) linkedHashMap.get(str);
                if (c1910330zhc == null) {
                    DitoViewModel ditoViewModel = this.LIZ;
                    DATA_CONTAINER_UPDATE_TREE_NODE_NULL data_container_update_tree_node_null = DATA_CONTAINER_UPDATE_TREE_NODE_NULL.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("在原组件树中未找到");
                    sb.append(str);
                    sb.append("对应的组件存在");
                    C1912220zkf.LJIIJ(ditoViewModel, data_container_update_tree_node_null, StringBuilderCache.release(sb), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("node_tag", str)), null, null);
                } else {
                    String strLJIIIIZZ = C1910330zhc.LJIIIIZZ(c1910330zhc);
                    List<BaseDitoModel<?>> list4 = (CopyOnWriteArrayList) ((LinkedHashMap) containerModelMap).get(strLJIIIIZZ);
                    if (list4 == null) {
                        DitoViewModel ditoViewModel2 = this.LIZ;
                        DATA_CONTAINER_UPDATE_CONTAINER_ERROR data_container_update_container_error = DATA_CONTAINER_UPDATE_CONTAINER_ERROR.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(strLJIIIIZZ);
                        sb2.append(" 不是内置容器key");
                        C1912220zkf.LJIIJ(ditoViewModel2, data_container_update_container_error, StringBuilderCache.release(sb2), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", strLJIIIIZZ)), null, null);
                    } else {
                        DitoNode ditoNode = map2.get(str);
                        if (ditoNode != null) {
                            C1910330zhc c1910330zhc2 = new C1910330zhc(ditoNode, c1910330zhc.LIZIZ, c1910330zhc.LIZJ, 8);
                            String updateType = ditoNode.getUpdateType();
                            if (updateType != null) {
                                switch (updateType.hashCode()) {
                                    case -934610812:
                                        if (updateType.equals("remove")) {
                                            DitoUpdateData ditoUpdateDataLJII = LJII(this, list4, c1910330zhc, linkedHashMap);
                                            if (ditoUpdateDataLJII != null) {
                                                arrayList.add(ditoUpdateDataLJII);
                                            }
                                            C1910330zhc c1910330zhc3 = c1910330zhc.LIZJ;
                                            if (c1910330zhc3 != null && (list2 = c1910330zhc3.LIZLLL) != null) {
                                                list2.remove(c1910330zhc);
                                            }
                                            linkedHashMap.remove(c1910330zhc.LIZIZ);
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                    case 94746189:
                                        if (updateType.equals("clear")) {
                                            DitoUpdateData ditoUpdateDataLJII2 = LJII(this, list4, c1910330zhc, linkedHashMap);
                                            if (ditoUpdateDataLJII2 != null) {
                                                arrayList.add(ditoUpdateDataLJII2);
                                            }
                                            c1910330zhc.LIZLLL.clear();
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1085444827:
                                        if (updateType.equals("refresh")) {
                                            DitoUpdateData ditoUpdateDataLJII3 = LJII(this, list4, c1910330zhc, linkedHashMap);
                                            if (ditoUpdateDataLJII3 != null) {
                                                arrayList.add(ditoUpdateDataLJII3);
                                            }
                                            C1910330zhc c1910330zhc4 = c1910330zhc.LIZJ;
                                            if (c1910330zhc4 != null && (list3 = c1910330zhc4.LIZLLL) != null) {
                                                int iIndexOf = list3.indexOf(c1910330zhc);
                                                list3.remove(iIndexOf);
                                                list3.add(iIndexOf, c1910330zhc2);
                                            }
                                            arrayList.add(LJIIIZ(list4, c1910330zhc2, linkedHashMap, map, map2));
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                    case 1845399899:
                                        if (updateType.equals("loadMore")) {
                                            c1910330zhc.LIZ = ditoNode;
                                            arrayList.add(LJIIIZ(list4, c1910330zhc, linkedHashMap, map, map2));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                            DitoViewModel ditoViewModel3 = this.LIZ;
                            DATA_CONTAINER_UPDATE_TYPE_ERROR data_container_update_type_error = DATA_CONTAINER_UPDATE_TYPE_ERROR.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("错误的updateType");
                            sb3.append(ditoNode.getUpdateType());
                            C1912220zkf.LJIIJ(ditoViewModel3, data_container_update_type_error, StringBuilderCache.release(sb3), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("container_type", strLJIIIIZZ), TuplesKt.to("node_tag", c1910330zhc.LIZIZ), TuplesKt.to("node_sub_type", ditoNode.getSubType())), null, null);
                        }
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Map.Entry<String, DitoNode> entry2 : map2.entrySet()) {
            if (!linkedHashSet.contains(entry2.getKey())) {
                if (!entry2.getValue().isComponentNode()) {
                    DitoViewModel ditoViewModel4 = this.LIZ;
                    DATA_NODE_NOT_COMPONENT_TYPE data_node_not_component_type = DATA_NODE_NOT_COMPONENT_TYPE.LIZ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("节点");
                    sb4.append(entry2.getKey());
                    sb4.append("非组件节点走到了组件更新流程, nodeSet: ");
                    sb4.append(GsonProtectorUtils.toJson(this.LIZ.f7976m, linkedHashSet));
                    sb4.append(", updateNodes:");
                    sb4.append(GsonProtectorUtils.toJson(this.LIZ.f7976m, map2.keySet()));
                    C1912220zkf.LJIIJ(ditoViewModel4, data_node_not_component_type, StringBuilderCache.release(sb4), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("node_tag", entry2.getKey()), TuplesKt.to("node_sub_type", entry2.getValue().getSubType()), TuplesKt.to("node_type", entry2.getValue().getType())), null, null);
                } else {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) treeMap;
                    C1910330zhc c1910330zhc5 = (C1910330zhc) linkedHashMap2.get(entry2.getKey());
                    if (c1910330zhc5 == null) {
                        DitoViewModel ditoViewModel5 = this.LIZ;
                        DATA_NODE_UPDATE_TREE_NODE_NULL data_node_update_tree_node_null = DATA_NODE_UPDATE_TREE_NODE_NULL.LIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("未能在原组件树中找到");
                        sb5.append(entry2.getKey());
                        sb5.append("对应的节点");
                        C1912220zkf.LJIIJ(ditoViewModel5, data_node_update_tree_node_null, StringBuilderCache.release(sb5), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("node_tag", entry2.getKey()), TuplesKt.to("node_sub_type", entry2.getValue().getSubType())), null, null);
                    } else {
                        DitoNode value = entry2.getValue();
                        if (Intrinsics.areEqual(value.getUpdateType(), "update") && (((config = value.getConfig()) == null || !config.LIZJ()) && this.LIZLLL && (interfaceC1910370zhg = (InterfaceC1910370zhg) this.LIZJ.getValue()) != null && (interfaceC1911820zk1LIZ = interfaceC1910370zhg.LIZ(value)) != null && (interfaceC1910370zhg2 = (InterfaceC1910370zhg) this.LIZJ.getValue()) != null)) {
                            interfaceC1910370zhg2.LIZIZ(c1910330zhc5.LIZ, value, interfaceC1911820zk1LIZ);
                        }
                        c1910330zhc5.LIZ = value;
                        String strLJIIIIZZ2 = C1910330zhc.LJIIIIZZ(c1910330zhc5);
                        if (strLJIIIIZZ2 != null && (copyOnWriteArrayList = (CopyOnWriteArrayList) ((LinkedHashMap) containerModelMap).get(strLJIIIIZZ2)) != null) {
                            String updateType2 = entry2.getValue().getUpdateType();
                            if (updateType2 != null) {
                                int iHashCode = updateType2.hashCode();
                                int index2 = -1;
                                if (iHashCode != -934610812) {
                                    if (iHashCode != -838846263) {
                                        if (iHashCode == 1085444827 && updateType2.equals("refresh")) {
                                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                            C1906240zb1.LIZ(null, new ALambdaS156S0400000_37(objectRef, (Ref.ObjectRef<BaseDitoModel<?>>) this, (DitoDataManager) c1910330zhc5, (C1910330zhc) copyOnWriteArrayList, (List<? extends BaseDitoModel<?>>) 6));
                                            int iIndexOf2 = copyOnWriteArrayList.indexOf(objectRef.element) + 1;
                                            C1910330zhc c1910330zhc6 = (C1910330zhc) linkedHashMap2.get(c1910330zhc5.LIZIZ);
                                            if (c1910330zhc6 != null && (baseDitoModelLIZLLL = LIZLLL(c1910330zhc6, true)) != null) {
                                                copyOnWriteArrayList.add(iIndexOf2, baseDitoModelLIZLLL);
                                                DitoUpdateData ditoUpdateData = new DitoUpdateData(strLJIIIIZZ2, "loadMore", iIndexOf2, 1);
                                                C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("叶子节点增加信息: ");
                                                sb6.append(ditoUpdateData);
                                                c1916390zrO.i("dito_log", StringBuilderCache.release(sb6));
                                                arrayList3.add(ditoUpdateData);
                                            }
                                        }
                                    } else if (updateType2.equals("update")) {
                                        Iterator it4 = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList).iterator();
                                        while (true) {
                                            if (it4.hasNext()) {
                                                next = it4.next();
                                                if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next).getValue()).LIZIZ, c1910330zhc5)) {
                                                }
                                            } else {
                                                next = null;
                                            }
                                        }
                                        IndexedValue indexedValue = (IndexedValue) next;
                                        if (indexedValue != null && (index = indexedValue.getIndex()) >= 0 && index < copyOnWriteArrayList.size()) {
                                            BaseDitoModel baseDitoModel = (BaseDitoModel) copyOnWriteArrayList.remove(index);
                                            if (baseDitoModel != null) {
                                                baseDitoModel.LJII();
                                            }
                                            C1910330zhc c1910330zhc7 = (C1910330zhc) linkedHashMap2.get(entry2.getKey());
                                            if (c1910330zhc7 != null && (baseDitoModelLIZLLL2 = LIZLLL(c1910330zhc7, true)) != null) {
                                                copyOnWriteArrayList.add(index, baseDitoModelLIZLLL2);
                                                DitoUpdateData ditoUpdateData2 = new DitoUpdateData(strLJIIIIZZ2, "update", index, 1);
                                                C1916390zrO c1916390zrO2 = C1916390zrO.LIZ;
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("叶子节点更新信息: ");
                                                sb7.append(ditoUpdateData2);
                                                c1916390zrO2.i("dito_log", StringBuilderCache.release(sb7));
                                                arrayList3.add(ditoUpdateData2);
                                            }
                                        }
                                    }
                                } else if (updateType2.equals("remove")) {
                                    Iterator it5 = CollectionsKt___CollectionsKt.withIndex(copyOnWriteArrayList).iterator();
                                    while (true) {
                                        if (it5.hasNext()) {
                                            next2 = it5.next();
                                            if (Intrinsics.areEqual(((BaseDitoModel) ((IndexedValue) next2).getValue()).LIZIZ, c1910330zhc5)) {
                                            }
                                        } else {
                                            next2 = null;
                                        }
                                    }
                                    IndexedValue indexedValue2 = (IndexedValue) next2;
                                    if (indexedValue2 != null) {
                                        index2 = indexedValue2.getIndex();
                                    }
                                    copyOnWriteArrayList.remove(index2);
                                    linkedHashMap2.remove(c1910330zhc5.LIZIZ);
                                    C1910330zhc c1910330zhc8 = c1910330zhc5.LIZJ;
                                    if (c1910330zhc8 != null && (list = c1910330zhc8.LIZLLL) != null) {
                                        list.remove(c1910330zhc5);
                                    }
                                    DitoUpdateData ditoUpdateData3 = new DitoUpdateData(strLJIIIIZZ2, "remove", index2, 1);
                                    C1916390zrO c1916390zrO3 = C1916390zrO.LIZ;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("叶子节点更新信息: ");
                                    sb8.append(ditoUpdateData3);
                                    c1916390zrO3.i("dito_log", StringBuilderCache.release(sb8));
                                    arrayList3.add(ditoUpdateData3);
                                }
                            }
                            DitoViewModel ditoViewModel6 = this.LIZ;
                            DATA_NODE_UPDATE_TYPE_ERROR data_node_update_type_error = DATA_NODE_UPDATE_TYPE_ERROR.LIZ;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("错误的节点updateType");
                            sb9.append(entry2.getValue().getUpdateType());
                            String strRelease = StringBuilderCache.release(sb9);
                            Pair[] pairArr = new Pair[4];
                            pairArr[0] = TuplesKt.to("container_type", strLJIIIIZZ2);
                            pairArr[1] = TuplesKt.to("node_tag", c1910330zhc5.LIZIZ);
                            DitoNode ditoNode2 = c1910330zhc5.LIZ;
                            if (ditoNode2 != null) {
                                subType = ditoNode2.getSubType();
                            } else {
                                subType = null;
                            }
                            pairArr[2] = TuplesKt.to("node_sub_type", subType);
                            DitoNode ditoNode3 = c1910330zhc5.LIZ;
                            if (ditoNode3 != null) {
                                type = ditoNode3.getType();
                            } else {
                                type = null;
                            }
                            pairArr[3] = TuplesKt.to("node_type", type);
                            C1912220zkf.LJIIJ(ditoViewModel6, data_node_update_type_error, strRelease, MapsKt__MapsKt.mutableMapOf(pairArr), null, null);
                        }
                    }
                }
            }
        }
        arrayList.addAll(arrayList3);
        C1916390zrO.LIZ.i("dito_log", "--------------------------------- 处理数据结束 ---------------------------------");
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final DitoUpdateData LJIIIZ(List<BaseDitoModel<?>> list, C1910330zhc c1910330zhc, Map<String, C1910330zhc> map, Map<String, ? extends List<String>> map2, Map<String, DitoNode> map3) {
        int i;
        int iIndexOf;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1910330zhc c1910330zhc2 = null;
        C1906240zb1.LIZ(null, new ALambdaS156S0400000_37(objectRef, (Ref.ObjectRef<BaseDitoModel<?>>) this, (DitoDataManager) c1910330zhc, (C1910330zhc) list, (List<? extends BaseDitoModel<?>>) 6));
        BaseDitoModel baseDitoModel = (BaseDitoModel) objectRef.element;
        int iIndexOf2 = CollectionsKt___CollectionsKt.indexOf((List<? extends BaseDitoModel>) list, baseDitoModel) + 1;
        map.putAll(C1910350zhe.LIZ(c1910330zhc, map2, map3, null));
        if (baseDitoModel != null) {
            c1910330zhc2 = baseDitoModel.LIZIZ;
        }
        List listLJFF = LJFF(c1910330zhc, true);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listLJFF;
        if (!arrayList2.isEmpty()) {
            if (c1910330zhc2 != null && (iIndexOf = arrayList2.indexOf(c1910330zhc2)) >= 0) {
                i = iIndexOf + 1;
            } else {
                i = 0;
            }
            int size = arrayList2.size();
            while (i < size) {
                BaseDitoModel<?> baseDitoModelLIZLLL = LIZLLL((C1910330zhc) arrayList2.get(i), true);
                if (baseDitoModelLIZLLL != null) {
                    arrayList.add(baseDitoModelLIZLLL);
                }
                i++;
            }
        }
        list.addAll(iIndexOf2, arrayList);
        DitoUpdateData ditoUpdateData = new DitoUpdateData(C1910330zhc.LJIIIIZZ(c1910330zhc), "loadMore", iIndexOf2, arrayList.size());
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("列表加载更多信息: ");
        sb.append(ditoUpdateData);
        c1916390zrO.i("dito_log", StringBuilderCache.release(sb));
        return ditoUpdateData;
    }
}
