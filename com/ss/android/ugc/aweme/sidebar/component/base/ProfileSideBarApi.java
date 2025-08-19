package com.ss.android.ugc.aweme.sidebar.component.base;

import X.C084W;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Deferred;

/* loaded from: classes45.dex */
public final class ProfileSideBarApi {
    public static final /* synthetic */ int LIZ = 0;

    public interface Api {
        @GET("/api/v1/im/app_schema_url")
        Deferred<C084W> getHelpDeskSchemaAsync(@Header("x-tt-request-tag") String str, @Query("entrance") String str2, @Query("host_app_id") String str3);
    }

    public static Object LIZ(Continuation continuation) {
        String str;
        Api api = (Api) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://i.snssdk.com").build().create(Api.class);
        try {
            Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.sidebar.component.base.ProfileSideBarApi$fetchHelpDeskSchemaAsync$req$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            }).second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            str = (String) second;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.ba.pro177", "gretag", "java/lang/Exception", ProfileManager.VERSION);
            str = "";
        }
        Deferred<C084W> helpDeskSchemaAsync = api.getHelpDeskSchemaAsync(str, "side_bar", String.valueOf(AppContextManager.INSTANCE.getAppId()));
        helpDeskSchemaAsync.start();
        return helpDeskSchemaAsync.await(continuation);
    }
}
