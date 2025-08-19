package com.ss.android.ugc.aweme.hotsoon.social.api;

import android.content.Context;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes52.dex */
public final class HtsSocialServiceDefault implements IHtsSocialService {
    public boolean canShowCameraButton(String str) {
        return false;
    }

    public boolean canShowGreetButton(User user) {
        return false;
    }

    public void dismissCameraButtonPopView() {
    }

    @Override // com.ss.android.ugc.aweme.hotsoon.social.api.IHtsSocialService
    public void sendGreetMsg(Context context, User user, String str, boolean z) {
    }
}
