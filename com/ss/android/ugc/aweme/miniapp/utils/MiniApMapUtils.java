package com.ss.android.ugc.aweme.miniapp.utils;

import android.content.Context;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MiniApMapUtils {
    public static final MiniApMapUtils LIZ = new MiniApMapUtils();
    public static Map<String, ? extends List<String>> LIZIZ;

    public static void LIZIZ(Context context) {
        if (GsonUtil.LIZ == null) {
            GsonUtil.LIZ = new Gson();
        }
        LIZIZ = (Map) GsonProtectorUtils.fromJson(GsonUtil.LIZ, context.getString(R.string.__res_0x7f115ba5), new TypeToken<HashMap<String, ArrayList<String>>>() { // from class: com.ss.android.ugc.aweme.miniapp.utils.MiniApMapUtils$initMapFromString$1
        }.getType());
    }

    public static boolean LIZ(Context context, String miniAppId, String targetApId) {
        List<String> list;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Intrinsics.checkNotNullParameter(targetApId, "targetApId");
        if (LIZIZ == null) {
            LIZIZ(context);
        }
        LIZIZ(context);
        Map<String, ? extends List<String>> map = LIZIZ;
        if (map != null && (list = map.get(miniAppId)) != null) {
            return list.contains(targetApId);
        }
        return false;
    }
}
