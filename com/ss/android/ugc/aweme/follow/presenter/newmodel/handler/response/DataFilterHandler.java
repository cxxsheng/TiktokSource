package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response;

import X.C1020750cYo;
import X.C20137313k0;
import X.C20219313xE;
import X.C20219413xF;
import X.C20219613xH;
import X.InterfaceC1020340cY9;
import X.InterfaceC20219913xK;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.feed.play.FollowFeedGlobalUnwatchStateMachine;
import com.ss.android.ugc.aweme.flowfeed.utils.i;
import com.ss.android.ugc.aweme.follow.monitor.MonitorCache;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedList;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.filter.FamiliarFeedReadFilter;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.monitor.PreviewScene;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class DataFilterHandler extends FollowFeedResponseHandler {
    private final List<InterfaceC20219913xK> getFilters() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new InterfaceC20219913xK() { // from class: X.13xD
            @Override // X.InterfaceC20219913xK
            public final C20219613xH LIZ(FollowFeed followFeed, FollowFeedModelV2 model) {
                Aweme aweme;
                Aweme forwardItem;
                Intrinsics.checkNotNullParameter(followFeed, "followFeed");
                Intrinsics.checkNotNullParameter(model, "model");
                if (followFeed.getFeedType() != 65280 || (aweme = followFeed.getAweme()) == null || (aweme.getAwemeType() != 13 ? i.LIZ(aweme) || aweme.getAwemeType() == 101 || aweme.getAwemeType() == 105 || aweme.getAwemeType() == 112 || aweme.getAwemeType() == 140 || aweme.getAwemeType() == 145 || C21629519e6.LJJLIIIJLLLLLLLZ(aweme) || i.LIZIZ(aweme) || (C00DY.LIZ && C21629519e6.LJJLIIJ(aweme)) : (forwardItem = aweme.getForwardItem()) == null || i.LIZ(forwardItem) || i.LIZIZ(forwardItem) || (C00DY.LIZ && C21629519e6.LJJLIIJ(forwardItem)))) {
                    return C20219613xH.LIZJ;
                }
                model.f10214t.LIZ++;
                return new C20219613xH(true, "unknownType");
            }
        });
        arrayList.add(FamiliarFeedReadFilter.LIZ);
        arrayList.add(new InterfaceC20219913xK() { // from class: X.13xG
            @Override // X.InterfaceC20219913xK
            public final C20219613xH LIZ(FollowFeed followFeed, FollowFeedModelV2 model) throws JSONException {
                Aweme aweme;
                IRoom liveRoom;
                IRoom liveRoom2;
                IRoom liveRoom3;
                JSONObject jSONObjectPut;
                String aid;
                Intrinsics.checkNotNullParameter(followFeed, "followFeed");
                Intrinsics.checkNotNullParameter(model, "model");
                if (followFeed.getAweme() != null) {
                    Aweme aweme2 = followFeed.getAweme();
                    Intrinsics.checkNotNull(aweme2);
                    if (aweme2.getAwemeType() == 101) {
                        Aweme aweme3 = followFeed.getAweme();
                        Intrinsics.checkNotNull(aweme3);
                        if (!Room.isValid(aweme3.getLiveRoom())) {
                            model.f10214t.LJII++;
                            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                            try {
                                JSONObject jSONObject = new JSONObject();
                                String requestId = followFeed.getRequestId();
                                String str = "";
                                if (requestId == null) {
                                    requestId = "";
                                }
                                JSONObject jSONObjectPut2 = jSONObject.put("request_id", requestId);
                                Aweme aweme4 = followFeed.getAweme();
                                if (aweme4 != null && (aid = aweme4.getAid()) != null) {
                                    str = aid;
                                }
                                jSONObjectPut = jSONObjectPut2.put("aweme_id", str);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fo.pre.new14.ha.res4.fi.inv7", "fil", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObjectPut = null;
                            }
                            if (iLiveOuterServiceLLLLLLIL != null) {
                                iLiveOuterServiceLLLLLLIL.LJJIII();
                                C904940ZVh.LIZ.LIZLLL(PreviewScene.FOLLOW_FEED, "room_data_error", jSONObjectPut);
                            }
                            return new C20219613xH(true, "valid room data");
                        }
                    }
                }
                if (followFeed.getAweme() != null && (aweme = followFeed.getAweme()) != null && aweme.getAwemeType() == 101) {
                    Aweme aweme5 = followFeed.getAweme();
                    if (aweme5 != null && (liveRoom3 = aweme5.getLiveRoom()) != null && liveRoom3.isVrRoom()) {
                        model.f10214t.LJIIIIZZ++;
                    } else {
                        Aweme aweme6 = followFeed.getAweme();
                        if (aweme6 != null && (liveRoom2 = aweme6.getLiveRoom()) != null && liveRoom2.isPaidRoom()) {
                            model.f10214t.LJIIIZ++;
                        } else {
                            Aweme aweme7 = followFeed.getAweme();
                            if (aweme7 != null && (liveRoom = aweme7.getLiveRoom()) != null && liveRoom.isPaidSubscribeRoom()) {
                                model.f10214t.LJIIJ++;
                            }
                        }
                    }
                }
                return C20219613xH.LIZJ;
            }
        });
        arrayList.add(new InterfaceC20219913xK() { // from class: X.13xC
            @Override // X.InterfaceC20219913xK
            public final C20219613xH LIZ(FollowFeed followFeed, FollowFeedModelV2 model) {
                List<String> listLJZ;
                Intrinsics.checkNotNullParameter(followFeed, "followFeed");
                Intrinsics.checkNotNullParameter(model, "model");
                Aweme aweme = followFeed.getAweme();
                if (aweme != null && aweme.getAid() != null && (listLJZ = LiveOuterService.LLLLLLIL().LJZ()) != null && !listLJZ.isEmpty() && listLJZ.contains(aweme.getAid())) {
                    model.f10214t.LIZJ++;
                    return new C20219613xH(true, "be reported with optimization");
                }
                return C20219613xH.LIZJ;
            }
        });
        int i = C20137313k0.LIZ;
        if (C20137313k0.LIZIZ) {
            arrayList.add(new InterfaceC20219913xK() { // from class: X.13x2
                @Override // X.InterfaceC20219913xK
                public final C20219613xH LIZ(FollowFeed followFeed, FollowFeedModelV2 model) {
                    String tag;
                    Intrinsics.checkNotNullParameter(followFeed, "followFeed");
                    Intrinsics.checkNotNullParameter(model, "model");
                    FollowFeedGlobalUnwatchStateMachine followFeedGlobalUnwatchStateMachine = FollowFeedGlobalUnwatchStateMachine.b;
                    followFeedGlobalUnwatchStateMachine.getClass();
                    Set setLIZLLL = FollowFeedGlobalUnwatchStateMachine.LIZLLL();
                    if (followFeed.getAweme() != null) {
                        Aweme aweme = followFeed.getAweme();
                        Intrinsics.checkNotNull(aweme);
                        if (aweme.getAid() != null) {
                            Aweme aweme2 = followFeed.getAweme();
                            Intrinsics.checkNotNull(aweme2);
                            if (setLIZLLL.contains(aweme2.getAid())) {
                                if (C20137313k0.LIZ == 2) {
                                    model.j.add(followFeed);
                                }
                                String awemeAuthorId = followFeed.getAwemeAuthorId();
                                Aweme aweme3 = followFeed.getAweme();
                                Intrinsics.checkNotNull(aweme3);
                                C19470910zo c19470910zoLJIIIZ = followFeedGlobalUnwatchStateMachine.a.LJIIIZ(aweme3.getAid(), awemeAuthorId);
                                if (c19470910zoLJIIIZ != null) {
                                    Set<Pair<FollowFeed, String>> set = model.i;
                                    IUnwatchStateMachine.WatchedScene watchedScene = c19470910zoLJIIIZ.LIZLLL;
                                    if (watchedScene != null) {
                                        Intrinsics.checkNotNull(watchedScene);
                                        tag = watchedScene.getTag();
                                    } else {
                                        tag = null;
                                    }
                                    ((HashSet) set).add(new Pair(followFeed, tag));
                                }
                                return new C20219613xH(true, "global_distinct");
                            }
                        }
                    }
                    return C20219613xH.LIZJ;
                }
            });
        }
        arrayList.add(new InterfaceC20219913xK() { // from class: X.13x8
            @Override // X.InterfaceC20219913xK
            public final C20219613xH LIZ(FollowFeed followFeed, FollowFeedModelV2 model) {
                List<FollowFeed> items;
                Intrinsics.checkNotNullParameter(followFeed, "followFeed");
                Intrinsics.checkNotNullParameter(model, "model");
                if (model.getListQueryType() != 1) {
                    FollowFeedList data = model.getData();
                    if ((followFeed.getFeedType() == 65280 || followFeed.getFeedType() == 65298) && data != null && (items = data.getItems()) != null) {
                        for (FollowFeed followFeed2 : items) {
                            if (followFeed.getFeedType() == 65280 && followFeed2.getFeedType() == 65280) {
                                Aweme aweme = followFeed.getAweme();
                                Aweme aweme2 = followFeed2.getAweme();
                                if (aweme != null && aweme2 != null && TextUtils.equals(aweme.getAid(), aweme2.getAid())) {
                                    model.f10214t.LIZLLL++;
                                    if (followFeed.getAweme() != null) {
                                        Aweme aweme3 = followFeed.getAweme();
                                        Intrinsics.checkNotNull(aweme3);
                                        String aid = aweme3.getAid();
                                        if (aid != null) {
                                            ((ArrayList) model.h).add(aid);
                                        }
                                        C920790Zxa.LIZIZ("homepage_follow", 1, System.currentTimeMillis(), followFeed.getAweme());
                                    } else if (followFeed.getRoomStruct() != null) {
                                        RoomFeedCellStruct roomStruct = followFeed.getRoomStruct();
                                        Intrinsics.checkNotNull(roomStruct);
                                        if (roomStruct.getRoom() != null) {
                                            RoomFeedCellStruct roomStruct2 = followFeed.getRoomStruct();
                                            Intrinsics.checkNotNull(roomStruct2);
                                            IRoom room = roomStruct2.getRoom();
                                            Intrinsics.checkNotNull(room, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
                                            ((ArrayList) model.h).add(String.valueOf(((Room) room).getId()));
                                        }
                                    }
                                    return new C20219613xH(true, "duplicate");
                                }
                            }
                        }
                    }
                }
                Aweme aweme4 = followFeed.getAweme();
                if (aweme4 != null && aweme4.isLive()) {
                    model.f10214t.LJFF++;
                }
                if (followFeed.isFromSort()) {
                    model.f10214t.LJI++;
                }
                return C20219613xH.LIZJ;
            }
        });
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.FollowFeedResponseHandler, X.InterfaceC1020310cY6
    public boolean canHandle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> chain) {
        List<FollowFeed> items;
        Intrinsics.checkNotNullParameter(chain, "chain");
        FollowFeedList followFeedList = chain.request().LIZ;
        if (followFeedList != null) {
            items = followFeedList.getItems();
        } else {
            items = null;
        }
        return !CollectionUtils.isEmpty(items);
    }

    @Override // X.InterfaceC1020310cY6
    public Object handle(InterfaceC1020340cY9<C1020750cYo<FollowFeedList>, FollowFeedModelV2> interfaceC1020340cY9, Continuation<? super Unit> continuation) {
        List<FollowFeed> items;
        String aid;
        Aweme aweme;
        String aid2;
        List<InterfaceC20219913xK> filters = getFilters();
        interfaceC1020340cY9.request();
        FollowFeedList followFeedList = interfaceC1020340cY9.request().LIZ;
        if (followFeedList != null && (items = followFeedList.getItems()) != null) {
            Iterator<FollowFeed> it = items.iterator();
            FollowFeedModelV2 followFeedModelV2LIZIZ = interfaceC1020340cY9.LIZIZ();
            followFeedModelV2LIZIZ.f.clear();
            ((HashSet) followFeedModelV2LIZIZ.i).clear();
            followFeedModelV2LIZIZ.f10214t = new C20219413xF();
            ((ArrayList) followFeedModelV2LIZIZ.g).clear();
            ((ArrayList) followFeedModelV2LIZIZ.h).clear();
            while (it.hasNext()) {
                FollowFeed followFeed = it.next();
                Iterator<InterfaceC20219913xK> it2 = filters.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    InterfaceC20219913xK next = it2.next();
                    Intrinsics.checkNotNull(followFeed);
                    C20219613xH c20219613xHLIZ = next.LIZ(followFeed, interfaceC1020340cY9.LIZIZ());
                    if (c20219613xHLIZ.LIZ) {
                        String str = c20219613xHLIZ.LIZIZ;
                        if (str != null) {
                            Boxing.boxBoolean(followFeedModelV2LIZIZ.f.add(str));
                        }
                        it.remove();
                    }
                }
                Intrinsics.checkNotNull(followFeed);
                Intrinsics.checkNotNullParameter(followFeed, "followFeed");
                if (followFeed.getFeedType() == 65280 && followFeed.isFromSort()) {
                    MonitorCache.LIZ.getClass();
                    LinkedHashMap<String, C20219313xE> linkedHashMap = MonitorCache.LIZJ;
                    Aweme aweme2 = followFeed.getAweme();
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    C20219313xE c20219313xE = linkedHashMap.get(aid);
                    if (c20219313xE != null && c20219313xE.LIZJ && (aweme = followFeed.getAweme()) != null && (aid2 = aweme.getAid()) != null) {
                        Boxing.boxBoolean(((ArrayList) followFeedModelV2LIZIZ.g).add(aid2));
                    }
                }
            }
            Object objLIZ = interfaceC1020340cY9.LIZ(interfaceC1020340cY9.request(), continuation);
            if (objLIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLIZ;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
