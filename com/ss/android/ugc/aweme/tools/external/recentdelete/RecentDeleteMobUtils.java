package com.ss.android.ugc.aweme.tools.external.recentdelete;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.tools.external.recentdelete.network.RecentDeleteManagementMode;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RecentDeleteMobUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(702));

    public static IAVMobService LIZ() {
        return (IAVMobService) LIZ.getValue();
    }

    public static void LIZIZ(Integer num, List list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        long j;
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Integer numValueOf = null;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
            } else {
                arrayList = null;
            }
            eventMapBuilderNewBuilder.appendParam("item_id", arrayList);
            if (list != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AwemeStatus status = ((Aweme) it2.next()).getStatus();
                    if (status != null) {
                        j = status.softExpireTime;
                    } else {
                        j = 0;
                    }
                    arrayList2.add(Integer.valueOf((int) ((j + 86399) / 86400)));
                }
            } else {
                arrayList2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("remain_day", arrayList2);
            RecentDeleteManagementMode recentDeleteManagementMode = RecentDeleteManagementMode.MANAGE;
            int mode = recentDeleteManagementMode.getMode();
            if (num != null && num.intValue() == mode) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_multiple_choice", i);
            int mode2 = recentDeleteManagementMode.getMode();
            if (num != null && num.intValue() == mode2) {
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                }
                eventMapBuilderNewBuilder.appendParam("item_cnt", numValueOf);
            }
            iAVMobServiceLIZ.onEventV3("recycle_bin_item_delete", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZLLL(Integer num, List list) {
        ArrayList arrayList;
        ArrayList arrayList2;
        int i;
        long j;
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Integer numValueOf = null;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
            } else {
                arrayList = null;
            }
            eventMapBuilderNewBuilder.appendParam("item_id", arrayList);
            if (list != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AwemeStatus status = ((Aweme) it2.next()).getStatus();
                    if (status != null) {
                        j = status.softExpireTime;
                    } else {
                        j = 0;
                    }
                    arrayList2.add(Integer.valueOf((int) ((j + 86399) / 86400)));
                }
            } else {
                arrayList2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("remain_day", arrayList2);
            RecentDeleteManagementMode recentDeleteManagementMode = RecentDeleteManagementMode.MANAGE;
            int mode = recentDeleteManagementMode.getMode();
            if (num != null && num.intValue() == mode) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_multiple_choice", i);
            int mode2 = recentDeleteManagementMode.getMode();
            if (num != null && num.intValue() == mode2) {
                if (list != null) {
                    numValueOf = Integer.valueOf(list.size());
                }
                eventMapBuilderNewBuilder.appendParam("item_cnt", numValueOf);
            }
            iAVMobServiceLIZ.onEventV3("recycle_bin_item_reset", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZJ(int i, String str, boolean z) {
        int i2;
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_multiple_choice", i2);
            eventMapBuilderNewBuilder.appendParam("item_id", str);
            eventMapBuilderNewBuilder.appendParam("remain_day", i);
            iAVMobServiceLIZ.onEventV3("recycle_bin_item_click", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJ(List list, Integer num, Boolean bool) {
        ArrayList arrayList;
        int i;
        long j;
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            ArrayList arrayList2 = null;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Aweme) it.next()).getAid());
                }
            } else {
                arrayList = null;
            }
            eventMapBuilderNewBuilder.appendParam("item_id", arrayList);
            if (list != null) {
                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    AwemeStatus status = ((Aweme) it2.next()).getStatus();
                    if (status != null) {
                        j = status.softExpireTime;
                    } else {
                        j = 0;
                    }
                    arrayList2.add(Integer.valueOf((int) ((j + 86399) / 86400)));
                }
            }
            eventMapBuilderNewBuilder.appendParam("remain_day", arrayList2);
            int mode = RecentDeleteManagementMode.MANAGE.getMode();
            if (num != null && num.intValue() == mode) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_multiple_choice", i);
            eventMapBuilderNewBuilder.appendParam("is_select_all", Intrinsics.areEqual(bool, Boolean.TRUE) ? 1 : 0);
            iAVMobServiceLIZ.onEventV3("recycle_bin_delete_confirm", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJI(int i, long j, Integer num, String str) {
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", i);
            eventMapBuilderNewBuilder.appendParam("view_scene", "entrance");
            if (num != null) {
                eventMapBuilderNewBuilder.appendParam("error_code", num.intValue());
            }
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("error_msg", str);
            }
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            iAVMobServiceLIZ.onEventV3("recycle_works_view_performance", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LJFF(long j, List aid, int i, int i2, String scene, Integer num, String str) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(scene, "scene");
        IAVMobService iAVMobServiceLIZ = LIZ();
        if (iAVMobServiceLIZ != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", i2);
            eventMapBuilderNewBuilder.appendParam("action_scene", scene);
            eventMapBuilderNewBuilder.appendParam("action", i);
            if (num != null) {
                eventMapBuilderNewBuilder.appendParam("error_code", num.intValue());
            }
            if (str != null) {
                eventMapBuilderNewBuilder.appendParam("error_msg", str);
            }
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            eventMapBuilderNewBuilder.appendParam("aweme_id_list", aid);
            iAVMobServiceLIZ.onEventV3("recycle_works_action_performance", eventMapBuilderNewBuilder.builder());
        }
    }
}
