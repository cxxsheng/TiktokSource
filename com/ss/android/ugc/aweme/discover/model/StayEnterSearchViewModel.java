package com.ss.android.ugc.aweme.discover.model;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.search.mob.StayEnterSearchMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class StayEnterSearchViewModel extends ViewModel {
    public long enterTime;
    public long inputEndTime;
    public long inputStartTime;
    public boolean isSearch;
    public long leaveTime;
    public String originQuery;
    public long searchEndTime;
    public long searchStartTime;
    public String enterMethod = "";
    public String enterFrom = "";
    public String sugSessionId = "";
    public String groupId = "";
    public String realQuery = "";
    public String leavePage = "";
    public boolean firstInput = true;

    public final void cl1() {
        this.firstInput = false;
    }

    public final long Yk1() {
        return this.enterTime;
    }

    public final boolean Zk1() {
        return this.firstInput;
    }

    public final void al1() {
        String str;
        StayEnterSearchMobEvent stayEnterSearchMobEvent = new StayEnterSearchMobEvent();
        String param = this.sugSessionId;
        Intrinsics.checkNotNullParameter(param, "param");
        stayEnterSearchMobEvent.LJJI("sug_session_id", param);
        stayEnterSearchMobEvent.LJJJLZIJ(this.enterMethod);
        stayEnterSearchMobEvent.LJJIJIIJI(this.enterFrom);
        stayEnterSearchMobEvent.LJJIJIL(this.groupId);
        stayEnterSearchMobEvent.LJJJLIIL(this.leaveTime - this.enterTime);
        String param2 = this.realQuery;
        Intrinsics.checkNotNullParameter(param2, "param");
        stayEnterSearchMobEvent.LJJI("raw_query", param2);
        String param3 = this.leavePage;
        Intrinsics.checkNotNullParameter(param3, "param");
        stayEnterSearchMobEvent.LJJI("leave_page", param3);
        if (this.isSearch) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        stayEnterSearchMobEvent.LJJI("is_search", str);
        String str2 = this.originQuery;
        if (str2 != null) {
            String param4 = this.realQuery;
            Intrinsics.checkNotNullParameter(param4, "param");
            stayEnterSearchMobEvent.LJJI("query", param4);
            stayEnterSearchMobEvent.LJJI("raw_query", str2);
        }
        long j = this.inputEndTime;
        long j2 = this.inputStartTime;
        long j3 = j - j2;
        if (j3 > 0 && j2 != 0) {
            stayEnterSearchMobEvent.LJJI("input_time", String.valueOf(j3));
        } else {
            stayEnterSearchMobEvent.LJJI("input_time", String.valueOf(0L));
        }
        long j4 = this.searchEndTime;
        long j5 = this.searchStartTime;
        long j6 = j4 - j5;
        if (j6 > 0 && j5 != 0) {
            stayEnterSearchMobEvent.LJJI("search_time", String.valueOf(j6));
        } else {
            stayEnterSearchMobEvent.LJJI("search_time", String.valueOf(0L));
        }
        stayEnterSearchMobEvent.post();
        this.originQuery = null;
        this.realQuery = "";
        this.isSearch = false;
        this.inputStartTime = 0L;
        this.inputEndTime = 0L;
        this.firstInput = true;
        this.searchStartTime = 0L;
        this.searchEndTime = 0L;
    }

    public final void bl1(long j) {
        this.enterTime = j;
    }

    public final void el1(long j) {
        this.inputEndTime = j;
    }

    public final void fl1(long j) {
        this.inputStartTime = j;
    }

    public final void hl1(long j) {
        this.leaveTime = j;
    }

    public final void il1(String str) {
        this.originQuery = str;
    }

    public final void kl1(boolean z) {
        this.isSearch = z;
    }

    public final void ll1(long j) {
        this.searchEndTime = j;
    }

    public final void ml1(long j) {
        this.searchStartTime = j;
    }

    public final void dl1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.groupId = str;
    }

    public final void gl1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.leavePage = str;
    }

    public final void jl1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.realQuery = str;
    }

    public final void nl1(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sugSessionId = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }
}
