package com.ss.android.ugc.aweme.feed.bottombar.helper;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarMobOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedBottomBarMobHelper {
    public static final FeedBottomBarMobHelper INSTANCE = new FeedBottomBarMobHelper();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(486));

    public final boolean shouldFixBottomBarMob(String str) {
        if (str == null || !((Boolean) FeedBottomBarMobOptimize.LIZ.getValue()).booleanValue() || !((List) LIZ.getValue()).contains(str)) {
            return false;
        }
        return true;
    }

    public static String LIZ(JSONObject jSONObject, Aweme aweme) {
        String str;
        String str2;
        if (aweme != null) {
            XiguaRelatedBarStruct xiguaRelatedBarStruct = aweme.xiguaRelatedBar;
            if (xiguaRelatedBarStruct == null || (str = xiguaRelatedBarStruct.title) == null || str.length() == 0 || (str2 = xiguaRelatedBarStruct.openUrl) == null || str2.length() == 0) {
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString(MiPushMessage.KEY_TITLE);
                    String strOptString2 = jSONObject.optString("open_url");
                    if (strOptString != null && strOptString.length() != 0 && strOptString2 != null && strOptString2.length() != 0) {
                        return "xigua";
                    }
                }
                RelatedVideoStruct relatedVideoStruct = aweme.relatedVideo;
                if (relatedVideoStruct != null && relatedVideoStruct.type == 1) {
                    return "long_video";
                }
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return "xigua";
        }
        return LiveAudienceAvatarConfig.DEFAULT;
    }
}
