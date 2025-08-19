package com.ss.android.ugc.aweme.sticker.live.utils;

import X.C2268221DjV;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS3S3000000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class LiveNoticeEconomyMobUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIIZZ() {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_page_show", new ALambdaS22S2000000_12(null, null, 25));
    }

    public static String LIZ(String str) {
        if (Uri.parse(str).getEncodedQuery() == null) {
            return "?";
        }
        return "&";
    }

    public static void LJI(ShortVideoContext shortVideoContext) {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_page_click", new ALambdaS896S0100000_12(shortVideoContext, 921));
    }

    public static void LJIIIZ(ShortVideoContext shortVideoContext) {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_page_show", new ALambdaS896S0100000_12(shortVideoContext, 922));
    }

    public static void LJIIJ(ShortVideoContext shortVideoContext) {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_show", new ALambdaS896S0100000_12(shortVideoContext, 923));
    }

    public static String LJIILL(List list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (((Number) list.get(i)).longValue() == 0) {
                arrayList.add("");
            } else {
                arrayList.add(String.valueOf(((Number) list.get(i)).longValue()));
            }
        }
        String json = GsonProtectorUtils.toJson(new Gson(), arrayList);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"promotion_ids\":");
        sb.append(json);
        sb.append('}');
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mega_object=");
        sb2.append(Uri.encode(strRelease));
        return StringBuilderCache.release(sb2);
    }

    public static Map LIZIZ(Uri uri) {
        String encodedQuery;
        String str;
        HashMap map = new HashMap();
        if (uri != null && (encodedQuery = uri.getEncodedQuery()) != null) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) encodedQuery, new String[]{"&"}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"="}, false, 0, 6, (Object) null);
                StringBuilder sb = new StringBuilder();
                if (listSplit$default.size() > 1) {
                    str = (String) listSplit$default.get(0);
                    sb.append((String) listSplit$default.get(1));
                    if (listSplit$default.size() > 2) {
                        int size = listSplit$default.size();
                        for (int i = 2; i < size; i++) {
                            sb.append("=");
                            sb.append((String) listSplit$default.get(i));
                        }
                    }
                } else {
                    str = "";
                }
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, Uri.decode(sb.toString()));
                }
            }
        }
        return map;
    }

    public static void LJII(String str, String str2) {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_page_click", new ALambdaS22S2000000_12(str, str2, 24));
    }

    public static void LJIIJJI(String str, String str2) {
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_show", new ALambdaS22S2000000_12(str, str2, 26));
    }

    public static void LIZJ(ShortVideoContext shortVideoContext, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_click", new ALambdaS137S1100000_12(shortVideoContext, clickArea, 89));
    }

    public static void LJ(ShortVideoContext shortVideoContext, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_confirm", new ALambdaS137S1100000_12(shortVideoContext, clickArea, 90));
    }

    public static void LJIIL(ShortVideoContext shortVideoContext, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_view_click", new ALambdaS137S1100000_12(shortVideoContext, clickArea, 91));
    }

    public static String LJIILJJIL(String str, String str2) {
        JsonObject jsonObject = new JsonObject();
        if (str == null) {
            str = "";
        }
        jsonObject.addProperty("prop_id", str);
        if (str2 == null) {
            str2 = "";
        }
        jsonObject.addProperty("creation_id", str2);
        jsonObject.addProperty("group_id", "");
        jsonObject.addProperty("anchor_id", C2268221DjV.LIZ().getAccountService().getCurrentUserID());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sticker_track_params=");
        sb.append(jsonObject);
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(String str, String str2, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_click", new ALambdaS3S3000000_12(str, str2, clickArea, 5));
    }

    public static void LJFF(String str, String str2, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_confirm", new ALambdaS3S3000000_12(str, str2, clickArea, 6));
    }

    public static void LJIILIIL(String str, String str2, String clickArea) {
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        CreativeMonitorExperiment.LJII("livesdk_live_announce_product_view_click", new ALambdaS3S3000000_12(str, str2, clickArea, 7));
    }
}
