package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl;

import X.AbstractC887860YlZ;
import X.C0Z4H;
import X.C0ZHL;
import X.C14CY;
import X.C874120YAt;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC20267714Ca;
import X.InterfaceC890390Ype;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import Y.AObjectS159S0100000_21;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS51S1300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotFeedCheckLiveModule extends BaseModule implements InterfaceC20267714Ca {
    public C0Z4H<C898510Z6o> d;
    public InterfaceC891850Ys0<C898510Z6o> e;
    public InterfaceC890390Ype f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 670));
    public final CompositeDisposable h = new CompositeDisposable();
    public TransmitHandler i;
    public String j;
    public long k;

    public final String K0() {
        return (String) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        F0(null);
        this.k = 0L;
        InterfaceC890390Ype interfaceC890390Ype = this.f;
        if (interfaceC890390Ype != null) {
            interfaceC890390Ype.unRegisterCallback(K0());
        }
        TransmitHandler transmitHandler = this.i;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.h.dispose();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        CachalotFeedViewModule cachalotFeedViewModule;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.e;
        C898510Z6o c898510Z6oK0 = null;
        if ((interfaceC891850Ys0 instanceof CachalotFeedViewModule) && (cachalotFeedViewModule = (CachalotFeedViewModule) interfaceC891850Ys0) != null) {
            c898510Z6oK0 = cachalotFeedViewModule.K0();
        }
        RequestType requestType = RequestType.REFRESH;
        M0(c898510Z6oK0);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        F0(moduleContext);
        TransmitHandler transmitHandler = this.i;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        CachalotFeedViewModule cachalotFeedViewModule;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.e;
            C898510Z6o c898510Z6oK0 = null;
            if ((interfaceC891850Ys0 instanceof CachalotFeedViewModule) && (cachalotFeedViewModule = (CachalotFeedViewModule) interfaceC891850Ys0) != null) {
                c898510Z6oK0 = cachalotFeedViewModule.K0();
            }
            RequestType requestType = RequestType.REFRESH;
            M0(c898510Z6oK0);
        }
    }

    public final FeedStructModel J0(String str) {
        C0ZHL c0zhlB0;
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oH;
        List<FeedStructModel> flatList;
        Object obj = null;
        if (str == null || (c0zhlB0 = B0()) == null || (c874120YAt = c0zhlB0.LIZLLL) == null) {
            return null;
        }
        Iterator<T> it = c874120YAt.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof AbstractC887860YlZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof AbstractC887860YlZ)) {
            next = null;
        }
        AbstractC887860YlZ abstractC887860YlZ = (AbstractC887860YlZ) next;
        if (abstractC887860YlZ == null || (c898510Z6oH = abstractC887860YlZ.h()) == null || (flatList = c898510Z6oH.getFlatList()) == null) {
            return null;
        }
        Iterator<T> it2 = flatList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next2 = it2.next();
            if (Intrinsics.areEqual(L0((FeedStructModel) next2), str)) {
                obj = next2;
                break;
            }
        }
        return (FeedStructModel) obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        ?? next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = null;
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
        } else {
            c0z4h = null;
        }
        this.d = c0z4h;
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        if (c874120YAt != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                interfaceC891850Ys0 = next;
            }
            interfaceC891850Ys0 = interfaceC891850Ys0;
        }
        this.e = interfaceC891850Ys0;
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 270));
        }
    }

    public final void M0(C898510Z6o c898510Z6o) {
        String strLJ;
        InterfaceC890390Ype interfaceC890390Ype;
        if (c898510Z6o == null || c898510Z6o.getBusinessData() == null || SystemClock.elapsedRealtime() - this.k <= 5000) {
            return;
        }
        this.k = SystemClock.elapsedRealtime();
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            strLJ = C897930Z4i.LJ(c0zhlB0);
        } else {
            strLJ = null;
        }
        if (!Intrinsics.areEqual(this.j, strLJ) && (interfaceC890390Ype = this.f) != null) {
            interfaceC890390Ype.clear();
        }
        this.j = strLJ;
        this.h.clear();
        TransmitHandler transmitHandler = this.i;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        I0(7000L, new ALambdaS852S0100000_21(this, 669));
    }

    public final String L0(FeedStructModel feedStructModel) {
        String strLJIIIIZZ;
        String strLIZIZ;
        String strLIZJ;
        JsonElement jsonElement;
        JsonObject jsonObjectLIZ;
        JsonObject jsonObjectLIZ2;
        StringBuilder sb = StringBuilderCache.get();
        C0ZHL c0zhlB0 = B0();
        JsonElement jsonElement2 = null;
        if (c0zhlB0 != null) {
            strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhlB0);
        } else {
            strLJIIIIZZ = null;
        }
        sb.append(strLJIIIIZZ);
        sb.append('_');
        sb.append(feedStructModel.getId());
        sb.append('_');
        sb.append(feedStructModel.getLayoutType());
        sb.append('_');
        RenderInfoItem renderInfoItem = feedStructModel.getRenderInfoItem();
        if (renderInfoItem != null) {
            strLIZIZ = renderInfoItem.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append('_');
        RenderInfoItem renderInfoItem2 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem2 != null) {
            strLIZJ = renderInfoItem2.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        sb.append('_');
        RenderInfoItem renderInfoItem3 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem3 != null && (jsonObjectLIZ2 = renderInfoItem3.LIZ()) != null) {
            jsonElement = jsonObjectLIZ2.get("type");
        } else {
            jsonElement = null;
        }
        sb.append(jsonElement);
        sb.append('_');
        RenderInfoItem renderInfoItem4 = feedStructModel.getRenderInfoItem();
        if (renderInfoItem4 != null && (jsonObjectLIZ = renderInfoItem4.LIZ()) != null) {
            jsonElement2 = jsonObjectLIZ.get("schema");
        }
        sb.append(jsonElement2);
        return StringBuilderCache.release(sb);
    }

    public final void I0(long j, final Function0 function0) {
        if (this.i == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CachalotFeedCheckLiveModule_delayHandle_handler");
            this.i = transmitHandler;
        }
        if (j <= 0) {
            TransmitHandler transmitHandler2 = this.i;
            if (transmitHandler2 != null) {
                transmitHandler2.post(new Runnable() { // from class: X.0Jbr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function0.invoke();
                    }
                });
                return;
            }
            return;
        }
        TransmitHandler transmitHandler3 = this.i;
        if (transmitHandler3 == null) {
            return;
        }
        transmitHandler3.postDelayed(new Runnable(function0) { // from class: X.0YqH
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(function0, "function");
                this.a = function0;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        }, j);
    }

    @Override // X.InterfaceC20267714Ca
    public final void LLLLIIL(int i, final Room room, final String rawData, final C14CY checkInfo) {
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(checkInfo, "checkInfo");
        final C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                I0(-1L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.CachalotFeedCheckLiveModule$onReceiveMsg$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        BusinessDataItem businessDataItem;
                        C874120YAt c874120YAt;
                        Object next;
                        InterfaceC896970Z0q interfaceC896970Z0qA0;
                        TreeEditApi treeEditApiLLZZ;
                        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
                        C874120YAt c874120YAt2;
                        Object next2;
                        InterfaceC896970Z0q interfaceC896970Z0qA02;
                        TreeEditApi treeEditApiLLZZ2;
                        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        FeedStructModel feedStructModelJ0 = this.this$0.J0(checkInfo.LIZIZ);
                        if (feedStructModelJ0 != null && (businessDataItem = feedStructModelJ0.getBusinessDataItem()) != null) {
                            Object data = businessDataItem.getData();
                            Object obj = null;
                            if (data instanceof DynamicCardData) {
                                if (Intrinsics.areEqual(this.this$0.K0(), "live")) {
                                    C0ZHL c0zhl = c0zhlB0;
                                    if (c0zhl != null && (c874120YAt2 = c0zhl.LIZLLL) != null) {
                                        Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                                        while (true) {
                                            if (it.hasNext()) {
                                                next2 = it.next();
                                                if (next2 instanceof InterfaceC891850Ys0) {
                                                    break;
                                                }
                                            } else {
                                                next2 = null;
                                                break;
                                            }
                                        }
                                        if (next2 instanceof InterfaceC891850Ys0) {
                                            obj = next2;
                                        }
                                        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                                        if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA02 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ2 = interfaceC896970Z0qA02.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2 = treeEditApiLLZZ2.LIZ(feedStructModelJ0)) != null) {
                                            flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ2.remove();
                                        }
                                    }
                                } else {
                                    Observable map = Observable.just(feedStructModelJ0).map(new AFunctionS454S0100000_21(new ALambdaS51S1300000_21(businessDataItem, data, rawData, feedStructModelJ0, 0), 0));
                                    Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                                    RxUtilKt.LIZIZ(RxExtKt.io2main(map).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(c0zhlB0, 97), 6), new AConsumerS108S0100000_21(AFLambdaS379S0000000_21.get$arr$(41), 6)), this.this$0.h);
                                }
                            } else if (data instanceof BaseFlowFeed) {
                                BaseFlowFeed baseFlowFeed = (BaseFlowFeed) data;
                                User author = baseFlowFeed.getAweme().getAuthor();
                                if (author != null) {
                                    author.roomId = 0L;
                                }
                                User author2 = baseFlowFeed.getAweme().getAuthor();
                                if (author2 != null) {
                                    author2.roomIdStr = "0";
                                }
                                User author3 = baseFlowFeed.getAweme().getAuthor();
                                if (author3 != null) {
                                    author3.roomData = null;
                                }
                                C0ZHL c0zhl2 = c0zhlB0;
                                if (c0zhl2 != null && (c874120YAt = c0zhl2.LIZLLL) != null) {
                                    Iterator<T> it2 = c874120YAt.LIZIZ().iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            next = it2.next();
                                            if (next instanceof InterfaceC891850Ys0) {
                                                break;
                                            }
                                        } else {
                                            next = null;
                                            break;
                                        }
                                    }
                                    if (next instanceof InterfaceC891850Ys0) {
                                        obj = next;
                                    }
                                    InterfaceC891850Ys0 interfaceC891850Ys02 = (InterfaceC891850Ys0) obj;
                                    if (interfaceC891850Ys02 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys02.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModelJ0)) != null) {
                                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.update();
                                    }
                                }
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onReceiveMsg_Duration=");
                            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                            CachalotALog.LIZIZ("CfCheckLiveModule", StringBuilderCache.release(sb));
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        I0(-1L, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.CachalotFeedCheckLiveModule$onReceiveMsg$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                final BusinessDataItem businessDataItem;
                Aweme aweme;
                LiveStateManagerV2 liveStateManagerV2LLLIILIL;
                C874120YAt c874120YAt;
                Object next;
                InterfaceC896970Z0q interfaceC896970Z0qA0;
                TreeEditApi treeEditApiLLZZ;
                FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
                Long lValueOf;
                Long lValueOf2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                final FeedStructModel feedStructModelJ0 = this.this$0.J0(checkInfo.LIZIZ);
                if (feedStructModelJ0 != null && (businessDataItem = feedStructModelJ0.getBusinessDataItem()) != null) {
                    final Object data = businessDataItem.getData();
                    if (data instanceof DynamicCardData) {
                        Observable observableJust = Observable.just(feedStructModelJ0);
                        final CachalotFeedCheckLiveModule cachalotFeedCheckLiveModule = this.this$0;
                        final IRoom iRoom = room;
                        final String str = rawData;
                        Observable map = observableJust.map(new AFunctionS454S0100000_21(new Function1<FeedStructModel, Pair<? extends FeedStructModel, ? extends BusinessDataItem>>() { // from class: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.CachalotFeedCheckLiveModule$onReceiveMsg$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Pair<? extends FeedStructModel, ? extends BusinessDataItem> invoke(FeedStructModel feedStructModel) {
                                List<Aweme> awemeList;
                                Aweme aweme2;
                                FeedStructModel it = feedStructModel;
                                Intrinsics.checkNotNullParameter(it, "it");
                                BusinessDataItem businessDataItem2 = new BusinessDataItem();
                                businessDataItem2.setType(businessDataItem.getType());
                                businessDataItem2.setLog(businessDataItem.getLog());
                                businessDataItem2.setDataId(businessDataItem.getDataId());
                                DynamicPatch dynamicPatch = (DynamicPatch) GsonProtectorUtils.fromJson(new Gson(), FormatExtensionKtKt.toJSONString(data), DynamicCardData.class);
                                if (Intrinsics.areEqual(cachalotFeedCheckLiveModule.K0(), "live") && iRoom != null) {
                                    if (dynamicPatch != null && (awemeList = dynamicPatch.getAwemeList()) != null && awemeList.size() == 1 && (aweme2 = awemeList.get(0)) != null) {
                                        aweme2.setLiveRoom(iRoom);
                                    }
                                } else if (dynamicPatch != null) {
                                    dynamicPatch.setRawData(str);
                                }
                                businessDataItem2.setData(dynamicPatch);
                                return new Pair<>(feedStructModelJ0, businessDataItem2);
                            }
                        }, 0));
                        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                        RxUtilKt.LIZIZ(RxExtKt.io2main(map).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(c0zhlB0, 96), 6), new AConsumerS108S0100000_21(AFLambdaS379S0000000_21.get$arr$(40), 6)), this.this$0.h);
                    } else if ((data instanceof BaseFlowFeed) && (aweme = ((BaseFlowFeed) data).getAweme()) != null) {
                        User author = aweme.getAuthor();
                        Object obj = null;
                        if (author != null) {
                            IRoom iRoom2 = room;
                            if (iRoom2 != null) {
                                lValueOf2 = Long.valueOf(iRoom2.getRoomId());
                            } else {
                                lValueOf2 = null;
                            }
                            Intrinsics.checkNotNull(lValueOf2);
                            author.roomId = lValueOf2.longValue();
                        }
                        User author2 = aweme.getAuthor();
                        if (author2 != null) {
                            IRoom iRoom3 = room;
                            if (iRoom3 != null) {
                                lValueOf = Long.valueOf(iRoom3.getRoomId());
                            } else {
                                lValueOf = null;
                            }
                            author2.roomIdStr = String.valueOf(lValueOf);
                        }
                        User author3 = aweme.getAuthor();
                        if (author3 != null) {
                            author3.roomData = rawData;
                        }
                        C0ZHL c0zhl = c0zhlB0;
                        if (c0zhl != null && (c874120YAt = c0zhl.LIZLLL) != null) {
                            Iterator<T> it = c874120YAt.LIZIZ().iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (next instanceof InterfaceC891850Ys0) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            if (next instanceof InterfaceC891850Ys0) {
                                obj = next;
                            }
                            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj;
                            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModelJ0)) != null) {
                                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.update();
                            }
                        }
                        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                        if (iLiveOuterServiceLLLLLLIL != null && (liveStateManagerV2LLLIILIL = iLiveOuterServiceLLLLLLIL.LLLIILIL()) != null) {
                            liveStateManagerV2LLLIILIL.LJIILIIL("", CollectionsKt__CollectionsJVMKt.listOf(aweme));
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onReceiveMsg_Duration=");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    CachalotALog.LIZIZ("CfCheckLiveModule", StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
