package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C1733870v70;
import X.C1733880v71;
import android.content.Context;
import android.os.Bundle;
import bolts.Task;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class AudioCallSchema extends BaseSessionAction {
    public static final C1733880v71 Companion = new Object() { // from class: X.0v71
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction
    public Task<Object> doAction(Context context, String schema, SessionInfo sessionInfo, Bundle extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        String string = extra.getString("entrance_key", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = extra.getString("enter_from", "chat");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        StartIMSingleCallParams startIMSingleCallParams = new StartIMSingleCallParams(singleChatFromUser, null, null, false, string, string2, 1, null, extra.getString("is_online"), extra.getBoolean("is_game_call"), null, null, extra.getString("call_end_event_params"), null, null, null, new XrMobParams(XrMobEnterFrom.FEED_POP.getValue(), XrMobEnterMethod.FEED_POP.getValue(), null, null));
        RtcChatCallHelper.CallingCheckParams.Companion.getClass();
        RtcChatCallHelper.LJIIIZ(startIMSingleCallParams, C1733870v70.LIZ(sessionInfo), null);
        Task<Object> taskForResult = Task.forResult(null);
        Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
        return taskForResult;
    }
}
