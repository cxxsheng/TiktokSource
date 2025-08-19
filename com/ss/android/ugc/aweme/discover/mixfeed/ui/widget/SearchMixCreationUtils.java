package com.ss.android.ugc.aweme.discover.mixfeed.ui.widget;

import X.C1331610keC;
import X.C1344930kzg;
import android.app.Activity;
import android.content.Context;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.discover.model.HotSpotShootModel;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class SearchMixCreationUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(context, params, 76));
    }

    public static void LIZIZ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS485S0200000_12(params, context, 77));
    }

    public static void LIZLLL(SearchEnterParam searchEnterParam, Object searchParams) {
        String mobParamsExtra;
        JSONObject jSONObjectLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(searchParams, "searchParams");
        if (searchEnterParam != null && (mobParamsExtra = searchEnterParam.getMobParamsExtra()) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(mobParamsExtra)) != null) {
            LJ(jSONObjectLJJIIJZLJL, searchParams);
        }
    }

    public static void LJ(Object from, Object to) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(to, "to");
        CommonUtilsKt.LJ(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"is_from_homepage_publish_guide", "homepage_publish_guide_type", "homepage_publish_guide_id", "homepage_publish_guide_source", "gaiya_id"}), from, to, null);
    }

    public static void LIZJ(Context context, C1344930kzg params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        HotSpotShootModel hotSpotShootModel = new HotSpotShootModel(null);
        hotSpotShootModel.LJIIL(params.LJJI);
        hotSpotShootModel.LJIILJJIL(params.LJIIL);
        hotSpotShootModel.LJIJJ(params.LJI);
        hotSpotShootModel.LJIJJLI(params.LJIJJ);
        hotSpotShootModel.LJIJ(params.LJIIJ);
        hotSpotShootModel.LJIIZILJ(params.LJIIIIZZ);
        hotSpotShootModel.LJJI(params.LJIIJJI);
        String str = "";
        if (!params.LJIILJJIL.isEmpty()) {
            List<String> list = params.LJIILJJIL;
            int size = list.size();
            String strRelease = "";
            for (int i = 0; i < size; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(list.get(i));
                strRelease = StringBuilderCache.release(sb);
                if (i < list.size() - 1) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            hotSpotShootModel.LJIILIIL(strRelease);
        }
        String str2 = params.LJFF;
        if (str2 == null) {
            str2 = "";
        }
        hotSpotShootModel.LJJ(str2);
        String str3 = params.LJ;
        if (str3 == null) {
            str3 = "";
        }
        hotSpotShootModel.LJIILL(str3);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("search_params", GsonProtectorUtils.toJson(new Gson(), params.LIZIZ));
        pairArr[1] = TuplesKt.to("hotspot_params", GsonProtectorUtils.toJson(new Gson(), params.LIZJ));
        String str4 = params.LJIILIIL;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[2] = TuplesKt.to("trending_topic", str4);
        String str5 = params.LJIILIIL;
        if (str5 == null) {
            str5 = "";
        }
        pairArr[3] = TuplesKt.to("trending_topic_connect_words", str5);
        String str6 = params.LJIIZILJ;
        if (str6 == null) {
            str6 = "";
        }
        pairArr[4] = TuplesKt.to("push_id", str6);
        String str7 = params.LJIJ;
        if (str7 == null) {
            str7 = "";
        }
        pairArr[5] = TuplesKt.to("start_enter_from", str7);
        String str8 = params.LJIJJLI;
        if (str8 != null) {
            str = str8;
        }
        pairArr[6] = TuplesKt.to("btm", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        LJ(params.LIZIZ, mapMutableMapOf);
        hotSpotShootModel.LJIJI(mapMutableMapOf);
        if (!(context instanceof Activity)) {
            return;
        }
        IHotSpotFeedService.Companion.getClass();
        C1331610keC.LIZIZ.shootSameStyle((Activity) context, hotSpotShootModel);
    }
}
