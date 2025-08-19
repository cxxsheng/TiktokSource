package com.ss.android.ugc.aweme.live.feedpage;

import X.C03AO;
import X.C0AGR;
import X.C1690660tzJ;
import X.C924940a4H;
import X.C938400aPz;
import X.C938450aQ4;
import X.C938530aQC;
import X.InterfaceC1659530tB6;
import X.InterfaceC938730aQW;
import X.RunnableC938380aPx;
import Y.ACallableS117S0200000_22;
import Y.ACallableS409S0100000_22;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livehostapi.business.ICheckLiveCallBack;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponent;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CheckLiveStatusComponent extends AbsFeedComponent {
    public final int j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11025m;
    public boolean n;
    public int o;
    public final CopyOnWriteArrayList<Aweme> p;
    public final HashSet<String> q;
    public final TransmitHandler r;
    public final LiveFeedHelper s;

    /* renamed from: t, reason: collision with root package name */
    public SubscribeRequest f11026t;
    public boolean u;
    public List<Long> v;
    public final RunnableC938380aPx w;
    public final C938530aQC x;
    public final C938400aPz y;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CheckLiveStatusComponent";
    }

    public final void LJL() {
        QmiHandler.removeCallbacks2(this.r, this.w);
        this.r.postDelayed(this.w, CheckLiveStatusOpt.LIZIZ().LJI() * 1000);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        QmiHandler.removeCallbacks2(this.r, this.w);
        LiveFeedHelper liveFeedHelper = this.s;
        String sceneType = getEventType();
        liveFeedHelper.getClass();
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        liveFeedHelper.LJI().unRegisterCallback(sceneType);
        if (CheckLiveStatusOpt.LIZIZ().LIZIZ()) {
            LiveFeedHelper liveFeedHelper2 = this.s;
            String scene = getEventType();
            liveFeedHelper2.getClass();
            Intrinsics.checkNotNullParameter(scene, "scene");
            liveFeedHelper2.LJI().LLIIIL(scene);
        }
        EventBusWrapper.unregister(this);
    }

    public final SubscribeRequest LJJZ() {
        String ownerUserIdString;
        SubscribeRequest subscribeRequest = new SubscribeRequest();
        ArrayList arrayList = new ArrayList();
        Iterator<Aweme> it = this.p.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            Aweme next = it.next();
            User author = next.getAuthor();
            long j = 1;
            String str = "0";
            long roomId = 0;
            if (author != null) {
                C0AGR c0agr = new C0AGR();
                String uid = author.getUid();
                if (uid != null) {
                    str = uid;
                }
                c0agr.LIZ(str);
                C924940a4H c924940a4H = C924940a4H.LIZ;
                String eventType = getEventType();
                c924940a4H.getClass();
                c0agr.b = C924940a4H.LIZ(next, eventType);
                if (!next.isLive() && !author.isLive()) {
                    j = 0;
                }
                c0agr.c = j;
                c0agr.d = next.getLocalCreateTime();
                c0agr.e = System.currentTimeMillis();
                if (next.isLive()) {
                    IRoom liveRoom = next.getLiveRoom();
                    if (liveRoom != null) {
                        roomId = liveRoom.getRoomId();
                    }
                } else if (author.isLive()) {
                    roomId = author.roomId;
                }
                c0agr.f = roomId;
                arrayList.add(c0agr);
            } else if (next.isLive()) {
                C0AGR c0agr2 = new C0AGR();
                IRoom liveRoom2 = next.getLiveRoom();
                if (liveRoom2 != null && (ownerUserIdString = liveRoom2.getOwnerUserIdString()) != null) {
                    str = ownerUserIdString;
                }
                c0agr2.LIZ(str);
                C924940a4H c924940a4H2 = C924940a4H.LIZ;
                String eventType2 = getEventType();
                c924940a4H2.getClass();
                c0agr2.b = C924940a4H.LIZ(next, eventType2);
                c0agr2.c = 1L;
                c0agr2.d = next.getLocalCreateTime();
                c0agr2.e = System.currentTimeMillis();
                IRoom liveRoom3 = next.getLiveRoom();
                if (liveRoom3 != null) {
                    roomId = liveRoom3.getRoomId();
                }
                c0agr2.f = roomId;
                arrayList.add(c0agr2);
            }
        }
        subscribeRequest.a = arrayList;
        return subscribeRequest;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        this.f11025m = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        if (this.f11025m) {
            LJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (i == 0) {
            this.n = false;
            this.o = -1;
        }
    }

    @Subscribe
    public final void onLiveRefreshEvent(C03AO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            Task.callInBackground(new ACallableS117S0200000_22(this, event, 9));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() == 1) {
            return;
        }
        this.p.clear();
        this.p.addAll(list);
        LJL();
    }

    @Subscribe
    public final void onSkyLightStateEvent(C938450aQ4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(getEventType(), "homepage_follow")) {
            this.f11026t = event.LIZ;
            LJL();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0aPx] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0aQC] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0aPz] */
    public CheckLiveStatusComponent(final InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = CheckLiveStatusOpt.LIZIZ().LJIIJJI();
        this.k = CheckLiveStatusOpt.LIZIZ().LJIILIIL();
        this.l = CheckLiveStatusOpt.LIZIZ().LJIIL();
        this.o = -1;
        this.p = new CopyOnWriteArrayList<>();
        HashSet<String> hashSet = new HashSet<>();
        this.q = hashSet;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CheckLiveStatusComponent_<init>_handler");
        this.r = transmitHandler;
        this.s = new LiveFeedHelper(feedContext, getEventType(), hashSet);
        this.w = new Runnable() { // from class: X.0aPx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CheckLiveStatusComponent checkLiveStatusComponent = this.a;
                if (!Lists.isEmpty(checkLiveStatusComponent.p)) {
                    Task.callInBackground(new ACallableS409S0100000_22(checkLiveStatusComponent, 12));
                }
            }
        };
        this.x = new ICheckLiveCallBack() { // from class: X.0aQC
            @Override // com.bytedance.android.livehostapi.business.ICheckLiveCallBack
            public final void LIZ(int i, LiveStatusPushEvent event) {
                String str;
                JSONObject jSONObjectOrNull;
                User author;
                IRoom room;
                Room room2;
                String str2;
                User author2;
                String str3;
                String ownerUserIdString;
                String ownerUserIdString2;
                IRoom room3;
                Intrinsics.checkNotNullParameter(event, "event");
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("room_id", event.a);
                eventMapBuilderNewBuilder.appendParam("anchor_id", UserIdCompat.Companion.toUserIdCompatibleType(event.LIZ()));
                eventMapBuilderNewBuilder.appendParam("live_status", event.b);
                eventMapBuilderNewBuilder.appendParam("notify_type", event.c);
                eventMapBuilderNewBuilder.appendParam(PushMessageHelper.MESSAGE_TYPE, i);
                eventMapBuilderNewBuilder.appendParam("event_delay_ms", System.currentTimeMillis() - event.event_time_ms);
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.LIZ.getEventType());
                if (event.b == ICheckLiveStateService.LiveState.SERVICE_PUSH.getValue()) {
                    this.LIZ.s.LJIILJJIL(new C03AO("push", null));
                    return;
                }
                if (event.b == ICheckLiveStateService.LiveState.NOTRENDER.getValue()) {
                    Aweme currentAweme = this.LIZ.getCurrentAweme();
                    if (currentAweme == null) {
                        return;
                    }
                    this.LIZ.s.LJFF(event, currentAweme);
                    return;
                }
                Iterator<Aweme> it = this.LIZ.p.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Aweme next = it.next();
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    if (!companion.compareEqual(event.LIZ(), next.getAuthorUid())) {
                        String strLIZ = event.LIZ();
                        User author3 = next.getAuthor();
                        if (author3 != null && (room3 = author3.getRoom()) != null) {
                            ownerUserIdString = room3.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                        if (!companion.compareEqual(strLIZ, ownerUserIdString)) {
                            String strLIZ2 = event.LIZ();
                            IRoom liveRoom = next.getLiveRoom();
                            if (liveRoom != null) {
                                ownerUserIdString2 = liveRoom.getOwnerUserIdString();
                            } else {
                                ownerUserIdString2 = null;
                            }
                            if (companion.compareEqual(strLIZ2, ownerUserIdString2)) {
                            }
                        }
                    }
                    long j = event.b;
                    if (j == ICheckLiveStateService.LiveState.ECOMCART.getValue()) {
                        Map<String, String> map = event.d;
                        if (map != null && (str = map.get("ecom_data")) != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str)) != null) {
                            CheckLiveStatusComponent checkLiveStatusComponent = this.LIZ;
                            InterfaceC1659530tB6 interfaceC1659530tB6 = feedContext;
                            if (Intrinsics.areEqual(jSONObjectOrNull.optString("show_cart"), "true") && Intrinsics.areEqual(next, checkLiveStatusComponent.getCurrentAweme())) {
                                if (C21618419cJ.LIZ(next, interfaceC1659530tB6.getFeedParamP())) {
                                    Intrinsics.checkNotNull(next);
                                    author = C21618419cJ.LJII(next, interfaceC1659530tB6.getFeedParamP());
                                    if (author == null) {
                                        author = next.getAuthor();
                                    } else if (!author.isLive() || CommonAdDataBaseUtils.LJJLL(next)) {
                                        room = author.getRoom();
                                        if (room != null && (room2 = AwemeUtilsKt.toRoom(room)) != null) {
                                            room2.setEcomCartHasShowed(true);
                                        }
                                        if (author.getRoom() != null && author.roomData != null) {
                                            try {
                                                Room room4 = (Room) GsonHelper.get().fromJson(author.roomData, Room.class);
                                                room4.setEcomCartHasShowed(true);
                                                author.setRoomData(GsonHelper.get().toJson(room4));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.CheckLiveStatusComponent$messageCallback$1", "orec1ms", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                    }
                                } else {
                                    author = next.getAuthor();
                                }
                                if (author != null) {
                                    if (!author.isLive()) {
                                    }
                                    room = author.getRoom();
                                    if (room != null) {
                                        room2.setEcomCartHasShowed(true);
                                    }
                                    if (author.getRoom() != null) {
                                    }
                                }
                            }
                        }
                    } else if (j == ICheckLiveStateService.LiveState.FEED_EXTEND.getValue()) {
                        if (event.c == 1) {
                            long j2 = event.a;
                            Map<String, String> map2 = event.d;
                            if (map2 == null || (str2 = map2.get("extend_area")) == null) {
                                str2 = "";
                            }
                            EventBusWrapper.post(new C938600aQJ(j2, str2, false));
                        }
                    } else {
                        if (next.isLive()) {
                            Map<String, String> map3 = event.d;
                            if (map3 != null) {
                                str3 = map3.get("disable_hot_update");
                            } else {
                                str3 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("action", TextUtils.equals(str3, "false") ? 1 : 0);
                            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
                            LiveFeedHelper liveFeedHelper = this.LIZ.s;
                            Intrinsics.checkNotNull(next);
                            liveFeedHelper.LJFF(event, next);
                        } else {
                            eventMapBuilderNewBuilder.appendParam("enter_method", "video_head");
                            LiveFeedHelper liveFeedHelper2 = this.LIZ.s;
                            Intrinsics.checkNotNull(next);
                            liveFeedHelper2.getClass();
                            long j3 = event.b;
                            if (j3 == ICheckLiveStateService.LiveState.FINISH.getValue()) {
                                if (event.c == ICheckLiveStateService.NotifyType.PUSH.getValue()) {
                                    LiveFeedHelper.LJIIIZ(next);
                                    liveFeedHelper2.LJ(next);
                                }
                            } else if (j3 == ICheckLiveStateService.LiveState.START.getValue() && (author2 = next.getAuthor()) != null) {
                                liveFeedHelper2.LIZIZ(next, new ALambdaS495S0200000_22(author2, liveFeedHelper2, 111), new ALambdaS903S0100000_19(author2, 508));
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_serve_status_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponent", "com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponent$messageCallback$1", "onReceiveMsg", "(ILcom/bytedance/android/livesdkapi/depend/message/LiveStatusPushEvent;)V", "0");
                    }
                }
            }
        };
        this.y = new InterfaceC938730aQW() { // from class: X.0aPz
            @Override // X.InterfaceC938730aQW
            public final void LIZ(String triggerReason, int i, String awemeId, FeedItemList feedItemList) {
                Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                this.LIZ.s.LJIILLIIL(triggerReason, i, awemeId, feedItemList);
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r6) {
        /*
            r5 = this;
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.p
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
            if (r0 != 0) goto Lab
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getCurrentAweme()
            if (r0 == 0) goto Lab
            int r0 = r5.o
            r3 = 0
            r2 = 1
            if (r0 != 0) goto Ld2
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.p
            java.lang.Object r1 = r0.get(r3)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getCurrentAweme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ld2
            r4 = 1
        L25:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.p
            int r1 = r0.size()
            int r0 = r5.j
            int r1 = r1 - r0
            if (r1 <= 0) goto Lac
            int r0 = r5.o
            if (r0 != r2) goto Lcf
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.p
            java.lang.Object r1 = r0.get(r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getCurrentAweme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcf
        L44:
            r0 = 1
        L45:
            if (r4 != 0) goto L49
            if (r0 == 0) goto L7f
        L49:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.p
            r0.clear()
            int r0 = r5.k
            int r0 = r6 - r0
            int r4 = java.lang.Math.max(r3, r0)
            X.0tB6 r0 = r5.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            int r1 = r0.getItemCount()
            int r0 = r5.l
            int r6 = r6 + r0
            int r3 = java.lang.Math.min(r1, r6)
            if (r4 >= r3) goto L7f
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r5.p
            X.0tB6 r0 = r5.a
            com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext r0 = r0.feedDataContext()
            java.util.List r0 = r0.v3()
            java.util.List r0 = r0.subList(r4, r3)
            r1.addAll(r0)
            r5.LJL()
        L7f:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getCurrentAweme()
            if (r0 == 0) goto Lab
            boolean r0 = r0.isLive()
            if (r0 != r2) goto Lab
            java.lang.String r1 = r5.getEventType()
            java.lang.String r0 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto Lab
            java.util.HashSet<java.lang.String> r1 = r5.q
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getCurrentAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto La8
            java.lang.String r0 = ""
        La8:
            r1.add(r0)
        Lab:
            return
        Lac:
            int r0 = r5.o
            if (r0 != r2) goto Lcf
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r5.p
            int r0 = r1.size()
            int r0 = r0 - r2
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.getCurrentAweme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcf
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r5.p
            int r0 = r0.size()
            if (r0 == r2) goto Lcf
            goto L44
        Lcf:
            r0 = 0
            goto L45
        Ld2:
            r4 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponent.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.p.clear();
        int iMax = Math.max(0, LJJLIL() - this.k);
        int iMin = Math.min(this.a.feedDataContext().getItemCount(), LJJLIL() + this.l);
        if (iMax < iMin) {
            this.p.addAll(this.a.feedDataContext().v3().subList(iMax, iMin));
            LJL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        if (i == LJJLIL()) {
            if (!this.n) {
                this.o = 1;
                this.n = true;
                return;
            }
            return;
        }
        if (this.n) {
            return;
        }
        this.o = 0;
        this.n = true;
    }
}
