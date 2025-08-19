package com.ss.android.ugc.aweme.im.sdk.group.intimate;

import X.C1754050vdY;
import Y.AConsumerS96S0100000_8;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.group.model.IntimateData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS134S1100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes54.dex */
public final class IntimateManager {
    public static final Map<String, IntimateData> LIZ = new LinkedHashMap();

    public static int LIZ(IMUser iMUser) {
        if (iMUser == null) {
            return 4;
        }
        int followStatus = iMUser.getFollowStatus();
        if (followStatus != 1) {
            if (followStatus != 2) {
                if (iMUser.getFollowerStatus() == 0) {
                    return 4;
                }
                return 3;
            }
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, com.ss.android.ugc.aweme.im.sdk.group.model.IntimateData] */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, com.ss.android.ugc.aweme.im.sdk.group.model.IntimateData] */
    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Object] */
    public static void LIZIZ(long j, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Map<String, IntimateData> map = LIZ;
        ?? r0 = ((LinkedHashMap) map).get(conversationId);
        objectRef.element = r0;
        if (r0 == 0) {
            ?? LJIJJLI = C1754050vdY.LJ().LJIJJLI(conversationId);
            if (LJIJJLI != 0) {
                objectRef.element = LJIJJLI;
            }
            if (objectRef.element == 0) {
                objectRef.element = new IntimateData();
            }
            T t2 = objectRef.element;
            Intrinsics.checkNotNull(t2);
            map.put(conversationId, t2);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        T t3 = objectRef.element;
        Intrinsics.checkNotNull(t3);
        if (jCurrentTimeMillis - ((IntimateData) t3).getRequestTime() < 86400000) {
            IMLog.i("request is in interval");
        } else {
            CommonNetApiUtil.LIZ.getIntimateResponse(conversationId, j).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS96S0100000_8(new ALambdaS134S1100000_8(objectRef, (Ref.ObjectRef<IntimateData>) conversationId, (String) 10), 16), new AConsumerS96S0100000_8(AFLambdaS356S0000000_4.get$arr$(380), 16));
        }
    }
}
