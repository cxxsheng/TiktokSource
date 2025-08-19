package com.bytedance.minigame.bdp.unitycontainer.utils;

import X.C473470Iak;
import X.C485420Iu1;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class DataUtils {
    public static final DataUtils INSTANCE = new DataUtils();

    public final boolean isHideBottomTip(String str) {
        JSONArray jSONArrayOptJSONArray;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C473470Iak.LIZ();
        JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.IS_HIDE_BOTTOM_TIP);
        if (jSONObjectLIZLLL == null || (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("closeGameTips")) == null) {
            return false;
        }
        int length = jSONArrayOptJSONArray.length();
        for (int i = 0; i < length; i++) {
            if (Intrinsics.areEqual(str, jSONArrayOptJSONArray.opt(i))) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final boolean checkRecreate(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (bundle == null && (activity.getIntent().getFlags() & 1048576) == 0 && (activity.getIntent().getFlags() & 2097152) == 0) {
            return false;
        }
        return true;
    }
}
