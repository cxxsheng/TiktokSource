package com.ss.android.ugc.aweme.feed.skylight.utils;

import X.C141Y;
import X.C271630Ady;
import X.C939740aS9;
import com.bytedance.android.livesdk.vs.model.VSRoomLog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SkyLightLogger {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class ModuleName {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ModuleName[] $VALUES;
        public static final ModuleName CLUSTER;
        public static final ModuleName FOLLOWING;
        public static final ModuleName LIVE;
        public static final ModuleName MOST_LIVE;
        public static final ModuleName MOST_VISIT;
        public static final ModuleName RECENT_UPDATE;
        public static final ModuleName SPECIAL_FOLLOW;
        public static final ModuleName TOP;
        public final String value;

        public static EnumEntries<ModuleName> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static ModuleName[] values() {
            return (ModuleName[]) $VALUES.clone();
        }

        static {
            ModuleName moduleName = new ModuleName("LIVE", 0, "live");
            LIVE = moduleName;
            ModuleName moduleName2 = new ModuleName("MOST_VISIT", 1, "most_visit");
            MOST_VISIT = moduleName2;
            ModuleName moduleName3 = new ModuleName("TOP", 2, "top");
            TOP = moduleName3;
            ModuleName moduleName4 = new ModuleName("FOLLOWING", 3, "following");
            FOLLOWING = moduleName4;
            ModuleName moduleName5 = new ModuleName("MOST_LIVE", 4, "most_live");
            MOST_LIVE = moduleName5;
            ModuleName moduleName6 = new ModuleName("RECENT_UPDATE", 5, "recent_update");
            RECENT_UPDATE = moduleName6;
            ModuleName moduleName7 = new ModuleName("SPECIAL_FOLLOW", 6, "special_follow");
            SPECIAL_FOLLOW = moduleName7;
            ModuleName moduleName8 = new ModuleName("CLUSTER", 7, "cluster");
            CLUSTER = moduleName8;
            ModuleName[] moduleNameArr = {moduleName, moduleName2, moduleName3, moduleName4, moduleName5, moduleName6, moduleName7, moduleName8};
            $VALUES = moduleNameArr;
            $ENTRIES = EnumEntriesKt.enumEntries(moduleNameArr);
        }

        public static ModuleName valueOf(String str) {
            return (ModuleName) Enum.valueOf(ModuleName.class, str);
        }

        public ModuleName(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class NoticeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ NoticeType[] $VALUES;
        public static final NoticeType LIVE;
        public static final NoticeType SPECIAL_FOLLOW;
        public static final NoticeType UNREAD;
        public final String value;

        public static EnumEntries<NoticeType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static NoticeType[] values() {
            return (NoticeType[]) $VALUES.clone();
        }

        static {
            NoticeType noticeType = new NoticeType("LIVE", 0, "live");
            LIVE = noticeType;
            NoticeType noticeType2 = new NoticeType("UNREAD", 1, "unread");
            UNREAD = noticeType2;
            NoticeType noticeType3 = new NoticeType("SPECIAL_FOLLOW", 2, "special_follow");
            SPECIAL_FOLLOW = noticeType3;
            NoticeType[] noticeTypeArr = {noticeType, noticeType2, noticeType3};
            $VALUES = noticeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(noticeTypeArr);
        }

        public static NoticeType valueOf(String str) {
            return (NoticeType) Enum.valueOf(NoticeType.class, str);
        }

        public NoticeType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class PageType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PageType[] $VALUES;
        public static final PageType EXTEND_SCREEN;
        public static final PageType LIVESDK_DRAWER;
        public static final PageType NORMAL;
        public final String value;

        public static EnumEntries<PageType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static PageType[] values() {
            return (PageType[]) $VALUES.clone();
        }

        static {
            PageType pageType = new PageType("LIVESDK_DRAWER", 0, "livesdk_drawer");
            LIVESDK_DRAWER = pageType;
            PageType pageType2 = new PageType("EXTEND_SCREEN", 1, "extend_screen");
            EXTEND_SCREEN = pageType2;
            PageType pageType3 = new PageType("NORMAL", 2, LiveAudienceAvatarConfig.DEFAULT);
            NORMAL = pageType3;
            PageType[] pageTypeArr = {pageType, pageType2, pageType3};
            $VALUES = pageTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
        }

        public static PageType valueOf(String str) {
            return (PageType) Enum.valueOf(PageType.class, str);
        }

        public PageType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("enter_method", "manual_show");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightBtnShow", "()V", "0");
    }

    public static void LJ(int i, String direction) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cover");
        eventMapBuilderNewBuilder.appendParam("draw_direction", direction);
        eventMapBuilderNewBuilder.appendParam("is_draw_to_end", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_draw_message_window", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightSlide", "(Ljava/lang/String;I)V", "0");
    }

    public static void LJFF(Room room, String requestId) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        VSRoomLog vSRoomLogBuildVSRoomLog = VSRoomLog.LJJIL.buildVSRoomLog(room);
        vSRoomLogBuildVSRoomLog.getClass();
        vSRoomLogBuildVSRoomLog.LIZ = requestId;
        String log_pb = room.getLog_pb();
        if (log_pb == null) {
            log_pb = "";
        }
        vSRoomLogBuildVSRoomLog.LIZIZ = log_pb;
        for (Map.Entry entry : ((HashMap) vSRoomLogBuildVSRoomLog.LIZIZ()).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), (String) entry.getValue());
        }
        C271630Ady c271630Ady = new C271630Ady();
        c271630Ady.LIZIZ = "homepage_follow";
        c271630Ady.LIZJ = "live_cover";
        c271630Ady.LJI = "click";
        for (Map.Entry entry2 : ((HashMap) c271630Ady.LIZJ()).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry2.getKey(), (String) entry2.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("vs_livesdk_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightVSShow", "(Ljava/lang/String;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(int i, int i2, String enterMethod, List roomList) {
        Long lValueOf;
        Room roomLIZJ;
        Room roomLIZJ2;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(roomList, "roomList");
        Iterator it = roomList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            if (((C141Y) it.next()).LIZ()) {
                i3++;
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("anchor_pool_num", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_skylight_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightShow", "(Ljava/lang/String;Ljava/util/List;II)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder2.appendParam("enter_method", enterMethod);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(roomList, 10));
        Iterator it2 = roomList.iterator();
        while (it2.hasNext()) {
            C141Y c141y = (C141Y) it2.next();
            HashMap map = new HashMap();
            if (c141y.LIZ == 1) {
                C939740aS9 c939740aS9 = c141y.LIZIZ;
                String ownerUserIdString = null;
                if (c939740aS9 != null && (roomLIZJ2 = c939740aS9.LIZJ()) != null) {
                    lValueOf = Long.valueOf(roomLIZJ2.getId());
                } else {
                    lValueOf = null;
                }
                map.put("room_id", String.valueOf(lValueOf));
                C939740aS9 c939740aS92 = c141y.LIZIZ;
                if (c939740aS92 != null && (roomLIZJ = c939740aS92.LIZJ()) != null) {
                    ownerUserIdString = roomLIZJ.getOwnerUserIdString();
                }
                map.put("anchor_id", String.valueOf(ownerUserIdString));
            }
            arrayList.add(map);
        }
        eventMapBuilderNewBuilder2.appendParam("skylight_cell_list", arrayList);
        eventMapBuilderNewBuilder2.appendParam("cell_num", roomList.size());
        eventMapBuilderNewBuilder2.appendParam("is_special_follow", i);
        eventMapBuilderNewBuilder2.appendParam("live_num", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_open", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightShow", "(Ljava/lang/String;Ljava/util/List;II)V", "0");
        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder3.appendParam("enter_from_merge", "homepage_follow");
        eventMapBuilderNewBuilder3.appendParam("enter_method", "live_cover");
        eventMapBuilderNewBuilder3.appendParam("room_number", i3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_skylight_room_number", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightShow", "(Ljava/lang/String;Ljava/util/List;II)V", "0");
    }

    public static void LIZIZ(int i, int i2, String str, long j, String moduleName, Boolean bool, boolean z, String pageType, String str2, Map map, int i3, String cellType) {
        boolean z2;
        String str3;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        eventMapBuilderNewBuilder.appendParam("page_type", pageType);
        eventMapBuilderNewBuilder.appendParam("cell_num", i3);
        if (i >= 0) {
            eventMapBuilderNewBuilder.appendParam("cell_rank", i + 1);
        }
        if (i2 >= 0) {
            eventMapBuilderNewBuilder.appendParam("module_rank", i2 + 1);
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            if (j != 0) {
                str3 = "live";
            } else {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("notice_type", str3);
            if (j != 0) {
                eventMapBuilderNewBuilder.appendParam("room_id", j);
            }
        }
        if (StringUtilKt.isNotNullOrEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("notice_type", str2);
        }
        eventMapBuilderNewBuilder.appendParam("is_fold", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_top", z ? 1 : 0);
        if (cellType.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("cell_type", cellType);
        }
        if (map != null && (!map.isEmpty())) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_cell_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightCellClick", "(IILjava/lang/String;JILjava/lang/String;Ljava/lang/Boolean;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(int i, int i2, String str, long j, String moduleName, Boolean bool, boolean z, String pageType, String str2, Map map, int i3, String cellType) {
        boolean z2;
        String str3;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        eventMapBuilderNewBuilder.appendParam("page_type", pageType);
        eventMapBuilderNewBuilder.appendParam("cell_num", i3);
        if (i >= 0) {
            eventMapBuilderNewBuilder.appendParam("cell_rank", i + 1);
        }
        if (i2 >= 0) {
            eventMapBuilderNewBuilder.appendParam("module_rank", i2 + 1);
        }
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2) {
            eventMapBuilderNewBuilder.appendParam("author_id", str);
            if (j != 0) {
                str3 = "live";
            } else {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("notice_type", str3);
            if (j != 0) {
                eventMapBuilderNewBuilder.appendParam("room_id", j);
            }
        }
        if (StringUtilKt.isNotNullOrEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("notice_type", str2);
        }
        eventMapBuilderNewBuilder.appendParam("is_fold", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("is_top", z ? 1 : 0);
        if (cellType.length() > 0) {
            eventMapBuilderNewBuilder.appendParam("cell_type", cellType);
        }
        if (map != null && (!map.isEmpty())) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_cell_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightCellShow", "(IILjava/lang/String;JILjava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;ILjava/lang/String;)V", "0");
    }
}
