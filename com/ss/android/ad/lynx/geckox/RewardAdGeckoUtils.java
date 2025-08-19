package com.ss.android.ad.lynx.geckox;

import X.C2060707vW;
import android.net.Uri;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.spi.BDAServiceManager;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class RewardAdGeckoUtils {
    public static final RewardAdGeckoUtils INSTANCE = new RewardAdGeckoUtils();
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("1128", "exciting_template_douyin"), TuplesKt.to("2329", "exciting_template_douyin_lite"), TuplesKt.to("13", "exciting_template_toutiao"), TuplesKt.to("35", "exciting_template_toutiao_lite"), TuplesKt.to("1967", "exciting_template_novel"), TuplesKt.to("3040", "exciting_template_listen"), TuplesKt.to("32", "exciting_template_xigua"), TuplesKt.to("5085", "exciting_template_momoyu"), TuplesKt.to("8661", "exciting_template_listen_music"), TuplesKt.to("8662", "exciting_template_hongguo"), TuplesKt.to("8663", "exciting_template_hotsoon"), TuplesKt.to("507386", "exciting_template_novel"), TuplesKt.to("507427", "exciting_template_novel"), TuplesKt.to("4939", "exciting_template_news_article_dazi"), TuplesKt.to("315828", "exciting_template_youshi_lite"), TuplesKt.to("8478", "exciting_template_luna"), TuplesKt.to("6589", "exciting_template_sj"), TuplesKt.to("561124", "exciting_template_douyin_commerce"));
    public static String LIZIZ;

    public final String getChannel() {
        String strLIZ;
        C2060707vW c2060707vWLJIL;
        if (LIZIZ == null) {
            BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
            String appId = null;
            if (settings == null || (c2060707vWLJIL = settings.LJIL()) == null || (strLIZ = c2060707vWLJIL.LIZ()) == null || strLIZ.length() <= 0) {
                Map<String, String> map = LIZ;
                IAppContextDepend iAppContextDepend = (IAppContextDepend) BDAServiceManager.getService(IAppContextDepend.class, null);
                if (iAppContextDepend != null) {
                    appId = iAppContextDepend.getAppId();
                }
                strLIZ = map.get(appId);
            }
            LIZIZ = strLIZ;
        }
        return LIZIZ;
    }

    public final String getBundleFromUrl(String str) {
        boolean z;
        Uri uri;
        String path;
        List listSplit$default;
        String str2;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (uri = Uri.parse(str)) == null || (path = uri.getPath()) == null || (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) path, new String[]{"/"}, false, 0, 6, (Object) null)) == null || (str2 = (String) CollectionsKt___CollectionsKt.last(listSplit$default)) == null) {
            return "";
        }
        return str2;
    }
}
