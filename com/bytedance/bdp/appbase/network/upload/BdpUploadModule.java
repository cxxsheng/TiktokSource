package com.bytedance.bdp.appbase.network.upload;

import X.C2228511C3y;
import android.content.Context;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS189S0101000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class BdpUploadModule {
    public static final ConcurrentHashMap<Integer, C2228511C3y> LIZ = new ConcurrentHashMap<>();

    public static int LIZ(Context context, BdpUploadRequest request, BdpUploadCallback bdpUploadCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        int iGenerateRequestId = BdpRequestHelper.INSTANCE.generateRequestId();
        C2228511C3y c2228511C3y = new C2228511C3y(iGenerateRequestId, context, request, bdpUploadCallback);
        LIZ.put(Integer.valueOf(iGenerateRequestId), c2228511C3y);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS189S0101000_47(c2228511C3y, iGenerateRequestId, 1));
        return iGenerateRequestId;
    }
}
