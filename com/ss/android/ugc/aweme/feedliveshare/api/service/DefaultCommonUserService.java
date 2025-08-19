package com.ss.android.ugc.aweme.feedliveshare.api.service;

import X.C20679115pC;
import android.content.Context;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FlsInviteFriendResp;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class DefaultCommonUserService implements ICommonUserService {
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService
    public final void LIZ(String str, boolean z, C20679115pC c20679115pC) {
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService
    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.ICommonUserService
    public final Observable<FlsInviteFriendResp> inviteWithCallingPush(Long l, String str) {
        return null;
    }
}
