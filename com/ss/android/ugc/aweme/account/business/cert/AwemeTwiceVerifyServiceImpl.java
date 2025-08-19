package com.ss.android.ugc.aweme.account.business.cert;

import android.app.Activity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService;
import io.reactivex.Single;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AwemeTwiceVerifyServiceImpl implements AwemeTwiceVerifyService {
    public static volatile AwemeTwiceVerifyServiceImpl LIZIZ;
    public final /* synthetic */ AwemeTwiceVerifyManager LIZ = AwemeTwiceVerifyManager.LIZ;

    public static AwemeTwiceVerifyServiceImpl LIZLLL() {
        if (LIZIZ == null) {
            synchronized (AwemeTwiceVerifyServiceImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AwemeTwiceVerifyServiceImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService
    public final Single LIZ(Activity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZ(activity, str);
    }

    @Override // com.ss.android.ugc.aweme.account.service.AwemeTwiceVerifyService
    public final Single<String> LIZIZ(Activity activity, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZIZ(activity, str, str2);
    }

    public static AwemeTwiceVerifyService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AwemeTwiceVerifyService.class, false);
        if (serviceFromMap != null) {
            return (AwemeTwiceVerifyService) serviceFromMap;
        }
        return LIZLLL();
    }
}
