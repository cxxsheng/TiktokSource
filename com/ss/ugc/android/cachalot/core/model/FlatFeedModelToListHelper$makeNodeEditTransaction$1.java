package com.ss.ugc.android.cachalot.core.model;

import X.C898380Z6b;
import X.InterfaceC500160Jch;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.cachalot.core.ab.RedefinedLeafNodeCriteriaOptimize;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes15.dex */
public final class FlatFeedModelToListHelper$makeNodeEditTransaction$1 implements NodeEditTransaction {
    public final Set<C898380Z6b> LIZ = new LinkedHashSet();
    public boolean LIZIZ = true;
    public boolean LIZJ = true;
    public boolean LIZLLL;
    public final /* synthetic */ FeedStructModel LJ;
    public final /* synthetic */ FlatFeedModelToListHelper LJFF;

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final NodeEditTransaction LIZ() {
        this.LIZIZ = false;
        return this;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final NodeEditTransaction doNotNotify() {
        this.LIZJ = false;
        return this;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final FeedStructModel getAnchor() {
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean commit() {
        /*
            r6 = this;
            boolean r1 = r6.LIZLLL
            r0 = 0
            if (r1 == 0) goto L6
            return r0
        L6:
            java.lang.String r1 = "FlatFeedModelToListHelper"
            java.lang.String r0 = "NodeEditTransaction.commit"
            com.ss.ugc.android.cachalot.core.util.CachalotALog.LJ(r1, r0)
            java.util.Set<X.0Z6b> r0 = r6.LIZ
            java.util.Iterator r5 = r0.iterator()
        L13:
            boolean r0 = r5.hasNext()
            r4 = 1
            if (r0 == 0) goto L3d
            java.lang.Object r3 = r5.next()
            r2 = r3
            X.0Z6b r2 = (X.C898380Z6b) r2
            com.ss.ugc.android.cachalot.core.model.UpdateType r1 = r2.LIZ
            com.ss.ugc.android.cachalot.core.model.UpdateType r0 = com.ss.ugc.android.cachalot.core.model.UpdateType.NOTIFY_ALL
            if (r1 == r0) goto L2f
            java.lang.Integer r0 = r2.LIZIZ
            if (r0 == 0) goto L2f
            java.lang.Integer r0 = r2.LIZJ
            if (r0 != 0) goto L13
        L2f:
            if (r3 == 0) goto L3d
            java.util.Set<X.0Z6b> r0 = r6.LIZ
            r0.clear()
            java.util.Set<X.0Z6b> r1 = r6.LIZ
            X.0Z6b r0 = X.C898420Z6f.LIZ
            r1.add(r0)
        L3d:
            boolean r0 = r6.LIZJ
            if (r0 == 0) goto L4b
            com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper r1 = r6.LJFF
            java.util.Set<X.0Z6b> r0 = r6.LIZ
            r1.LJIILLIIL(r0)
        L48:
            r6.LIZLLL = r4
            return r4
        L4b:
            com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper r0 = r6.LJFF
            r0.c = r4
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1.commit():boolean");
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean update() {
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.update, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        this.LIZ.add(new C898380Z6b(UpdateType.CONTENT_CHANGE, this.LJ.getIndexInFlatList(), 1));
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean remove() {
        CopyOnWriteArrayList<FeedStructModel> children;
        C898380Z6b c898380Z6b;
        CopyOnWriteArrayList<FeedStructModel> children2;
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.remove, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        FeedStructModel feedStructModelM1036getParent = this.LJ.m1036getParent();
        if (feedStructModelM1036getParent == null || (children = feedStructModelM1036getParent.getChildren()) == null) {
            return false;
        }
        if (!((Boolean) FlatRemoveSkipDeleteFix.LIZ.getValue()).booleanValue()) {
            this.LJ.traverse(new ALambdaS905S0100000_21(this.LJFF, 274));
        }
        boolean zRemove = children.remove(this.LJ);
        FlatFeedModelToListHelper flatFeedModelToListHelper = this.LJFF;
        FeedStructModel feedStructModel = this.LJ;
        if (!flatFeedModelToListHelper.i && (((children2 = feedStructModelM1036getParent.getChildren()) == null || children2.isEmpty()) && feedStructModelM1036getParent.m1036getParent() != null)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parent has no children anymore after remove, parent: ");
            sb2.append(System.identityHashCode(feedStructModelM1036getParent));
            CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
            feedStructModelM1036getParent.removeSelf(true);
        }
        if (zRemove) {
            Integer indexInFlatList = null;
            if (flatFeedModelToListHelper.i) {
                if (feedStructModel.isLeafNodeNew()) {
                    this.LIZ.add(new C898380Z6b(UpdateType.REMOVE, feedStructModel.getIndexInFlatList(), 1));
                } else {
                    Set<C898380Z6b> set = this.LIZ;
                    UpdateType updateType = UpdateType.REMOVE;
                    FeedStructModel feedStructModelLJFF = FlatFeedModelToListHelperKt.LJFF(feedStructModel);
                    if (feedStructModelLJFF != null) {
                        indexInFlatList = feedStructModelLJFF.getIndexInFlatList();
                    }
                    set.add(new C898380Z6b(updateType, indexInFlatList, feedStructModel.getLeafCount()));
                }
            } else {
                Set<C898380Z6b> set2 = this.LIZ;
                if (feedStructModel.isLeafNode()) {
                    c898380Z6b = new C898380Z6b(UpdateType.REMOVE, feedStructModel.getIndexInFlatList(), 1);
                } else {
                    UpdateType updateType2 = UpdateType.REMOVE;
                    FeedStructModel feedStructModelLJ = FlatFeedModelToListHelperKt.LJ(feedStructModel);
                    if (feedStructModelLJ != null) {
                        indexInFlatList = feedStructModelLJ.getIndexInFlatList();
                    }
                    c898380Z6b = new C898380Z6b(updateType2, indexInFlatList, feedStructModel.getLeafCount());
                }
                set2.add(c898380Z6b);
            }
            if (this.LIZIZ) {
                commit();
            }
        }
        return zRemove;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean reorder() {
        Integer leafCount;
        FeedStructModel feedStructModel;
        FeedStructModel anchor;
        int iIntValue;
        FeedStructModel feedStructModelM1036getParent;
        CopyOnWriteArrayList<FeedStructModel> children;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.reorder, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this.LJ);
        int i = 0;
        while (true) {
            leafCount = null;
            if (linkedList.isEmpty()) {
                break;
            }
            FeedStructModel feedStructModel2 = (FeedStructModel) linkedList.poll();
            if (feedStructModel2 != null) {
                if (feedStructModel2.isLeafNode()) {
                    i++;
                }
                String fp = feedStructModel2.getFp();
                if (fp != null && (anchor = FlatFeedModelToListHelperKt.LJIIIIZZ(this.LJFF.a).locateByFp(fp).getAnchor()) != null && anchor.m1036getParent() != null) {
                    FeedStructModel feedStructModelM1036getParent2 = feedStructModel2.m1036getParent();
                    Integer indexInParent = feedStructModel2.getIndexInParent();
                    if (indexInParent != null) {
                        iIntValue = indexInParent.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    feedStructModel2.removeSelf(true);
                    CopyOnWriteArrayList<FeedStructModel> children2 = anchor.getChildren();
                    if (children2 != null && (feedStructModelM1036getParent = anchor.m1036getParent()) != null && (children = feedStructModelM1036getParent.getChildren()) != null) {
                        children.addAll(children2);
                    }
                    anchor.setChildren(feedStructModel2.getChildren());
                    anchor.setParent(feedStructModelM1036getParent2);
                    anchor.setIndexInParent(Integer.valueOf(iIntValue));
                    if (feedStructModelM1036getParent2 != null) {
                        feedStructModelM1036getParent2.addChild(anchor, iIntValue, true);
                    }
                }
                CopyOnWriteArrayList<FeedStructModel> children3 = feedStructModel2.getChildren();
                if (children3 != null) {
                    Iterator<FeedStructModel> it = children3.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel3 = next;
                        feedStructModel3.setIndexInParent(Integer.valueOf(i2));
                        feedStructModel3.setParent(feedStructModel2);
                        linkedList.offer(feedStructModel3);
                        i2 = i3;
                    }
                }
            }
        }
        if (linkedList.isEmpty() && (feedStructModel = this.LJ) != null) {
            feedStructModel.setLeafCount(Integer.valueOf(i));
        }
        Set<C898380Z6b> set = this.LIZ;
        UpdateType updateType = UpdateType.REORDER;
        FeedStructModel feedStructModel4 = this.LJ;
        if (feedStructModel4 != null) {
            leafCount = feedStructModel4.getLeafCount();
        }
        set.add(new C898380Z6b(updateType, 0, leafCount));
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    public final void LJI(FeedStructModel feedStructModel) {
        CachalotALog.LJ("FlatFeedModelToListHelper", "NodeEditTransaction.mergeDataAndRenderInfo");
        feedStructModel.setLeafCount(null);
        feedStructModel.traverse(new ALambdaS905S0100000_21(this.LJFF, 272));
    }

    public final boolean LJIIIZ(BusinessDataItem businessDataItem) {
        Intrinsics.checkNotNullParameter(businessDataItem, "businessDataItem");
        if (this.LIZLLL) {
            return false;
        }
        this.LJ.store().remove("data");
        this.LJ.setBusinessDataItem(businessDataItem);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.updateBusinessItemData, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        this.LIZ.add(new C898380Z6b(UpdateType.CONTENT_CHANGE, this.LJ.getIndexInFlatList(), 1));
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LIZIZ(FeedStructModel e) {
        CopyOnWriteArrayList<FeedStructModel> children;
        Integer indexInFlatList;
        Integer indexInFlatList2;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.insertBehind, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        sb.append(", feedStructModel: ");
        sb.append(System.identityHashCode(e));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        FeedStructModel feedStructModelM1036getParent = this.LJ.m1036getParent();
        if (feedStructModelM1036getParent == null || (children = feedStructModelM1036getParent.getChildren()) == null) {
            return false;
        }
        children.add(children.indexOf(this.LJ) + 1, e);
        LJI(e);
        Integer numValueOf = null;
        if (this.LJFF.i) {
            Set<C898380Z6b> set = this.LIZ;
            UpdateType updateType = UpdateType.INSERT;
            FeedStructModel feedStructModelLJII = FlatFeedModelToListHelperKt.LJII(this.LJ);
            if (feedStructModelLJII != null && (indexInFlatList2 = feedStructModelLJII.getIndexInFlatList()) != null) {
                numValueOf = Integer.valueOf(indexInFlatList2.intValue() + 1);
            }
            set.add(new C898380Z6b(updateType, numValueOf, e.getLeafCount()));
        } else {
            Set<C898380Z6b> set2 = this.LIZ;
            UpdateType updateType2 = UpdateType.INSERT;
            FeedStructModel feedStructModelLJI = FlatFeedModelToListHelperKt.LJI(this.LJ);
            if (feedStructModelLJI != null && (indexInFlatList = feedStructModelLJI.getIndexInFlatList()) != null) {
                numValueOf = Integer.valueOf(indexInFlatList.intValue() + 1);
            }
            set2.add(new C898380Z6b(updateType2, numValueOf, e.getLeafCount()));
        }
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LIZJ(FeedStructModel e) {
        CopyOnWriteArrayList<FeedStructModel> children;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.insertFront, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        sb.append(", feedStructModel: ");
        sb.append(System.identityHashCode(e));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        FeedStructModel feedStructModelM1036getParent = this.LJ.m1036getParent();
        if (feedStructModelM1036getParent == null || (children = feedStructModelM1036getParent.getChildren()) == null) {
            return false;
        }
        children.add(children.indexOf(this.LJ), e);
        LJI(e);
        Integer indexInFlatList = null;
        if (this.LJFF.i) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            e.traverseLeafNode(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 1137));
            Integer leafCount = e.getLeafCount();
            if ((leafCount != null && leafCount.intValue() == 0) || objectRef.element == 0) {
                return true;
            }
            Set<C898380Z6b> set = this.LIZ;
            UpdateType updateType = UpdateType.INSERT;
            FeedStructModel feedStructModelLJFF = FlatFeedModelToListHelperKt.LJFF(this.LJ);
            if (feedStructModelLJFF != null) {
                indexInFlatList = feedStructModelLJFF.getIndexInFlatList();
            }
            set.add(new C898380Z6b(updateType, indexInFlatList, e.getLeafCount()));
        } else {
            Set<C898380Z6b> set2 = this.LIZ;
            UpdateType updateType2 = UpdateType.INSERT;
            FeedStructModel feedStructModelLJ = FlatFeedModelToListHelperKt.LJ(this.LJ);
            if (feedStructModelLJ != null) {
                indexInFlatList = feedStructModelLJ.getIndexInFlatList();
            }
            set2.add(new C898380Z6b(updateType2, indexInFlatList, e.getLeafCount()));
        }
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LIZLLL(List<FeedStructModel> e) {
        CopyOnWriteArrayList<FeedStructModel> children;
        Integer numValueOf;
        Integer indexInFlatList;
        Integer indexInFlatList2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.insertAllBehind, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        sb.append(", feedModel: ");
        sb.append(System.identityHashCode(e));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        FeedStructModel feedStructModelM1036getParent = this.LJ.m1036getParent();
        if (feedStructModelM1036getParent == null || (children = feedStructModelM1036getParent.getChildren()) == null) {
            return false;
        }
        children.addAll(children.indexOf(this.LJ) + 1, e);
        FlatFeedModelToListHelper flatFeedModelToListHelper = this.LJFF;
        Iterator<T> it = e.iterator();
        int i = 0;
        while (true) {
            numValueOf = null;
            if (!it.hasNext()) {
                break;
            }
            FeedStructModel feedStructModel = (FeedStructModel) it.next();
            if (flatFeedModelToListHelper.i && ((Boolean) RedefinedLeafNodeCriteriaOptimize.LIZ.getValue()).booleanValue()) {
                CachalotALog.LJ("FlatFeedModelToListHelper", "NodeEditTransaction.mergeDataAndRenderInfo");
                feedStructModel.setLeafCount(null);
                feedStructModel.traverseV2(new ALambdaS905S0100000_21(this.LJFF, 273));
            } else {
                LJI(feedStructModel);
            }
            Integer leafCount = feedStructModel.getLeafCount();
            if (leafCount != null) {
                iIntValue = leafCount.intValue();
            } else {
                iIntValue = 0;
            }
            i += iIntValue;
        }
        if (this.LJFF.i) {
            Set<C898380Z6b> set = this.LIZ;
            UpdateType updateType = UpdateType.INSERT;
            FeedStructModel feedStructModelLJII = FlatFeedModelToListHelperKt.LJII(this.LJ);
            if (feedStructModelLJII != null && (indexInFlatList2 = feedStructModelLJII.getIndexInFlatList()) != null) {
                numValueOf = Integer.valueOf(indexInFlatList2.intValue() + 1);
            }
            set.add(new C898380Z6b(updateType, numValueOf, Integer.valueOf(i)));
        } else {
            Set<C898380Z6b> set2 = this.LIZ;
            UpdateType updateType2 = UpdateType.INSERT;
            FeedStructModel feedStructModelLJI = FlatFeedModelToListHelperKt.LJI(this.LJ);
            if (feedStructModelLJI != null && (indexInFlatList = feedStructModelLJI.getIndexInFlatList()) != null) {
                numValueOf = Integer.valueOf(indexInFlatList.intValue() + 1);
            }
            set2.add(new C898380Z6b(updateType2, numValueOf, Integer.valueOf(i)));
        }
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    public final boolean LJII(List<FeedStructModel> targetNodes) {
        CopyOnWriteArrayList<FeedStructModel> children;
        int iIndexOf;
        Intrinsics.checkNotNullParameter(targetNodes, "targetNodes");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.remove, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        FeedStructModel feedStructModelM1036getParent = this.LJ.m1036getParent();
        if (feedStructModelM1036getParent == null || (children = feedStructModelM1036getParent.getChildren()) == null || (iIndexOf = children.indexOf(this.LJ)) < 0 || iIndexOf >= children.size()) {
            return false;
        }
        ArrayList arrayList = new ArrayList();
        int size = children.size();
        while (iIndexOf < size) {
            FeedStructModel feedStructModel = children.get(iIndexOf);
            if (targetNodes.contains(feedStructModel)) {
                arrayList.add(feedStructModel);
            }
            iIndexOf++;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            children.remove(it.next());
        }
        this.LIZ.add(new C898380Z6b(UpdateType.NOTIFY_ALL));
        CopyOnWriteArrayList<FeedStructModel> children2 = feedStructModelM1036getParent.getChildren();
        if ((children2 == null || children2.isEmpty()) && feedStructModelM1036getParent.m1036getParent() != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("parent has no children anymore after remove, parent: ");
            sb2.append(System.identityHashCode(feedStructModelM1036getParent));
            CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb2));
            feedStructModelM1036getParent.removeSelf(true);
        }
        if (this.LIZIZ) {
            commit();
        }
        return true;
    }

    @Override // com.ss.ugc.android.cachalot.core.model.NodeEditTransaction
    public final boolean LJ(FeedStructModel e) {
        CopyOnWriteArrayList<FeedStructModel> children;
        int iIndexOf;
        FeedStructModel feedStructModel;
        FeedStructModel feedStructModelLJI;
        Integer indexInFlatList;
        List<FeedStructModel> listDfs;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.addChild, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        sb.append(", feedStructModel: ");
        sb.append(System.identityHashCode(e));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<FeedStructModel> children2 = this.LJ.getChildren();
        if (children2 == null) {
            return false;
        }
        children2.add(e);
        LJI(e);
        Integer numValueOf = null;
        if (this.LJFF.i) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            e.traverseLeafNode(new ALambdaS896S0100000_12(objectRef, (Ref.ObjectRef<InterfaceC500160Jch>) 1136));
            Integer leafCount = e.getLeafCount();
            if ((leafCount != null && leafCount.intValue() == 0) || objectRef.element == 0) {
                return true;
            }
            FeedStructModel struct = this.LJFF.a.getStruct();
            if (struct != null && (listDfs = struct.dfs(AFLambdaS365S0000000_12.get$arr$(928))) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listDfs) {
                    if (((FeedStructModel) obj).isLeafNodeNew()) {
                        arrayList.add(obj);
                    }
                }
                List listReversed = CollectionsKt___CollectionsKt.reversed(arrayList);
                if (listReversed != null) {
                    numValueOf = Integer.valueOf(listReversed.indexOf(objectRef.element));
                }
            }
            this.LIZ.add(new C898380Z6b(UpdateType.INSERT, numValueOf, e.getLeafCount()));
        } else {
            Set<C898380Z6b> set = this.LIZ;
            UpdateType updateType = UpdateType.INSERT;
            FeedStructModel feedStructModelM1036getParent = e.m1036getParent();
            if (feedStructModelM1036getParent != null && (children = feedStructModelM1036getParent.getChildren()) != null && children.indexOf(e) - 1 >= 0 && (feedStructModel = children.get(iIndexOf)) != null && (feedStructModelLJI = FlatFeedModelToListHelperKt.LJI(feedStructModel)) != null && (indexInFlatList = feedStructModelLJI.getIndexInFlatList()) != null) {
                numValueOf = Integer.valueOf(indexInFlatList.intValue() + 1);
            }
            set.add(new C898380Z6b(updateType, numValueOf, e.getLeafCount()));
        }
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    public FlatFeedModelToListHelper$makeNodeEditTransaction$1(FeedStructModel feedStructModel, FlatFeedModelToListHelper flatFeedModelToListHelper) {
        this.LJ = feedStructModel;
        this.LJFF = flatFeedModelToListHelper;
    }

    public final boolean LJFF(FeedStructModel e, int i) {
        Integer numValueOf;
        FeedStructModel feedStructModel;
        FeedStructModel feedStructModelLJI;
        Integer indexInFlatList;
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.addChild, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        sb.append(", feedStructModel: ");
        sb.append(System.identityHashCode(e));
        sb.append(", index: ");
        sb.append(i);
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<FeedStructModel> children = this.LJ.getChildren();
        if (children == null) {
            children = new CopyOnWriteArrayList<>();
            this.LJ.setChildren(children);
        }
        children.add(i, e);
        LJI(e);
        if (i == 0) {
            numValueOf = 0;
        } else {
            int i2 = i - 1;
            numValueOf = null;
            if (i2 >= 0 && (feedStructModel = children.get(i2)) != null && (feedStructModelLJI = FlatFeedModelToListHelperKt.LJI(feedStructModel)) != null && (indexInFlatList = feedStructModelLJI.getIndexInFlatList()) != null) {
                numValueOf = Integer.valueOf(indexInFlatList.intValue() + 1);
            }
        }
        this.LIZ.add(new C898380Z6b(UpdateType.INSERT, numValueOf, e.getLeafCount()));
        if (!this.LIZIZ) {
            return true;
        }
        return commit();
    }

    public final boolean LJIIIIZZ(int i, int i2, List<FeedStructModel> nodes) {
        Integer indexInFlatList;
        Intrinsics.checkNotNullParameter(nodes, "nodes");
        if (this.LIZLLL) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NodeEditTransaction.replaceNodes, anchorNode: ");
        sb.append(System.identityHashCode(this.LJ));
        CachalotALog.LJ("FlatFeedModelToListHelper", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<FeedStructModel> children = this.LJ.getChildren();
        if (children != null && i >= 0 && i < children.size() && i2 > i && i2 <= children.size() && (indexInFlatList = children.get(i).getIndexInFlatList()) != null) {
            int iIntValue = indexInFlatList.intValue();
            Integer indexInFlatList2 = children.get(i2 - 1).getIndexInFlatList();
            if (indexInFlatList2 != null) {
                int iIntValue2 = (indexInFlatList2.intValue() - iIntValue) + 1;
                List<FeedStructModel> listSubList = children.subList(i, i2);
                Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                children.removeAll(CollectionsKt___CollectionsKt.toSet(listSubList));
                children.addAll(i, nodes);
                Iterator<T> it = nodes.iterator();
                while (it.hasNext()) {
                    LJI((FeedStructModel) it.next());
                }
                this.LIZ.add(new C898380Z6b(UpdateType.CONTENT_CHANGE, Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
                if (this.LIZIZ) {
                    commit();
                }
                return true;
            }
        }
        return false;
    }
}
