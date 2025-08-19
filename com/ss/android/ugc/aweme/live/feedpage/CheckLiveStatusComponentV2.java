package com.ss.android.ugc.aweme.live.feedpage;

import X.C03AO;
import X.C1690660tzJ;
import X.C274730Aiy;
import X.C938430aQ2;
import X.C938450aQ4;
import X.C938520aQB;
import X.InterfaceC1659530tB6;
import X.InterfaceC2257751DIk;
import X.InterfaceC938700aQT;
import X.InterfaceC938730aQW;
import Y.ACallableS117S0200000_22;
import Y.ACallableS13S1100000_22;
import android.os.Bundle;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusByteLinkOpt;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;
import com.ss.android.ugc.aweme.experiment.LiveMultiDeviceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponentV2;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$dealWithMultiDevice$1;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper$reportMessage$1;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class CheckLiveStatusComponentV2 extends AbsFeedComponent {
    public final C938430aQ2 A;
    public final C274730Aiy B;
    public final String j;
    public final String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f11027m;
    public boolean n;
    public boolean o;
    public String p;
    public final String q;
    public final HashSet<String> r;
    public final CopyOnWriteArrayList<Aweme> s;

    /* renamed from: t, reason: collision with root package name */
    public TenantPublishers f11028t;
    public final LiveFeedHelper u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final C938520aQB z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "CheckLiveStatusComponentV2";
    }

    public final LiveTabHotUpdateHelper LJJZ() {
        return (LiveTabHotUpdateHelper) this.v.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        LiveTabHotUpdateHelper liveTabHotUpdateHelperLJJZ = LJJZ();
        if (liveTabHotUpdateHelperLJJZ != null) {
            TransmitHandler transmitHandler = liveTabHotUpdateHelperLJJZ.LJII;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, liveTabHotUpdateHelperLJJZ.LJIIJ);
            }
            TransmitHandler transmitHandler2 = liveTabHotUpdateHelperLJJZ.LJII;
            if (transmitHandler2 != null) {
                QmiHandler.removeCallbacks2(transmitHandler2, liveTabHotUpdateHelperLJJZ.LJIIJJI);
            }
            liveTabHotUpdateHelperLJJZ.LJII = null;
        }
        LiveFeedHelper liveFeedHelper = this.u;
        String scene = getEventType();
        liveFeedHelper.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        liveFeedHelper.LJI().LJJII(scene);
        Disposable disposable = liveFeedHelper.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
        if (CheckLiveStatusOpt.LIZIZ().LIZIZ()) {
            LiveFeedHelper liveFeedHelper2 = this.u;
            String scene2 = getEventType();
            liveFeedHelper2.getClass();
            Intrinsics.checkNotNullParameter(scene2, "scene");
            liveFeedHelper2.LJI().LLIIIL(scene2);
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        if (i == 0) {
            this.l = false;
            this.f11027m = -1;
        }
    }

    @Subscribe
    public final void onLiveRefreshEvent(C03AO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            Task.callInBackground(new ACallableS117S0200000_22(this, event, 10));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LiveTabHotUpdateHelper liveTabHotUpdateHelperLJJZ = LJJZ();
        if (liveTabHotUpdateHelperLJJZ != null) {
            TransmitHandler transmitHandler = liveTabHotUpdateHelperLJJZ.LJII;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, liveTabHotUpdateHelperLJJZ.LJIIJ);
            }
            TransmitHandler transmitHandler2 = liveTabHotUpdateHelperLJJZ.LJII;
            if (transmitHandler2 != null) {
                QmiHandler.removeCallbacks2(transmitHandler2, liveTabHotUpdateHelperLJJZ.LJIIJJI);
            }
            liveTabHotUpdateHelperLJJZ.LIZLLL = System.currentTimeMillis() - liveTabHotUpdateHelperLJJZ.LIZJ;
            liveTabHotUpdateHelperLJJZ.LJFF = System.currentTimeMillis() - liveTabHotUpdateHelperLJJZ.LJI;
        }
        this.o = true;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.size() == 1) {
            return;
        }
        this.s.clear();
        this.s.addAll(list);
        this.p = getEventType();
        Task.callInBackground(new ACallableS13S1100000_22(this, "feed_refresh", 3));
    }

    @Subscribe
    public final void onSkyLightStateEvent(C938450aQ4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(getEventType(), "homepage_follow")) {
            this.f11028t = event.LIZIZ;
            Task.callInBackground(new ACallableS13S1100000_22(this, "sky_light_event", 3));
        }
    }

    public final void LJL(String str) {
        this.s.clear();
        int iMax = Math.max(0, LJJLIL() - ((Number) this.x.getValue()).intValue());
        int iMin = Math.min(this.a.feedDataContext().getItemCount(), LJJLIL() + ((Number) this.y.getValue()).intValue());
        if (iMax < iMin) {
            this.s.addAll(this.a.feedDataContext().v3().subList(iMax, iMin));
            Task.callInBackground(new ACallableS13S1100000_22(this, str, 3));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0aQB] */
    /* JADX WARN: Type inference failed for: r0v23, types: [X.0aQ2] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0Aiy] */
    public CheckLiveStatusComponentV2(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "CheckLiveStatusComponentV2";
        this.k = "1_精选";
        this.f11027m = -1;
        this.p = getEventType();
        this.q = getEventType();
        HashSet<String> hashSet = new HashSet<>();
        this.r = hashSet;
        this.s = new CopyOnWriteArrayList<>();
        this.u = new LiveFeedHelper(feedContext, getEventType(), hashSet);
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(this, feedContext, 184));
        this.w = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(921));
        this.x = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(923));
        this.y = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(922));
        this.z = new InterfaceC938700aQT() { // from class: X.0aQB
            @Override // X.InterfaceC938700aQT
            public final void LIZ(C0AG6 message) {
                long jLongValue;
                String str;
                String str2;
                JSONObject jSONObjectOrNull;
                User author;
                IRoom room;
                Room room2;
                User author2;
                long jLongValue2;
                long jLongValue3;
                Long longOrNull;
                long jLongValue4;
                String ownerUserIdString;
                String ownerUserIdString2;
                IRoom room3;
                Intrinsics.checkNotNullParameter(message, "message");
                String str3 = this.LIZ.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveMsg: anchorUid = ");
                sb.append(message.a);
                sb.append(", roomId = ");
                sb.append(message.b);
                sb.append(", status = ");
                sb.append(message.c);
                sb.append(", notifyType = ");
                sb.append(message.d);
                ALog.i(str3, StringBuilderCache.release(sb));
                Iterator<Aweme> it = this.LIZ.s.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Aweme next = it.next();
                    UserIdCompat.Companion companion = UserIdCompat.Companion;
                    if (!companion.compareEqual(message.a, next.getAuthorUid())) {
                        Long l = message.a;
                        User author3 = next.getAuthor();
                        if (author3 != null && (room3 = author3.getRoom()) != null) {
                            ownerUserIdString = room3.getOwnerUserIdString();
                        } else {
                            ownerUserIdString = null;
                        }
                        if (!companion.compareEqual(l, ownerUserIdString)) {
                            Long l2 = message.a;
                            IRoom liveRoom = next.getLiveRoom();
                            if (liveRoom != null) {
                                ownerUserIdString2 = liveRoom.getOwnerUserIdString();
                            } else {
                                ownerUserIdString2 = null;
                            }
                            if (companion.compareEqual(l2, ownerUserIdString2)) {
                            }
                        }
                    }
                    LiveFeedHelper liveFeedHelper = this.LIZ.u;
                    Intrinsics.checkNotNull(next);
                    liveFeedHelper.getClass();
                    Integer num = message.c;
                    int value = ICheckLiveStateService.DistributionStatus.LIVING_OFF.getValue();
                    String str4 = "live_cell";
                    if (num != null && num.intValue() == value) {
                        if (next.isLive()) {
                            Integer num2 = message.d;
                            int value2 = ICheckLiveStateService.NotifyType.PUSH.getValue();
                            if (num2 != null && num2.intValue() == value2) {
                                liveFeedHelper.LIZLLL(message, next);
                            } else {
                                int value3 = ICheckLiveStateService.NotifyType.FETCH.getValue();
                                if (num2 != null && num2.intValue() == value3) {
                                    liveFeedHelper.LIZIZ(next, new ALambdaS245S0300000_22(liveFeedHelper, message, next, 37), AFLambdaS377S0000000_19.get$arr$(393));
                                }
                            }
                        } else {
                            Integer num3 = message.d;
                            int value4 = ICheckLiveStateService.NotifyType.PUSH.getValue();
                            if (num3 != null && num3.intValue() == value4) {
                                liveFeedHelper.LJ(next);
                            } else {
                                int value5 = ICheckLiveStateService.NotifyType.FETCH.getValue();
                                if (num3 != null && num3.intValue() == value5) {
                                    liveFeedHelper.LIZIZ(next, new ALambdaS495S0200000_22(liveFeedHelper, next, 110), AFLambdaS377S0000000_19.get$arr$(394));
                                }
                            }
                            str4 = "video_head";
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LiveFeedHelper$reportMessage$1(message, liveFeedHelper, str4, null), 3, null);
                        ALog.i("LiveFeedHelper", "dealWithLivingOff: anchorUid = " + message.a + ", roomId = " + message.b + ", status = " + message.c + ", notifyType = " + message.d);
                    } else {
                        int value6 = ICheckLiveStateService.DistributionStatus.LIVING_ON.getValue();
                        if (num == null || num.intValue() != value6) {
                            int value7 = ICheckLiveStateService.DistributionStatus.LINK_MIC.getValue();
                            if (num == null || num.intValue() != value7) {
                                int value8 = ICheckLiveStateService.DistributionStatus.UNION_LIVE.getValue();
                                if (num == null || num.intValue() != value8) {
                                    int value9 = ICheckLiveStateService.DistributionStatus.TOGETHER_LIVE.getValue();
                                    if (num == null || num.intValue() != value9) {
                                        int value10 = ICheckLiveStateService.DistributionStatus.MULTI_DEVICE.getValue();
                                        if (num != null && num.intValue() == value10) {
                                            int iLIZ = ((C938420aQ1) LiveMultiDeviceExperiment.LIZIZ.getValue()).LIZ();
                                            if (iLIZ != 1) {
                                                if (iLIZ == 2) {
                                                    if (liveFeedHelper.LIZ.feedDataContext().getAwemePosition(next.getAid()) > liveFeedHelper.LIZ.feedDataContext().getCurrentPosition()) {
                                                        liveFeedHelper.LJIILIIL(next, "boost");
                                                    }
                                                }
                                            } else {
                                                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LiveFeedHelper$dealWithMultiDevice$1(message, null), 3, null);
                                            }
                                        } else {
                                            int value11 = ICheckLiveStateService.DistributionStatus.ECOM_CART.getValue();
                                            if (num != null && num.intValue() == value11) {
                                                Map<String, String> map = message.g;
                                                if (map != null && (str2 = map.get("ecom_data")) != null && (jSONObjectOrNull = AnchorV3ParamKt.toJSONObjectOrNull(str2)) != null && Intrinsics.areEqual(jSONObjectOrNull.optString("show_cart"), "true") && Intrinsics.areEqual(next, liveFeedHelper.LIZ.feedDataContext().getCurrentItem())) {
                                                    if (!C21618419cJ.LIZ(next, liveFeedHelper.LIZ.getFeedParamP()) || (author = C21618419cJ.LJII(next, liveFeedHelper.LIZ.getFeedParamP())) == null) {
                                                        author = next.getAuthor();
                                                        if (author != null) {
                                                            if (!author.isLive() || CommonAdDataBaseUtils.LJJLL(next)) {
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
                                                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv235", "dealWithEcomCart", "java/lang/Exception", ProfileManager.VERSION);
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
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
                                            } else {
                                                int value12 = ICheckLiveStateService.DistributionStatus.EXTEND_AREA_UPDATE.getValue();
                                                if (num != null && num.intValue() == value12) {
                                                    Integer num4 = message.d;
                                                    int value13 = ICheckLiveStateService.NotifyType.PUSH.getValue();
                                                    if (num4 != null && num4.intValue() == value13) {
                                                        Long l3 = message.b;
                                                        if (l3 != null) {
                                                            jLongValue = l3.longValue();
                                                        } else {
                                                            jLongValue = 0;
                                                        }
                                                        Map<String, String> map2 = message.g;
                                                        if (map2 == null || (str = map2.get("extend_area")) == null) {
                                                            str = "";
                                                        }
                                                        EventBusWrapper.post(new C938600aQJ(jLongValue, str, false));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        if (next.isLive()) {
                            int currentPosition = liveFeedHelper.LIZ.feedDataContext().getCurrentPosition();
                            int awemePosition = liveFeedHelper.LIZ.feedDataContext().getAwemePosition(next.getAid());
                            if (awemePosition != currentPosition && awemePosition != -1 && next.getAid() != null && message.b != null) {
                                ICheckLiveStateService iCheckLiveStateServiceLJI = liveFeedHelper.LJI();
                                String str5 = liveFeedHelper.LIZIZ;
                                Long l4 = message.b;
                                Intrinsics.checkNotNull(l4);
                                long jLongValue5 = l4.longValue();
                                String aid = next.getAid();
                                Intrinsics.checkNotNull(aid);
                                iCheckLiveStateServiceLJI.Z(jLongValue5, str5, aid);
                            }
                        } else {
                            Integer num5 = message.d;
                            int value14 = ICheckLiveStateService.NotifyType.PUSH.getValue();
                            if (num5 != null && num5.intValue() == value14) {
                                User author4 = next.getAuthor();
                                if (author4 != null) {
                                    if (CheckLiveStatusOpt.LIZIZ().LJIIZILJ()) {
                                        author4.liveStatus = 1L;
                                        Long l5 = message.b;
                                        if (l5 != null) {
                                            jLongValue4 = l5.longValue();
                                        } else {
                                            jLongValue4 = 0;
                                        }
                                        author4.roomId = jLongValue4;
                                    }
                                    UserLiveStatus userLiveStatus = new UserLiveStatus();
                                    String uid = author4.getUid();
                                    if (uid != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
                                        jLongValue2 = longOrNull.longValue();
                                    } else {
                                        jLongValue2 = 0;
                                    }
                                    userLiveStatus.LJFF(jLongValue2);
                                    Long l6 = message.b;
                                    if (l6 != null) {
                                        jLongValue3 = l6.longValue();
                                    } else {
                                        jLongValue3 = 0;
                                    }
                                    userLiveStatus.setRoomId(jLongValue3);
                                    userLiveStatus.setLiveStatus(1);
                                    liveFeedHelper.LJI().LJJIJIL(userLiveStatus, author4);
                                    LiveFeedHelper.LJIIL(author4);
                                    str4 = "video_head";
                                }
                            } else {
                                int value15 = ICheckLiveStateService.NotifyType.FETCH.getValue();
                                if (num5 != null && num5.intValue() == value15 && (author2 = next.getAuthor()) != null) {
                                    liveFeedHelper.LIZIZ(next, new ALambdaS495S0200000_22(author2, liveFeedHelper, 111), new ALambdaS903S0100000_19(author2, 508));
                                }
                                str4 = "video_head";
                            }
                        }
                        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new LiveFeedHelper$reportMessage$1(message, liveFeedHelper, str4, null), 3, null);
                        ALog.i("LiveFeedHelper", "dealWithLivingOn: anchorUid = " + message.a + ", roomId = " + message.b + ", status = " + message.c + ", notifyType = " + message.d);
                    }
                }
            }
        };
        this.A = new InterfaceC938730aQW() { // from class: X.0aQ2
            @Override // X.InterfaceC938730aQW
            public final void LIZ(String triggerReason, int i, String awemeId, FeedItemList feedItemList) {
                Intrinsics.checkNotNullParameter(triggerReason, "triggerReason");
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                this.LIZ.u.LJIILLIIL(triggerReason, i, awemeId, feedItemList);
                CheckLiveStatusComponentV2 checkLiveStatusComponentV2 = this.LIZ;
                checkLiveStatusComponentV2.getClass();
                if (CheckLiveStatusByteLinkOpt.LIZ().LJIIIIZZ()) {
                    checkLiveStatusComponentV2.getEventType();
                    checkLiveStatusComponentV2.LJL("hot_update");
                }
            }
        };
        this.B = new InterfaceC2257751DIk() { // from class: X.0Aiy
            @Override // X.InterfaceC2257751DIk
            public final void LIZ() {
                String str = this.LIZ.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterFailure: ");
                sb.append("ws timeout");
                ALog.i(str, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC2257751DIk
            public final void LIZIZ(boolean z) {
                String str = this.LIZ.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRegisterSuccess: ");
                sb.append(z);
                ALog.i(str, StringBuilderCache.release(sb));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LiveTabHotUpdateHelper liveTabHotUpdateHelperLJJZ = LJJZ();
        if (liveTabHotUpdateHelperLJJZ != null) {
            if (liveTabHotUpdateHelperLJJZ.LIZJ == 0) {
                liveTabHotUpdateHelperLJJZ.LIZJ = System.currentTimeMillis();
                liveTabHotUpdateHelperLJJZ.LIZLLL = 0L;
            } else {
                liveTabHotUpdateHelperLJJZ.LIZLLL = System.currentTimeMillis() - liveTabHotUpdateHelperLJJZ.LIZJ;
            }
            if (liveTabHotUpdateHelperLJJZ.LJI == 0) {
                liveTabHotUpdateHelperLJJZ.LJI = System.currentTimeMillis();
            } else {
                liveTabHotUpdateHelperLJJZ.LJFF = System.currentTimeMillis() - liveTabHotUpdateHelperLJJZ.LJI;
            }
            if (liveTabHotUpdateHelperLJJZ.LIZLLL < liveTabHotUpdateHelperLJJZ.LIZIZ() * liveTabHotUpdateHelperLJJZ.LJ && liveTabHotUpdateHelperLJJZ.LJFF < liveTabHotUpdateHelperLJJZ.LIZIZ() * liveTabHotUpdateHelperLJJZ.LJ) {
                liveTabHotUpdateHelperLJJZ.LIZJ();
                liveTabHotUpdateHelperLJJZ.LIZ();
            } else if (liveTabHotUpdateHelperLJJZ.LIZLLL >= liveTabHotUpdateHelperLJJZ.LIZIZ() * liveTabHotUpdateHelperLJJZ.LJ) {
                liveTabHotUpdateHelperLJJZ.LIZLLL();
            } else {
                liveTabHotUpdateHelperLJJZ.LIZLLL();
            }
        }
        if (this.o) {
            this.p = this.u.LJI().getScene();
            LJL("page_switch");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageSelected(int r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.live.feedpage.LiveTabHotUpdateHelper r2 = r4.LJJZ()
            if (r2 == 0) goto L13
            long r0 = java.lang.System.currentTimeMillis()
            r2.LIZJ = r0
            r0 = 0
            r2.LIZLLL = r0
            r2.LIZJ()
        L13:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r4.s
            boolean r0 = com.bytedance.common.utility.Lists.isEmpty(r0)
            if (r0 != 0) goto Lba
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            if (r0 == 0) goto Lba
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r4.s
            int r1 = r0.size()
            kotlin.Lazy r0 = r4.w
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r2 = 1
            if (r1 <= r0) goto Le2
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r4.s
            kotlin.Lazy r0 = r4.w
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 - r2
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
        L51:
            int r0 = r4.f11027m
            if (r0 != 0) goto Ldf
            if (r1 == 0) goto Ldf
            r3 = 1
        L58:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r4.s
            int r1 = r0.size()
            kotlin.Lazy r0 = r4.w
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r1 = r1 - r0
            if (r1 <= 0) goto Lbb
            int r0 = r4.f11027m
            if (r0 != r2) goto Ldd
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r4.s
            java.lang.Object r1 = r0.get(r1)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ldd
        L81:
            r0 = 1
        L82:
            if (r3 != 0) goto L86
            if (r0 == 0) goto L8e
        L86:
            r4.getEventType()
            java.lang.String r0 = "page_window_slide"
            r4.LJL(r0)
        L8e:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            if (r0 == 0) goto Lba
            boolean r0 = r0.isLive()
            if (r0 != r2) goto Lba
            java.lang.String r1 = r4.getEventType()
            java.lang.String r0 = "homepage_hot"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto Lba
            java.util.HashSet<java.lang.String> r1 = r4.r
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getAid()
            if (r0 != 0) goto Lb7
            java.lang.String r0 = ""
        Lb7:
            r1.add(r0)
        Lba:
            return
        Lbb:
            int r0 = r4.f11027m
            if (r0 != r2) goto Ldd
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r4.s
            int r0 = r1.size()
            int r0 = r0 - r2
            java.lang.Object r1 = r1.get(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getCurrentAweme()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Ldd
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r4.s
            int r0 = r0.size()
            if (r0 == r2) goto Ldd
            goto L81
        Ldd:
            r0 = 0
            goto L82
        Ldf:
            r3 = 0
            goto L58
        Le2:
            r1 = 0
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponentV2.onPageSelected(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        LiveTabHotUpdateHelper liveTabHotUpdateHelperLJJZ = LJJZ();
        if (liveTabHotUpdateHelperLJJZ != null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LiveTabHotUpdateHelper_onViewCreated_handler");
            liveTabHotUpdateHelperLJJZ.LJII = transmitHandler;
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJJLIIIJJI(List<? extends Aweme> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        LiveTabHotUpdateHelper liveTabHotUpdateHelperLJJZ = LJJZ();
        if (liveTabHotUpdateHelperLJJZ != null) {
            liveTabHotUpdateHelperLJJZ.LJI = System.currentTimeMillis();
            liveTabHotUpdateHelperLJJZ.LJFF = 0L;
            liveTabHotUpdateHelperLJJZ.LIZ();
        }
        getEventType();
        LJL("load_more");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrolled(int i, float f, int i2) {
        if (i == LJJLIL()) {
            if (!this.l) {
                this.f11027m = 1;
                this.l = true;
                return;
            }
            return;
        }
        if (this.l) {
            return;
        }
        this.f11027m = 0;
        this.l = true;
    }
}
