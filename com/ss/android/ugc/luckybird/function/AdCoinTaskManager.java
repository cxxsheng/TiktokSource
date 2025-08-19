package com.ss.android.ugc.luckybird.function;

import X.C1135430fXm;
import X.C1137170faa;
import X.C1137290fam;
import X.C1137350fas;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS856S0100000_25;

/* loaded from: classes19.dex */
public final class AdCoinTaskManager {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1137290fam c1137290fam) {
        Map<String, Object> map;
        C1137350fas c1137350fas = c1137290fam.LIZJ;
        if (c1137350fas != null && c1137350fas.LJFF == null && c1137350fas != null) {
            c1137350fas.LJFF = new LinkedHashMap();
        }
        C1137350fas c1137350fas2 = c1137290fam.LIZJ;
        if (c1137350fas2 != null && (map = c1137350fas2.LJFF) != null) {
            map.put("need_pendant_animation", Boolean.TRUE);
        }
        if (!LuckyBirdServiceImpl.LIZ().LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre post data update task  ");
            sb.append(c1137290fam);
            sb.append(' ');
            C1137170faa.LIZ(4, "AdCoinTaskManager", StringBuilderCache.release(sb));
            ALambdaS856S0100000_25 aLambdaS856S0100000_25 = new ALambdaS856S0100000_25(c1137290fam, 432);
            LinkedList linkedList = (LinkedList) C1135430fXm.LIZ;
            if (!linkedList.contains(aLambdaS856S0100000_25)) {
                linkedList.offer(aLambdaS856S0100000_25);
                return;
            }
            return;
        }
        TaskDataModel.LIZ(c1137290fam);
    }
}
