package com.ss.android.ugc.aweme.commercialize.crash;

import X.C21380418f1;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CommercializeCrashDataManagerServiceImpl implements ICommercializeCrashDataManagerService {
    public static volatile CommercializeCrashDataManagerServiceImpl LIZ;

    public static CommercializeCrashDataManagerServiceImpl LIZJ() {
        if (LIZ == null) {
            synchronized (CommercializeCrashDataManagerServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new CommercializeCrashDataManagerServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static ICommercializeCrashDataManagerService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeCrashDataManagerService.class, false);
        if (serviceFromMap != null) {
            return (ICommercializeCrashDataManagerService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void LIZ(Aweme aweme) {
        C21380418f1.LIZ.getClass();
        C21380418f1.LIZIZ(2, aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onBind(Object obj) {
        C21380418f1.LIZ.getClass();
        C21380418f1.LIZIZ(0, obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onPagePause(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C21380418f1.LIZ.onPagePause(pageType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onPageResume(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C21380418f1.LIZ.onPageResume(pageType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void onSelected(Object obj) {
        C21380418f1.LIZ.getClass();
        C21380418f1.LIZIZ(1, obj);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void unRegisterPage(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C21380418f1.LIZ.unRegisterPage(pageType);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.crash.ICommercializeCrashDataManagerService
    public final void registerPage(String pageType, ICommercializeCrashDataRecorder<?> recorder) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        C21380418f1.LIZ.registerPage(pageType, recorder);
    }
}
