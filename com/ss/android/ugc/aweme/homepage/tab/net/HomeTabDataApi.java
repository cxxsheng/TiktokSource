package com.ss.android.ugc.aweme.homepage.tab.net;

import X.C21293118Ek;
import X.C777280UUh;
import X.C777290UUi;
import X.C806920VeJ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl$doReportData$1$3;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import retrofit2.http.QueryMap;

/* loaded from: classes13.dex */
public final class HomeTabDataApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface Api {
        @GET("/aweme/homepage/sidebar_data/")
        ListenableFuture<String> getSideBarDynamicData(@Header("x-tt-request-tag") String str, @Query("business_id_list") String str2, @QueryMap Map<String, String> map);

        @POST("/aweme/homepage/render/")
        ListenableFuture<String> postHomeTabData(@Header("x-tt-request-tag") String str, @Query("is_click_agree_privacy") boolean z, @Query("client_ability") int i, @Query("client_mode") int i2, @Query(MiPushCommandMessage.KEY_REASON) String str2, @Query("req_interval") long j, @Body C21293118Ek c21293118Ek, @Query("sec_uid") String str3);

        @POST("/aweme/homepage/report/")
        ListenableFuture<String> reportHomeTab(@Header("x-tt-request-tag") String str, @Body C777280UUh c777280UUh);
    }

    public static String LIZ(BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter) {
        try {
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(bDNetworkTagContextProviderAdapter).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            return (String) second;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tab.ne.hom13", "gretag", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("HomeTabDataApi", "RequestTag e:" + e);
            return "";
        }
    }

    public static void LIZIZ(int i, Integer num, boolean z, Object obj, List bottomTabs, List showTopTabs, List unshowTopTabs, List list, List list2, List list3, HomeDataServiceImpl$doReportData$1$3 provider) {
        Intrinsics.checkNotNullParameter(bottomTabs, "bottomTabs");
        Intrinsics.checkNotNullParameter(showTopTabs, "showTopTabs");
        Intrinsics.checkNotNullParameter(unshowTopTabs, "unshowTopTabs");
        Intrinsics.checkNotNullParameter(provider, "provider");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("aweme.snssdk.com");
        Api api = (Api) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(Api.class);
        C777280UUh c777280UUh = new C777280UUh(Integer.valueOf(i), num, Boolean.valueOf(z), obj, bottomTabs, new C777290UUi(showTopTabs, unshowTopTabs), list, list2, null, list3);
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[HomeTabDataApi]reportHomeTab() ");
        sb2.append(c777280UUh);
        c806920VeJ.LIZLLL("Remote", StringBuilderCache.release(sb2));
        Futures.addCallback(api.reportHomeTab(LIZ(provider), c777280UUh), new FutureCallback<String>() { // from class: X.0VeI
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(String str) {
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[HomeTabDataApi]reportHomeTab success: ");
                sb3.append(str);
                c806920VeJ2.LIZLLL("Remote", StringBuilderCache.release(sb3));
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[HomeTabDataApi]reportHomeTab failed: ");
                sb3.append(t2.getMessage());
                c806920VeJ2.LIZ("Remote", StringBuilderCache.release(sb3));
                EnsureManager.ensureNotReachHere(t2, "reportHomeTab failed");
            }
        }, ThreadPoolHelper.getBackgroundExecutor());
    }
}
