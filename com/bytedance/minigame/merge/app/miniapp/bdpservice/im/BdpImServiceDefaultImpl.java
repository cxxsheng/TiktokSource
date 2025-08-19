package com.bytedance.minigame.merge.app.miniapp.bdpservice.im;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class BdpImServiceDefaultImpl implements BdpImService {
    @Override // com.bytedance.minigame.merge.app.miniapp.bdpservice.im.BdpImService
    public void showImLocalInnerPush(String title, String description, String avatarUrl, String scheme, String businessType) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(avatarUrl, "avatarUrl");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
    }
}
