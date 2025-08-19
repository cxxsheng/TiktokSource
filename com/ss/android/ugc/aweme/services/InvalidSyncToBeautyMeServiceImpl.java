package com.ss.android.ugc.aweme.services;

import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class InvalidSyncToBeautyMeServiceImpl implements ISyncToBeautyMeService {
    @Override // com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService
    public boolean canSyncToBeautyMe(Aweme aweme) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService
    public void refreshBeautyMeAccountStatus() {
    }

    @Override // com.ss.android.ugc.aweme.services.video.ISyncToBeautyMeService
    public Disposable syncToBeautyMe(Activity activity, Aweme aweme, ISyncToBeautyMeService.MobParams mobParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        return null;
    }
}
