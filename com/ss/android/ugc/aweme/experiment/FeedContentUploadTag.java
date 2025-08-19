package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("enable_feed_tag_report")
/* loaded from: classes24.dex */
public final class FeedContentUploadTag {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(266));

    public static void LIZ(String str, Map map, JSONObject jSONObject) {
        String strOptString = jSONObject.optString(str);
        Intrinsics.checkNotNull(strOptString);
        if (strOptString.length() > 0) {
            map.put(str, strOptString);
        }
    }
}
