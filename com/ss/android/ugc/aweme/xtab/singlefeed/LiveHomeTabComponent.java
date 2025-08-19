package com.ss.android.ugc.aweme.xtab.singlefeed;

import X.C017E;
import X.C928360a9n;
import X.C932530aGW;
import X.InterfaceC1659530tB6;
import X.InterfaceC2267101Dhh;
import X.InterfaceC279550Aqk;
import X.InterfaceC279730Ar2;
import X.InterfaceC928370a9o;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ab.TabLiveDataLiveInitUnbindOpt;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.xtab.XTabAutoIndexSafeSwitch;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabPreviewRoomListMemorySetting;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS11S0000100_2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LiveHomeTabComponent extends AbsFeedComponent {

    /* renamed from: m, reason: collision with root package name */
    public static final List<String> f13755m = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"homepage_xlive", "homepage_tablive"});
    public long j;
    public String k;
    public final LiveHomeTabComponent$listener$1 l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveHomeTabComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        InterfaceC2267101Dhh xTabRoomCacheService;
        if (XTabRoomCacheService.LJIILLIIL(this.k)) {
            XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
            String str = this.k;
            xTabRoomCacheService2.getClass();
            XTabRoomCacheService.LJIILL(str).LJIIL(this.l);
        } else if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
            XTabRoomCacheService.INSTANCE.LJIIL(this.l);
        } else {
            ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
            if (serviceWithoutInit != null && (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) != null) {
                xTabRoomCacheService.LJIIL(this.l);
            }
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        boolean z;
        IRoom liveRoom;
        Room room;
        if (C017E.LIZ()) {
            Aweme currentItem = this.a.feedDataContext().getCurrentItem();
            if (currentItem != null && (liveRoom = currentItem.getLiveRoom()) != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null && room.getId() == this.j) {
                z = true;
            } else {
                z = false;
            }
            if (!z && this.j > 0) {
                int awemePosition = this.a.feedDataContext().getAwemePosition(String.valueOf(this.j));
                if (awemePosition >= 0 && awemePosition < this.a.feedDataContext().getItemCount()) {
                    this.a.feedViewPagerContext().LJIILJJIL(awemePosition);
                }
                this.j = -1L;
                return;
            }
            this.j = -1L;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTabComponent$listener$1] */
    public LiveHomeTabComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = -1L;
        this.k = "undefine";
        this.l = new InterfaceC279730Ar2() { // from class: com.ss.android.ugc.aweme.xtab.singlefeed.LiveHomeTabComponent$listener$1
            public final List<Aweme> LIZ = new ArrayList();

            @Override // X.InterfaceC279730Ar2
            public final void LIZ() {
                InterfaceC928370a9o interfaceC928370a9o;
                InterfaceC928370a9o interfaceC928370a9o2;
                this.LIZIZ.getClass();
                if (!((Boolean) XTabAutoIndexSafeSwitch.LIZ.getValue()).booleanValue()) {
                    ActivityResultCaller fragmentP = feedContext.getFragmentP();
                    if ((fragmentP instanceof InterfaceC928370a9o) && (interfaceC928370a9o2 = (InterfaceC928370a9o) fragmentP) != null) {
                        interfaceC928370a9o2.Cc();
                        return;
                    }
                    return;
                }
                ActivityResultCaller fragmentP2 = feedContext.getFragmentP();
                if (!(fragmentP2 instanceof InterfaceC928370a9o) || (interfaceC928370a9o = (InterfaceC928370a9o) fragmentP2) == null) {
                    return;
                }
                interfaceC928370a9o.onLoadMore();
            }

            @Override // X.InterfaceC279730Ar2
            public final void onRestoreItem() {
                InterfaceC2267101Dhh xTabRoomCacheService;
                MutableLiveData<Integer> dataUpdate;
                IFeedDataContext iFeedDataContextFeedDataContext = feedContext.feedDataContext();
                LiveHomeTabComponent liveHomeTabComponent = this.LIZIZ;
                iFeedDataContextFeedDataContext.LJ(iFeedDataContextFeedDataContext.getItemCount(), "live", this.LIZ);
                ((ArrayList) this.LIZ).clear();
                if (XTabRoomCacheService.LJIILLIIL(liveHomeTabComponent.k)) {
                    XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
                    String str = liveHomeTabComponent.k;
                    xTabRoomCacheService2.getClass();
                    XTabRoomCacheService.LJIILL(str).getDataUpdate().setValue(1);
                    return;
                }
                if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
                    XTabRoomCacheService.INSTANCE.getDataUpdate().setValue(1);
                    return;
                }
                ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
                if (serviceWithoutInit == null || (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) == null || (dataUpdate = xTabRoomCacheService.getDataUpdate()) == null) {
                    return;
                }
                dataUpdate.setValue(1);
            }

            @Override // X.InterfaceC279730Ar2
            public final void LIZLLL(long j) {
                InterfaceC2267101Dhh xTabRoomCacheService;
                List<Room> roomList;
                if (XTabRoomCacheService.LJIILLIIL(this.LIZIZ.k)) {
                    XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
                    String str = this.LIZIZ.k;
                    xTabRoomCacheService2.getClass();
                    CollectionsKt__MutableCollectionsKt.removeAll((List) XTabRoomCacheService.LJIILL(str).getRoomList(), (Function1) new ALambdaS11S0000100_2(j, 1));
                } else if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) XTabRoomCacheService.INSTANCE.getRoomList(), (Function1) new ALambdaS11S0000100_2(j, 2));
                } else {
                    ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
                    if (serviceWithoutInit != null && (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) != null && (roomList = xTabRoomCacheService.getRoomList()) != null) {
                        CollectionsKt__MutableCollectionsKt.removeAll((List) roomList, (Function1) new ALambdaS11S0000100_2(j, 3));
                    }
                }
                feedContext.feedDataContext().LJIIJ(String.valueOf(j), "none");
            }

            @Override // X.InterfaceC279730Ar2
            public final void onStoreItem(Set<String> roomList) {
                Long lValueOf;
                Intrinsics.checkNotNullParameter(roomList, "roomList");
                List<Aweme> listV3 = feedContext.feedDataContext().v3();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listV3) {
                    if (CollectionsKt___CollectionsKt.contains(roomList, ((Aweme) obj).getAid())) {
                        arrayList.add(obj);
                    }
                }
                ((ArrayList) this.LIZ).clear();
                ((ArrayList) this.LIZ).addAll(arrayList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStoreItem: ");
                Iterator it = ((ArrayList) this.LIZ).iterator();
                String strRelease = "[";
                while (it.hasNext()) {
                    Aweme aweme = (Aweme) it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null) {
                        lValueOf = Long.valueOf(liveRoom.getRoomId());
                    } else {
                        lValueOf = null;
                    }
                    sb2.append(lValueOf);
                    sb2.append(", ");
                    strRelease = StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append(']');
                sb.append(StringBuilderCache.release(sb3));
                StringBuilderCache.release(sb);
            }

            @Override // X.InterfaceC279730Ar2
            public final void LIZJ(int i, long j) {
                if (C017E.LIZ()) {
                    int awemePosition = feedContext.feedDataContext().getAwemePosition(String.valueOf(j));
                    if (awemePosition >= 0) {
                        i = awemePosition;
                    }
                    feedContext.feedViewPagerContext().LJIILJJIL(i);
                }
            }

            @Override // X.InterfaceC279730Ar2
            public final void LIZIZ(int i, long j) {
                Aweme item = feedContext.feedDataContext().getItem(i);
                if (item != null) {
                    item.liveUnSelectTime = Long.valueOf(System.currentTimeMillis());
                }
                if (!C017E.LIZ()) {
                    int awemePosition = feedContext.feedDataContext().getAwemePosition(String.valueOf(j));
                    if (awemePosition >= 0 && awemePosition < feedContext.feedDataContext().getItemCount()) {
                        feedContext.feedViewPagerContext().LJIILJJIL(awemePosition);
                        return;
                    }
                    return;
                }
                this.LIZIZ.j = j;
            }
        };
    }

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        InterfaceC2267101Dhh xTabRoomCacheService;
        List<Room> roomList;
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(getEventType(), event.LIZIZ)) {
            if (XTabRoomCacheService.LJIILLIIL(this.k)) {
                XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
                String str = this.k;
                xTabRoomCacheService2.getClass();
                CollectionsKt__MutableCollectionsKt.removeAll((List) XTabRoomCacheService.LJIILL(str).getRoomList(), (Function1) new ALambdaS893S0100000_9(event, 1034));
                return;
            }
            if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) XTabRoomCacheService.INSTANCE.getRoomList(), (Function1) new ALambdaS893S0100000_9(event, 1035));
                return;
            }
            ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
            if (serviceWithoutInit == null || (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) == null || (roomList = xTabRoomCacheService.getRoomList()) == null) {
                return;
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) roomList, (Function1) new ALambdaS893S0100000_9(event, 1036));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        int iLIZ;
        InterfaceC2267101Dhh xTabRoomCacheService;
        String str;
        super.onCreate(bundle);
        HashMap<String, String> extra = this.a.getFeedParamP().getExtra();
        if (extra != null && (str = extra.get("feed_params_tab_label")) != null) {
            this.k = str;
        }
        Lazy lazy = LiveTabPreviewRoomListMemorySetting.LIZIZ;
        if (((C928360a9n) lazy.getValue()).LIZIZ()) {
            iLIZ = ((C928360a9n) lazy.getValue()).LIZ();
        } else {
            iLIZ = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate tabLabel:");
        sb.append(this.k);
        sb.append(", serverCacheCount:");
        sb.append(iLIZ);
        C932530aGW.LJ("LiveHomeTabComponent", StringBuilderCache.release(sb));
        if (XTabRoomCacheService.LJIILLIIL(this.k)) {
            XTabRoomCacheService xTabRoomCacheService2 = XTabRoomCacheService.INSTANCE;
            String str2 = this.k;
            xTabRoomCacheService2.getClass();
            InterfaceC279550Aqk interfaceC279550AqkLJIILL = XTabRoomCacheService.LJIILL(str2);
            interfaceC279550AqkLJIILL.LJII(this.l);
            interfaceC279550AqkLJIILL.LIZJ(iLIZ);
        } else if (TabLiveDataLiveInitUnbindOpt.LIZ()) {
            XTabRoomCacheService.INSTANCE.LJII(this.l);
        } else {
            ILiveService serviceWithoutInit = Live.getServiceWithoutInit();
            if (serviceWithoutInit != null && (xTabRoomCacheService = serviceWithoutInit.getXTabRoomCacheService()) != null) {
                xTabRoomCacheService.LJII(this.l);
                xTabRoomCacheService.LIZJ(iLIZ);
            }
        }
        EventBusWrapper.register(this);
    }
}
