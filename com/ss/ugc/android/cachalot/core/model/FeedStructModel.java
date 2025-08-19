package com.ss.ugc.android.cachalot.core.model;

import X.C0Z1I;
import X.C169000e5;
import X.C901603Xn;
import X.InterfaceC898440Z6h;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.gson.JsonObject;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderCache;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes15.dex */
public final class FeedStructModel implements C0Z1I {
    public transient BusinessDataItem businessDataItem;

    @SerializedName("children")
    public CopyOnWriteArrayList<FeedStructModel> children;

    @SerializedName("data_id")
    public String dataId;

    @Expose(deserialize = false, serialize = false)
    public transient Map<Object, ? extends Set<String>> dirtyFields;
    public transient DynamicPatch dynamicPatch;
    public transient Exception error;
    public transient FeedModel feedModel;

    @SerializedName("id")
    public String id;
    public transient Integer indexInFlatList;
    public transient Integer indexInParent;
    public transient boolean isNewAppended;
    public transient Object layoutHelper;

    @SerializedName("layout_info")
    public Map<String, String> layoutInfo;

    @SerializedName("layout_type")
    public Integer layoutType;
    public transient Integer leafCount;
    public LogPbBean logPbBean;
    public transient FeedStructModel parent;

    @SerializedName("render_id")
    public String renderId;
    public RenderInfoItem renderInfoItem;
    public transient InterfaceC898440Z6h updateListener;

    @SerializedName("fp")
    public String fp = "";
    public final transient RenderCache.Store store = new RenderCache.Store();
    public final transient LinkedList<Triple<FeedStructModel, Boolean, Integer>> childrenEditQueue = new LinkedList<>();

    @Deprecated(message = "use layoutHelper()")
    public static /* synthetic */ void getLayoutHelper$annotations() {
    }

    public final BusinessDataItem getBusinessDataItem() {
        return this.businessDataItem;
    }

    public final CopyOnWriteArrayList<FeedStructModel> getChildren() {
        return this.children;
    }

    public final String getDataId() {
        return this.dataId;
    }

    public final Map<Object, Set<String>> getDirtyFields() {
        return this.dirtyFields;
    }

    public final DynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final Exception getError() {
        return this.error;
    }

    public final String getFp() {
        return this.fp;
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getIndexInFlatList() {
        return this.indexInFlatList;
    }

    public final Integer getIndexInParent() {
        return this.indexInParent;
    }

    public final Object getLayoutHelper() {
        return this.layoutHelper;
    }

    public final Map<String, String> getLayoutInfo() {
        return this.layoutInfo;
    }

    public final Integer getLayoutType() {
        return this.layoutType;
    }

    public final LogPbBean getLogPbBean() {
        return this.logPbBean;
    }

    public C0Z1I getParent() {
        return this.parent;
    }

    public final String getRenderId() {
        return this.renderId;
    }

    public final RenderInfoItem getRenderInfoItem() {
        return this.renderInfoItem;
    }

    public final InterfaceC898440Z6h getUpdateListener() {
        return this.updateListener;
    }

    public final boolean isNewAppended() {
        return this.isNewAppended;
    }

    public final RenderCache.Store store() {
        return this.store;
    }

    /* renamed from: getParent, reason: collision with other method in class */
    public final FeedStructModel m1036getParent() {
        return this.parent;
    }

    public final boolean isFeedModelInit() {
        if (this.feedModel != null) {
            return true;
        }
        return false;
    }

    public final boolean isLeafNode() {
        if (this.dataId != null) {
            return true;
        }
        return false;
    }

    public final boolean isLeafNodeNew() {
        if (this.renderId != null) {
            return true;
        }
        return false;
    }

    public final FeedModel getFeedModel() {
        FeedModel feedModel = this.feedModel;
        if (feedModel != null) {
            return feedModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
        return null;
    }

    public final JsonObject getLog() {
        BusinessDataItem businessDataItem = this.businessDataItem;
        if (businessDataItem != null) {
            return businessDataItem.getLog();
        }
        return null;
    }

    public final Integer getLeafCount() {
        if (this.leafCount == null) {
            if (isLeafNode()) {
                this.leafCount = 1;
            } else {
                traverse(AFLambdaS365S0000000_12.get$arr$(927));
            }
        }
        return this.leafCount;
    }

    public final FeedStructModel copy() {
        FeedStructModel feedStructModel = new FeedStructModel();
        feedStructModel.id = this.id;
        feedStructModel.setLayoutType(this.layoutType);
        feedStructModel.layoutInfo = this.layoutInfo;
        feedStructModel.children = this.children;
        feedStructModel.dataId = this.dataId;
        feedStructModel.renderId = this.renderId;
        feedStructModel.fp = this.fp;
        feedStructModel.logPbBean = this.logPbBean;
        feedStructModel.parent = this.parent;
        feedStructModel.setFeedModel(getFeedModel());
        feedStructModel.renderInfoItem = this.renderInfoItem;
        feedStructModel.businessDataItem = this.businessDataItem;
        feedStructModel.indexInParent = this.indexInParent;
        return feedStructModel;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if (r2 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getContainerGap() {
        /*
            r5 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r5.layoutInfo
            float r4 = r5.computedGap(r0)
            X.0Z6l r3 = new X.0Z6l
            r3.<init>()
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = r5.parent
        Ld:
            int r0 = r3.LIZ
            if (r0 <= 0) goto L26
            int r0 = r0 + (-1)
            r3.LIZ = r0
            r0 = 1
        L16:
            r1 = 0
            if (r0 == 0) goto L28
            if (r2 == 0) goto L2c
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r2.parent
            if (r0 == 0) goto L28
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.layoutInfo
            if (r0 != 0) goto L2a
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r2 = r2.parent
            goto Ld
        L26:
            r0 = 0
            goto L16
        L28:
            if (r2 == 0) goto L2c
        L2a:
            java.util.Map<java.lang.String, java.lang.String> r1 = r2.layoutInfo
        L2c:
            float r0 = r5.computedGap(r1)
            float r4 = r4 + r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.model.FeedStructModel.getContainerGap():float");
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001b, code lost:
    
        if (r1 == null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x003a, code lost:
    
        return 0.0f;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float getContainerPaddingStart() {
        /*
            r3 = this;
            X.0Z6l r2 = new X.0Z6l
            r2.<init>()
            r1 = r3
        L6:
            int r0 = r2.LIZ
            if (r0 <= 0) goto L1b
            int r0 = r0 + (-1)
            r2.LIZ = r0
            if (r1 == 0) goto L3a
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r1.parent
            if (r0 == 0) goto L1b
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.layoutInfo
            if (r0 != 0) goto L1d
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r1 = r1.parent
            goto L6
        L1b:
            if (r1 == 0) goto L3a
        L1d:
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.layoutInfo
            if (r1 == 0) goto L3a
            java.lang.String r0 = "padding_start"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L3a
            java.lang.Float r0 = kotlin.text.StringsKt.toFloatOrNull(r0)
            if (r0 == 0) goto L3a
            float r0 = r0.floatValue()
            float r0 = X.C901603Xn.LIZ(r0)
            return r0
        L3a:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.cachalot.core.model.FeedStructModel.getContainerPaddingStart():float");
    }

    public final void performInsertOrDeleteOp() {
        while (!this.childrenEditQueue.isEmpty()) {
            Triple<FeedStructModel, Boolean, Integer> triplePollFirst = this.childrenEditQueue.pollFirst();
            if (triplePollFirst != null) {
                if (triplePollFirst.getSecond().booleanValue()) {
                    FeedStructModel first = triplePollFirst.getFirst();
                    if (first != null) {
                        if (triplePollFirst.getThird().intValue() == Integer.MIN_VALUE) {
                            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = this.children;
                            if (copyOnWriteArrayList != null) {
                                copyOnWriteArrayList.add(first);
                            }
                        } else {
                            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList2 = this.children;
                            if (copyOnWriteArrayList2 != null) {
                                copyOnWriteArrayList2.add(triplePollFirst.getThird().intValue(), first);
                            }
                        }
                    }
                } else if (triplePollFirst.getThird().intValue() == Integer.MIN_VALUE) {
                    CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList3 = this.children;
                    if (copyOnWriteArrayList3 != null) {
                        copyOnWriteArrayList3.remove(triplePollFirst.getFirst());
                    }
                } else {
                    CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList4 = this.children;
                    if (copyOnWriteArrayList4 != null) {
                        copyOnWriteArrayList4.remove(triplePollFirst.getThird().intValue());
                    }
                }
            }
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedStructModel(id=");
        sb.append(this.id);
        sb.append(", layoutType=");
        sb.append(this.layoutType);
        sb.append(", layoutInfo=");
        sb.append(this.layoutInfo);
        sb.append(", dataId=");
        sb.append(this.dataId);
        sb.append(", renderId=");
        sb.append(this.renderId);
        sb.append(", log=");
        sb.append(getLog());
        sb.append(", logPbBean=");
        sb.append(this.logPbBean);
        sb.append(", businessDataItem=");
        sb.append(this.businessDataItem);
        sb.append(", renderInfoItem=");
        sb.append(this.renderInfoItem);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setBusinessDataItem(BusinessDataItem businessDataItem) {
        this.businessDataItem = businessDataItem;
    }

    public final void setChildren(CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList) {
        this.children = copyOnWriteArrayList;
    }

    public final void setDataId(String str) {
        this.dataId = str;
    }

    public final void setDirtyFields(Map<Object, ? extends Set<String>> map) {
        this.dirtyFields = map;
    }

    public final void setDynamicPatch(DynamicPatch dynamicPatch) {
        this.dynamicPatch = dynamicPatch;
    }

    public final void setError(Exception exc) {
        this.error = exc;
    }

    public final void setFp(String str) {
        this.fp = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setIndexInFlatList(Integer num) {
        this.indexInFlatList = num;
    }

    public final void setIndexInParent(Integer num) {
        this.indexInParent = num;
    }

    public final void setLayoutHelper(Object obj) {
        this.layoutHelper = obj;
    }

    public final void setLayoutInfo(Map<String, String> map) {
        this.layoutInfo = map;
    }

    public final void setLeafCount(Integer num) {
        this.leafCount = num;
    }

    public final void setLogPbBean(LogPbBean logPbBean) {
        this.logPbBean = logPbBean;
    }

    public final void setNewAppended(boolean z) {
        this.isNewAppended = z;
    }

    public final void setParent(FeedStructModel feedStructModel) {
        this.parent = feedStructModel;
    }

    public final void setRenderId(String str) {
        this.renderId = str;
    }

    public final void setRenderInfoItem(RenderInfoItem renderInfoItem) {
        this.renderInfoItem = renderInfoItem;
    }

    public final void setUpdateListener(InterfaceC898440Z6h interfaceC898440Z6h) {
        this.updateListener = interfaceC898440Z6h;
    }

    public final void removeSelf(boolean z) {
        FeedStructModel feedStructModel = this.parent;
        if (feedStructModel != null) {
            feedStructModel.removeChild(this, z);
        }
    }

    public final void setFeedModel(FeedModel feedModel) {
        Intrinsics.checkNotNullParameter(feedModel, "<set-?>");
        this.feedModel = feedModel;
    }

    public final void setLayoutType(Integer num) {
        if (!Intrinsics.areEqual(this.layoutType, num)) {
            this.layoutHelper = null;
        }
        this.layoutType = num;
    }

    public final void traverseLeafNodeOrder(Function1<? super FeedStructModel, Unit> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        this.leafCount = Integer.valueOf(traverseLeafNodeOrderInner(this, receiver));
    }

    public final List<FeedStructModel> dfs(Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        return depthFirstSearch(this, AFLambdaS379S0000000_21.get$arr$(129), receiver);
    }

    private final void requestUpdate(boolean z) {
        if (this.childrenEditQueue.isEmpty()) {
            return;
        }
        if (z) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                performInsertOrDeleteOp();
            }
        } else {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FeedStructModel_requestUpdate");
            transmitHandler.post(new Runnable() { // from class: X.0Z6d
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC898440Z6h updateListener;
                    this.a.performInsertOrDeleteOp();
                    FeedStructModel feedStructModelM1036getParent = this.a.m1036getParent();
                    if (feedStructModelM1036getParent != null) {
                        FeedStructModel.requestUpdate$default(feedStructModelM1036getParent, false, 1, null);
                    }
                    if (this.a.m1036getParent() == null && (updateListener = this.a.getUpdateListener()) != null) {
                        updateListener.LJIILLIIL(null);
                    }
                }
            });
        }
    }

    private final float computedGap(Map<String, String> map) {
        float fLIZ;
        float fLIZ2;
        Float floatOrNull;
        Float floatOrNull2;
        Float floatOrNull3;
        float fLIZ3 = 0.0f;
        if (map == null) {
            return 0.0f;
        }
        String str = map.get("padding_start");
        if (str != null && (floatOrNull3 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
            fLIZ = C901603Xn.LIZ(floatOrNull3.floatValue());
        } else {
            fLIZ = 0.0f;
        }
        float f = fLIZ + 0.0f;
        String str2 = map.get("padding_end");
        if (str2 != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str2)) != null) {
            fLIZ2 = C901603Xn.LIZ(floatOrNull2.floatValue());
        } else {
            fLIZ2 = 0.0f;
        }
        float f2 = f + fLIZ2;
        String str3 = map.get("item_gap");
        if (str3 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str3)) != null) {
            fLIZ3 = C901603Xn.LIZ(floatOrNull.floatValue());
        }
        return fLIZ3 + f2;
    }

    public final boolean exist(Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        while (true) {
            int i = 0;
            if (linkedList.isEmpty()) {
                return false;
            }
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (receiver.invoke(feedStructModel).booleanValue()) {
                    return true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i);
                        linkedList.offer(feedStructModel2);
                        i = i2;
                    }
                }
            }
        }
    }

    public final void traverse(Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        int i = 0;
        boolean z = false;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (feedStructModel.isLeafNode()) {
                    i++;
                }
                if (!z && receiver.invoke(feedStructModel).booleanValue()) {
                    z = true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i2);
                        linkedList.offer(feedStructModel2);
                        i2 = i3;
                    }
                }
            }
        }
        if (linkedList.isEmpty()) {
            this.leafCount = Integer.valueOf(i);
        }
    }

    public final void traverseLeafNode(Function1<? super FeedStructModel, Unit> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        int i = 0;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (feedStructModel.isLeafNodeNew()) {
                    i++;
                    receiver.invoke(feedStructModel);
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i2);
                        linkedList.offer(feedStructModel2);
                        i2 = i3;
                    }
                }
            }
        }
        if (linkedList.isEmpty()) {
            this.leafCount = Integer.valueOf(i);
        }
    }

    public final void traverseNew(Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        boolean z = false;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (!z && receiver.invoke(feedStructModel).booleanValue()) {
                    z = true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i);
                        linkedList.offer(feedStructModel2);
                        i = i2;
                    }
                }
            }
        }
    }

    public final void traverseV2(Function1<? super FeedStructModel, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedList linkedList = new LinkedList();
        linkedList.offer(this);
        int i = 0;
        boolean z = false;
        while (!linkedList.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) linkedList.poll();
            if (feedStructModel != null) {
                if (feedStructModel.isLeafNodeNew()) {
                    i++;
                }
                if (!z && receiver.invoke(feedStructModel).booleanValue()) {
                    z = true;
                }
                CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
                if (copyOnWriteArrayList != null) {
                    Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                    int i2 = 0;
                    while (it.hasNext()) {
                        FeedStructModel next = it.next();
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        FeedStructModel feedStructModel2 = next;
                        feedStructModel2.indexInParent = Integer.valueOf(i2);
                        linkedList.offer(feedStructModel2);
                        i2 = i3;
                    }
                }
            }
        }
        if (linkedList.isEmpty()) {
            this.leafCount = Integer.valueOf(i);
        }
    }

    public final FeedStructModel copyTree(Function1<? super FeedStructModel, Boolean> needCopy) {
        Intrinsics.checkNotNullParameter(needCopy, "needCopy");
        FeedModel feedModelCopy = getFeedModel().copy();
        feedModelCopy.getFlatListHelper().LIZJ(getFeedModel().getFlatListHelper().LJFF());
        FeedStructModel feedStructModelCopy = copy();
        feedStructModelCopy.children = new CopyOnWriteArrayList<>();
        feedStructModelCopy.setFeedModel(feedModelCopy);
        feedModelCopy.setStruct(feedStructModelCopy);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(this, feedStructModelCopy);
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(this);
        while (!arrayDeque.isEmpty()) {
            FeedStructModel feedStructModel = (FeedStructModel) arrayDeque.removeFirst();
            Object obj = linkedHashMap.get(feedStructModel);
            Intrinsics.checkNotNull(obj);
            FeedStructModel feedStructModel2 = (FeedStructModel) obj;
            CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
            if (copyOnWriteArrayList != null) {
                Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    FeedStructModel next = it.next();
                    Intrinsics.checkNotNull(next);
                    if (needCopy.invoke(next).booleanValue()) {
                        FeedStructModel feedStructModelCopy2 = next.copy();
                        feedStructModelCopy2.children = new CopyOnWriteArrayList<>();
                        feedStructModelCopy2.setFeedModel(feedModelCopy);
                        boolean z = C169000e5.LIZ;
                        if (C169000e5.LIZ) {
                            feedStructModelCopy2.parent = feedStructModel2;
                        }
                        CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList2 = feedStructModel2.children;
                        Intrinsics.checkNotNull(copyOnWriteArrayList2);
                        copyOnWriteArrayList2.add(feedStructModelCopy2);
                        linkedHashMap.put(next, feedStructModelCopy2);
                        arrayDeque.add(next);
                    }
                }
            }
        }
        return feedStructModelCopy;
    }

    @Override // X.C0Z1I
    public void removeChild(C0Z1I node, boolean z) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.children == null) {
            return;
        }
        this.childrenEditQueue.add(new Triple<>(node, Boolean.FALSE, Integer.MIN_VALUE));
        requestUpdate(z);
    }

    private final int traverseLeafNodeOrderInner(FeedStructModel feedStructModel, Function1<? super FeedStructModel, Unit> function1) {
        int iTraverseLeafNodeOrderInner;
        int i = 0;
        if (feedStructModel.isLeafNodeNew()) {
            function1.invoke(this);
            iTraverseLeafNodeOrderInner = 1;
        } else {
            iTraverseLeafNodeOrderInner = 0;
        }
        CopyOnWriteArrayList<FeedStructModel> copyOnWriteArrayList = feedStructModel.children;
        if (copyOnWriteArrayList != null) {
            Iterator<FeedStructModel> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                FeedStructModel next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                FeedStructModel feedStructModel2 = next;
                feedStructModel2.indexInParent = Integer.valueOf(i);
                if (feedStructModel2.isLeafNodeNew()) {
                    iTraverseLeafNodeOrderInner++;
                    Intrinsics.checkNotNull(feedStructModel2);
                    function1.invoke(feedStructModel2);
                } else {
                    Intrinsics.checkNotNull(feedStructModel2);
                    iTraverseLeafNodeOrderInner += feedStructModel2.traverseLeafNodeOrderInner(feedStructModel2, function1);
                }
                i = i2;
            }
        }
        return iTraverseLeafNodeOrderInner;
    }

    public void addChild(C0Z1I node, int i, boolean z) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (this.children == null) {
            return;
        }
        this.childrenEditQueue.add(new Triple<>(node, Boolean.TRUE, Integer.valueOf(i)));
        requestUpdate(z);
    }

    public final <T> List<T> depthFirstSearch(T t2, Function1<? super T, ? extends List<? extends T>> neighbors, Function1<? super T, Boolean> receiver) {
        Intrinsics.checkNotNullParameter(neighbors, "neighbors");
        Intrinsics.checkNotNullParameter(receiver, "receiver");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(t2);
        ArrayList arrayList = new ArrayList();
        while (!arrayDeque.isEmpty()) {
            Object objPop = arrayDeque.pop();
            if (!linkedHashSet.contains(objPop)) {
                if (receiver.invoke(objPop).booleanValue()) {
                    break;
                }
                linkedHashSet.add(objPop);
                arrayList.add(objPop);
                Iterator<T> it = neighbors.invoke(objPop).iterator();
                while (it.hasNext()) {
                    arrayDeque.push(it.next());
                }
            }
        }
        return arrayList;
    }

    public static /* synthetic */ void requestUpdate$default(FeedStructModel feedStructModel, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        feedStructModel.requestUpdate(z);
    }
}
