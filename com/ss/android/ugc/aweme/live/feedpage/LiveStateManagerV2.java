package com.ss.android.ugc.aweme.live.feedpage;

import X.AbstractC938810aQe;
import X.C018I;
import X.C0G0D;
import X.C159500cY;
import X.C280530AsK;
import X.C778190UXu;
import X.C918490Zts;
import X.C924940a4H;
import X.C938770aQa;
import X.C938780aQb;
import X.C938790aQc;
import X.InterfaceC787010UnI;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.IRetrofitService;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveHostOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.response.Response;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS144S1100000_19;
import kotlin.jvm.internal.ALambdaS17S1001000_19;
import kotlin.jvm.internal.ALambdaS47S0100100_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class LiveStateManagerV2 implements InterfaceC787010UnI {
    public static final long LJII = LiveHostOuterService.LJ().LJJJJLI();
    public static final C938790aQc LJIIIIZZ = new AbstractC938810aQe<LiveStateManagerV2>() { // from class: X.0aQc
        @Override // X.AbstractC938810aQe
        public final LiveStateManagerV2 LIZ() {
            return new LiveStateManagerV2();
        }
    };
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public final AtomicInteger LIZJ = new AtomicInteger(0);
    public final Map<Integer, Map<Long, UserLiveStatus>> LIZLLL = new HashMap(20);
    public final Map<Integer, Map<Long, Long>> LJ = new HashMap(20);
    public final List<String> LJFF = new ArrayList();
    public final LiveStateApi LJI;

    @Override // X.InterfaceC787010UnI
    public final boolean LIZ() {
        return C018I.LIZ;
    }

    @Override // X.InterfaceC787010UnI
    public final LiveStateApi LJI() {
        LiveStateApi liveStateApi = this.LJI;
        Intrinsics.checkNotNullExpressionValue(liveStateApi, "liveStateApi");
        return liveStateApi;
    }

    public LiveStateManagerV2() {
        IRetrofitService iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin = RetrofitService.createIRetrofitServicebyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(Live.getLiveDomain());
        this.LJI = (LiveStateApi) iRetrofitServiceCreateIRetrofitServicebyMonsterPlugin.createNewRetrofit(StringBuilderCache.release(sb)).create(LiveStateApi.class);
    }

    @Override // X.InterfaceC787010UnI
    public final void LIZJ(List<? extends Aweme> list) {
        LJIILIIL("homepage_hot", list);
    }

    public final void LJIILL(List<? extends Aweme> list) {
        LJIILIIL("homepage_fresh", list);
    }

    public final void LJIILLIIL(List<String> requestRoomId) {
        Intrinsics.checkNotNullParameter(requestRoomId, "requestRoomId");
        List<String> list = this.LJFF;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        List<String> list2 = this.LJFF;
        if (list2 != null) {
            ((ArrayList) list2).addAll(requestRoomId);
        }
    }

    public final void LJIILJJIL(List<? extends FollowFeed> list) {
        IRoom room;
        Room room2;
        if (list != null && !list.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (FollowFeed followFeed : list) {
                int liveStatus = 0;
                if (followFeed != null) {
                    if (followFeed.getFeedType() == 65298) {
                        RoomFeedCellStruct roomStruct = followFeed.getRoomStruct();
                        if (roomStruct != null && (room = roomStruct.getRoom()) != null && (room2 = AwemeUtilsKt.toRoom(room)) != null && C280530AsK.LIZIZ(room2.getOwnerUserIdString())) {
                            HashMap map = (HashMap) this.LIZLLL;
                            Object linkedHashMap = map.get(5);
                            if (linkedHashMap == null) {
                                linkedHashMap = new LinkedHashMap();
                                map.put(5, linkedHashMap);
                            }
                            Map map2 = (Map) linkedHashMap;
                            HashMap map3 = (HashMap) this.LJ;
                            Object linkedHashMap2 = map3.get(5);
                            if (linkedHashMap2 == null) {
                                linkedHashMap2 = new LinkedHashMap();
                                map3.put(5, linkedHashMap2);
                            }
                            UserIdCompat.Companion companion = UserIdCompat.Companion;
                            long awemeUserId = companion.toAwemeUserId(room2.getOwnerUserIdString());
                            ((Map) linkedHashMap2).put(Long.valueOf(awemeUserId), Long.valueOf(jCurrentTimeMillis));
                            Long lValueOf = Long.valueOf(awemeUserId);
                            UserLiveStatus userLiveStatus = new UserLiveStatus();
                            LiveStatusInfo liveStatusInfo = room2.liveStatusInfo;
                            if (liveStatusInfo != null) {
                                liveStatus = liveStatusInfo.getLiveStatus();
                            }
                            userLiveStatus.setLiveStatus(liveStatus);
                            userLiveStatus.LJFF(companion.toAwemeUserId(room2.getOwnerUserIdString()));
                            userLiveStatus.setRoomId(room2.getId());
                            if (userLiveStatus.getLiveStatus() == 0 && userLiveStatus.LIZJ() != 0) {
                                userLiveStatus.setLiveStatus(1);
                            }
                            map2.put(lValueOf, userLiveStatus);
                        }
                    } else {
                        Aweme aweme = followFeed.getAweme();
                        if (aweme != null) {
                            LJIIIIZZ(21, aweme);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x02c2  */
    @Override // X.InterfaceC787010UnI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest r30) {
        /*
            Method dump skipped, instructions count: 878
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2.LIZLLL(com.ss.android.ugc.aweme.live.feedpage.LiveStateRequest):void");
    }

    @Override // X.InterfaceC787010UnI
    public final int LJ(Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        C924940a4H.LIZ.getClass();
        return C924940a4H.LIZ(aweme, eventType);
    }

    @Override // X.InterfaceC787010UnI
    public final void LJIIJ(int i, long j) {
        Map<Integer, Map<Long, UserLiveStatus>> map = this.LIZLLL;
        if (map != null) {
            Map map2 = (Map) ((HashMap) map).get(Integer.valueOf(i));
            if (map2 != null) {
                map2.remove(Long.valueOf(j));
            }
        }
        Map<Integer, Map<Long, Long>> map3 = this.LJ;
        if (map3 != null) {
            Map map4 = (Map) ((HashMap) map3).get(Integer.valueOf(i));
            if (map4 != null) {
                map4.remove(Long.valueOf(j));
            }
        }
    }

    public final void LJIIL(String str, String str2) {
        Observable<Response<Object>> observableSubscribeOn;
        Observable<Response<Object>> observableObserveOn;
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            Observable<Response<Object>> observableCollectUnreadRequest = this.LJI.collectUnreadRequest(str, str2, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$collectUnreadLive$requestTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 0;
                }
            }).second);
            if (observableCollectUnreadRequest != null && (observableSubscribeOn = observableCollectUnreadRequest.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS380S0000000_22.get$arr$(230), 170), new AConsumerS106S0100000_19((Function1) AFLambdaS380S0000000_22.get$arr$(231), 170));
            }
        }
    }

    public final void LJIILIIL(String from, List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (list != null && !list.isEmpty()) {
            boolean z = C159500cY.LIZ;
            try {
                if (C159500cY.LIZ) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(list);
                    Iterator it = arrayList.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        Aweme aweme = (Aweme) it.next();
                        LJIIIIZZ(LJ(aweme, from), aweme);
                    }
                    return;
                }
                for (Aweme aweme2 : list) {
                    LJIIIIZZ(LJ(aweme2, from), aweme2);
                }
            } catch (ConcurrentModificationException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.fee9.liv143", "refffe", "java/util/ConcurrentModificationException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException("LiveStateManagerV2_", e);
            } catch (NoSuchElementException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.l.fee9.liv143", "refffe", "java/util/NoSuchElementException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException("LiveStateManagerV2_", e2);
            }
        }
    }

    public final C938780aQb LJIIIZ(Aweme aweme, String enterFrom) {
        int i;
        String ownerUserIdString;
        String authorUid;
        IBaseUser owner;
        User user;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        IAdSupportService iAdSupportServiceLJIJ = LiveAdSupportService.LJIJ();
        IRoom liveRoom = aweme.getLiveRoom();
        long jLongValue = 0;
        if (liveRoom != null && liveRoom.getId() > 0) {
            i = 1;
        } else {
            i = 0;
        }
        C938780aQb c938780aQb = new C938780aQb();
        String requestId = aweme.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        c938780aQb.LJ = requestId;
        IRoom liveRoom2 = aweme.getLiveRoom();
        String idString = null;
        if (liveRoom2 != null) {
            ownerUserIdString = liveRoom2.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        Long lValueOf = Long.valueOf(C918490Zts.LJFF(ownerUserIdString));
        if (lValueOf.longValue() <= 0) {
            if (liveRoom2 != null && (owner = liveRoom2.getOwner()) != null && (user = AwemeUtilsKt.toUser(owner)) != null) {
                idString = user.getIdString();
            }
            lValueOf = Long.valueOf(KtExtFunsKt.parseLong(idString));
        }
        if (lValueOf.longValue() > 0 || ((authorUid = aweme.getAuthorUid()) != null && (lValueOf = StringsKt__StringNumberConversionsKt.toLongOrNull(authorUid)) != null)) {
            jLongValue = lValueOf.longValue();
        }
        c938780aQb.LIZ = Long.valueOf(jLongValue);
        c938780aQb.LIZJ = Integer.valueOf(iAdSupportServiceLJIJ.LJIIIIZZ(aweme));
        c938780aQb.LIZLLL = Integer.valueOf(iAdSupportServiceLJIJ.LJIIL(aweme));
        c938780aQb.LJFF = Integer.valueOf(i);
        C924940a4H.LIZ.getClass();
        c938780aQb.LIZIZ = Integer.valueOf(C924940a4H.LIZ(aweme, enterFrom));
        return c938780aQb;
    }

    public final void LJIIIIZZ(int i, Aweme aweme) {
        long jValueOf;
        int i2;
        long j;
        Long lValueOf;
        Long lValueOf2;
        String ownerUserIdString;
        Integer numValueOf;
        Long lValueOf3;
        int liveStatus;
        long id;
        LiveStatusInfo liveStatusInfo;
        LiveStatusInfo liveStatusInfo2;
        if (aweme == null) {
            return;
        }
        Map<Integer, Map<Long, UserLiveStatus>> map = this.LIZLLL;
        Integer numValueOf2 = Integer.valueOf(i);
        HashMap map2 = (HashMap) map;
        Object linkedHashMap = map2.get(numValueOf2);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map2.put(numValueOf2, linkedHashMap);
        }
        Map map3 = (Map) linkedHashMap;
        Map<Integer, Map<Long, Long>> map4 = this.LJ;
        Integer numValueOf3 = Integer.valueOf(i);
        HashMap map5 = (HashMap) map4;
        Object linkedHashMap2 = map5.get(numValueOf3);
        if (linkedHashMap2 == null) {
            linkedHashMap2 = new LinkedHashMap();
            map5.put(numValueOf3, linkedHashMap2);
        }
        Map map6 = (Map) linkedHashMap2;
        if (aweme.isLive()) {
            Room roomLIZ = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null && (ownerUserIdString = roomLIZ.getOwnerUserIdString()) != null) {
                long awemeUserId = UserIdCompat.Companion.toAwemeUserId(ownerUserIdString);
                StringBuilder sb = new StringBuilder("add live aweme. status = ");
                Room roomLIZ2 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ2 != null && (liveStatusInfo2 = roomLIZ2.liveStatusInfo) != null) {
                    numValueOf = Integer.valueOf(liveStatusInfo2.getLiveStatus());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(", userId = ");
                sb.append(awemeUserId);
                sb.append(", roomId = ");
                Room roomLIZ3 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ3 != null) {
                    lValueOf3 = Long.valueOf(roomLIZ3.getId());
                } else {
                    lValueOf3 = null;
                }
                sb.append(lValueOf3);
                Logger.e("LiveStateManagerV2", sb.toString());
                Long lValueOf4 = Long.valueOf(awemeUserId);
                UserLiveStatus userLiveStatus = new UserLiveStatus();
                Room roomLIZ4 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ4 != null && (liveStatusInfo = roomLIZ4.liveStatusInfo) != null) {
                    liveStatus = liveStatusInfo.getLiveStatus();
                } else {
                    liveStatus = 0;
                }
                userLiveStatus.setLiveStatus(liveStatus);
                userLiveStatus.LJFF(awemeUserId);
                Room roomLIZ5 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ5 != null) {
                    id = roomLIZ5.getId();
                } else {
                    id = 0;
                }
                userLiveStatus.setRoomId(id);
                if (userLiveStatus.getLiveStatus() == 0 && userLiveStatus.LIZJ() != 0) {
                    userLiveStatus.setLiveStatus(1);
                }
                map3.put(lValueOf4, userLiveStatus);
                map6.put(Long.valueOf(awemeUserId), Long.valueOf(System.currentTimeMillis()));
                return;
            }
            return;
        }
        try {
            if (aweme.getAuthorUid() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                jValueOf = Long.valueOf(C918490Zts.LJFF(aweme.getAuthorUid()));
            } else {
                jValueOf = aweme.authorUserId;
                if (jValueOf == null) {
                    jValueOf = 0L;
                }
            }
            long jLJII = C0G0D.LJII(jValueOf);
            if (jLJII == 0) {
                return;
            }
            Long lValueOf5 = Long.valueOf(jLJII);
            UserLiveStatus userLiveStatus2 = new UserLiveStatus();
            com.ss.android.ugc.aweme.profile.model.User author = aweme.getAuthor();
            if (author != null) {
                i2 = (int) author.liveStatus;
            } else {
                i2 = 0;
            }
            userLiveStatus2.setLiveStatus(i2);
            userLiveStatus2.LJFF(jLJII);
            com.ss.android.ugc.aweme.profile.model.User author2 = aweme.getAuthor();
            if (author2 != null) {
                j = author2.roomId;
            } else {
                j = 0;
            }
            userLiveStatus2.setRoomId(j);
            if (userLiveStatus2.getLiveStatus() == 0 && userLiveStatus2.LIZJ() != 0) {
                userLiveStatus2.setLiveStatus(1);
            }
            map3.put(lValueOf5, userLiveStatus2);
            map6.put(Long.valueOf(jLJII), Long.valueOf(System.currentTimeMillis()));
            StringBuilder sb2 = new StringBuilder("add video aweme. status = ");
            com.ss.android.ugc.aweme.profile.model.User author3 = aweme.getAuthor();
            if (author3 != null) {
                lValueOf = Long.valueOf(author3.liveStatus);
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            sb2.append(", userId = ");
            sb2.append(jLJII);
            sb2.append(", roomId = ");
            com.ss.android.ugc.aweme.profile.model.User author4 = aweme.getAuthor();
            if (author4 != null) {
                lValueOf2 = Long.valueOf(author4.roomId);
            } else {
                lValueOf2 = null;
            }
            sb2.append(lValueOf2);
            Logger.e("LiveStateManagerV2", sb2.toString());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.fee9.liv143", "utlivstaca", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC787010UnI
    public final Disposable LJII(C938770aQa request, Function1<? super UserLiveStatus, Unit> onSuccess, final Function1<? super Throwable, Unit> onError) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Long l = request.LIZ;
        if (l != null) {
            final long jLongValue = l.longValue();
            Integer num = request.LIZIZ;
            if (num != null) {
                final int iIntValue2 = num.intValue();
                Integer num2 = request.LIZJ;
                if (num2 != null) {
                    int iIntValue3 = num2.intValue();
                    Integer num3 = request.LIZLLL;
                    if (num3 != null) {
                        int iIntValue4 = num3.intValue();
                        String str = request.LJ;
                        if (str == null) {
                            str = "";
                        }
                        Integer num4 = request.LJFF;
                        if (num4 != null) {
                            iIntValue = num4.intValue();
                        } else {
                            iIntValue = 1;
                        }
                        String str2 = str;
                        Observable map = this.LJI.checkUserLiveStatus(String.valueOf(jLongValue), String.valueOf(iIntValue2), String.valueOf(iIntValue3), String.valueOf(iIntValue4), str2, String.valueOf(iIntValue), (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkSingleLiveStatus$requestTag$1
                            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                            public final int triggerType() {
                                return 0;
                            }
                        }).second, "", "").map(new AFunctionS452S0100000_19((Function1) new Function1<CheckUserLiveStatusResponse, UserLiveStatus>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkSingleLiveStatus$ob$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ UserLiveStatus invoke(CheckUserLiveStatusResponse checkUserLiveStatusResponse) {
                                Object obj;
                                Object next;
                                List<UserLiveStatus> listLIZIZ;
                                CheckUserLiveStatusResponse it = checkUserLiveStatusResponse;
                                Intrinsics.checkNotNullParameter(it, "it");
                                List<C778190UXu> data = it.getData();
                                int i = iIntValue2;
                                Iterator<T> it2 = data.iterator();
                                while (true) {
                                    obj = null;
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        C778190UXu c778190UXu = (C778190UXu) next;
                                        if (c778190UXu != null && c778190UXu.LIZ() == i) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C778190UXu c778190UXu2 = (C778190UXu) next;
                                if (c778190UXu2 != null && (listLIZIZ = c778190UXu2.LIZIZ()) != null) {
                                    long j = jLongValue;
                                    Iterator<T> it3 = listLIZIZ.iterator();
                                    while (true) {
                                        if (!it3.hasNext()) {
                                            break;
                                        }
                                        Object next2 = it3.next();
                                        if (Intrinsics.areEqual(String.valueOf(((UserLiveStatus) next2).LIZLLL()), String.valueOf(j))) {
                                            obj = next2;
                                            break;
                                        }
                                    }
                                    UserLiveStatus userLiveStatus = (UserLiveStatus) obj;
                                    if (userLiveStatus != null) {
                                        return userLiveStatus;
                                    }
                                }
                                UserLiveStatus userLiveStatus2 = new UserLiveStatus();
                                userLiveStatus2.LJFF(jLongValue);
                                userLiveStatus2.setRoomId(0L);
                                userLiveStatus2.setLiveStatus(0);
                                return userLiveStatus2;
                            }
                        }, 23));
                        if (request.LJI) {
                            map = map.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
                        }
                        return map.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS47S0100100_19(onSuccess, (Function1<? super UserLiveStatus, Unit>) jLongValue, 1), 170), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkSingleLiveStatus$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            /* JADX WARN: Multi-variable type inference failed */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                Throwable th2 = th;
                                Function1<Throwable, Unit> function1 = onError;
                                Intrinsics.checkNotNull(th2);
                                function1.invoke(th2);
                                return Unit.INSTANCE;
                            }
                        }, 170));
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public final Disposable LJIIJJI(final String uid, final int i, String adType, String isWhiteAd, String str, String str2, String str3, final Function1 onSuccess, final Function1 onError) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(isWhiteAd, "isWhiteAd");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        Disposable disposableSubscribe = this.LJI.checkUserLiveStatusPush(uid, String.valueOf(i), adType, isWhiteAd, str, "0", str2, str3).map(new AFunctionS452S0100000_19((Function1) new ALambdaS17S1001000_19(i, uid, 3), 23)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<UserLiveStatus, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkLiveStatusPush$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UserLiveStatus userLiveStatus) {
                UserLiveStatus userLiveStatus2 = userLiveStatus;
                if (userLiveStatus2 == null) {
                    userLiveStatus2 = new UserLiveStatus();
                    userLiveStatus2.LJFF(Long.parseLong(uid));
                    userLiveStatus2.setRoomId(0L);
                    userLiveStatus2.setLiveStatus(0);
                    userLiveStatus2.LJ();
                }
                this.this$0.getClass();
                this.this$0.getClass();
                Map<Integer, Map<Long, UserLiveStatus>> map = this.this$0.LIZLLL;
                Integer numValueOf = Integer.valueOf(i);
                HashMap map2 = (HashMap) map;
                Object map3 = map2.get(numValueOf);
                if (map3 == null) {
                    map3 = new HashMap();
                    map2.put(numValueOf, map3);
                }
                ((Map) map3).put(Long.valueOf(Long.parseLong(uid)), userLiveStatus2);
                Map<Integer, Map<Long, Long>> map4 = this.this$0.LJ;
                Integer numValueOf2 = Integer.valueOf(i);
                HashMap map5 = (HashMap) map4;
                Object map6 = map5.get(numValueOf2);
                if (map6 == null) {
                    map6 = new HashMap();
                    map5.put(numValueOf2, map6);
                }
                ((Map) map6).put(Long.valueOf(Long.parseLong(uid)), Long.valueOf(System.currentTimeMillis()));
                onSuccess.invoke(userLiveStatus2);
                return Unit.INSTANCE;
            }
        }, 170), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkLiveStatusPush$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onError;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 170));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // X.InterfaceC787010UnI
    public final Disposable LJFF(final String uidList, final String scene, final String adTypes, final String isWhiteAds, final String str, final String str2, final String str3, final Function1 onSuccess, final Function1 onError, final String str4) {
        Intrinsics.checkNotNullParameter(uidList, "uidList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(adTypes, "adTypes");
        Intrinsics.checkNotNullParameter(isWhiteAds, "isWhiteAds");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final boolean z = false;
        return this.LJI.checkUserLiveStatus(uidList, scene, adTypes, isWhiteAds, str, str2, str3, str4, "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(onSuccess, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 509), 170), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkLiveStatuses$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                if (z) {
                    this.LJFF(uidList, scene, adTypes, isWhiteAds, str, str2, str3, onSuccess, onError, str4);
                } else {
                    Function1<Throwable, Unit> function1 = onError;
                    Intrinsics.checkNotNull(th2);
                    function1.invoke(th2);
                }
                return Unit.INSTANCE;
            }
        }, 170));
    }

    @Override // X.InterfaceC787010UnI
    public final Disposable LIZIZ(final String uid, final int i, final String adType, final String isWhiteAd, final String str, final String str2, final String str3, final Function1<? super UserLiveStatus, Unit> onSuccess, final Function1<? super Throwable, Unit> onError, final String str4, final boolean z) {
        LiveStateApi liveStateApi;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(adType, "adType");
        Intrinsics.checkNotNullParameter(isWhiteAd, "isWhiteAd");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (z) {
            ILive live = LiveOuterService.LLLLLLIL().getLive();
            if (live == null || (liveStateApi = (LiveStateApi) live.createUplinkService(LiveStateApi.class)) == null) {
                return null;
            }
        } else {
            liveStateApi = this.LJI;
        }
        return liveStateApi.checkUserLiveStatus(uid, String.valueOf(i), adType, isWhiteAd, str, str2, str3, str4, "").map(new AFunctionS452S0100000_19((Function1) new ALambdaS17S1001000_19(i, uid, 2), 23)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS144S1100000_19((Function1) onSuccess, (Function1<? super UserLiveStatus, Unit>) uid, (String) 23), 170), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2$checkLiveStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                if (z) {
                    this.LIZIZ(uid, i, adType, isWhiteAd, str, str2, str3, onSuccess, onError, str4, false);
                } else {
                    Function1<Throwable, Unit> function1 = onError;
                    Intrinsics.checkNotNull(th2);
                    function1.invoke(th2);
                }
                return Unit.INSTANCE;
            }
        }, 170));
    }
}
