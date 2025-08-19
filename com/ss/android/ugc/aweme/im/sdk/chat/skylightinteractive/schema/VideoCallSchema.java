package com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema;

import X.C1733870v70;
import X.C1733890v72;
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
public final class VideoCallSchema extends BaseSessionAction {
    public static final C1733890v72 Companion = new Object() { // from class: X.0v72
    };

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.skylightinteractive.schema.BaseSessionAction
    public Task<Object> doAction(Context context, String schema, SessionInfo sessionInfo, Bundle extra) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(extra, "extra");
        String string = extra.getString("self_sticker_id");
        String string2 = extra.getString("other_sticker_id");
        String string3 = extra.getString("entrance_key", "");
        IMUser singleChatFromUser = sessionInfo.getSingleChatFromUser();
        Intrinsics.checkNotNull(string3);
        String string4 = extra.getString("enter_from", "chat");
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        StartIMSingleCallParams startIMSingleCallParams = new StartIMSingleCallParams(singleChatFromUser, null, null, false, string3, string4, 0, null, null, extra.getBoolean("is_game_call"), null, null, extra.getString("call_end_event_params"), new StartIMSingleCallParams.ApplyEffectParams(string, string2), null, null, new XrMobParams(XrMobEnterFrom.FEED_POP.getValue(), XrMobEnterMethod.FEED_POP.getValue(), null, null));
        RtcChatCallHelper.CallingCheckParams.Companion.getClass();
        RtcChatCallHelper.LJIIIZ(startIMSingleCallParams, C1733870v70.LIZ(sessionInfo), null);
        Task<Object> taskForResult = Task.forResult(null);
        Intrinsics.checkNotNullExpressionValue(taskForResult, "forResult(...)");
        return taskForResult;
    }
}
