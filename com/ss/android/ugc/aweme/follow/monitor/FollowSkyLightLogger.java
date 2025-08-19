package com.ss.android.ugc.aweme.follow.monitor;

import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FollowSkyLightLogger {
    public static final FollowSkyLightLogger LIZ = new FollowSkyLightLogger();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SkyLightRequest {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SkyLightRequest[] $VALUES;
        public static final SkyLightRequest FollowListApi;
        public static final SkyLightRequest LiveFeedApi;
        public static final SkyLightRequest ProgramApi;
        public static final SkyLightRequest SkyLightLiveUserApi;
        public static final SkyLightRequest TopUserApi;
        public static final SkyLightRequest UnreadApi;

        public static EnumEntries<SkyLightRequest> getEntries() {
            return $ENTRIES;
        }

        public static SkyLightRequest[] values() {
            return (SkyLightRequest[]) $VALUES.clone();
        }

        static {
            SkyLightRequest skyLightRequest = new SkyLightRequest("LiveFeedApi", 0);
            LiveFeedApi = skyLightRequest;
            SkyLightRequest skyLightRequest2 = new SkyLightRequest("SkyLightLiveUserApi", 1);
            SkyLightLiveUserApi = skyLightRequest2;
            SkyLightRequest skyLightRequest3 = new SkyLightRequest("ProgramApi", 2);
            ProgramApi = skyLightRequest3;
            SkyLightRequest skyLightRequest4 = new SkyLightRequest("TopUserApi", 3);
            TopUserApi = skyLightRequest4;
            SkyLightRequest skyLightRequest5 = new SkyLightRequest("FollowListApi", 4);
            FollowListApi = skyLightRequest5;
            SkyLightRequest skyLightRequest6 = new SkyLightRequest("UnreadApi", 5);
            UnreadApi = skyLightRequest6;
            SkyLightRequest[] skyLightRequestArr = {skyLightRequest, skyLightRequest2, skyLightRequest3, skyLightRequest4, skyLightRequest5, skyLightRequest6};
            $VALUES = skyLightRequestArr;
            $ENTRIES = EnumEntriesKt.enumEntries(skyLightRequestArr);
        }

        public static SkyLightRequest valueOf(String str) {
            return (SkyLightRequest) Enum.valueOf(SkyLightRequest.class, str);
        }

        public SkyLightRequest(String str, int i) {
        }
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        CrashlyticsWrapper.log("follow_skylight_extra_log", msg);
    }
}
