package com.ss.android.ugc.aweme.follow.presenter.newmodel;

import X.C0G80;
import X.C0LMX;
import X.C1020330cY8;
import X.C1020750cYo;
import X.C1030290coC;
import X.C1293830jfG;
import X.C20218213x3;
import X.C20218413x5;
import X.C20218813x9;
import X.C20219413xF;
import X.C217500lu;
import X.InterfaceC1020310cY6;
import X.InterfaceC1022320cbL;
import X.InterfaceC1972907hM;
import X.InterfaceC410620Fwf;
import X.InterfaceC999670c0o;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.group.FollowFeedGroupManager;
import com.ss.android.ugc.aweme.feed.helper.FeedModelStatisticsHelper;
import com.ss.android.ugc.aweme.feed.listener.ReplaceResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.recommenduser.util.RecUserTrigger;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheGetHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.CacheUpdateHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.FetchListHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.PreprocessingParamsHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.PreprocessingRequestHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.request.RecordRequestHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.AdProcessHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.CacheSetHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataConversionHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataEmptyHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataFilterHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataInsertHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.DataPreProcessingHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ExceptionRequestHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowAlienCardHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowFeedPreloadHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowLiveRedistributeHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.FollowResponseRecordHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.HandleLastViewDataHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.ModelStatisticsHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.NotifySuccessHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.UpdateMDataHandler;
import com.ss.android.ugc.aweme.main.auto_refresh.AutoRefreshType;
import com.ss.android.ugc.aweme.mvp.PreCreator;
import com.ss.android.ugc.aweme.mvp.TetrisBaseListModel;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS55S1000000_4;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes36.dex */
public final class FollowFeedModelV2 extends TetrisBaseListModel<C20218813x9, FollowFeedList, FollowFeed, FollowFeedModelV2> implements Cloneable, C0LMX, InterfaceC1972907hM {
    public static final /* synthetic */ int z = 0;
    public long b;
    public int c;
    public int l;
    public C20218813x9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean u;
    public final String a = "homepage_follow";
    public int d = -1;
    public String e = "";
    public final HashSet<String> f = new HashSet<>();
    public final List<String> g = new ArrayList();
    public final List<String> h = new ArrayList();
    public final Set<Pair<FollowFeed, String>> i = new HashSet();
    public final HashSet<FollowFeed> j = new LinkedHashSet();
    public String k = "";

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<FollowFeed> f10213m = new ArrayList<>();
    public int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public C20219413xF f10214t = new C20219413xF();
    public final AtomicBoolean v = new AtomicBoolean(false);
    public final PreCreator<List<InterfaceC1020310cY6<C1020750cYo<FollowFeedList>, FollowFeedModelV2>>> w = new PreCreator<>();
    public final Lazy x = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS854S0100000_23(this, 401));
    public final ConcurrentHashSet<InterfaceC1022320cbL<FollowFeedListWrapper>> y = new ConcurrentHashSet<>();

    /* renamed from: com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2$sendRequest$1, reason: invalid class name */
    /* loaded from: classes17.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<List<? extends InterfaceC1020310cY6<C1020750cYo<FollowFeedList>, FollowFeedModelV2>>> {
        public AnonymousClass1(Object obj) {
            super(0, obj, FollowFeedModelV2.class, "preCreateResponseHandlers", "preCreateResponseHandlers()Ljava/util/List;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends InterfaceC1020310cY6<C1020750cYo<FollowFeedList>, FollowFeedModelV2>> invoke() {
            return ((FollowFeedModelV2) this.receiver).LJJJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final List<InterfaceC1020310cY6<C1020750cYo<FollowFeedList>, FollowFeedModelV2>> LJJIIZ() {
        return (List) this.x.getValue();
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        return C1293830jfG.LIZ(getItems());
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        if (C217500lu.LIZ) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }
        return C1020330cY8.LIZ.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<FollowFeed> getItems() {
        FollowFeedList followFeedList = (FollowFeedList) this.mData;
        if (followFeedList != null) {
            return followFeedList.getItems();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        FollowFeedList followFeedList = (FollowFeedList) this.mData;
        if (followFeedList != null) {
            return followFeedList.isHasMore();
        }
        return false;
    }

    @Override // X.C0G80
    public final boolean needInterceptHandleData() {
        AutoRefreshType type = AutoRefreshType.TAB_FOLLOW;
        Intrinsics.checkNotNullParameter(type, "type");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.follow.presenter.FollowFeedList] */
    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2");
        C0G80 c0g80 = (C0G80) objClone;
        c0g80.mData = ((FollowFeedList) this.mData).m847clone();
        return c0g80;
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel
    public final List<InterfaceC1020310cY6<C20218813x9, FollowFeedModelV2>> LJJIIJ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PreprocessingRequestHandler());
        arrayList.add(new RecordRequestHandler());
        arrayList.add(new CacheGetHandler());
        arrayList.add(new PreprocessingParamsHandler());
        arrayList.add(new CacheUpdateHandler());
        arrayList.add(new FetchListHandler());
        return arrayList;
    }

    public FollowFeedModelV2() {
        addNotifyListener(new InterfaceC410620Fwf() { // from class: X.13xI
            @Override // X.InterfaceC410620Fwf
            public final void onSuccess() {
                if (this.a.mListQueryType == 4) {
                    C20220513xQ.LIZ(2).LJ();
                }
            }

            @Override // X.InterfaceC410620Fwf
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                FeedModelStatisticsHelper.LIZIZ(this.a.mListQueryType, "homepage_follow", false);
            }
        });
        LJJIJIIJIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Aweme> LJJIZ() {
        if (this.mData == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<FollowFeed> items = ((FollowFeedList) this.mData).getItems();
        if (items == null) {
            return arrayList;
        }
        for (FollowFeed followFeed : items) {
            if (followFeed.getFeedType() == 65280 || followFeed.getFeedType() == 65303 || followFeed.getFeedType() == 65304) {
                Aweme aweme = followFeed.getAweme();
                if (aweme != null) {
                    arrayList.add(aweme);
                }
            }
        }
        return arrayList;
    }

    public final List<InterfaceC1020310cY6<C1020750cYo<FollowFeedList>, FollowFeedModelV2>> LJJJ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new FollowFeedResponseHandler[]{new FollowResponseRecordHandler(), new ExceptionRequestHandler(), new DataPreProcessingHandler(), new DataConversionHandler(), new AdProcessHandler(), new FollowLiveRedistributeHandler(), new DataFilterHandler(), new DataInsertHandler(), new DataEmptyHandler(), new HandleLastViewDataHandler(), new FollowAlienCardHandler(), new UpdateMDataHandler(), new FollowFeedPreloadHandler(), new CacheSetHandler(), new ModelStatisticsHandler(), new NotifySuccessHandler()});
    }

    public final void LJJJIL(boolean z2) {
        this.mIsNewDataEmpty = z2;
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 2) {
            return true;
        }
        return false;
    }

    public final void LJJIJL(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        CollectionsKt__MutableCollectionsKt.removeAll(this.j, new ALambdaS55S1000000_4(uid, 4));
    }

    @Override // com.ss.android.ugc.aweme.mvp.TetrisBaseListModel, X.AbstractC1023460cdB, X.C0G80
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.w.LIZIZ(new AnonymousClass1(this));
        Object obj = params[1];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.follow.presenter.FollowFeedParams");
        LJJIIZI((C20218813x9) obj);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, com.ss.android.ugc.aweme.follow.presenter.FollowFeedList] */
    @Override // X.AbstractC1023460cdB
    public final void setItems(List<FollowFeed> list) {
        if (this.mData == 0) {
            this.mData = new FollowFeedList();
        }
        ((FollowFeedList) this.mData).setItems(list);
    }

    public final ArrayList<FollowFeed> LJJIJIL(ArrayList<FollowFeed> arrayList) {
        String aid;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<FollowFeed> it = arrayList.iterator();
        while (it.hasNext()) {
            Aweme aweme = it.next().getAweme();
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            arrayList2.add(aid);
        }
        HashSet hashSet = new HashSet(arrayList2);
        if (hashSet.size() != arrayList.size()) {
            ArrayList<FollowFeed> arrayList3 = new ArrayList<>();
            Iterator<FollowFeed> it2 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                FollowFeed next = it2.next();
                Aweme aweme2 = next.getAweme();
                if (aweme2 != null) {
                    if (TypeIntrinsics.asMutableCollection(hashSet).remove(aweme2.getAid())) {
                        arrayList3.add(next);
                    }
                }
            }
            return arrayList3;
        }
        return arrayList;
    }

    public final void LJJJJ(RecUserTrigger recUserTrigger) {
        List<FollowFeed> items;
        List<FollowFeed> items2;
        List<FollowFeed> items3;
        Intrinsics.checkNotNullParameter(this, "model");
        boolean z2 = !FollowFeedGroupManager.LIZLLL();
        if (C1030290coC.LIZ() && !z2) {
            FollowFeedList data = getData();
            if (recUserTrigger != null) {
                int i = C20218213x3.LIZ[recUserTrigger.ordinal()];
                if (i != 1) {
                    if (i == 2 && !isDataEmpty()) {
                        List<FollowFeed> items4 = null;
                        if (data != null) {
                            items2 = data.getItems();
                        } else {
                            items2 = null;
                        }
                        if (!CollectionUtils.isEmpty(items2)) {
                            if (data != null) {
                                items4 = data.getItems();
                            }
                            if (!C20218413x5.LIZIZ(items4) && data != null && (items3 = data.getItems()) != null) {
                                items3.add(C20218413x5.LIZ(recUserTrigger));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (data == null || (items = data.getItems()) == null || isDataEmpty() || CollectionUtils.isEmpty(data.getItems())) {
                    return;
                }
                int size = items.size();
                for (int i2 = 1; i2 < size; i2++) {
                    if (!items.get(i2).isFromSort() && items.get(i2 - 1).isFromSort()) {
                        if (i2 == -1 || C20218413x5.LIZIZ(items)) {
                            return;
                        }
                        items.add(i2, C20218413x5.LIZ(recUserTrigger));
                        return;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1972907hM
    public final ReplaceResult replaceItems(List<? extends Aweme> newItemList, int i, int i2, InterfaceC999670c0o interfaceC999670c0o) {
        Intrinsics.checkNotNullParameter(newItemList, "newItemList");
        ReplaceResult replaceResult = new ReplaceResult();
        try {
            if (CollectionUtils.isEmpty(newItemList)) {
                interfaceC999670c0o.LIZ(null, "empty list");
                replaceResult.LIZ = 101;
                replaceResult.LIZIZ = "empty list";
                return replaceResult;
            }
            List<FollowFeed> items = getItems();
            if (items != null) {
                ArrayList<FollowFeed> arrayList = new ArrayList<>(items);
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
                    ArrayList arrayList2 = new ArrayList();
                    int size2 = newItemList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        FollowFeed followFeed = new FollowFeed();
                        followFeed.setFeedType(1);
                        followFeed.setFromSort(true);
                        followFeed.setAweme(newItemList.get(i3));
                        arrayList.add(i3 + i, followFeed);
                        arrayList2.add(followFeed);
                    }
                    LJJIJIL(arrayList);
                    List<FollowFeed> items2 = getItems();
                    if (items2 != null) {
                        items2.clear();
                    }
                    List<FollowFeed> items3 = getItems();
                    if (items3 != null) {
                        items3.addAll(arrayList);
                    }
                    List<Aweme> awemeList = getAwemeList();
                    if (awemeList != null) {
                        interfaceC999670c0o.onSuccess(awemeList);
                    }
                    replaceResult.LIZLLL = awemeList;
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre.new14.fol43", "repite", "java/lang/Exception", ProfileManager.VERSION);
            interfaceC999670c0o.LIZ(e, BgAudioManagerClient.API_CALLBACK_EXCEPTION);
            replaceResult.LIZ = 104;
            replaceResult.LIZIZ = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
            replaceResult.LIZJ = e;
            return replaceResult;
        }
    }
}
