package com.ss.android.ugc.aweme.feed.model;

import X.C0LMX;
import X.C1008460cEz;
import X.C1020740cYn;
import X.C1020750cYo;
import X.C1023670cdW;
import X.C1023690cdY;
import X.C1023860cdp;
import X.C1024440cel;
import X.C1682400tlz;
import X.C1682410tm0;
import X.C192315105m;
import X.C558640Lop;
import X.InterfaceC1020310cY6;
import X.InterfaceC1020390cYE;
import X.InterfaceC1023640cdT;
import X.InterfaceC1972907hM;
import X.InterfaceC410620Fwf;
import X.InterfaceC999670c0o;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusByteLinkOpt;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;
import com.ss.android.ugc.aweme.familiar.story.exp.FriendsStoryStyleExp;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList;
import com.ss.android.ugc.aweme.feed.exp.FTFeedOptExp;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.coordinator.FTFeedFlowCoordinator;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes17.dex */
public class FamiliarFeedModel extends BaseFamiliarModel<InterfaceC1020390cYE> implements C0LMX, InterfaceC1972907hM {
    public final FTFeedFlowCoordinator feedFlowCoordinator;
    public final FamiliarFeedFetcher fetcher;
    public final Lazy responseHandlers$delegate;
    public static final Companion Companion = new Companion();
    public static final HashMap<String, String> RECOMMEND_REASON_MAP = new HashMap<>();
    public static final HashMap<String, Integer> AWEME_IMPR_ID_MAP = new HashMap<>();

    public static final class Companion {
    }

    public boolean LJLLI(Aweme item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return false;
    }

    public void LJLZ(int i, int i2, Aweme aweme) {
    }

    public boolean LJZ(int i, FamiliarFeed familiarFeed) {
        return false;
    }

    public boolean LJZI(int i, List list) {
        return false;
    }

    public boolean LL(int i, int i2, Aweme aweme) {
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean needCheckEmptyForQueryType() {
        return false;
    }

    public final FTFeedFlowCoordinator LJLLL() {
        return this.feedFlowCoordinator;
    }

    public final FamiliarFeedFetcher LJLLLL() {
        return this.fetcher;
    }

    @Override // X.C0G80
    public final void onUnbind() {
        super.onUnbind();
    }

    public FamiliarFeedModel() {
        this(null);
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return LJLLJ();
    }

    public List<InterfaceC1020310cY6<C1020750cYo<FamiliarFeedList>, BaseFamiliarModel<InterfaceC1020390cYE>>> LJLLLLLL() {
        return (List) this.responseHandlers$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return new C558640Lop(false).d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel, X.AbstractC1023460cdB
    public final List<FamiliarFeed> getItems() {
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList != null) {
            return familiarFeedList.LJJLIIJ();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.feed.model.BaseFamiliarModel, X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList != null) {
            return familiarFeedList.isHasMore();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Aweme> LJLLJ() {
        List<FamiliarFeed> items;
        int size;
        Aweme aweme;
        String aid = null;
        if (this.mData == 0) {
            return null;
        }
        boolean zLJFF = CheckLiveStatusByteLinkOpt.LIZ().LJFF();
        LJLIIL(-1);
        C1024440cel.LIZIZ = -1;
        C1024440cel.LJII = null;
        C1024440cel.LJI = null;
        ArrayList arrayList = new ArrayList();
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            for (FamiliarFeed familiarFeed : items) {
                if (familiarFeed.getFeedType() == 65280) {
                    Aweme aweme2 = familiarFeed.getAweme();
                    if (aweme2 != null) {
                        arrayList.add(aweme2);
                    }
                } else if (familiarFeed.getFeedType() == 65297) {
                    if (familiarFeed.f9799m) {
                        size = -1;
                    } else {
                        size = arrayList.size();
                    }
                    LJLIIL(size);
                } else if (familiarFeed.getFeedType() == 65298) {
                    Aweme awemeLJJIIZI = LiveOuterService.LLLLLLIL().LJJIIZI(new C1023690cdY(familiarFeed));
                    if (awemeLJJIIZI != null) {
                        arrayList.add(awemeLJJIIZI);
                        if (zLJFF) {
                            familiarFeed.setAweme(awemeLJJIIZI);
                        }
                    }
                } else {
                    C1682400tlz.LIZ.getClass();
                    if (C1682400tlz.LJIIIZ(familiarFeed) && (aweme = familiarFeed.getAweme()) != null) {
                        arrayList.add(aweme);
                    }
                }
            }
        }
        if (LJJJJLI() >= 0 && LJJJJLI() < arrayList.size()) {
            int iLJJJJLI = LJJJJLI();
            Aweme aweme3 = (Aweme) arrayList.get(LJJJJLI());
            C1024440cel.LIZIZ = iLJJJJLI;
            C1024440cel.LJII = aweme3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set Data pos = ");
            sb.append(iLJJJJLI);
            sb.append(", ask aid = ");
            Aweme aweme4 = C1024440cel.LJII;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            }
            sb.append(aid);
            StringBuilderCache.release(sb);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    public void LJLLILLLL(final C1023860cdp param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new Callable() { // from class: com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel$fetchFamiliarFeedList$1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<String> listSplit$default;
                C1023860cdp c1023860cdpLIZ;
                FamiliarFeedModel familiarFeedModel = this.this$0;
                String str = param.LJFF;
                if (str != null) {
                    listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = null;
                }
                familiarFeedModel.LJJZZI(listSplit$default);
                FamiliarFeedModel familiarFeedModel2 = this.this$0;
                if (familiarFeedModel2.mListQueryType != 1) {
                    familiarFeedModel2.LJJJIL();
                }
                FamiliarFeedFetcher familiarFeedFetcherLJLLLL = this.this$0.LJLLLL();
                FamiliarFeedModel familiarFeedModel3 = this.this$0;
                C1023860cdp c1023860cdp = param;
                if (familiarFeedModel3.mListQueryType == 1) {
                    c1023860cdpLIZ = C1023860cdp.LIZ(c1023860cdp, 0, 0L, 0, familiarFeedModel3.LJJJJI(), 0, familiarFeedModel3.LJJJJ(), familiarFeedModel3.LJJLI(), familiarFeedModel3.LJJJLZIJ(), familiarFeedModel3.LJJJJIZL(), null, null, null, 1030383);
                } else {
                    c1023860cdpLIZ = C1023860cdp.LIZ(c1023860cdp, 0, 0L, 0, familiarFeedModel3.LJJJJI(), 0, familiarFeedModel3.LJJJJ(), null, 0, null, null, null, null, 1048303);
                }
                return familiarFeedFetcherLJLLLL.LIZ(familiarFeedModel3, c1023860cdpLIZ, this.this$0.mListQueryType);
            }
        }, 0);
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new FamiliarFeedModel$handleMsg$1$1(this, C1020740cYn.LIZIZ(msg), null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList] */
    @Override // X.AbstractC1023460cdB
    public void setItems(List<FamiliarFeed> list) {
        super.setItems(list);
        if (this.mData == 0) {
            this.mData = new FamiliarFeedList();
        }
        ((FamiliarFeedList) this.mData).setItems(list);
        LJJLIIJ("setItems");
    }

    public FamiliarFeedModel(FTFeedFlowCoordinator fTFeedFlowCoordinator) {
        this.feedFlowCoordinator = fTFeedFlowCoordinator;
        this.fetcher = new FamiliarFeedFetcher();
        addNotifyListener(new InterfaceC410620Fwf() { // from class: com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel.1
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception exc) {
                FeedModelStatisticsHelper.LIZIZ(FamiliarFeedModel.this.mListQueryType, "homepage_familiar", false);
            }
        });
        this.responseHandlers$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 367));
    }

    public final ArrayList<FamiliarFeed> LJLJL(ArrayList<FamiliarFeed> arrayList) {
        String str;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<FamiliarFeed> it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme = it.next().getAweme();
            if (aweme == null || (str = aweme.aid) == null) {
                str = "";
            }
            arrayList2.add(str);
        }
        HashSet hashSet = new HashSet(arrayList2);
        if (hashSet.size() != arrayList.size()) {
            ArrayList<FamiliarFeed> arrayList3 = new ArrayList<>();
            Iterator<FamiliarFeed> it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                FamiliarFeed next = it2.next();
                Aweme aweme2 = next.getAweme();
                if (aweme2 != null) {
                    if (TypeIntrinsics.asMutableCollection(hashSet).remove(aweme2.aid)) {
                        arrayList3.add(next);
                    }
                }
            }
            return arrayList3;
        }
        return arrayList;
    }

    @Override // X.AbstractC1023460cdB
    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    /* renamed from: LJLJLLL, reason: merged with bridge method [inline-methods] */
    public boolean deleteItem(FamiliarFeed familiarFeed) {
        Boolean boolValueOf;
        Aweme aweme;
        int iIndexOf;
        List<Aweme> listLJLLJ = LJLLJ();
        if (CollectionUtils.isEmpty(listLJLLJ) || CollectionUtils.isEmpty(getItems())) {
            return false;
        }
        List<FamiliarFeed> items = getItems();
        if (items != null) {
            boolValueOf = Boolean.valueOf(TypeIntrinsics.asMutableCollection(items).remove(familiarFeed));
        } else {
            boolValueOf = null;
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB
    public void loadMoreList(Object... params) {
        long cursor;
        int level;
        int iLJJZZIII;
        Integer num;
        Intrinsics.checkNotNullParameter(params, "params");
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
                } else {
                    level = 1;
                }
                FamiliarFeedList familiarFeedList3 = (FamiliarFeedList) this.mData;
                if (familiarFeedList3 != null) {
                    iLJJZZIII = familiarFeedList3.LJJZZIII();
                } else {
                    iLJJZZIII = 0;
                }
                Lazy lazy = StoryExpManager.LIZ;
                if (!((Boolean) FriendsStoryStyleExp.LIZ.getValue()).booleanValue()) {
                    num = 1;
                } else {
                    num = null;
                }
                LJLLILLLL(C1023860cdp.LIZ(c1023860cdp, 0, cursor, level, null, iLJJZZIII, 0, null, 0, null, num, C1023670cdW.LIZ, null, 950137));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB
    public void refreshList(Object... params) {
        String str;
        List<FamiliarFeed> items;
        BaseFlowFeed baseFlowFeed;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        Integer num = null;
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
                C1023860cdp c1023860cdp = (C1023860cdp) obj;
                Lazy lazy = StoryExpManager.LIZ;
                if (!((Boolean) FriendsStoryStyleExp.LIZ.getValue()).booleanValue()) {
                    num = 1;
                }
                LJLLILLLL(C1023860cdp.LIZ(c1023860cdp, 0, 0L, 1, null, 0, 0, null, 0, null, num, C1023670cdW.LIZ, null, 950137));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x004c  */
    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB, X.C0G80
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendRequest(java.lang.Object... r7) {
        /*
            r6 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r1 = r6.generateListQueryType(r7)
            java.lang.String r0 = "homepage_familiar"
            com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper.LIZLLL(r1, r0)
            int r0 = r7.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r7, r0)
            boolean r0 = r6.checkParams(r0)
            r5 = 0
            if (r0 == 0) goto L60
            r4 = 1
            r6.mIsLoading = r4
            int r3 = r6.generateListQueryType(r7)
            r6.mListQueryType = r3
            X.1D4m r0 = X.C2254131D4m.LIZ
            r0.getClass()
            r2 = 2
            r1 = 4
            if (r3 == r4) goto L46
            if (r3 != r1) goto L33
            boolean r0 = X.C2254131D4m.LJIIIIZZ
            if (r0 == 0) goto L4c
            r5 = 3
        L33:
            X.C2254131D4m.LJIIJJI = r5
            int r0 = r6.mListQueryType
            if (r0 == r4) goto L57
            if (r0 == r2) goto L4e
            if (r0 != r1) goto L45
            int r0 = r7.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r7, r0)
            r6.loadMoreList(r0)
        L45:
            return r4
        L46:
            boolean r0 = X.C2254131D4m.LJIIIIZZ
            if (r0 == 0) goto L4c
            r5 = 2
            goto L33
        L4c:
            r5 = 1
            goto L33
        L4e:
            int r0 = r7.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r7, r0)
            r6.loadLatestList(r0)
            return r4
        L57:
            int r0 = r7.length
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r7, r0)
            r6.refreshList(r0)
            return r4
        L60:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.model.FamiliarFeedModel.sendRequest(java.lang.Object[]):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean LJLL(String str) {
        FamiliarFeed familiarFeed;
        List<FamiliarFeed> items;
        Object next;
        String str2;
        boolean zDeleteItem = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        FamiliarFeedList familiarFeedList = (FamiliarFeedList) this.mData;
        Integer numValueOf = null;
        if (familiarFeedList != null && (items = familiarFeedList.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    Aweme aweme = ((BaseFlowFeed) next).getAweme();
                    if (aweme != null) {
                        str2 = aweme.aid;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            familiarFeed = (FamiliarFeed) next;
            if (familiarFeed != null) {
                zDeleteItem = deleteItem(familiarFeed);
            }
        } else {
            familiarFeed = null;
        }
        LJJLIIJ("deleteItemByAid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarFeedModel.deleteItemByAid(): aid=");
        sb.append(str);
        sb.append(", item=");
        sb.append(familiarFeed);
        sb.append(", index=");
        List<FamiliarFeed> items2 = getItems();
        if (items2 != null) {
            numValueOf = Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends FamiliarFeed>) items2, familiarFeed));
        }
        sb.append(numValueOf);
        sb.append(", deleteResult=");
        sb.append(zDeleteItem);
        C192315105m.LIZLLL(StringBuilderCache.release(sb));
        return zDeleteItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    @Deprecated(message = "FTFeedOptExp 全量后删除,用子类实现替换.如有改动,请同步修改子类")
    /* renamed from: LJZL, reason: merged with bridge method [inline-methods] */
    public boolean insertItem(int i, FamiliarFeed familiarFeed) {
        if (familiarFeed == null) {
            return false;
        }
        ((FamiliarFeedList) this.mData).LJJLIIIJLJLI(i, familiarFeed);
        for (InterfaceC410620Fwf interfaceC410620Fwf : this.mNotifyListeners) {
            if (interfaceC410620Fwf != null && (interfaceC410620Fwf instanceof InterfaceC1023640cdT)) {
                ((InterfaceC1023640cdT) interfaceC410620Fwf).onItemInserted(LJLLJ(), i);
            }
        }
        LJJLIIJ("insertItem");
        return true;
    }

    public ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        ReplaceResult replaceResult = new ReplaceResult();
        try {
            if (CollectionUtils.isEmpty(newItemList)) {
                interfaceC999670c0o.LIZ(null, "empty list");
                replaceResult.LIZ = 101;
                replaceResult.LIZIZ = "empty list";
                return replaceResult;
            }
            List<FamiliarFeed> items = getItems();
            if (items != null) {
                ArrayList<FamiliarFeed> arrayList = new ArrayList<>(items);
                if (CollectionUtils.isEmpty(arrayList)) {
                    interfaceC999670c0o.LIZ(null, "current item list is empty");
                    replaceResult.LIZ = 102;
                    replaceResult.LIZIZ = "current item list is empty";
                    return replaceResult;
                }
                if (i >= 0 && i < arrayList.size() && i2 >= 0 && i2 < arrayList.size() && i <= i2) {
                    int size = arrayList.size();
                    while (arrayList.size() > size - ((i2 - i) + 1)) {
                        arrayList.remove(i);
                    }
                    int size2 = newItemList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        FamiliarFeed familiarFeed = new FamiliarFeed();
                        familiarFeed.setFeedType(1);
                        familiarFeed.LJJZ(0);
                        familiarFeed.setAweme(newItemList.get(i3));
                        arrayList.add(i3 + i, familiarFeed);
                    }
                    LJLJL(arrayList);
                    if (FTFeedOptExp.LIZ()) {
                        setItems(arrayList);
                    } else {
                        List<FamiliarFeed> items2 = getItems();
                        if (items2 != null) {
                            items2.clear();
                        }
                        List<FamiliarFeed> items3 = getItems();
                        if (items3 != null) {
                            items3.addAll(arrayList);
                        }
                    }
                    List<Aweme> listLJLLJ = LJLLJ();
                    if (listLJLLJ != null) {
                        interfaceC999670c0o.onSuccess(listLJLLJ);
                    }
                    replaceResult.LIZLLL = listLJLLJ;
                    replaceResult.LIZ = 0;
                    replaceResult.LIZIZ = "success";
                    return replaceResult;
                }
                interfaceC999670c0o.LIZ(null, "invalid indexes");
                replaceResult.LIZ = 103;
                replaceResult.LIZIZ = "invalid indexes";
            }
            return replaceResult;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.fam33", "repite", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            replaceResult.LIZ = 104;
            replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
            replaceResult.LIZJ = e;
            return replaceResult;
        }
    }
}
