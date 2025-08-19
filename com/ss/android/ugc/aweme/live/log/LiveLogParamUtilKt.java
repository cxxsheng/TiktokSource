package com.ss.android.ugc.aweme.live.log;

import X.C1257150ii6;
import X.C1295040jhD;
import X.C2584109xk;
import X.C280530AsK;
import X.C407430FrW;
import X.C920910Zxm;
import X.C921600Zyt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.model.live.CommentaryRoomInfo;
import com.bytedance.android.livesdkapi.depend.model.live.GroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LinkMicBattleSetting;
import com.bytedance.android.livesdkapi.depend.model.live.LinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewEtData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewGuide;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.android.livesdkapi.depend.model.live.RoomLinkInfo;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.enterparam.PreviewEtDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.model.AdxCoinTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.settings.LiveFeedAvatarRoomJsonOpt;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class LiveLogParamUtilKt {
    public static final HashMap<String, String> LJII(Room room) {
        PreviewExposeData previewExposeData;
        List<PreviewEtData> etDataList;
        HashMap<String, String> map = new HashMap<>();
        if (room != null && (previewExposeData = room.exposeData) != null && (etDataList = previewExposeData.getEtDataList()) != null) {
            Iterator<PreviewEtData> it = etDataList.iterator();
            while (it.hasNext()) {
                C921600Zyt c921600ZytLIZ = PreviewEtDataManager.LIZ(it.next());
                if (c921600ZytLIZ != null) {
                    Map<String, String> map2 = c921600ZytLIZ.LIZIZ;
                    if (map2 != null) {
                        map.putAll(map2);
                    }
                    Map<String, String> map3 = c921600ZytLIZ.LJ;
                    if (map3 != null) {
                        map.putAll(map3);
                    }
                }
            }
        }
        return map;
    }

    public static final HashMap<String, String> LJIIIIZZ(Room room) {
        if (room == null) {
            return new HashMap<>();
        }
        HashMap<String, String> map = new HashMap<>();
        if (room.roomLayout == 1) {
            map.put("live_type", "game");
            return map;
        }
        if (room.isLiveTypeAudio()) {
            map.put("live_type", "voice_live");
            return map;
        }
        if (room.isThirdParty) {
            map.put("live_type", "thirdparty");
            return map;
        }
        map.put("live_type", "video_live");
        return map;
    }

    public static final HashMap<String, String> LJIIIZ(Room room) {
        RoomLinkInfo linkMicInfo;
        String str;
        HashMap<String, String> map = new HashMap<>();
        if (room != null && (linkMicInfo = room.getLinkMicInfo()) != null) {
            map.put("channel_id", String.valueOf(linkMicInfo.channelId));
            map.put("anchor_connect_status", String.valueOf(linkMicInfo.linkmicAnchorCount));
            map.put("invite_mode", "connection");
            map.put("pk_id", "0");
            LinkMicBattleSetting linkMicBattleSetting = linkMicInfo.battleSetting;
            if (linkMicBattleSetting != null && linkMicBattleSetting.finished != 1) {
                long j = linkMicBattleSetting.battleId;
                if (j > 0) {
                    long j2 = linkMicBattleSetting.playMode;
                    long j3 = linkMicBattleSetting.teamMode;
                    long j4 = linkMicBattleSetting.activityMode;
                    if (j2 == LinkMicBattleSetting.BattlePlayMode_SelfPK) {
                        str = "customize_pk";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_Vote) {
                        str = "vote";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_Compete) {
                        str = "compete";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_SpecifyGift) {
                        str = "focus_gift";
                    } else if (j2 == LinkMicBattleSetting.BattlePlayMode_Breakthrough) {
                        str = "cooperation";
                    } else if (j4 == LinkMicBattleSetting.ActivityMode_FlexActivity) {
                        str = "activity_pk";
                    } else if (j3 == LinkMicBattleSetting.TeamMode_Team) {
                        str = "team_pk";
                    } else {
                        str = "routine_pk";
                    }
                    map.put("pk_id", String.valueOf(j));
                    map.put("invite_mode", str);
                }
            }
        }
        return map;
    }

    public static final LiveLogParam LJFF(Aweme aweme) {
        LiveLogParam liveLogParam;
        String str;
        Room room;
        RoomAppearance roomAppearance;
        HeadBubble headBubble;
        User author;
        String str2;
        IRoom room2;
        String strLIZIZ;
        String idStr;
        boolean z;
        String str3;
        String subscribeRoomWatchStatus;
        PreviewExposeData previewExposeData;
        PreviewGuide previewGuide;
        String extra;
        Object objCreateFailure;
        LiveStatusInfo liveStatusInfo;
        com.bytedance.android.live.base.model.user.User liveUser;
        String idStr2;
        RoomOthersData roomOthersData;
        String str4;
        String string;
        String str5;
        String strLIZIZ2;
        C920910Zxm c920910Zxm = LiveLogParam.LJIIIZ;
        Intrinsics.checkNotNullParameter(c920910Zxm, "<this>");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        boolean zIsLive = aweme.isLive();
        Unit unit = null;
        String idStr3 = null;
        String str6 = ProfileManager.VERSION;
        if (zIsLive) {
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ == null) {
                liveLogParam = new LiveLogParam();
            } else {
                liveLogParam = fromRoom(c920910Zxm, roomLIZ);
                liveLogParam.LIZJ = Long.valueOf(roomLIZ.getId());
                UserIdCompat.Companion companion = UserIdCompat.Companion;
                com.bytedance.android.live.base.model.user.User owner = roomLIZ.getOwner();
                if (owner != null) {
                    idStr = owner.getIdStr();
                } else {
                    idStr = null;
                }
                String ownerUserIdString = roomLIZ.getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                liveLogParam.LIZLLL = companion.validUidOrVal(idStr, ownerUserIdString);
                liveLogParam.LJFF = aweme.getRequestId();
                String str7 = aweme.libfinsertTaskId;
                if (str7 != null) {
                    liveLogParam.LIZJ("insert_task_id", str7);
                }
                User author2 = aweme.getAuthor();
                if (author2 != null && author2.getFollowStatus() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                liveLogParam.LIZJ("is_fans", str3);
                liveLogParam.LIZJ("live_reason", aweme.getLiveReaSon());
                if (!Intrinsics.areEqual(liveLogParam.LJ("is_ecom_live"), ProfileManager.VERSION) && (strLIZIZ2 = C407430FrW.LIZIZ(aweme.getExtraInfoJson())) != null) {
                    liveLogParam.LIZJ("is_ecom_live", strLIZIZ2);
                }
                liveLogParam.LIZJ("is_ecom_cart", roomLIZ.isEcomCart());
                liveLogParam.LIZJ("is_life_cart", roomLIZ.isLifeCart());
                liveLogParam.LIZ(Integer.valueOf(aweme.getPullType()), "pull_type");
                RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = roomLIZ.sceneTypeInfo;
                if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isUnionLiveRoom()) {
                    liveLogParam.LIZJ("joint_anchor_id", aweme.getAuthorUid());
                    liveLogParam.LIZJ("is_joint_room", ProfileManager.VERSION);
                }
                liveLogParam.LIZJ("visibility_range", String.valueOf(roomLIZ.getRoomVisibilityRange()));
                LJ(c920910Zxm, liveLogParam, roomLIZ);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null) {
                    if (awemeRawAdLIZIZ.getAdSourceType() == 2) {
                        str5 = "dou_plus";
                    } else {
                        str5 = "effective_ad";
                    }
                    liveLogParam.LIZJ("is_other_channel", str5);
                    liveLogParam.LIZJ("log_extra", awemeRawAdLIZIZ.getLogExtra());
                    liveLogParam.LIZJ("creative_id", awemeRawAdLIZIZ.getCreativeIdStr());
                    AdxCoinTask adxCoinTask = awemeRawAdLIZIZ.getAdxCoinTask();
                    if (adxCoinTask != null) {
                        liveLogParam.LIZJ("preview_extra_info", adxCoinTask.getTaskKey());
                    }
                }
                Room roomLIZ2 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ2 != null && (roomOthersData = roomLIZ2.others) != null) {
                    GroupLiveData groupLiveData = roomOthersData.getGroupLiveData();
                    if (groupLiveData == null || !groupLiveData.mo323isGroupLive()) {
                        str4 = "0";
                    } else {
                        str4 = ProfileManager.VERSION;
                    }
                    liveLogParam.LIZJ("is_grouped_lived", str4);
                    C2584109xk anchorTogetherLive = roomOthersData.getAnchorTogetherLive();
                    if (anchorTogetherLive == null || (string = Long.valueOf(anchorTogetherLive.b).toString()) == null) {
                        string = "0";
                    }
                    liveLogParam.LIZJ("is_group_co_rec", string);
                }
                Room roomLIZ3 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ3 != null && (liveStatusInfo = roomLIZ3.liveStatusInfo) != null && liveStatusInfo.getLiveStatus() == 7 && (liveUser = liveStatusInfo.getLiveUser()) != null && (idStr2 = liveUser.getIdStr()) != null && C280530AsK.LIZIZ(idStr2)) {
                    com.bytedance.android.live.base.model.user.User liveUser2 = liveStatusInfo.getLiveUser();
                    if (liveUser2 != null) {
                        idStr3 = liveUser2.getIdStr();
                    }
                    liveLogParam.LIZJ("group_member_id", idStr3);
                }
                Room roomLIZ4 = AwemeUtilsKt.LIZ(aweme);
                if (roomLIZ4 != null && (previewExposeData = roomLIZ4.exposeData) != null && (previewGuide = previewExposeData.getPreviewGuide()) != null && (extra = previewGuide.getExtra()) != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getString(new JSONObject(extra), "point_info"));
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            Object obj = jSONObject.get(key);
                            if (obj instanceof String) {
                                Intrinsics.checkNotNull(key);
                                liveLogParam.LIZJ(key, (String) obj);
                            } else if (obj instanceof Long) {
                                Intrinsics.checkNotNull(key);
                                liveLogParam.LIZIZ((Long) obj, key);
                            } else if (obj instanceof Integer) {
                                Intrinsics.checkNotNull(key);
                                liveLogParam.LIZ((Integer) obj, key);
                            } else if (obj instanceof Boolean) {
                                Intrinsics.checkNotNull(key);
                                Boolean bool = (Boolean) obj;
                                Intrinsics.checkNotNullParameter(key, "key");
                                if (bool != null) {
                                    bool.booleanValue();
                                    liveLogParam.LJII.put(key, bool.toString());
                                }
                            } else {
                                Intrinsics.checkNotNull(key);
                                liveLogParam.LIZJ(key, obj.toString());
                            }
                        }
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.log.liv120", "flivaw", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1865boximpl(objCreateFailure);
                }
                if (!roomLIZ.isPaidSubscribeRoom()) {
                    str6 = "0";
                }
                liveLogParam.LIZJ("is_member_live", str6);
                PaidLiveData paidLiveData = roomLIZ.paidLiveData;
                if (paidLiveData == null || (subscribeRoomWatchStatus = paidLiveData.getSubscribeRoomWatchStatus()) == null) {
                    subscribeRoomWatchStatus = "";
                }
                liveLogParam.LIZJ("watch_member_live_status", subscribeRoomWatchStatus);
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                for (Map.Entry<String, Object> entry : btmSDK.createReportParams("a1128.b7947", pageFinderVia).entrySet()) {
                    if (entry.getValue() != null) {
                        liveLogParam.LIZJ(entry.getKey(), String.valueOf(entry.getValue()));
                    }
                }
            }
        } else {
            if (aweme.getAuthor() != null) {
                User author3 = aweme.getAuthor();
                Intrinsics.checkNotNull(author3);
                liveLogParam = LJI(author3);
            } else {
                liveLogParam = new LiveLogParam();
            }
            liveLogParam.LIZJ("video_id", aweme.getAid());
            liveLogParam.LIZJ("request_id", aweme.getRequestId());
            if (!Intrinsics.areEqual(liveLogParam.LJ("is_ecom_live"), ProfileManager.VERSION) && (strLIZIZ = C407430FrW.LIZIZ(aweme.getExtraInfoJson())) != null) {
                liveLogParam.LIZJ("is_ecom_live", strLIZIZ);
            }
            liveLogParam.LIZ(Integer.valueOf(aweme.getPullType()), "pull_type");
            try {
                if (((Boolean) LiveFeedAvatarRoomJsonOpt.LIZ.getValue()).booleanValue() && (author = aweme.getAuthor()) != null && author.getRoom() != null) {
                    User author4 = aweme.getAuthor();
                    if (author4 == null || (room2 = author4.getRoom()) == null || (room = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(room2)) == null) {
                        User author5 = aweme.getAuthor();
                        if (author5 != null) {
                            str2 = author5.roomData;
                        } else {
                            str2 = null;
                        }
                        room = (Room) GsonUtil.fromJson(str2, Room.class);
                    }
                    roomAppearance = room.appearance;
                    if (roomAppearance != null && (headBubble = roomAppearance.bubble) != null && headBubble.getType() == 1) {
                        liveLogParam.LIZJ("from_box_area", ProfileManager.VERSION);
                    }
                    liveLogParam.LIZLLL(LJIIIIZZ(room));
                    LIZJ(room, liveLogParam);
                    unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                } else {
                    User author6 = aweme.getAuthor();
                    if (author6 != null) {
                        str = author6.roomData;
                    } else {
                        str = null;
                    }
                    room = (Room) GsonUtil.fromJson(str, Room.class);
                }
                if (room != null) {
                    roomAppearance = room.appearance;
                    if (roomAppearance != null) {
                        liveLogParam.LIZJ("from_box_area", ProfileManager.VERSION);
                    }
                    liveLogParam.LIZLLL(LJIIIIZZ(room));
                    LIZJ(room, liveLogParam);
                    unit = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.l.log.liv120", "fromVideoAweme", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        liveLogParam.LJIIIIZZ = aweme;
        liveLogParam.LJFF = aweme.getRequestId();
        return liveLogParam;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.live.log.LiveLogParam LJI(com.ss.android.ugc.aweme.profile.model.User r12) {
        /*
            Method dump skipped, instructions count: 661
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt.LJI(com.ss.android.ugc.aweme.profile.model.User):com.ss.android.ugc.aweme.live.log.LiveLogParam");
    }

    public static final void LIZ(Room room, LiveLogParam logParams) {
        RoomOthersData roomOthersData;
        List<MetricTrackerData> metricTrackerData;
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        if (room != null && (roomOthersData = room.others) != null && (metricTrackerData = roomOthersData.getMetricTrackerData()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : metricTrackerData) {
                MetricTrackerData metricTrackerData2 = (MetricTrackerData) obj;
                if (metricTrackerData2.isCommonMetric() || metricTrackerData2.getEventName().equals("livesdk_live_show")) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                MetricTrackerData metricTrackerData3 = (MetricTrackerData) it.next();
                logParams.LIZLLL(metricTrackerData3.e);
                logParams.LIZLLL(metricTrackerData3.f);
                logParams.LIZLLL(metricTrackerData3.g);
            }
        }
    }

    public static final void LIZLLL(EventMapBuilder builder, Room room) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(LiveLogParam.LJIIIZ, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (room == null) {
            return;
        }
        LiveCoreSDKData.Extension extension = room.getExtension();
        if (extension != null && extension.layout == 1) {
            z = true;
            str = ProfileManager.VERSION;
        } else {
            z = false;
            str = "0";
        }
        builder.appendParam("is_live_streaming", str);
        if (z) {
            LiveCoreSDKData.Extension extension2 = room.getExtension();
            if (extension2 != null && extension2.displayMode == 0) {
                str2 = "live_streaming_priority";
            } else {
                str2 = "live_streaming_personal_priority";
            }
            builder.appendParam("streaming_layout", str2);
            CommentaryRoomInfo commentaryRoomInfo = room.commentaryRoomInfo;
            if (commentaryRoomInfo != null) {
                builder.appendParam("to_anchor_id", commentaryRoomInfo.getUserIdStr());
                builder.appendParam("to_room_id", commentaryRoomInfo.roomId);
                builder.appendParam("to_room_name", commentaryRoomInfo.title);
            }
        }
        builder.appendParam("dual_live_type", room.getCompoundSceneType());
    }

    public static final void LIZJ(Room room, LiveLogParam liveLogParam) {
        List<Long> listEmptyList;
        LinkMicBattleSetting linkMicBattleSetting;
        List<Long> listEmptyList2;
        List<Long> listEmptyList3;
        String str;
        String str2;
        boolean zAreEqual;
        ILiveOuterService iLiveOuterService;
        C1295040jhD c1295040jhDLLJJJJ;
        List<Long> list;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        if (room.linkMap != null) {
            LinkerDetail linkerDetail = room.linkerDetail;
            if (linkerDetail == null || (listEmptyList = linkerDetail.playModes) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String str8 = "live";
            if (room.linkMap.containsKey(GeckoXAdapter.DEFAULT_BUCKET_ID)) {
                String str9 = "ktv";
                liveLogParam.LIZJ("function_type", "ktv");
                LinkerDetail linkerDetail2 = room.linkerDetail;
                if (linkerDetail2 != null && (str7 = linkerDetail2.functionType2) != null) {
                    str9 = str7;
                }
                liveLogParam.LIZJ("function_type2", str9);
            } else if (room.linkMap.containsKey("0")) {
                liveLogParam.LIZJ("function_type", "live");
                LinkerDetail linkerDetail3 = room.linkerDetail;
                if (linkerDetail3 == null || (str4 = linkerDetail3.functionType2) == null) {
                    str4 = "live";
                }
                liveLogParam.LIZJ("function_type2", str4);
            } else {
                String str10 = "radio";
                if (room.linkMap.containsKey("5")) {
                    if (C1257150ii6.LIZ) {
                        zAreEqual = true;
                    } else {
                        ServiceManager serviceManager = ServiceManager.get();
                        if (serviceManager != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && (c1295040jhDLLJJJJ = iLiveOuterService.LLJJJJ()) != null) {
                            Boolean bool = Boolean.TRUE;
                            zAreEqual = Intrinsics.areEqual(c1295040jhDLLJJJJ.LIZ("live_enable_team_fight_audio_preview", bool), bool);
                        } else {
                            zAreEqual = false;
                        }
                    }
                    liveLogParam.LIZJ("function_type", "radio");
                    LinkerDetail linkerDetail4 = room.linkerDetail;
                    if (linkerDetail4 != null && (str3 = linkerDetail4.functionType2) != null) {
                        str10 = str3;
                    }
                    liveLogParam.LIZJ("function_type2", str10);
                    LinkerDetail linkerDetail5 = room.linkerDetail;
                    if (linkerDetail5 != null && (list = linkerDetail5.playModes) != null && list.contains(7L) && zAreEqual) {
                        liveLogParam.LIZJ("is_grouppk", ProfileManager.VERSION);
                    } else {
                        liveLogParam.LIZJ("is_grouppk", "0");
                    }
                } else if (room.linkMap.containsKey("8")) {
                    liveLogParam.LIZJ("function_type", "radio");
                    LinkerDetail linkerDetail6 = room.linkerDetail;
                    if (linkerDetail6 != null && (str2 = linkerDetail6.functionType2) != null) {
                        str10 = str2;
                    }
                    liveLogParam.LIZJ("function_type2", str10);
                    liveLogParam.LIZJ("is_grouppk", "0");
                    liveLogParam.LIZJ("is_battle", "0");
                } else if (room.linkMap.containsKey("12")) {
                    String str11 = "party";
                    liveLogParam.LIZJ("function_type", "party");
                    LinkerDetail linkerDetail7 = room.linkerDetail;
                    if (linkerDetail7 != null && (str = linkerDetail7.functionType2) != null) {
                        str11 = str;
                    }
                    liveLogParam.LIZJ("function_type2", str11);
                    LinkerDetail linkerDetail8 = room.linkerDetail;
                    if (linkerDetail8 == null || (listEmptyList2 = linkerDetail8.playModes) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (listEmptyList2.contains(7L)) {
                        liveLogParam.LIZJ("is_grouppk", ProfileManager.VERSION);
                    } else {
                        liveLogParam.LIZJ("is_grouppk", "0");
                    }
                    LinkerDetail linkerDetail9 = room.linkerDetail;
                    if (linkerDetail9 == null || (listEmptyList3 = linkerDetail9.playModes) == null) {
                        listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (listEmptyList3.contains(18L)) {
                        liveLogParam.LIZJ("is_battle", ProfileManager.VERSION);
                    } else {
                        liveLogParam.LIZJ("is_battle", "0");
                    }
                } else if (room.linkMap.containsKey(ProfileManager.VERSION)) {
                    liveLogParam.LIZJ("room_scene", ProfileManager.VERSION);
                    liveLogParam.LIZJ("room_link_status", "individual_pvp");
                    RoomLinkInfo linkMicInfo = room.getLinkMicInfo();
                    if (linkMicInfo != null && (linkMicBattleSetting = linkMicInfo.battleSetting) != null && linkMicBattleSetting.finished == 1) {
                        liveLogParam.LIZJ("room_link_status", "connection");
                    }
                    if (listEmptyList.contains(30L)) {
                        liveLogParam.LIZJ("room_link_status", "pve");
                    }
                } else if (room.linkMap.containsKey("7")) {
                    liveLogParam.LIZJ("room_scene", "7");
                    if (listEmptyList.contains(15L)) {
                        liveLogParam.LIZJ("room_link_status", "team_pvp");
                    } else if (listEmptyList.contains(3L)) {
                        liveLogParam.LIZJ("room_link_status", "individual_pvp");
                    } else {
                        liveLogParam.LIZJ("room_link_status", "connection");
                    }
                }
            }
            if (room.linkMap.isEmpty()) {
                LinkerDetail linkerDetail10 = room.linkerDetail;
                if (linkerDetail10 != null && (str6 = linkerDetail10.functionType2) != null) {
                    str8 = str6;
                }
                liveLogParam.LIZJ("function_type2", str8);
                return;
            }
            LinkerDetail linkerDetail11 = room.linkerDetail;
            if (linkerDetail11 != null) {
                str5 = linkerDetail11.functionType2;
            } else {
                str5 = null;
            }
            if (!Intrinsics.areEqual(str5, "new_audience")) {
                return;
            }
            liveLogParam.LIZJ("function_type", "new_audience");
            liveLogParam.LIZJ("function_type2", "new_audience");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0441  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.live.log.LiveLogParam fromRoom(X.C920910Zxm r18, com.bytedance.android.livesdkapi.depend.model.live.Room r19) {
        /*
            Method dump skipped, instructions count: 1248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt.fromRoom(X.0Zxm, com.bytedance.android.livesdkapi.depend.model.live.Room):com.ss.android.ugc.aweme.live.log.LiveLogParam");
    }

    public static final void LJ(C920910Zxm c920910Zxm, LiveLogParam param, Room room) {
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(c920910Zxm, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        if (room == null) {
            return;
        }
        LiveCoreSDKData.Extension extension = room.getExtension();
        if (extension != null && extension.layout == 1) {
            z = true;
            str = ProfileManager.VERSION;
        } else {
            z = false;
            str = "0";
        }
        param.LIZJ("is_live_streaming", str);
        if (z) {
            LiveCoreSDKData.Extension extension2 = room.getExtension();
            if (extension2 != null && extension2.displayMode == 0) {
                str2 = "live_streaming_priority";
            } else {
                str2 = "live_streaming_personal_priority";
            }
            param.LIZJ("streaming_layout", str2);
            CommentaryRoomInfo commentaryRoomInfo = room.commentaryRoomInfo;
            if (commentaryRoomInfo != null) {
                param.LIZJ("to_anchor_id", commentaryRoomInfo.getUserIdStr());
                param.LIZIZ(Long.valueOf(commentaryRoomInfo.roomId), "to_room_id");
                param.LIZJ("to_room_name", commentaryRoomInfo.title);
            }
        }
        param.LIZ(Integer.valueOf(room.getCompoundSceneType()), "dual_live_type");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder r5, com.bytedance.android.livesdkapi.depend.model.live.Room r6, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r7) {
        /*
            X.0Zxm r1 = com.ss.android.ugc.aweme.live.log.LiveLogParam.LJIIIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.String r0 = "builder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4 = 0
            if (r7 == 0) goto L1d
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController r0 = r7.extraRenderController()
            if (r0 == 0) goto L1d
            int r0 = r0.LJIIIZ()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L1d:
            r2 = 2
            r3 = 1
            if (r4 == 0) goto L86
            int r0 = r4.intValue()
            if (r0 != r3) goto L69
            java.lang.String r1 = "cam_temp_small"
        L29:
            java.lang.String r0 = "model_type"
            r5.appendParam(r0, r1)
            if (r7 == 0) goto L3f
            X.0ZOh r0 = r7.multiRenderController()
            if (r0 == 0) goto L3f
            java.util.Map r0 = r0.LJ()
            if (r0 == 0) goto L3f
            r5.appendParam(r0)
        L3f:
            if (r6 == 0) goto L66
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = r6.getStreamUrl()
            if (r0 == 0) goto L66
            int r0 = r0.streamOrientation
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            if (r1 == 0) goto L66
            int r0 = r1.intValue()
            if (r0 != r3) goto L5d
            java.lang.String r1 = "vertical"
        L57:
            java.lang.String r0 = "room_screen_type"
            r5.appendParam(r0, r1)
            return
        L5d:
            int r0 = r1.intValue()
            if (r0 != r2) goto L66
            java.lang.String r1 = "horizontal"
            goto L57
        L66:
            java.lang.String r1 = ""
            goto L57
        L69:
            int r0 = r4.intValue()
            if (r0 != r2) goto L72
            java.lang.String r1 = "cam_temp_left_right"
            goto L29
        L72:
            int r1 = r4.intValue()
            r0 = 3
            if (r1 != r0) goto L7c
            java.lang.String r1 = "cam_temp_floating"
            goto L29
        L7c:
            int r1 = r4.intValue()
            r0 = 4
            if (r1 != r0) goto L86
            java.lang.String r1 = "cam_temp_split"
            goto L29
        L86:
            java.lang.String r1 = "customize"
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt.LIZIZ(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient):void");
    }
}
