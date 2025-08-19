package com.ss.android.ugc.aweme.teen.commonfeed.utils;

import X.C1298460jmj;
import X.C1309370k4K;
import X.C1972707hK;
import X.C882420Ycn;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class ShareMobHelper {
    public final Fragment LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final MobParams LJ;
    public final Lazy LJFF;

    public final void LIZJ() {
        Integer numValueOf;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderLIZ = LIZ();
        eventMapBuilderLIZ.appendParam("platform", "copy");
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            numValueOf = Integer.valueOf(aweme.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderLIZ.appendParam("aweme_type", numValueOf);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_video_share_click", mapBuilder);
    }

    public final EventMapBuilder LIZ() {
        String str;
        String aid;
        String authorUid;
        String requestId;
        HashMap<String, String> mobParams;
        String str2;
        HashMap<String, String> mobParams2;
        String strLIZ;
        HashMap<String, String> extraMob;
        HashMap<String, String> extraMob2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MobParams mobParams3 = this.LJ;
        if (mobParams3 != null && (extraMob2 = mobParams3.getExtraMob()) != null) {
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraMob2);
        }
        MobParams mobParams4 = this.LJ;
        if (mobParams4 == null || (extraMob = mobParams4.getExtraMob()) == null || (str = extraMob.get("is_fullscreen")) == null) {
            str = ProfileManager.VERSION;
        }
        Aweme aweme = this.LIZIZ;
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.LIZIZ;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = this.LIZIZ;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId));
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", str);
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.LJFF.getValue()) ? 1 : 0);
        Aweme aweme4 = this.LIZIZ;
        if (aweme4 != null && (strLIZ = C1309370k4K.LIZ(aweme4, "search_attach_info")) != null) {
            eventMapBuilderNewBuilder.appendParam("search_attach_info", strLIZ);
        }
        Aweme aweme5 = this.LIZIZ;
        if (aweme5 != null && (mobParams = aweme5.getMobParams()) != null && (str2 = mobParams.get("inner_rank")) != null && str2.length() != 0) {
            Aweme aweme6 = this.LIZIZ;
            if (aweme6 != null && (mobParams2 = aweme6.getMobParams()) != null) {
                str3 = mobParams2.get("inner_rank");
            }
            eventMapBuilderNewBuilder.appendParam("inner_rank", str3);
        }
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public final void LIZIZ(String status, String duration) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(duration, "duration");
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderLIZ = LIZ();
        eventMapBuilderLIZ.appendParam("end_status", status);
        eventMapBuilderLIZ.appendParam("duration", duration);
        Map<String, String> mapBuilder = eventMapBuilderLIZ.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_download_end", mapBuilder);
    }

    public ShareMobHelper(Fragment fragment, Aweme aweme, String enterFrom, String enterMethod, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = fragment;
        this.LIZIZ = aweme;
        this.LIZJ = enterFrom;
        this.LIZLLL = enterMethod;
        this.LJ = mobParams;
        this.LJFF = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 752));
    }
}
