package com.ss.android.ugc.aweme.commercialize.crash;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommercializeCrashDataManagerService implements ICommercializeCrashDataManagerService {
    public static final CommercializeCrashDataManagerService INSTANCE = new CommercializeCrashDataManagerService();
    public final /* synthetic */ ICommercializeCrashDataManagerService LIZ = CommercializeCrashDataManagerServiceImpl.LIZIZ();

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void LIZ(Aweme aweme) {
        this.LIZ.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onBind(Object obj) {
        this.LIZ.onBind(obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public void onPagePause(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.onPagePause(pageType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public void onPageResume(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.onPageResume(pageType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onSelected(Object obj) {
        this.LIZ.onSelected(obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public void registerPage(String pageType, ICommercializeCrashDataRecorder<?> recorder) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        this.LIZ.registerPage(pageType, recorder);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public void unRegisterPage(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ.unRegisterPage(pageType);
    }
}
