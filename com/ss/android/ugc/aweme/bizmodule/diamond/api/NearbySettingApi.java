package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import X.AnonymousClass0114;
import X.C1002590c5W;
import X.C411650FyK;
import X.C976390bPG;
import X.C979750bUg;
import X.C993860brR;
import X.C993880brT;
import X.C993910brW;
import X.InterfaceC994440bsN;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.locallife.aweme.groupon.container.api.NearbyPageConfig;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyConnectMonitorInterceptor;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyNetRetryInterceptor;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.QueryMap;

/* loaded from: classes17.dex */
public final class NearbySettingApi {
    public static final RetrofitApi LIZ;
    public static final PreloadApi LIZIZ;
    public static final NearbyNetRetryInterceptor LIZJ;
    public static final NearbyConnectMonitorInterceptor LIZLLL;

    public interface PreloadApi {
        @GET("/aweme/v1/nearby/settings/")
        Observable<NearbySettingResponse> fetchNearbySetting(@QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
    }

    public interface RetrofitApi {
        @GET("/aweme/v1/nearby/settings/")
        Observable<NearbySettingResponse> fetchNearbySetting(@QueryMap Map<String, Object> map, @HeaderMap Map<String, String> map2);
    }

    static {
        ArrayList arrayList = new ArrayList(C411650FyK.LIZ());
        if (C993880brT.LIZ) {
            NearbyNetRetryInterceptor nearbyNetRetryInterceptor = new NearbyNetRetryInterceptor();
            LIZJ = nearbyNetRetryInterceptor;
            arrayList.add(nearbyNetRetryInterceptor);
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        NearbyConnectMonitorInterceptor nearbyConnectMonitorInterceptor = new NearbyConnectMonitorInterceptor();
        LIZLLL = nearbyConnectMonitorInterceptor;
        arrayList2.add(nearbyConnectMonitorInterceptor);
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        String str = CommonConstants.LIZIZ;
        LIZ = (RetrofitApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(str).addInterceptors(arrayList2).build().create(RetrofitApi.class);
        LIZIZ = (PreloadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(str).addInterceptors(arrayList).build().create(PreloadApi.class);
    }

    public static int LIZIZ(NearbyPageType nearbyPageType) {
        InterfaceC994440bsN interfaceC994440bsNLIZIZ = C1002590c5W.LIZIZ(nearbyPageType);
        if (!C993860brR.LIZ && !interfaceC994440bsNLIZIZ.LIZ()) {
            return 0;
        }
        return 2;
    }

    public static Observable<NearbySettingResponse> LIZ(C993910brW c993910brW, NearbyPageType nearbyPageType, boolean z) throws InterruptedException {
        boolean z2;
        String strDiamondTransParam;
        c993910brW.LJIJJLI(NearbyUtils.LIZIZ());
        Map<String, NearbyPageType> map = C979750bUg.LIZ;
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        c993910brW.LJIL(nearbyPageType.getServerCode());
        int iLIZ = c993910brW.LIZ();
        int iLIZIZ = c993910brW.LIZIZ();
        if (iLIZ == 0 && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        c993910brW.LIZLLL(z2);
        NewNearbyUndertakeManager newNearbyUndertakeManager = NewNearbyUndertakeManager.getInstance(nearbyPageType);
        if (newNearbyUndertakeManager != null) {
            c993910brW.LJIIIIZZ(newNearbyUndertakeManager.getCommonTransInfo());
        }
        if (iLIZIZ != 0 && !z) {
            c993910brW.LJFF(0);
        }
        NearbyPageConfig.Companion.getClass();
        NearbyPageConfig nearbyPageConfigLIZ = C976390bPG.LIZ(nearbyPageType);
        if (nearbyPageConfigLIZ == null) {
            strDiamondTransParam = "";
        } else {
            strDiamondTransParam = nearbyPageConfigLIZ.diamondTransParam();
        }
        c993910brW.LJJIJ(strDiamondTransParam);
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.MALL_DIAMOND);
        if (mapLIZ == null) {
            mapLIZ = new HashMap<>();
        }
        CrashlyticsWrapper.log("use new settings query");
        Observable<NearbySettingResponse> observableFetchNearbySetting = LIZ.fetchNearbySetting(c993910brW.LJJIJIIJI(), mapLIZ);
        if (AnonymousClass0114.LIZIZ) {
            Thread.sleep(AnonymousClass0114.LIZ * 1000);
        }
        return observableFetchNearbySetting;
    }
}
