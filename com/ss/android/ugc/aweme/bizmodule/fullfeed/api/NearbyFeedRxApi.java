package com.ss.android.ugc.aweme.bizmodule.fullfeed.api;

import X.C1003920c7f;
import X.C1004010c7o;
import X.C1004150c82;
import X.C1004280c8F;
import X.C1004330c8K;
import X.C1004450c8W;
import X.C1006140cBF;
import X.C10K4;
import X.C212700l8;
import X.C2329561G0p;
import X.C891403Tp;
import X.C972480bIx;
import X.C973850bLA;
import X.C976740bPp;
import X.C979700bUb;
import Y.AConsumerS110S0100000_23;
import Y.AFunctionS456S0100000_23;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basic.session.NearbyAppSessionManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.freeflowcard.freeflowmember.FreeFlowMemberServiceImpl;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.DCardProvideParam;
import com.ss.android.ugc.aweme.poi.service.TraceBizTag;
import com.ss.android.ugc.aweme.usergrowth.PoiUserGrowthServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes17.dex */
public final class NearbyFeedRxApi {
    @JvmStatic
    public static final Observable<NearbyFeedItemList> LIZ(long j, long j2, int i, String str, int i2, boolean z, int i3, C1004280c8F request) {
        String name;
        String strLIZ;
        char c;
        String strRelease;
        String strRelease2;
        String strJoin;
        String json;
        String json2;
        Intrinsics.checkNotNullParameter(request, "request");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = request.LIZJ;
        int i4 = request.LJFF;
        int i5 = request.LJI;
        int i6 = request.LIZLLL;
        int i7 = request.LJ;
        String str2 = request.LJIIIZ;
        String str3 = request.LJIIJ;
        String str4 = request.LJIIJJI;
        String str5 = request.LJIILJJIL;
        String str6 = request.LJIILL;
        int i8 = request.LJIILLIIL;
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String strLIZLLL = NearbyFeedApi.LIZLLL();
        NearbyCities.CityBean cityBeanLJIIIZ = C1006140cBF.LJIIIZ();
        String str7 = "";
        if (cityBeanLJIIIZ == null) {
            name = "";
        } else {
            name = cityBeanLJIIIZ.getName();
        }
        NearbyCities.CityBean cityBeanLJIIIZ2 = C1006140cBF.LJIIIZ();
        if (cityBeanLJIIIZ2 == null || cityBeanLJIIIZ2.roamCityCode == null) {
            strLIZ = "";
        } else {
            strLIZ = cityBeanLJIIIZ2.roamCityCode;
        }
        int[] iArrLIZ = C10K4.LIZ(101);
        int[] iArrLIZ2 = C10K4.LIZ(201);
        if (iArrLIZ == null) {
            strRelease = "";
            c = '_';
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLIZ[0]);
            c = '_';
            sb.append('_');
            sb.append(iArrLIZ[1]);
            strRelease = StringBuilderCache.release(sb);
        }
        if (iArrLIZ2 == null) {
            strRelease2 = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(iArrLIZ2[0]);
            sb2.append(c);
            sb2.append(iArrLIZ2[1]);
            strRelease2 = StringBuilderCache.release(sb2);
        }
        int iLJIILLIIL = FreeFlowMemberServiceImpl.LJIJI().LJIILLIIL();
        Set<String> setLIZ = C1004330c8K.LIZ();
        if (CollectionUtils.isEmpty(setLIZ)) {
            strJoin = "";
        } else {
            Intrinsics.checkNotNull(setLIZ);
            strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, setLIZ);
            setLIZ.clear();
            Keva.getRepo("key_repo_nearby_publish_setting").storeStringSet("key_filter_landing_aweme_id", setLIZ);
        }
        if (i5 == 7) {
            strLIZLLL = C1006140cBF.LIZJ();
            strLIZ = "";
            name = "";
        }
        if (NearbyFeedApi.LIZJ) {
            NearbyFeedApi.LIZJ = false;
            intRef.element = 0;
        }
        LiveOuterService.LLLLLLIL().LLIILZL();
        boolean z2 = !C2329561G0p.LIZ.hasPluginInstalled();
        HashMap map = new HashMap();
        map.put("reject_life_card", Boolean.valueOf(!C1003920c7f.LJIIJ()));
        map.put("poi_rank_card_exp_group", Integer.valueOf(C212700l8.LIZ));
        try {
            json = new Gson().toJson(map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.api.NearbyFeedRxApi", "fetchFeedListRx", "java/lang/Exception", ProfileManager.VERSION);
            json = null;
        }
        NearbyFeedApi.LIZLLL = json;
        ArrayList arrayList = new ArrayList();
        NearbyFeedApi.LIZIZ(arrayList);
        NearbyFeedApi.LIZ(arrayList);
        try {
            json2 = GsonUtil.getGson().toJson(arrayList);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.api.NearbyFeedRxApi", "fetchFeedListRx", "java/lang/Exception", ProfileManager.VERSION);
            json2 = null;
        }
        NearbyPageType pageType = NearbyPageType.TAB_NEARBY;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        C973850bLA c973850bLALIZ = C976740bPp.LIZ(null, pageType);
        int i9 = c973850bLALIZ.LIZ;
        String str8 = c973850bLALIZ.LIZIZ;
        String str9 = c973850bLALIZ.LIZJ;
        String str10 = c973850bLALIZ.LIZLLL;
        String strLIZ2 = C1004450c8W.LIZ();
        C1004150c82.LIZIZ = System.currentTimeMillis();
        NewNearbyUndertakeManager.Companion.getClass();
        NewNearbyUndertakeManager newNearbyUndertakeManagerLIZ = C972480bIx.LIZ(pageType);
        if (newNearbyUndertakeManagerLIZ != null) {
            C979700bUb undertakeCityHandler = newNearbyUndertakeManagerLIZ.getUndertakeCityHandler();
            if (undertakeCityHandler != null) {
                Intrinsics.checkNotNull(strLIZLLL);
                strLIZLLL = undertakeCityHandler.LIZ("city", strLIZLLL);
                Intrinsics.checkNotNull(name);
                name = undertakeCityHandler.LIZ("roam_city_name", name);
                Intrinsics.checkNotNull(strLIZ);
                strLIZ = undertakeCityHandler.LIZ("roam_city_code", strLIZ);
            }
            str7 = newNearbyUndertakeManagerLIZ.getUndertakeParams().LIZLLL;
        }
        Integer num = (Integer) DCardServiceImpl.LJIJ().LIZIZ(DCardProvideParam.FRESH_FEED_API_PARAM_ACCEPT, false);
        if (num == null) {
            num = 0;
        }
        String str11 = (String) DCardServiceImpl.LJIJ().LIZIZ(DCardProvideParam.FRESH_FEED_API_PARAM_UNEXPOSED, false);
        if (TextUtils.isEmpty(str6)) {
            str6 = NearbyFeedApi.LJFF;
        }
        Map<String, String> mapLIZ = PoiUserGrowthServiceImpl.LIZJ().LIZ(TraceBizTag.NEARBY_FEED);
        if (mapLIZ == null) {
            mapLIZ = new HashMap<>();
        }
        Observable<NearbyFeedItemList> observableDoOnError = NearbyFeedApi.LIZ.fetchNearbyFeedObservable(j, j2, i, Integer.valueOf(i6), null, ComplianceServiceProvider.teenModeService().getContentFilterFlag(), strLIZLLL, 0, intRef.element, zIsLocationEnabled ? 1 : 0, i7, name, strLIZ, str, i2, iLJIILLIIL, strRelease, strRelease2, i4, strJoin, i5, z2, str2, str3, z, str4, json, str9, json2, str5, i9, str8, str10, strLIZ2, C1004010c7o.LIZIZ(), NearbyAppSessionManager.LIZ(), i3, str6, num.intValue(), str11, i8, C891403Tp.LIZ(), null, str7, mapLIZ).map(new AFunctionS456S0100000_23(AFLambdaS381S0000000_23.get$arr$(161), 11)).doOnNext(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(intRef, 280), 34)).doOnError(new AConsumerS110S0100000_23((Function1) AFLambdaS381S0000000_23.get$arr$(162), 34));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }
}
