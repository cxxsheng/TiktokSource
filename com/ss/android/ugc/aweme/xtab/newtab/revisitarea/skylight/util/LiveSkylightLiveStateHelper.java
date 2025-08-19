package com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util;

import X.C0AGR;
import X.C513410Jy4;
import X.C931600aF1;
import X.C931940aFZ;
import X.C931950aFa;
import X.C932530aGW;
import X.InterfaceC931920aFX;
import X.RunnableC931960aFb;
import android.os.SystemClock;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livehostapi.business.IHostCheckLive;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.xtab.newtab.experiments.LiveTabSkyLightCheckStateConfig;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.model.LiveSkyLightBizType;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveSkylightLiveStateHelper;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class LiveSkylightLiveStateHelper {
    public final InterfaceC931920aFX LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final long LJ;
    public RecyclerView LJFF;
    public final Lazy LJI;
    public final List<C931600aF1> LJII;
    public final List<Room> LJIIIIZZ;
    public boolean LJIIIZ;
    public Boolean LJIIJ;
    public final List<Long> LJIIJJI;
    public final C931950aFa LJIIL;
    public final RunnableC931960aFb LJIILIIL;

    public final void LIZLLL() {
        if (!this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = false;
        IHostCheckLive iHostCheckLive = (IHostCheckLive) this.LJI.getValue();
        if (iHostCheckLive != null) {
            iHostCheckLive.unRegisterCallback(this.LIZJ);
        }
    }

    public final void LIZIZ() {
        MutableLiveData<Boolean> mutableLiveData;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ = this.LIZ.LIZ();
        if (liveTabFeedCommonViewModelLIZ != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null) {
            mutableLiveData.observe(this.LIZ.getLifeCycleOwner(), new C513410Jy4(new ALambdaS906S0100000_22(this, 725)));
        }
    }

    public final void LIZJ() {
        if (this.LJIIIZ) {
            C932530aGW.LIZIZ(this.LIZIZ, "hasRegistered, not restart probe");
            return;
        }
        if (((ArrayList) this.LJIIIIZZ).isEmpty()) {
            C932530aGW.LIZIZ(this.LIZIZ, "probRoomList is null, not start probe");
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        List<Room> list = this.LJIIIIZZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Room room = (Room) it.next();
            C0AGR c0agr = new C0AGR();
            String ownerUserIdString = room.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            c0agr.LIZ(ownerUserIdString);
            c0agr.b = 636L;
            c0agr.c = 1L;
            c0agr.d = room.getCreateTime();
            c0agr.e = System.currentTimeMillis();
            c0agr.f = room.getRoomId();
            arrayList.add(c0agr);
        }
        SubscribeRequest subscribeRequest = new SubscribeRequest();
        subscribeRequest.a = arrayList;
        IHostCheckLive iHostCheckLive = (IHostCheckLive) this.LJI.getValue();
        if (iHostCheckLive != null) {
            iHostCheckLive.LJIILL(this.LIZJ, subscribeRequest, "force-http");
        }
        IHostCheckLive iHostCheckLive2 = (IHostCheckLive) this.LJI.getValue();
        if (iHostCheckLive2 != null) {
            iHostCheckLive2.registerCallback(this.LIZJ, this.LJIIL);
        }
        String str = this.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start probe success, spend time: ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append(" ms");
        C932530aGW.LIZIZ(str, StringBuilderCache.release(sb));
        this.LJIIIZ = true;
    }

    public final void LJ() {
        RecyclerView.LayoutManager layoutManager;
        LinearLayoutManager linearLayoutManager;
        int iFindFirstVisibleItemPosition;
        Room room;
        LinearLayoutManager linearLayoutManager2;
        RecyclerView recyclerView = this.LJFF;
        RecyclerView.LayoutManager layoutManager2 = null;
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        int iFindLastVisibleItemPosition = -1;
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = -1;
        }
        RecyclerView recyclerView2 = this.LJFF;
        if (recyclerView2 != null) {
            layoutManager2 = recyclerView2.getLayoutManager();
        }
        if ((layoutManager2 instanceof LinearLayoutManager) && (linearLayoutManager2 = (LinearLayoutManager) layoutManager2) != null) {
            iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
        }
        if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= 0) {
            int i = (((this.LIZLLL - iFindLastVisibleItemPosition) + iFindFirstVisibleItemPosition) - 1) / 2;
            int iMax = Math.max(0, iFindFirstVisibleItemPosition - i);
            int iMin = Math.min(((ArrayList) this.LJII).size() - 1, iFindLastVisibleItemPosition + i);
            ((ArrayList) this.LJIIIIZZ).clear();
            List listSubList = ((ArrayList) this.LJII).subList(iMax, iMin + 1);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listSubList) {
                if (((C931600aF1) obj).LIZJ == LiveSkyLightBizType.LIVING) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                FeedItem feedItem = ((C931600aF1) it.next()).LIZ;
                if (feedItem != null && (room = feedItem.getRoom()) != null) {
                    arrayList2.add(room);
                }
            }
            ((ArrayList) this.LJIIIIZZ).addAll(arrayList2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0aFa] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0aFb] */
    public LiveSkylightLiveStateHelper(InterfaceC931920aFX liveTabContext) {
        Intrinsics.checkNotNullParameter(liveTabContext, "liveTabContext");
        this.LIZ = liveTabContext;
        this.LIZIZ = "LiveSkylightLiveStateHelper";
        this.LIZJ = "live_tab_often_watch_skylight";
        Lazy lazy = LiveTabSkyLightCheckStateConfig.LIZIZ;
        this.LIZLLL = ((C931940aFZ) lazy.getValue()).LIZIZ();
        this.LJ = ((C931940aFZ) lazy.getValue()).LIZ();
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1030));
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ICheckLiveCallBack() { // from class: X.0aFa
            @Override // com.bytedance.android.livehostapi.business.ICheckLiveCallBack
            public final void LIZ(int i, LiveStatusPushEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event.b == ICheckLiveStateService.LiveState.FINISH.getValue()) {
                    ((ArrayList) this.LIZ.LJIIJJI).add(Long.valueOf(event.a));
                    MainThreadPostUtils.LIZLLL(this.LIZ.LJIILIIL);
                    LiveSkylightLiveStateHelper liveSkylightLiveStateHelper = this.LIZ;
                    MainThreadPostUtils.LIZJ(liveSkylightLiveStateHelper.LJIILIIL, liveSkylightLiveStateHelper.LJ);
                }
            }
        };
        this.LJIILIIL = new Runnable() { // from class: X.0aFb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C933440aHz c933440aHzLIZJ = this.a.LIZ.LIZJ();
                if (c933440aHzLIZJ != null) {
                    List roomIds = CollectionsKt___CollectionsKt.toMutableList((Collection) this.a.LJIIJJI);
                    Intrinsics.checkNotNullParameter(roomIds, "roomIds");
                    c933440aHzLIZJ.wM(new C933380aHt(roomIds));
                }
                ((ArrayList) this.a.LJIIJJI).clear();
            }
        };
    }

    public final void LIZ(List<? extends C931600aF1> itemList, boolean z) {
        Room room;
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        ArrayList arrayList = (ArrayList) itemList;
        if (arrayList.isEmpty()) {
            LIZLLL();
            ((ArrayList) this.LJII).clear();
            ((ArrayList) this.LJIIIIZZ).clear();
            return;
        }
        ((ArrayList) this.LJII).clear();
        ((ArrayList) this.LJII).addAll(arrayList);
        ((ArrayList) this.LJIIIIZZ).clear();
        if (z) {
            List<Room> list = this.LJIIIIZZ;
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((C931600aF1) next).LIZJ == LiveSkyLightBizType.LIVING) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                FeedItem feedItem = ((C931600aF1) it2.next()).LIZ;
                if (feedItem != null && (room = feedItem.getRoom()) != null) {
                    arrayList3.add(room);
                }
            }
            ((ArrayList) list).addAll(CollectionsKt___CollectionsKt.take(arrayList3, this.LIZLLL));
        } else {
            RecyclerView recyclerView = this.LJFF;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0aFY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ();
                    }
                });
            }
        }
        RecyclerView recyclerView2 = this.LJFF;
        if (recyclerView2 != null) {
            TimonTransmit.android_view_View_post(recyclerView2, new Runnable() { // from class: X.0aFH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MutableLiveData<Boolean> mutableLiveData;
                    LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ = this.a.LIZ.LIZ();
                    if (liveTabFeedCommonViewModelLIZ != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)) {
                        this.a.LIZLLL();
                        this.a.LIZJ();
                        C932530aGW.LIZIZ(this.a.LIZIZ, "start probe on DataChange");
                    }
                }
            });
        }
    }
}
