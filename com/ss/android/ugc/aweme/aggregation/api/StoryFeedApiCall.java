package com.ss.android.ugc.aweme.aggregation.api;

import X.C1223030hp4;
import X.C1674340tYz;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import io.reactivex.Observable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS31S2000000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class StoryFeedApiCall {
    public final StoryFeedApi LIZ;

    public StoryFeedApiCall() {
        StoryFeedApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(StoryFeedApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        this.LIZ = (StoryFeedApi) objCreate;
    }

    public final Observable<StoryGroupStruct> LIZ(C1674340tYz params, Map<String, String> map) throws JSONException {
        int i;
        String str;
        int value;
        String str2;
        Map<String, String> map2 = map;
        Intrinsics.checkNotNullParameter(params, "params");
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        if (TextUtils.equals(params.LIZJ, "im_share")) {
            i = 4;
        } else {
            i = params.LIZLLL;
        }
        if (TextUtils.equals(params.LIZJ, "im_share")) {
            str = "personal_homepage";
        } else {
            str = params.LIZJ;
        }
        if (map2.containsKey("direct")) {
            value = params.LJIILJJIL.getValue() + 1;
        } else {
            value = 0;
        }
        String strValueOf = String.valueOf(value);
        C1223030hp4.LIZIZ(null, str, null, "request", strValueOf, null, null);
        C1223030hp4.LIZ(null, str, null, "request", strValueOf, null, null);
        StoryFeedApi storyFeedApi = this.LIZ;
        String str3 = params.LIZ;
        String str4 = params.LIZIZ;
        long j = params.LJ;
        long j2 = params.LJFF;
        boolean z = params.LJI;
        boolean z2 = params.LJII;
        boolean z3 = params.LJIIIIZZ;
        int i2 = params.LJIIJ;
        String str5 = params.LJIIIZ;
        if (SimpleLocationHelper.Companion.isLocationEnabled()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        String str6 = params.LJIIL;
        if (str6 == null) {
            str6 = "";
        }
        Observable map3 = storyFeedApi.getStoryFeeds(str3, str4, i, str, j, j2, z, z2, z3, i2, str5, str2, str6, map2).doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS31S2000000_33(str, strValueOf, 0), 19)).doOnNext(new AConsumerS120S0100000_33((Function1) new ALambdaS31S2000000_33(str, strValueOf, 1), 19)).map(new AFunctionS465S0100000_33(AFLambdaS391S0000000_33.get$arr$(37), 4));
        Intrinsics.checkNotNullExpressionValue(map3, "map(...)");
        return map3;
    }
}
