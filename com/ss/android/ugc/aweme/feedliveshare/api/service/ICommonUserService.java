package com.ss.android.ugc.aweme.feedliveshare.api.service;

import X.C20679115pC;
import android.content.Context;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FlsInviteFriendResp;
import io.reactivex.Observable;
import kotlin.Deprecated;

@Deprecated(message = "废弃逻辑")
/* loaded from: classes38.dex */
public interface ICommonUserService {
    void LIZ(String str, boolean z, C20679115pC c20679115pC);

    void LIZIZ(Context context);

    Observable<FlsInviteFriendResp> inviteWithCallingPush(Long l, String str);
}
