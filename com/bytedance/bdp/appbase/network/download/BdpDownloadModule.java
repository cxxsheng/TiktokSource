package com.bytedance.bdp.appbase.network.download;

import X.C1C46;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS189S0101000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpDownloadModule {
    public static final ConcurrentHashMap<Integer, C1C46> LIZ = new ConcurrentHashMap<>();

    public static int LIZ(Context context, BdpDownloadRequest request, BdpDownloadCallback bdpDownloadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        int iGenerateRequestId = BdpRequestHelper.INSTANCE.generateRequestId();
        C1C46 c1c46 = new C1C46(iGenerateRequestId, context, request, bdpDownloadCallback);
        LIZ.put(Integer.valueOf(iGenerateRequestId), c1c46);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS189S0101000_47(c1c46, iGenerateRequestId, 0));
        return iGenerateRequestId;
    }
}
