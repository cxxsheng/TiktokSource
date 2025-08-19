package com.bytedance.creativex.camerakit.camera.recorder.bizapi;

import X.C1762470vr8;
import X.C1762480vr9;
import X.C1762490vrA;
import X.C471300ITl;
import X.InterfaceC1762070vqU;
import X.InterfaceC1762160vqd;
import X.InterfaceC1773750w9K;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import com.ss.android.vesdk.IVERecorderBusiness;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS160S1100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes30.dex */
public final class BizApiEffectComposer implements InterfaceC1762070vqU {
    public final IVERecorderBusiness LIZ;
    public final HashMap<Integer, List<ComposerInfo>> LIZIZ;

    @Override // X.InterfaceC1762070vqU
    public final InterfaceC1773750w9K beginComposerTransition() {
        return new C1762470vr8(this);
    }

    @Override // X.InterfaceC1762070vqU
    public final void LJJL() {
        this.LIZIZ.clear();
        LJJLJ();
    }

    public final void LJJLJ() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Collection<List<ComposerInfo>> collectionValues = this.LIZIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            List<ComposerInfo> list = (List) it.next();
            Intrinsics.checkNotNull(list);
            for (ComposerInfo composerInfo : list) {
                arrayList.add(composerInfo.a);
                arrayList2.add(composerInfo.getExtra());
            }
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 1;
        c1762490vrA.LJ = strArr;
        c1762490vrA.LJFF = strArr2;
        LJJLL(c1762490vrA);
    }

    public final int LJJLL(C1762490vrA c1762490vrA) {
        InterfaceC1762160vqd effectControl = this.LIZ.getEffectControl();
        if (effectControl != null) {
            return effectControl.LJIJJ(c1762490vrA);
        }
        return -1;
    }

    public BizApiEffectComposer(IVERecorderBusiness recBizApi) {
        Intrinsics.checkNotNullParameter(recBizApi, "recBizApi");
        this.LIZ = recBizApi;
        this.LIZIZ = new HashMap<>(8);
    }

    @Override // X.InterfaceC1762070vqU
    public final int LJIIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 32;
        c1762490vrA.LJ = nodePaths;
        return LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final void enableComposerMode(boolean z) {
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 2;
        c1762490vrA.LIZIZ = z ? 1 : 0;
        c1762490vrA.LIZJ = 0;
        LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final List<ComposerInfo> getNodesByType(int i) {
        List<ComposerInfo> list = this.LIZIZ.get(Integer.valueOf(i));
        if (list != null) {
            return CollectionsKt___CollectionsKt.toList(list);
        }
        return null;
    }

    @Override // X.InterfaceC1762070vqU
    public final int LJIJ(String[] nodePaths) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        int length = nodePaths.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = "";
        }
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 16;
        c1762490vrA.LJ = nodePaths;
        c1762490vrA.LJFF = strArr;
        return LJJLL(c1762490vrA);
    }

    public final void LJJLJLI(String str) {
        Set<Integer> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Integer num : setKeySet) {
            List<ComposerInfo> list = this.LIZIZ.get(num);
            if (list != null) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) list, (Function1) new ALambdaS160S1100000_35(num, str, 1));
            }
        }
    }

    @Override // X.InterfaceC1762070vqU
    public final void removeNodes(List<ComposerInfo> nodes) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        if (nodes.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (ComposerInfo composerInfo : nodes) {
            arrayList.add(composerInfo.a);
            LJJLJLI(composerInfo.a);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 32;
        c1762490vrA.LJ = strArr;
        LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final void LJJII(C1762470vr8 composerOperation) {
        List<ComposerInfo> list;
        Intrinsics.checkNotNullParameter(composerOperation, "composerOperation");
        if (composerOperation.LIZIZ.size() > 0) {
            Iterator<C1762480vr9> it = composerOperation.LIZIZ.iterator();
            while (it.hasNext()) {
                C1762480vr9 next = it.next();
                int i = next.LIZ;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3) {
                                this.LIZIZ.remove(Integer.valueOf(next.LIZIZ));
                            }
                        } else {
                            LJJLJLI(next.LIZJ);
                        }
                    } else {
                        List<ComposerInfo> list2 = this.LIZIZ.get(Integer.valueOf(next.LIZIZ));
                        if (list2 == null) {
                            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
                            String str = null;
                            copyOnWriteArrayList.add(new ComposerInfo(next.LIZJ, next.LJFF, str, str, 12));
                            this.LIZIZ.put(Integer.valueOf(next.LIZIZ), copyOnWriteArrayList);
                        } else {
                            String str2 = null;
                            list2.add(new ComposerInfo(next.LIZJ, next.LJFF, str2, str2, 12));
                        }
                    }
                } else {
                    this.LIZIZ.clear();
                    C1762490vrA c1762490vrA = new C1762490vrA();
                    c1762490vrA.LIZ = 1;
                    c1762490vrA.LJ = new String[0];
                    c1762490vrA.LJFF = new String[0];
                    LJJLL(c1762490vrA);
                }
            }
            LJJLJ();
        }
        Iterator<C1762480vr9> it2 = composerOperation.LIZJ.iterator();
        while (it2.hasNext()) {
            C1762480vr9 next2 = it2.next();
            int i2 = next2.LIZIZ;
            if (i2 != -1 && (list = this.LIZIZ.get(Integer.valueOf(i2))) != null) {
                for (ComposerInfo composerInfo : list) {
                    String str3 = composerInfo.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next2.LIZJ);
                    sb.append(';');
                    sb.append(next2.LIZLLL);
                    if (StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) StringBuilderCache.release(sb), false, 2, (Object) null)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(next2.LIZJ);
                        sb2.append(';');
                        sb2.append(next2.LIZLLL);
                        sb2.append(';');
                        sb2.append(next2.LJ);
                        String strRelease = StringBuilderCache.release(sb2);
                        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                        composerInfo.a = strRelease;
                    }
                    String str4 = composerInfo.a;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(next2.LIZJ);
                    sb3.append(':');
                    sb3.append(next2.LIZLLL);
                    if (StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) StringBuilderCache.release(sb3), false, 2, (Object) null)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(next2.LIZJ);
                        sb4.append(':');
                        sb4.append(next2.LIZLLL);
                        sb4.append(':');
                        sb4.append(next2.LJ);
                        String strRelease2 = StringBuilderCache.release(sb4);
                        Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                        composerInfo.a = strRelease2;
                    }
                }
            }
            updateComposerNode(next2.LIZJ, next2.LIZLLL, next2.LJ);
        }
    }

    @Override // X.InterfaceC1762070vqU
    public final int[] checkComposerNodeExclusion(String nodePath, String nodeKey) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeKey, "nodeKey");
        int[] iArrLJJJJL = this.LIZ.getEffectControl().LJJJJL(nodePath, nodeKey);
        if (iArrLJJJJL == null) {
            return new int[0];
        }
        return iArrLJJJJL;
    }

    @Override // X.InterfaceC1762070vqU
    public final void forceResetNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        this.LIZIZ.clear();
        HashMap<Integer, List<ComposerInfo>> map = this.LIZIZ;
        Integer numValueOf = Integer.valueOf(i);
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        CollectionsKt.filterNotNullTo(nodes, copyOnWriteArrayList);
        map.put(numValueOf, copyOnWriteArrayList);
        LJJLJ();
    }

    @Override // X.InterfaceC1762070vqU
    public final int[][] LJJJLIIL(String[] nodePaths, String[] nodeKeys) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        int[][] iArrLJJL = this.LIZ.getEffectControl().LJJL(nodePaths, nodeKeys);
        if (iArrLJJL == null) {
            int length = nodePaths.length;
            iArrLJJL = new int[length][];
            for (int i = 0; i < length; i++) {
                iArrLJJL[i] = new int[2];
            }
        }
        return iArrLJJL;
    }

    @Override // X.InterfaceC1762070vqU
    public final void setNodesByType(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        List<ComposerInfo> copyOnWriteArrayList = this.LIZIZ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.LIZIZ.put(Integer.valueOf(i), copyOnWriteArrayList);
        }
        CollectionsKt.filterNotNullTo(nodes, copyOnWriteArrayList);
        LJJLJ();
    }

    @Override // X.InterfaceC1762070vqU
    public final void batchRemoveNodes(List<ComposerInfo> nodes, int i) throws Exception {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        List<ComposerInfo> list = this.LIZIZ.get(Integer.valueOf(i));
        if (list != null) {
            list.removeAll(nodes);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(nodes, 10));
            Iterator<T> it = nodes.iterator();
            while (it.hasNext()) {
                arrayList.add(((ComposerInfo) it.next()).a);
            }
            String[] strArr = (String[]) arrayList.toArray(new String[0]);
            C1762490vrA c1762490vrA = new C1762490vrA();
            c1762490vrA.LIZ = 32;
            c1762490vrA.LJ = strArr;
            LJJLL(c1762490vrA);
            return;
        }
        throw new Exception("should not go this case ");
    }

    @Override // X.InterfaceC1762070vqU
    public final void batchAddNodes(List<ComposerInfo> nodes, int i) {
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        List<ComposerInfo> list = this.LIZIZ.get(Integer.valueOf(i));
        if (list == null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.addAll(nodes);
            this.LIZIZ.put(Integer.valueOf(i), copyOnWriteArrayList);
        } else {
            list.removeAll(nodes);
            list.addAll(nodes);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(nodes, 10));
        Iterator<T> it = nodes.iterator();
        while (it.hasNext()) {
            arrayList.add(((ComposerInfo) it.next()).a);
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(nodes, 10));
        Iterator<T> it2 = nodes.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ComposerInfo) it2.next()).getExtra());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 16;
        c1762490vrA.LJ = strArr;
        c1762490vrA.LJFF = strArr2;
        LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final void replaceNodesByType(List<ComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        HashMap<Integer, List<ComposerInfo>> map = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<Integer, List<ComposerInfo>> entry : map.entrySet()) {
            if (entry.getKey().intValue() == i) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) it.next()).iterator();
            while (it2.hasNext()) {
                arrayList.add(((ComposerInfo) it2.next()).a);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (ComposerInfo composerInfo : newNodes) {
            arrayList3.add(composerInfo.a);
            arrayList2.add(composerInfo.getExtra());
        }
        List<ComposerInfo> copyOnWriteArrayList = this.LIZIZ.get(Integer.valueOf(i));
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        } else {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            this.LIZIZ.put(Integer.valueOf(i), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.addAll(newNodes);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) arrayList3.toArray(new String[0]);
        String[] strArr3 = (String[]) arrayList2.toArray(new String[0]);
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 64;
        c1762490vrA.LIZLLL = strArr;
        c1762490vrA.LJ = strArr2;
        c1762490vrA.LJFF = strArr3;
        LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final int updateComposerNode(String nodePath, String nodeTag, float f) {
        Intrinsics.checkNotNullParameter(nodePath, "nodePath");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 8;
        c1762490vrA.LJ = new String[]{nodePath};
        c1762490vrA.LJI = new String[]{nodeTag};
        c1762490vrA.LJII = new float[]{f};
        return LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final void replaceNodes(List<ComposerInfo> oldNodes, List<ComposerInfo> newNodes, int i) {
        Intrinsics.checkNotNullParameter(oldNodes, "oldNodes");
        Intrinsics.checkNotNullParameter(newNodes, "newNodes");
        List<ComposerInfo> list = this.LIZIZ.get(Integer.valueOf(i));
        if (list == null) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.removeAll(oldNodes);
            copyOnWriteArrayList.addAll(newNodes);
            this.LIZIZ.put(Integer.valueOf(i), copyOnWriteArrayList);
        } else {
            list.removeAll(oldNodes);
            list.addAll(newNodes);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(oldNodes, 10));
        Iterator<T> it = oldNodes.iterator();
        while (it.hasNext()) {
            arrayList.add(C471300ITl.LIZ(((ComposerInfo) it.next()).a));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newNodes, 10));
        Iterator<T> it2 = newNodes.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((ComposerInfo) it2.next()).a);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newNodes, 10));
        Iterator<T> it3 = newNodes.iterator();
        while (it3.hasNext()) {
            arrayList3.add(((ComposerInfo) it3.next()).getExtra());
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        String[] strArr2 = (String[]) arrayList2.toArray(new String[0]);
        String[] strArr3 = (String[]) arrayList3.toArray(new String[0]);
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 64;
        c1762490vrA.LIZLLL = strArr;
        c1762490vrA.LJ = strArr2;
        c1762490vrA.LJFF = strArr3;
        LJJLL(c1762490vrA);
    }

    @Override // X.InterfaceC1762070vqU
    public final int updateMultiComposerNodes(int i, String[] nodePaths, String[] nodeKeys, float[] values) {
        Intrinsics.checkNotNullParameter(nodePaths, "nodePaths");
        Intrinsics.checkNotNullParameter(nodeKeys, "nodeKeys");
        Intrinsics.checkNotNullParameter(values, "values");
        C1762490vrA c1762490vrA = new C1762490vrA();
        c1762490vrA.LIZ = 8;
        c1762490vrA.LJ = nodePaths;
        c1762490vrA.LJI = nodeKeys;
        c1762490vrA.LJII = values;
        return LJJLL(c1762490vrA);
    }
}
