package com.ss.android.ugc.aweme.discover.mob.helpers;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AwemeParameterGetter {
    public static final Map<String, Function1<Aweme, String>> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("get_aweme_id", AFLambdaS362S0000000_9.get$arr$(99));
        linkedHashMap.put("get_user_id", AFLambdaS362S0000000_9.get$arr$(100));
        linkedHashMap.put("get_video_tag", AFLambdaS362S0000000_9.get$arr$(101));
        linkedHashMap.put("get_user_tag", AFLambdaS362S0000000_9.get$arr$(102));
        linkedHashMap.put("get_room_id", AFLambdaS362S0000000_9.get$arr$(103));
        linkedHashMap.put("get_music_id", AFLambdaS362S0000000_9.get$arr$(104));
    }

    public static Map LIZ(Map paramMap) {
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) paramMap).entrySet()) {
            Object key = entry.getKey();
            Object obj = ((LinkedHashMap) LIZ).get(entry.getValue());
            if (obj != null) {
                linkedHashMap.put(key, obj);
            }
        }
        return linkedHashMap;
    }
}
