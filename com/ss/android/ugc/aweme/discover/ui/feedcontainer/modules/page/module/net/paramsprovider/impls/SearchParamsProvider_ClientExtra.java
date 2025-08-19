package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.impls;

import X.AbstractC1172060gUr;
import X.C01VB;
import X.C1172020gUn;
import X.C215293197g;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.app.service.DefaultLongLinkClickImpl;
import com.ss.android.ugc.aweme.hubble.api.service.DefaultHubbleSearchServiceImpl;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchHpNewUserVideoGuideCardDisableExp;
import com.ss.android.ugc.aweme.zlink.DefaultLinkManagerImpl;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchParamsProvider_ClientExtra extends AbstractC1172060gUr {
    public static final SearchParamsProvider_ClientExtra LIZIZ = new SearchParamsProvider_ClientExtra();
    public static final Keva LIZJ = Keva.getRepo("LinkManagerImpl");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS324S0000000_26.get$arr$(253));

    @Override // X.InterfaceC1172110gUw
    public final String[] LIZJ() {
        return new String[]{"client_extra"};
    }

    @Override // X.InterfaceC1172110gUw
    public final String[] LIZLLL() {
        return new String[]{"general", "homepage_search_result", "search_in_hubble_feed", "search_in_hubble_result_page"};
    }

    @Override // X.InterfaceC1172110gUw
    public final Map LIZIZ(C1172020gUn env, Map dependParams) {
        String strLIZ;
        int iIntValue;
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(dependParams, "dependParams");
        if (Intrinsics.areEqual(env.LJIILIIL, "homepage_search_result")) {
            JsonObject jsonObject = new JsonObject();
            if (!Intrinsics.areEqual(env.LJJJJJ, "is_uid_prefetch") && !Intrinsics.areEqual(env.LJJJJJ, "is_did_prefetch")) {
                DefaultLinkManagerImpl.LIZ().addExtraParamByNewFeed(jsonObject, env.LJIIJ);
                DefaultLongLinkClickImpl.LIZ().addExtraClientParam(jsonObject, env.LJIIJ);
                if (!SearchHpNewUserVideoGuideCardDisableExp.LIZ()) {
                    DefaultHubbleSearchServiceImpl.LJIIL().LJII(jsonObject);
                }
                JsonObject asJsonObject = jsonObject.getAsJsonObject("search_dual_new_user_info_client");
                if (asJsonObject != null) {
                    String string = LIZJ.getString("feed_num_after_launch", "0");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    asJsonObject.addProperty("feed_num_after_launch", Integer.valueOf(Integer.parseInt(string) + 1));
                    asJsonObject.addProperty("feed_num_after_cold_start", Integer.valueOf(C01VB.LIZ + 1));
                    jsonObject.add("search_dual_new_user_info_client", asJsonObject);
                }
                String string2 = ((Keva) LIZLLL.getValue()).getString("today_cold_launch_rank", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(StringsKt__StringsKt.substringAfter(string2, "&", ProfileManager.VERSION));
                if (intOrNull != null) {
                    iIntValue = intOrNull.intValue();
                } else {
                    iIntValue = 1;
                }
                jsonObject.addProperty("today_cold_launch_rank", Integer.valueOf(iIntValue));
                int i = C01VB.LIZ;
                jsonObject.addProperty("session_feed_request_rank", (Number) 1);
                strLIZ = jsonObject.toString();
            } else {
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("days_after_launch", (Number) 1);
                jsonObject2.addProperty("today_cold_start_times", (Number) 1);
                jsonObject2.addProperty("feed_num_after_launch", (Number) 1);
                jsonObject2.addProperty("feed_num_after_cold_start", (Number) 1);
                jsonObject.add("search_dual_new_user_info_client", jsonObject2);
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("first_install", ProfileManager.VERSION);
                jsonObject.add("guide_params", jsonObject3);
                jsonObject.addProperty("today_cold_launch_rank", (Number) 1);
                jsonObject.addProperty("session_feed_request_rank", (Number) 1);
                strLIZ = jsonObject.toString();
            }
        } else {
            strLIZ = C215293197g.LIZIZ.LJJIJLIJ().LIZ();
        }
        if (strLIZ != null) {
            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("client_extra", strLIZ));
        }
        return null;
    }
}
