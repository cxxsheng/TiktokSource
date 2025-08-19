package kotlin.jvm.internal;

import com.bytedance.bdp.app.miniapp.industrysdk.MiniAppIndustrySdkManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.XPluginPkgInfo;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteIdData;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS56S0200100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS56S0200100_11 aLambdaS56S0200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_prerender_video_info");
        jSONObject.put("timestamp", aLambdaS56S0200100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        jSONObject2.put("prerender_info", ((PageTimeline) aLambdaS56S0200100_11.l1).formatPrerenderVideoInfo(true));
        ((RouteIdData) aLambdaS56S0200100_11.l0).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S0200100_11 aLambdaS56S0200100_11) throws JSONException {
        Iterator<String> itKeys;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_bullet_result");
        jSONObject.put("timestamp", aLambdaS56S0200100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = (JSONObject) aLambdaS56S0200100_11.l0;
        if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
            JSONObject jSONObject4 = (JSONObject) aLambdaS56S0200100_11.l0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject4.opt(next));
            }
        }
        jSONObject.put("params", jSONObject2);
        ((com.minigame.merge.miniapp.report.gametimeline.RouteIdData) aLambdaS56S0200100_11.l1).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S0200100_11 aLambdaS56S0200100_11) throws JSONException {
        Iterator<String> itKeys;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_bullet_result");
        jSONObject.put("timestamp", aLambdaS56S0200100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = (JSONObject) aLambdaS56S0200100_11.l0;
        if (jSONObject3 != null && (itKeys = jSONObject3.keys()) != null) {
            JSONObject jSONObject4 = (JSONObject) aLambdaS56S0200100_11.l0;
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject4.opt(next));
            }
        }
        jSONObject.put("params", jSONObject2);
        ((RouteIdData) aLambdaS56S0200100_11.l1).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S0200100_11 aLambdaS56S0200100_11) throws JSONException {
        Set<Map.Entry> setEntrySet;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_fmp");
        jSONObject.put("timestamp", aLambdaS56S0200100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        RouteIdData routeIdData = (RouteIdData) aLambdaS56S0200100_11.l1;
        boolean z = false;
        if (!routeIdData.curInForeground) {
            long j = routeIdData.lastChangeTimestamp;
            if (1 <= j && j < aLambdaS56S0200100_11.j2) {
                z = true;
            }
        }
        jSONObject2.put("in_background", z);
        Map map = (Map) aLambdaS56S0200100_11.l0;
        if (map != null && (setEntrySet = map.entrySet()) != null) {
            for (Map.Entry entry : setEntrySet) {
                jSONObject2.put((String) entry.getKey(), entry.getValue());
            }
        }
        ((RouteIdData) aLambdaS56S0200100_11.l1).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS56S0200100_11 aLambdaS56S0200100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_meta_load_end");
        jSONObject.put("timestamp", aLambdaS56S0200100_11.j2);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        RequestType reqType = ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).getReqType();
        RequestType requestType = RequestType.normal;
        if (reqType == requestType && Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).source, MetaSource.Net.INSTANCE)) {
            jSONObject2.put("request_duration", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).getStopTimeStamp() - ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).getStartTimeStamp());
        }
        if (((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).dependIndustrySdk) {
            jSONObject2.put("industry_sdk_version", MiniAppIndustrySdkManager.getCurIndustrySdkDao().version);
        }
        jSONObject2.put("meta_response_time", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).currentTimeStamp);
        Object value = ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).LJIJJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-renderType>(...)");
        jSONObject2.put("render_type", value);
        jSONObject2.put("na_pkg_build_tag", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).LJIIIIZZ());
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("common", jSONObject3);
        MiniAppMetaInfo miniAppMetaInfo = (MiniAppMetaInfo) aLambdaS56S0200100_11.l0;
        if (miniAppMetaInfo.currentTimeStamp > ((RouteIdData) aLambdaS56S0200100_11.l1).routeStartTime) {
            jSONObject3.put("na_meta_source", LiveAudienceAvatarConfig.DEFAULT);
        } else if (miniAppMetaInfo.getReqType() == requestType) {
            if (Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).source, MetaSource.Net.INSTANCE)) {
                jSONObject3.put("na_meta_source", LiveAudienceAvatarConfig.DEFAULT);
            } else {
                jSONObject3.put("na_meta_source", "local");
            }
        } else {
            jSONObject3.put("na_meta_source", "memory");
        }
        jSONObject3.put("na_mp_name", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).appName);
        jSONObject3.put("na_mp_version", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).version);
        jSONObject3.put("na_mp_version_code", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).versionCode);
        jSONObject3.put("na_is_inner", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).getInnertype());
        jSONObject3.put("na_third_party_appid", ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).thirdPartyAppId);
        JSONObject jSONObject4 = new JSONObject();
        for (XPluginPkgInfo xPluginPkgInfo : ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).LJI()) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("version", xPluginPkgInfo.LIZ().version);
            jSONObject5.put("type", PluginManager.pkgTypeToString(xPluginPkgInfo.LIZIZ));
            jSONObject4.put(xPluginPkgInfo.LIZ().id, jSONObject5);
        }
        jSONObject3.put("na_meta_depend_xplugin", jSONObject4);
        JSONObject jSONObject6 = ((MiniAppMetaInfo) aLambdaS56S0200100_11.l0).LJJJJ;
        if (jSONObject6 != null) {
            jSONObject2.put("unavailable_xplugin", jSONObject6);
        }
        ((RouteIdData) aLambdaS56S0200100_11.l1).data.put(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0200100_11(long j, JSONObject jSONObject, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.l0 = jSONObject;
        this.l1 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0200100_11(long j, JSONObject jSONObject, com.minigame.merge.miniapp.report.gametimeline.RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.l0 = jSONObject;
        this.l1 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0200100_11(long j, PageTimeline pageTimeline, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.l1 = pageTimeline;
        this.l0 = routeIdData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0200100_11(long j, MiniAppMetaInfo miniAppMetaInfo, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j2 = j;
        this.l0 = miniAppMetaInfo;
        this.l1 = routeIdData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS56S0200100_11) (LINE:67502083) kotlin.jvm.internal.ALambdaS56S0200100_11.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS56S0200100_11) (LINE:67502085) kotlin.jvm.internal.ALambdaS56S0200100_11.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS56S0200100_11, kotlin.jvm.internal.Lambda] */
    public ALambdaS56S0200100_11(long j, long j2, RouteIdData routeIdData, Map<String, ? extends Object> map) {
        long j3;
        Object obj;
        lambda.$t = map;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = routeIdData;
        ?? lambda = new Lambda(0);
    }
}
