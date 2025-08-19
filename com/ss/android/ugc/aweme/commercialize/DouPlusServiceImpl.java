package com.ss.android.ugc.aweme.commercialize;

import X.C21629519e6;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdStatus;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DouPlusServiceImpl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Aweme aweme, AwemeAdStatus awemeAdStatus, Exception exc, String enterFrom, String enterMethod, String medium, String orderType, long j, boolean z) {
        String aid;
        int i;
        int i2;
        String str;
        Map<String, String> mapLJJLIIIJLJLI;
        String authorUid;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(medium, "medium");
        Intrinsics.checkNotNullParameter(orderType, "orderType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        eventMapBuilderNewBuilder.appendParam("dou_plus_referer", enterFrom);
        String str2 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str2 = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str2);
        int i3 = 1;
        if (aweme != null && aweme.isMultiImage()) {
            i = 1;
        } else {
            i = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_photo", i);
        eventMapBuilderNewBuilder.appendParam("target_step", 1);
        eventMapBuilderNewBuilder.appendParam("dou_plus_medium", medium);
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_type", !z ? 1 : 0);
        if (z) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        eventMapBuilderNewBuilder.appendParam("dou_plus_entrance_level", i2);
        if (C21629519e6.LJJJJLL(aweme)) {
            str = "my_group";
        } else {
            str = "other_group";
        }
        eventMapBuilderNewBuilder.appendParam("dou_plus_serving_type", str);
        eventMapBuilderNewBuilder.appendParam("dou_plus_order_type", orderType);
        if (exc != null) {
            i3 = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_success", i3);
        eventMapBuilderNewBuilder.appendParam("duration", j);
        eventMapBuilderNewBuilder.appendParam("page_url", new ALambdaS855S0100000_24(awemeAdStatus, 439));
        if (exc instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) exc;
            eventMapBuilderNewBuilder.appendParam("err_code", apiServerException.getErrorCode());
            eventMapBuilderNewBuilder.appendParam("err_msg", apiServerException.getErrorMsg());
        }
        if (awemeAdStatus != null && (mapLJJLIIIJLJLI = awemeAdStatus.LJJLIIIJLJLI()) != null) {
            for (Map.Entry<String, String> entry : mapLJJLIIIJLJLI.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("douplus_item_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.DouPlusServiceImpl", "com.ss.android.ugc.aweme.commercialize.DouPlusServiceImpl", "sendDouPlusItemCheckEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/AwemeAdStatus;Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "0");
    }
}
