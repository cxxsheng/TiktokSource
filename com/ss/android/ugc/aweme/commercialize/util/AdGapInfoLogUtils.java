package com.ss.android.ugc.aweme.commercialize.util;

import X.C1020780cYr;
import X.C13HE;
import X.C1544500qBZ;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.experiment.AdGapInfoLogABConfig;
import com.ss.android.ugc.aweme.commercialize.feed.FeedAwemeShrinkFixAB;
import com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class AdGapInfoLogUtils implements IAdGapInfoLogService {
    public static volatile AdGapInfoLogUtils LJIIZILJ;
    public final HashMap<Integer, C13HE> LIZ = new HashMap<>();
    public final String LIZIZ = "ad_gap_info";
    public final String LIZJ = "cid";
    public final String LIZLLL = "last_cid";
    public final String LJ = "is_ad_event";
    public final String LJFF = "is_hard_ad";
    public final String LJI = "last_is_hard_ad";
    public final String LJII = "last_video_type";
    public final String LJIIIIZZ = "last_ad_id";
    public final String LJIIIZ = "cur_time_gap";
    public final String LJIIJ = "cur_item_gap";
    public final String LJIIJJI = "cur_video_type";
    public final String LJIIL = "original_item_gap";
    public final String LJIILIIL = "feed_mode";
    public final String LJIILJJIL = "last_strategy_type";
    public final String LJIILL = "item_pitaya_param";
    public final int LJIILLIIL = 40001;

    public static AdGapInfoLogUtils LIZLLL() {
        if (LJIIZILJ == null) {
            synchronized (AdGapInfoLogUtils.class) {
                if (LJIIZILJ == null) {
                    LJIIZILJ = new AdGapInfoLogUtils();
                }
            }
        }
        return LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService
    public final void LIZ() {
        this.LIZ.remove(Integer.valueOf(this.LJIILLIIL));
    }

    public static IAdGapInfoLogService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdGapInfoLogService.class, false);
        if (serviceFromMap != null) {
            return (IAdGapInfoLogService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService
    public final void h0(int i) {
        this.LIZ.remove(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService
    public final void LIZIZ(C13HE params, int i, Integer num) throws JSONException {
        String str;
        int i2;
        long j;
        String str2;
        int i3;
        int i4;
        String str3;
        String string;
        Integer numValueOf;
        String string2;
        IAppLogDepend iAppLogDepend;
        Intrinsics.checkNotNullParameter(params, "params");
        C13HE c13he = this.LIZ.get(Integer.valueOf(i));
        int i5 = params.LJIIJ;
        long j2 = params.LJIIJJI;
        String str4 = "";
        if (c13he == null || (str = c13he.LIZ) == null) {
            str = "";
        }
        if (!Intrinsics.areEqual(str, params.LIZ)) {
            int i6 = -1;
            if (c13he != null) {
                i2 = c13he.LJIIJ;
                j = c13he.LJIIJJI;
                str2 = c13he.LIZJ;
                i3 = c13he.LJ;
                i4 = c13he.LJFF;
                str3 = c13he.LIZIZ;
            } else {
                i2 = -1;
                j = -1;
                str2 = null;
                i3 = 0;
                i4 = 0;
                str3 = null;
            }
            if (i5 < i2 && FeedAwemeShrinkFixAB.LIZ()) {
                i5 += C1020780cYr.LIZ;
            }
            if (i2 != -1) {
                i6 = (i5 - i2) - 1;
            }
            long j3 = -1;
            if (j != -1) {
                j3 = j2 - j;
            }
            Pair[] pairArr = new Pair[20];
            pairArr[0] = TuplesKt.to("value", params.LIZJ);
            pairArr[1] = TuplesKt.to("category", "umeng");
            pairArr[2] = TuplesKt.to("tag", "draw_ad");
            pairArr[3] = TuplesKt.to("log_extra", params.LIZLLL);
            pairArr[4] = TuplesKt.to(this.LIZLLL, str2);
            pairArr[5] = TuplesKt.to(this.LJFF, String.valueOf(params.LJ));
            pairArr[6] = TuplesKt.to(this.LJI, String.valueOf(i3));
            pairArr[7] = TuplesKt.to(this.LJII, String.valueOf(i4));
            pairArr[8] = TuplesKt.to(this.LJIIJJI, String.valueOf(params.LJFF));
            pairArr[9] = TuplesKt.to("ad_id", params.LIZIZ);
            pairArr[10] = TuplesKt.to(this.LJIIIIZZ, str3);
            pairArr[11] = TuplesKt.to(this.LJIIIZ, String.valueOf(j3));
            pairArr[12] = TuplesKt.to(this.LJIIJ, String.valueOf(i6));
            pairArr[13] = TuplesKt.to(this.LJIIL, String.valueOf(params.LJI));
            pairArr[14] = TuplesKt.to("rit", String.valueOf(i));
            String str5 = this.LJIILIIL;
            if (num == null || (string = num.toString()) == null) {
                string = "";
            }
            pairArr[15] = TuplesKt.to(str5, string);
            pairArr[16] = TuplesKt.to(this.LIZJ, String.valueOf(params.LIZJ));
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("index", i5);
            jSONObject.put("pull_type", params.LJII);
            jSONObject.put("strategy_type", params.LJIIIZ);
            jSONObject.put("request_id", params.LJIIIIZZ);
            String str6 = this.LJIILJJIL;
            if (c13he != null) {
                numValueOf = Integer.valueOf(c13he.LJIIIZ);
            } else {
                numValueOf = null;
            }
            jSONObject.put(str6, numValueOf);
            pairArr[17] = TuplesKt.to("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            String str7 = this.LJIILJJIL;
            if (c13he != null) {
                string2 = Integer.valueOf(c13he.LJIIIZ).toString();
            } else {
                string2 = null;
            }
            pairArr[18] = TuplesKt.to(str7, string2);
            String str8 = this.LJIILL;
            String str9 = params.LJIIL;
            if (str9 != null) {
                str4 = str9;
            }
            pairArr[19] = TuplesKt.to(str8, str4);
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            IAppLogDepend iAppLogDepend2 = C1544500qBZ.LIZIZ;
            if (iAppLogDepend2 != null) {
                iAppLogDepend2.onEventV3Map(this.LIZIZ, mapMutableMapOf);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (((Boolean) AdGapInfoLogABConfig.LIZ.getValue()).booleanValue() && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                String str10 = this.LIZIZ;
                linkedHashMap.putAll(mapMutableMapOf);
                linkedHashMap.put(this.LJ, ProfileManager.VERSION);
                iAppLogDepend.onEventV3Map(str10, linkedHashMap);
            }
            this.LIZ.put(Integer.valueOf(i), params);
        }
    }
}
