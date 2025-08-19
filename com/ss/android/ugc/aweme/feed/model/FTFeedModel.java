package com.ss.android.ugc.aweme.feed.model;

import X.AbstractC1023460cdB;
import X.C0XH9;
import X.C1008460cEz;
import X.C1020750cYo;
import X.C1023340ccz;
import X.C1023350cd0;
import X.C1023480cdD;
import X.C1023680cdX;
import X.C1023860cdp;
import X.C1682410tm0;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020390cYE;
import X.InterfaceC1023420cd7;
import X.InterfaceC1023640cdT;
import X.InterfaceC410620Fwf;
import X.InterfaceC999670c0o;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.familiar.param.FTFeedCRUDScene;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.data.processor.IFTFeedProcessor;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.feed.model.live.LiveRoomStruct;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.presenter.FullFeedFamiliarFetchPresenter;
import com.ss.android.ugc.aweme.feed.ui.FamiliarFullFeedFragmentPanel;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS127S1100000_1;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class FTFeedModel extends FamiliarFeedModel {
    public final Fragment fragment;
    public final Lazy responseHandlers$delegate;
    public final C1023480cdD vm;

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final List<InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>> LJLLLLLL() {
        return (List) this.responseHandlers$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, X.AbstractC1023460cdB
    public final /* bridge */ /* synthetic */ boolean deleteItem(Object obj) {
        return deleteItem((FamiliarFeed) obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final boolean LJLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByAid, aid: ");
        sb.append(str);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        return super.LJLL(str);
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final void LJLLILLLL(final C1023860cdp param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.feed.model.FTFeedModel$fetchFamiliarFeedList$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v1 */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v8, types: [java.util.HashMap, java.util.LinkedHashMap] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<String> listSplit$default;
                C1023860cdp c1023860cdpLIZ;
                Set<Map.Entry<String, String>> setEntrySet;
                FTFeedModel fTFeedModel = this.this$0;
                String str = param.LJFF;
                Map linkedHashMap = 0;
                if (str != null) {
                    listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = null;
                }
                fTFeedModel.LJJZZI(listSplit$default);
                FTFeedModel fTFeedModel2 = this.this$0;
                if (fTFeedModel2.mListQueryType != 1) {
                    fTFeedModel2.LJJJIL();
                }
                int listQueryType = this.this$0.getListQueryType();
                C1023350cd0 c1023350cd0 = new C1023350cd0(listQueryType, new C1023680cdX(param));
                FTFeedFlowCoordinator fTFeedFlowCoordinatorLJLLL = this.this$0.LJLLL();
                if (fTFeedFlowCoordinatorLJLLL != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("buildRequestParam, listQueryType: ");
                    sb.append(listQueryType);
                    C1023340ccz.LJ(fTFeedFlowCoordinatorLJLLL, StringBuilderCache.release(sb));
                    linkedHashMap = new LinkedHashMap();
                    Set<IFTFeedProcessor> setLJ = fTFeedFlowCoordinatorLJLLL.LJ();
                    if (setLJ != null) {
                        Iterator it = setLJ.iterator();
                        while (it.hasNext()) {
                            Map<String, String> mapLJI = ((IFTFeedProcessor) it.next()).LJI(c1023350cd0);
                            if (mapLJI != null && (setEntrySet = mapLJI.entrySet()) != null) {
                                Iterator it2 = setEntrySet.iterator();
                                while (it2.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it2.next();
                                    if (linkedHashMap.containsKey(entry.getKey())) {
                                        C1023340ccz.LJII((String) entry.getKey(), "IFTFeedProcessor.buildRequestParam");
                                    } else {
                                        linkedHashMap.put(entry.getKey(), entry.getValue());
                                    }
                                }
                            }
                        }
                    }
                }
                FTFeedFlowCoordinator fTFeedFlowCoordinatorLJLLL2 = this.this$0.LJLLL();
                if (fTFeedFlowCoordinatorLJLLL2 != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("beforeRequest, listQueryType: ");
                    sb2.append(c1023350cd0.LIZ);
                    C1023340ccz.LJ(fTFeedFlowCoordinatorLJLLL2, StringBuilderCache.release(sb2));
                    Set<IFTFeedProcessor> setLJ2 = fTFeedFlowCoordinatorLJLLL2.LJ();
                    if (setLJ2 != null) {
                        Iterator it3 = setLJ2.iterator();
                        while (it3.hasNext()) {
                            ((IFTFeedProcessor) it3.next()).LJIIIIZZ(c1023350cd0);
                        }
                    }
                }
                FamiliarFeedFetcher familiarFeedFetcherLJLLLL = this.this$0.LJLLLL();
                FTFeedModel fTFeedModel3 = this.this$0;
                C1023860cdp c1023860cdp = param;
                if (fTFeedModel3.mListQueryType == 1) {
                    c1023860cdpLIZ = C1023860cdp.LIZ(c1023860cdp, 0, 0L, 0, fTFeedModel3.LJJJJI(), 0, fTFeedModel3.LJJJJ(), fTFeedModel3.LJJLI(), fTFeedModel3.LJJJLZIJ(), fTFeedModel3.LJJJJIZL(), null, null, linkedHashMap, 768239);
                } else {
                    c1023860cdpLIZ = C1023860cdp.LIZ(c1023860cdp, 0, 0L, 0, fTFeedModel3.LJJJJI(), 0, fTFeedModel3.LJJJJ(), null, 0, null, null, null, linkedHashMap, 786159);
                }
                return familiarFeedFetcherLJLLLL.LIZ(fTFeedModel3, c1023860cdpLIZ, this.this$0.mListQueryType);
            }
        }, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel
    public final void LJJLL(FamiliarFeedList familiarFeedList) {
        Integer numValueOf;
        List<FamiliarFeed> items;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setData: size=");
        if (familiarFeedList != 0 && (items = familiarFeedList.getItems()) != null) {
            numValueOf = Integer.valueOf(items.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        this.mData = familiarFeedList;
        C1023480cdD c1023480cdD = this.vm;
        if (c1023480cdD != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItem(Object obj) {
        String str;
        Aweme aweme;
        BaseFlowFeed baseFlowFeed = (BaseFlowFeed) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertItem: aid=");
        if (baseFlowFeed != null && (aweme = baseFlowFeed.getAweme()) != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        sb.append(str);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        return super.insertItem(baseFlowFeed);
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, X.AbstractC1023460cdB
    public final void setItems(List<FamiliarFeed> list) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setItems: size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        super.setItems(list);
        C1023480cdD c1023480cdD = this.vm;
        if (c1023480cdD != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        long cursor;
        Intrinsics.checkNotNullParameter(params, "params");
        int level = 1;
        if (params.length > 1) {
            Object obj = params[1];
            if (obj instanceof C1023860cdp) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.api.FamiliarFeedParam");
                C1023860cdp c1023860cdp = (C1023860cdp) obj;
                FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
                if (familiarFeedList != null) {
                    cursor = familiarFeedList.getCursor();
                } else {
                    cursor = 0;
                }
                FamiliarFeedList familiarFeedList2 = (FamiliarFeedList) this.mData;
                if (familiarFeedList2 != null) {
                    level = familiarFeedList2.getLevel();
                }
                LJLLILLLL(C1023860cdp.LIZ(c1023860cdp, 0, cursor, level, null, 0, 0, null, 0, null, null, null, null, 1048569));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        String str;
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null && (baseFlowFeed = (BaseFlowFeed) CollectionsKt___CollectionsKt.getOrNull(items, 0)) != null && (aweme = baseFlowFeed.getAweme()) != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        LJLIIIL(str);
        C1682410tm0.LIZLLL.storeInt("once_show_times", 0);
        if (params.length > 1) {
            Object obj = params[1];
            if (obj instanceof C1023860cdp) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.api.FamiliarFeedParam");
                LJLLILLLL(C1023860cdp.LIZ((C1023860cdp) obj, 0, 0L, 1, null, 0, 0, null, 0, null, null, null, null, 1048569));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    /* renamed from: LJLJLLL */
    public final boolean deleteItem(FamiliarFeed familiarFeed) {
        String str;
        Aweme aweme;
        int iIndexOf;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItem, aid: ");
        Boolean boolValueOf = null;
        if (familiarFeed != null && (aweme2 = familiarFeed.getAweme()) != null) {
            str = aweme2.aid;
        } else {
            str = null;
        }
        sb.append(str);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        List<Aweme> listLJLLJ = LJLLJ();
        if (CollectionUtils.isEmpty(listLJLLJ) || CollectionUtils.isEmpty(getItems())) {
            return false;
        }
        List<FamiliarFeed> items = getItems();
        if (items != null) {
            boolValueOf = Boolean.valueOf(TypeIntrinsics.asMutableCollection(items).remove(familiarFeed));
        }
        C1023480cdD c1023480cdD = this.vm;
        if (c1023480cdD != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
        if (familiarFeed != null && (aweme = familiarFeed.getAweme()) != null && listLJLLJ != null && (iIndexOf = ((ArrayList) listLJLLJ).indexOf(aweme)) >= 0) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                    ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeleted(iIndexOf);
                }
            }
        }
        if (boolValueOf == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final boolean LJLLI(Aweme item) {
        Iterator<FamiliarFeed> it;
        C1023480cdD c1023480cdD;
        Long lValueOf;
        String str;
        LiveRoomStruct liveRoomStruct;
        Intrinsics.checkNotNullParameter(item, "item");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByAweme, aid: ");
        sb.append(item.aid);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        List<FamiliarFeed> items = getItems();
        if (items != null) {
            it = items.iterator();
        } else {
            it = null;
        }
        boolean z = false;
        while (it != null && it.hasNext()) {
            FamiliarFeed next = it.next();
            String str2 = item.aid;
            RoomFeedCellStruct roomStruct = next.getRoomStruct();
            if (roomStruct != null && (liveRoomStruct = roomStruct.room) != null) {
                lValueOf = Long.valueOf(liveRoomStruct.id);
            } else {
                lValueOf = null;
            }
            if (!Intrinsics.areEqual(str2, String.valueOf(lValueOf))) {
                String str3 = item.aid;
                Aweme aweme = next.getAweme();
                if (aweme != null) {
                    str = aweme.aid;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str3, str)) {
                }
            }
            int iIndexOf = items.indexOf(next);
            Iterator<FamiliarFeed> it2 = items.iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                if (it2.next().getFeedType() == 65297) {
                    if (i != -1 && i <= iIndexOf) {
                        iIndexOf--;
                    }
                } else {
                    i++;
                }
            }
            if (iIndexOf >= 0 && iIndexOf < items.size()) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                    if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                        ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemDeleted(iIndexOf);
                    }
                }
            }
            it.remove();
            z = true;
        }
        if (z && (c1023480cdD = this.vm) != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
        LJJLIIJ("#deleteItemObject");
        return z;
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, X.AbstractC1023460cdB
    public final /* bridge */ /* synthetic */ boolean insertItem(Object obj, int i) {
        return insertItem(i, (FamiliarFeed) obj);
    }

    @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel
    public final void LJJIJL(FamiliarFeedList rawData, List<FamiliarFeed> dataList) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addNewDataThroughReplace: size=");
        sb.append(dataList.size());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        super.LJJIJL(rawData, dataList);
        C1023480cdD c1023480cdD = this.vm;
        if (c1023480cdD != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel
    public final void LJJIZ(FamiliarFeedList rawData, List<FamiliarFeed> dataList) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTolerateData: size=");
        sb.append(dataList.size());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        if (this.mData == 0) {
            this.mData = rawData;
            C1023480cdD c1023480cdD = this.vm;
            if (c1023480cdD != null) {
                c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
            }
            C1023340ccz.LJ(this, "addTolerateData: mData is null");
            return;
        }
        if (!dataList.isEmpty()) {
            ((FamiliarFeedList) this.mData).LJJLIIIJLLLLLLLZ(dataList);
            C1023480cdD c1023480cdD2 = this.vm;
            if (c1023480cdD2 != null) {
                c1023480cdD2.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final boolean LJZI(int i, List list) {
        List<Aweme> listLJLLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertFamiliarFeedList, position: ");
        sb.append(i);
        sb.append(", shouldLanding: ");
        sb.append(false);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        List items = getItems();
        if (items == null) {
            items = new ArrayList();
        }
        if (i < 0 || i > items.size() || list == null) {
            return false;
        }
        items.addAll(i, list);
        setItems(items);
        LJJLIIJ("FullFeedFamiliarFetchPresenter#insertItemList");
        for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
            if (interfaceC410620Fwf instanceof FullFeedFamiliarFetchPresenter) {
                if (isDataEmpty()) {
                    listLJLLJ = null;
                } else {
                    listLJLLJ = LJLLJ();
                }
                ((FullFeedFamiliarFetchPresenter) interfaceC410620Fwf).LJJLIIIJLJLI(i, listLJLLJ);
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    /* renamed from: LJZL */
    public final boolean insertItem(int i, FamiliarFeed familiarFeed) {
        String str;
        Aweme aweme;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertItem: item = ");
        if (familiarFeed != null && (aweme = familiarFeed.getAweme()) != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", position=");
        sb.append(i);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        if (familiarFeed == null) {
            return false;
        }
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList != null) {
            familiarFeedList.LJJLIIIJLJLI(i, familiarFeed);
        }
        C1023480cdD c1023480cdD = this.vm;
        if (c1023480cdD != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
        for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
            if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(LJLLJ(), i);
            }
        }
        LJJLIIJ("insertItem");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean insertItemList(List<FamiliarFeed> list, int i) {
        Integer numValueOf;
        C1023480cdD c1023480cdD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertItemList: size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", position=");
        sb.append(i);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        boolean zInsertItemList = super.insertItemList(list, i);
        List<FamiliarFeed> items = getItems();
        if (zInsertItemList && items != null && items.size() != 1 && (c1023480cdD = this.vm) != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, items);
        }
        return zInsertItemList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel
    public final void LJJIJIL(FamiliarFeedList rawData, List<FamiliarFeed> dataList) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addNewDataThroughAppend: size=");
        sb.append(dataList.size());
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        T t2 = this.mData;
        if (t2 == 0) {
            this.mData = rawData;
            C1023480cdD c1023480cdD = this.vm;
            if (c1023480cdD != null) {
                c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
            }
            C1023340ccz.LJ(this, "addNewDataThroughAppend: mData is null");
            return;
        }
        ((FamiliarFeedList) t2).setCursor(rawData.getCursor());
        ((FamiliarFeedList) this.mData).setLevel(rawData.getLevel());
        ((FamiliarFeedList) this.mData).LJLJJI(rawData.LJJZZIII());
        ((FamiliarFeedList) this.mData).setHasMore(rawData.getHasMore());
        ((FamiliarFeedList) this.mData).setLastViewData(rawData.getLastViewData());
        this.mData.getClass();
        if (!dataList.isEmpty()) {
            ((FamiliarFeedList) this.mData).LJJLIIIJLLLLLLLZ(dataList);
            C1023480cdD c1023480cdD2 = this.vm;
            if (c1023480cdD2 != null) {
                c1023480cdD2.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final boolean LJZ(int i, FamiliarFeed familiarFeed) {
        String str;
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertFamiliarFeed, aid: ");
        Aweme aweme = familiarFeed.getAweme();
        Integer numValueOf2 = null;
        if (aweme != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", position: ");
        sb.append(i);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        List items = getItems();
        if (items == null) {
            items = new ArrayList();
        }
        if (i >= 0 && i <= items.size()) {
            List<FamiliarFeed> items2 = getItems();
            if (items2 != null) {
                numValueOf = Integer.valueOf(items2.size());
            } else {
                numValueOf = null;
            }
            items.add(i, familiarFeed);
            setItems(items);
            List<FamiliarFeed> items3 = getItems();
            if (items3 != null) {
                numValueOf2 = Integer.valueOf(items3.size());
            }
            LJJLIIJ("#insertItem");
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf instanceof FullFeedFamiliarFetchPresenter) {
                    BaseListPresenter baseListPresenter = (BaseListPresenter) interfaceC410620Fwf;
                    if (baseListPresenter.mView != 0) {
                        if (((AbstractC1023460cdB) baseListPresenter.mModel).isDataEmpty()) {
                            ((C0XH9) baseListPresenter.mView).showLoadEmpty();
                        } else {
                            baseListPresenter.onItemInserted(((FamiliarFeedModel) baseListPresenter.mModel).LJLLJ(), i);
                            if (PlayerSettingCenter.isSendSelectedWhenAddInEmptyList() && numValueOf != null && numValueOf.intValue() == 0 && numValueOf2 != null && numValueOf2.intValue() == 1) {
                                K k = baseListPresenter.mView;
                                Intrinsics.checkNotNull(k, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.ui.IFamiliarPanel");
                                final InterfaceC1023420cd7 interfaceC1023420cd7 = (InterfaceC1023420cd7) k;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0cd6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        interfaceC1023420cd7.fK0();
                                    }
                                });
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FTFeedModel(C1023480cdD c1023480cdD, Fragment fragment, FTFeedFlowCoordinator flc) {
        super(flc);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(flc, "flc");
        this.vm = c1023480cdD;
        this.fragment = fragment;
        this.responseHandlers$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(flc, 366));
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final void LJLZ(int i, int i2, Aweme aweme) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertAweme, aid: ");
        if (aweme != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", position: ");
        sb.append(i);
        sb.append(", feedType: ");
        sb.append(i2);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeed familiarFeed = new FamiliarFeed();
        familiarFeed.setAweme(aweme);
        familiarFeed.setFeedType(i2);
        LJZ(i, familiarFeed);
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel
    public final boolean LL(int i, int i2, Aweme aweme) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceAweme, aid: ");
        if (aweme != null) {
            str = aweme.aid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", position: ");
        sb.append(i);
        sb.append(", feedType: ");
        sb.append(i2);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        FamiliarFeed familiarFeed = new FamiliarFeed();
        familiarFeed.setAweme(aweme);
        familiarFeed.setFeedType(i2);
        List<FamiliarFeed> items = getItems();
        if (items == null || items.isEmpty() || i < 0 || i >= items.size()) {
            return false;
        }
        items.set(i, familiarFeed);
        setItems(items);
        LJJLIIJ("FamiliarFeedModel#replaceItem");
        List<Aweme> listLJLLJ = LJLLJ();
        if (listLJLLJ != null) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf instanceof FullFeedFamiliarFetchPresenter) {
                    ((BaseListPresenter) interfaceC410620Fwf).onItemInserted(listLJLLJ, i);
                }
            }
        }
        return true;
    }

    public final void LLD(String str, boolean z, boolean z2) {
        C1023480cdD c1023480cdD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deleteItemByUid, uid: ");
        sb.append(str);
        sb.append(", notifyListRefresh: ");
        sb.append(z);
        sb.append(", deleteRecUserBigCard: ");
        sb.append(z2);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        List<FamiliarFeed> items = getItems();
        if (items != null) {
            CollectionsKt__MutableCollectionsKt.removeAll((List) items, (Function1) new ALambdaS127S1100000_1(str, booleanRef, 1));
        }
        if (booleanRef.element && (c1023480cdD = this.vm) != null) {
            c1023480cdD.Zk1(FTFeedCRUDScene.FT_FEED_MODEL, getItems());
        }
        if (z) {
            for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
                if (interfaceC410620Fwf instanceof FullFeedFamiliarFetchPresenter) {
                    FullFeedFamiliarFetchPresenter fullFeedFamiliarFetchPresenter = (FullFeedFamiliarFetchPresenter) interfaceC410620Fwf;
                    if (z2) {
                        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL = fullFeedFamiliarFetchPresenter.LJJJLIIL();
                        if (familiarFullFeedFragmentPanelLJJJLIIL != null) {
                            familiarFullFeedFragmentPanelLJJJLIIL.LLLLLJLJLL(str);
                        }
                    } else {
                        FamiliarFullFeedFragmentPanel familiarFullFeedFragmentPanelLJJJLIIL2 = fullFeedFamiliarFetchPresenter.LJJJLIIL();
                        if (familiarFullFeedFragmentPanelLJJJLIIL2 != null && str != null && str.length() != 0 && !RelationService.INSTANCE.isRecUserBigCard(familiarFullFeedFragmentPanelLJJJLIIL2.LLLZLZ(str))) {
                            familiarFullFeedFragmentPanelLJJJLIIL2.LLLLLJLJLL(str);
                        }
                    }
                }
            }
        }
        LJJLIIJ("#deleteItemByUid");
    }

    @Override // com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel, X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceItems: beginIndex=");
        sb.append(i);
        sb.append(", endIndex=");
        sb.append(i2);
        C1023340ccz.LJ(this, StringBuilderCache.release(sb));
        return super.replaceItems(newItemList, i, i2, interfaceC999670c0o);
    }
}
