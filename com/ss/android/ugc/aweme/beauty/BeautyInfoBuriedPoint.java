package com.ss.android.ugc.aweme.beauty;

import X.C2268221DjV;
import X.C705760RfX;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.IntIterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS18S1101000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class BeautyInfoBuriedPoint {
    public static String LIZ;
    public static final List<String> LIZIZ = Collections.synchronizedList(new ArrayList());
    public static final List<String> LIZJ;
    public static ComposerBeautyBuriedInfo LIZLLL;
    public static C705760RfX LJ;
    public static String LJFF;

    public static final List<String> LJII() {
        return LIZJ;
    }

    public static final String LJFF() {
        String str = LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    static {
        List<String> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "synchronizedList(...)");
        LIZJ = listSynchronizedList;
        LJFF = "";
    }

    @JvmStatic
    public static final int LIZLLL(ComposerBeautyBuriedInfo composerBeautyBuriedInfo) {
        if (composerBeautyBuriedInfo == null || composerBeautyBuriedInfo.getBeautifyUsed() != 1) {
            return 0;
        }
        return 1;
    }

    @JvmStatic
    public static final String LJI(ComposerBeautyBuriedInfo composerBeautyBuriedInfo) {
        List<BeautifyInfo> beautifyInfo;
        String json;
        JSONArray jSONArrayOptJSONArray;
        boolean z;
        if (Intrinsics.areEqual(composerBeautyBuriedInfo, LIZLLL)) {
            json = LJFF;
        } else {
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (composerBeautyBuriedInfo != null) {
                beautifyInfo = composerBeautyBuriedInfo.getBeautifyInfo();
            } else {
                beautifyInfo = null;
            }
            json = GsonProtectorUtils.toJson(gson, beautifyInfo);
        }
        Intrinsics.checkNotNull(json);
        try {
            JSONArray jSONArray = new JSONArray(json);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<Integer> it = RangesKt___RangesKt.until(0, jSONArray.length()).iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(((IntIterator) it).nextInt());
                if (jSONObjectOptJSONObject != null) {
                    jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("tags");
                } else {
                    jSONArrayOptJSONArray = null;
                }
                if (jSONArrayOptJSONArray != null) {
                    if (jSONArrayOptJSONArray.length() <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        jSONArrayOptJSONArray = null;
                    }
                    if (jSONArrayOptJSONArray != null) {
                        jSONArray2.put(jSONObjectOptJSONObject);
                    }
                }
            }
            String string = jSONArray2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            json = string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bea.bea10", "remunui", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LJFF = json;
        if (composerBeautyBuriedInfo != null) {
            LIZLLL = composerBeautyBuriedInfo.copy(composerBeautyBuriedInfo.beautifyUsed, composerBeautyBuriedInfo.modeChosen, composerBeautyBuriedInfo.beautyStatus, composerBeautyBuriedInfo.beautifyInfo);
        }
        return json;
    }

    @JvmStatic
    public static final int LIZIZ(ComposerBeautyBuriedInfo composerBeautyBuriedInfo, C705760RfX c705760RfX) {
        if (composerBeautyBuriedInfo != null && composerBeautyBuriedInfo.getBeautyStatus() == 1) {
            return 1;
        }
        if (c705760RfX != null && c705760RfX.getBeautyStatus() == 1) {
            return 1;
        }
        return 0;
    }

    public static void LIZ(ComposerBeautyBuriedInfo info, C705760RfX beautyInfo) {
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(beautyInfo, "beautyInfo");
        String strLJI = LJI(info);
        int iLIZLLL = LIZLLL(info);
        CreativeMonitorExperiment.LJII("perf_record_video", new ALambdaS18S1101000_16(iLIZLLL, info, strLJI, 3));
        if (LJFF().length() == 0) {
            LIZ = strLJI;
        }
        LJ = beautyInfo;
        LIZIZ.add(strLJI);
        LIZJ.add(String.valueOf(iLIZLLL));
    }
}
