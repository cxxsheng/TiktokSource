package com.ss.android.ugc.aweme.commercialize.utils;

import android.text.TextUtils;
import androidx.collection.RenamedSimpleArrayMap;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FollowModelHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(341));

    public static String LIZ(Aweme aweme) {
        String lynxRawData;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        String lynxRawData2 = null;
        if (awemeRawAdLIZIZ != null) {
            lynxRawData = awemeRawAdLIZIZ.getLynxRawData();
        } else {
            lynxRawData = null;
        }
        if (TextUtils.isEmpty(lynxRawData)) {
            return null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null) {
            lynxRawData2 = awemeRawAdLIZIZ2.getLynxRawData();
        }
        return new JSONObject(lynxRawData2).optString("star_sec_uid");
    }

    public static void LIZIZ(int i, String starSecUid) {
        Intrinsics.checkNotNullParameter(starSecUid, "starSecUid");
        Lazy lazy = LIZ;
        if (((RenamedSimpleArrayMap) lazy.getValue()).containsKey(starSecUid)) {
            ((RenamedSimpleArrayMap) lazy.getValue()).put(starSecUid, Integer.valueOf(i));
        }
    }
}
