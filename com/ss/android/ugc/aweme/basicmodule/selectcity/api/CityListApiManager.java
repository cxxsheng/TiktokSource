package com.ss.android.ugc.aweme.basicmodule.selectcity.api;

import X.C411650FyK;
import X.C979750bUg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.JvmStatic;
import retrofit2.http.GET;
import retrofit2.http.Query;

/* loaded from: classes2.dex */
public final class CityListApiManager {
    public static final CityListApi LIZ = (CityListApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).addInterceptors(C411650FyK.LIZ()).build().create(CityListApi.class);

    public interface CityListApi {
        @GET("/aweme/v1/city/list/")
        ListenableFuture<NearbyCities> getCities(@Query("location_permission") int i, @Query("pageType") int i2, @Query("enter_from") String str, @Query("channel_type") int i3);
    }

    @JvmStatic
    public static final NearbyCities LIZ(int i, NearbyPageType nearbyPageType, String str) {
        Integer numValueOf;
        ListenableFuture<NearbyCities> cities;
        try {
            boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
            if (nearbyPageType != null) {
                Map<String, NearbyPageType> map = C979750bUg.LIZ;
                numValueOf = Integer.valueOf(nearbyPageType.getServerCode());
            } else {
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = 0;
            }
            int iIntValue = numValueOf.intValue();
            CityListApi cityListApi = LIZ;
            if (cityListApi == null || (cities = cityListApi.getCities(zIsLocationEnabled ? 1 : 0, iIntValue, str, i)) == null) {
                return null;
            }
            return cities.get();
        } catch (ExecutionException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sel1.api.cit5", "gcit", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
            throw ModelChecker.getCompatibleException(e);
        }
    }
}
