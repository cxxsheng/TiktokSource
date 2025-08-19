package com.ss.android.ugc.aweme.goldbooster;

import X.C1147650frU;
import bolts.Task;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes19.dex */
public final class TopEntranceMobServiceImpl implements IHomeEntranceMobService {
    @Override // com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService
    public void mobLuckyBagEntranceInVisibleEvent() {
        Task.callInBackground(new Callable() { // from class: X.01cD
            @Override // java.util.concurrent.Callable
            public final Object call() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_lucky_bag_entrance_invisible", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "mobLuckyBagEntranceInVisibleEventIfNeed", "()V", "0");
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService
    public void mobEntranceBottomEvent(String str) {
        if (!C1147650frU.LIZJ) {
            C1147650frU.LIZJ = true;
            C1147650frU.LJII = str;
            ALog.i("HomeEntranceMobHelper", "mobEntranceBottomEvent is called, curCount = " + C1147650frU.LIZ() + ", entranceType = " + str);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("entrance_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_home_entrance_bottom", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "mobEntranceBottomEvent", "(Ljava/lang/String;)V", "0");
        }
    }

    public void mobEntranceTopLeftEvent(String str) {
        if (!C1147650frU.LIZ) {
            C1147650frU.LJFF = str;
            int iLIZ = C1147650frU.LIZ();
            C1147650frU.LIZ = true;
            ALog.i("HomeEntranceMobHelper", "mobEntranceTopLeftEvent is called, curCount = " + iLIZ + ", entranceType = " + str);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("entrance_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_home_entrance_top_left", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "mobEntranceTopLeftEvent", "(Ljava/lang/String;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IHomeEntranceMobService
    public void mobEntranceTopRightEvent(String str) {
        if (!C1147650frU.LIZIZ) {
            C1147650frU.LJI = str;
            int iLIZ = C1147650frU.LIZ();
            C1147650frU.LIZIZ = true;
            ALog.i("HomeEntranceMobHelper", "mobEntranceTopRightEvent is called, curCount = " + iLIZ + ", entranceType = " + str);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("entrance_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dylite_home_entrance_top_right", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "com.ss.android.ugc.aweme.utils.HomeEntranceMobHelper", "mobEntranceTopRightEvent", "(Ljava/lang/String;)V", "0");
        }
    }
}
