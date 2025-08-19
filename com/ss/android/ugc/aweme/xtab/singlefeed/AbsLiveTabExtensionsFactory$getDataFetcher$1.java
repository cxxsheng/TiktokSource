package com.ss.android.ugc.aweme.xtab.singlefeed;

import X.C1008830cFa;
import X.C915890Zpg;
import X.C925300a4r;
import X.C932530aGW;
import X.C933740aIT;
import X.C933920aIl;
import X.C933930aIm;
import X.InterfaceC2267101Dhh;
import X.InterfaceC279550Aqk;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.TabLiveDataLiveInitUnbindOpt;
import com.ss.android.ugc.aweme.feed.area.api.FeedApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabChannelDataRequestSetting;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS25S0310000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS74S0210000_6;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AbsLiveTabExtensionsFactory$getDataFetcher$1 implements FeedDataPresenterProvider {
    public final /* synthetic */ AbsLiveTabExtensionsFactory a;
    public final /* synthetic */ InterfaceC279550Aqk b;
    public final /* synthetic */ boolean c;

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJJIII(C1008830cFa request) {
        Intrinsics.checkNotNullParameter(request, "request");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJFF(FeedItemList feedItemList) {
        List mutableList;
        Integer numValueOf;
        List<Aweme> items;
        Room room;
        Integer numValueOf2 = null;
        if (feedItemList != null && (items = feedItemList.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                IRoom liveRoom = ((Aweme) it.next()).getLiveRoom();
                if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                    arrayList.add(room);
                }
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                final ALambdaS74S0210000_6 aLambdaS74S0210000_6 = new ALambdaS74S0210000_6(this.c, (boolean) this.b, (InterfaceC279550Aqk) mutableList, (List<Room>) 2);
                TransmitHandler transmitHandler = C915890Zpg.LIZ;
                if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                    aLambdaS74S0210000_6.invoke();
                } else {
                    C915890Zpg.LIZ.post(new Runnable(aLambdaS74S0210000_6) { // from class: X.0aIi
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ Function0 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS74S0210000_6, "function");
                            this.a = aLambdaS74S0210000_6;
                        }

                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.a.invoke();
                        }
                    });
                }
            }
        } else {
            mutableList = null;
        }
        String simpleName = this.a.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHandleDataFinished, data:");
        if (feedItemList != null) {
            numValueOf = Integer.valueOf(feedItemList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", room:");
        if (mutableList != null) {
            numValueOf2 = Integer.valueOf(mutableList.size());
        }
        sb.append(numValueOf2);
        sb.append(", tabLabel:");
        sb.append(this.a.b);
        sb.append(", validTabLabel: ");
        sb.append(this.c);
        C932530aGW.LJ(simpleName, StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJIILJJIL(FeedItemList feedItemList) {
        List<Aweme> items;
        InterfaceC2267101Dhh xTabRoomCacheService;
        Room room;
        AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory = this.a;
        absLiveTabExtensionsFactory.g = feedItemList;
        String simpleName = absLiveTabExtensionsFactory.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processData, ");
        Integer numValueOf = null;
        if (feedItemList != null) {
            numValueOf = Integer.valueOf(feedItemList.size());
        }
        sb.append(numValueOf);
        sb.append(" tabLabel:");
        sb.append(this.a.b);
        C932530aGW.LJ(simpleName, StringBuilderCache.release(sb));
        InterfaceC279550Aqk interfaceC279550Aqk = this.b;
        if (interfaceC279550Aqk != null && interfaceC279550Aqk.isLandscape() && feedItemList != null && (items = feedItemList.getItems()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = items.iterator();
            while (it.hasNext()) {
                IRoom liveRoom = ((Aweme) it.next()).getLiveRoom();
                if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                    arrayList.add(room);
                }
            }
            List<Room> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (mutableList != null) {
                boolean z = this.c;
                InterfaceC279550Aqk interfaceC279550Aqk2 = this.b;
                if (z) {
                    interfaceC279550Aqk2.LJIILJJIL(mutableList);
                    return;
                }
                if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
                    XTabRoomCacheService.INSTANCE.getClass();
                    XTabRoomCacheService.LIZJ = mutableList;
                    return;
                }
                ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
                if (serviceWithoutInit == null || (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) == null) {
                    return;
                }
                xTabRoomCacheService.LJIILJJIL(mutableList);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final Observable<FeedItemList> LJIIIZ(C1008830cFa request) {
        long maxCursor;
        boolean zIsLandscape;
        String str;
        String str2;
        String strLJFF;
        FeedItemList feedItemList;
        Intrinsics.checkNotNullParameter(request, "request");
        long jLJI = 0;
        if (request.LIZ != 1 && (feedItemList = this.a.g) != null) {
            maxCursor = feedItemList.getMaxCursor();
        } else {
            maxCursor = 0;
        }
        InterfaceC279550Aqk interfaceC279550Aqk = this.b;
        int contentCategory = 0;
        if (interfaceC279550Aqk != null) {
            zIsLandscape = interfaceC279550Aqk.isLandscape();
        } else {
            zIsLandscape = false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z = this.c;
        AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory = this.a;
        if (z) {
            C933920aIl.LIZ.getClass();
            C933930aIm c933930aImLIZLLL = C933920aIl.LIZLLL();
            String str3 = c933930aImLIZLLL.LIZIZ;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            linkedHashMap.put("city_name", str3);
            String str5 = c933930aImLIZLLL.LIZ;
            if (str5 != null) {
                str4 = str5;
            }
            linkedHashMap.put("city_code", str4);
        }
        linkedHashMap.put("follow_session_id", String.valueOf(absLiveTabExtensionsFactory.f));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_");
        String str6 = "loadmore";
        if (request.LIZ == 4) {
            str = "loadmore";
        } else {
            str = "refresh";
        }
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (((C933740aIT) LiveTabChannelDataRequestSetting.LIZIZ.getValue()).LIZ()) {
            str2 = "tablive";
        } else {
            str2 = null;
        }
        AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory2 = this.a;
        absLiveTabExtensionsFactory2.h.LIZ(this.a.d, strRelease, false, false, Integer.valueOf(absLiveTabExtensionsFactory2.c));
        FeedApi.LIZ.getClass();
        FeedApi feedApiLIZ = C925300a4r.LIZ();
        InterfaceC279550Aqk interfaceC279550Aqk2 = this.b;
        if (interfaceC279550Aqk2 != null) {
            jLJI = interfaceC279550Aqk2.LJI();
        }
        InterfaceC279550Aqk interfaceC279550Aqk3 = this.b;
        if (interfaceC279550Aqk3 == null || (strLJFF = interfaceC279550Aqk3.LJFF()) == null) {
            strLJFF = "0";
        }
        String strLJJIIJ = this.a.LJJIIJ();
        String strLJJIIJZLJL = this.a.LJJIIJZLJL();
        if (request.LIZ != 4) {
            str6 = "refresh";
        }
        InterfaceC279550Aqk interfaceC279550Aqk4 = this.b;
        if (interfaceC279550Aqk4 != null) {
            interfaceC279550Aqk4.LJIIJ();
        }
        InterfaceC279550Aqk interfaceC279550Aqk5 = this.b;
        if (interfaceC279550Aqk5 != null) {
            interfaceC279550Aqk5.LJ();
        }
        InterfaceC279550Aqk interfaceC279550Aqk6 = this.b;
        if (interfaceC279550Aqk6 != null) {
            contentCategory = interfaceC279550Aqk6.getContentCategory();
        }
        return feedApiLIZ.xTabFeed(maxCursor, 0, jLJI, strLJFF, strLJJIIJ, 1, strLJJIIJZLJL, str6, 1, 0L, 0L, contentCategory, zIsLandscape, this.a.c, linkedHashMap, str2).map(new AFunctionS455S0100000_22(new ALambdaS25S0310000_22(this.b, this.a, this, zIsLandscape, 6), 21)).doOnNext(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, request, 129), 254)).doOnError(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this.a, 726), 254));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FeedDataPresenterProvider
    public final void LJ(FeedItemList feedItemList, int i) {
        LJIILJJIL(feedItemList);
    }

    public AbsLiveTabExtensionsFactory$getDataFetcher$1(AbsLiveTabExtensionsFactory absLiveTabExtensionsFactory, InterfaceC279550Aqk interfaceC279550Aqk, boolean z) {
        this.a = absLiveTabExtensionsFactory;
        this.b = interfaceC279550Aqk;
        this.c = z;
    }
}
