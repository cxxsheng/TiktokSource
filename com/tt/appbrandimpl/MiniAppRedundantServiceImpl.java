package com.tt.appbrandimpl;

import X.AbstractC1566370qkq;
import X.C1554370qRU;
import X.C1554510qRi;
import X.C1558360qXv;
import X.C16X7;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService;
import com.ss.android.ugc.aweme.rewarded_ad.RewardedAdSdkService;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class MiniAppRedundantServiceImpl implements IMiniAppRedundantService {
    public static final Companion Companion = new Companion();
    public static volatile MiniAppRedundantServiceImpl singletonServiceImplInstanceOfSPI;

    public static final class Companion {
    }

    public static MiniAppRedundantServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (MiniAppRedundantServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new MiniAppRedundantServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService
    public void closeAnchorBaseActivity() {
        EventBusWrapper.post(new C16X7());
    }

    public static IMiniAppRedundantService createIMiniAppRedundantServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppRedundantService.class, z);
        if (serviceFromMap != null) {
            return (IMiniAppRedundantService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService
    public void startAdsAppActivity(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C1558360qXv.LIZIZ(context, url, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService
    public boolean openAdLynxLandingPage(Context context, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (obj instanceof AdInfo) {
            return RewardedAdSdkService.LIZ().openAdLynxPage(context, (AdInfo) obj);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService
    public boolean openAdOpenUrl(Context context, String schema, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (StringsKt__StringsJVMKt.startsWith$default(schema, "http", false, 2, null)) {
            C1554510qRi.LIZIZ(context, schema);
            return true;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(schema, "snssdk32", false, 2, null)) {
            return AbstractC1566370qkq.LJIILLIIL(ApplicationHolder.getApplication(), schema, false, null);
        }
        return AbstractC1566370qkq.LJIILLIIL(context, schema, false, null);
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService
    public boolean openAdOpenUrl(Context context, Object adInfoObj, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adInfoObj, "adInfoObj");
        if (adInfoObj instanceof AdInfo) {
            C1554370qRU c1554370qRU = new C1554370qRU(null, null, null, null, null, null, 4095);
            AdInfo adInfo = (AdInfo) adInfoObj;
            c1554370qRU.LIZIZ = adInfo.getLogExtra();
            c1554370qRU.LIZ = Long.valueOf(adInfo.getCreativeId());
            c1554370qRU.LIZJ = adInfo.getDownloadUrl();
            c1554370qRU.LIZLLL = adInfo.getPackageName();
            c1554370qRU.LJ = adInfo.getAppName();
            c1554370qRU.LJI = adInfo.getDownloadMode();
            c1554370qRU.LJII = adInfo.getLinkMode();
            c1554370qRU.LJIIJJI = adInfo.getOpenUrl();
            c1554370qRU.LJIIJ = 7;
            c1554370qRU.LJIIIIZZ = adInfo.getType();
            return AdContainerServiceProvider.LIZ().LJII(context, adInfo.getWebUrl(), adInfo.getWebTitle(), false, null, true, c1554370qRU, z);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0123  */
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppRedundantService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void addMiniAppAnchorEvent(java.lang.String r20, java.lang.String r21, java.lang.String r22, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.String, kotlin.Unit> r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.appbrandimpl.MiniAppRedundantServiceImpl.addMiniAppAnchorEvent(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function2):void");
    }
}
