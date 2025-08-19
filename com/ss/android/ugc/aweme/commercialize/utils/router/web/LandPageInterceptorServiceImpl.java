package com.ss.android.ugc.aweme.commercialize.utils.router.web;

import X.AnonymousClass1980;
import X.C951620alJ;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.playable.PlayableServiceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class LandPageInterceptorServiceImpl implements LandPageInterceptorService {
    public static volatile LandPageInterceptorServiceImpl LIZ;

    public static LandPageInterceptorServiceImpl LJI() {
        if (LIZ == null) {
            synchronized (LandPageInterceptorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new LandPageInterceptorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static LandPageInterceptorService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(LandPageInterceptorService.class, false);
        if (serviceFromMap != null) {
            return (LandPageInterceptorService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService
    public final void LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C951620alJ.LIZ(0, context);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService
    public final void LIZIZ(Context context, Aweme aweme) {
        AnonymousClass1980.LJJLI(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService
    public final JSONObject LIZ(Context context, Aweme aweme) {
        return AnonymousClass1980.LJIIL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService
    public final void LIZLLL(Context context, Aweme aweme) {
        AnonymousClass1980.onRawAdEvent(context, "open_url_h5", aweme, AnonymousClass1980.LJIIL(context, aweme));
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.LandPageInterceptorService
    public final void LIZJ(Context context, Aweme aweme, Intent intent, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        PlayableServiceImpl.LJ().LIZIZ(context, AwemeRawAdExtensions.LIZIZ(aweme), intent, str);
    }
}
