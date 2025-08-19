package com.ss.android.ugc.aweme.miniapp_impl.aweme_camera;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.BdpAwemeService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AwemeCameraHelper {
    public static final AwemeCameraHelper INSTANCE = new AwemeCameraHelper();

    public final void openAwemeCamera(Activity activity, BdpAwemeService.AwemeCameraRequest request, Function1<? super Bundle, Unit> callback, Map<String, String> customParams) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(customParams, "customParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openAwemeCamera: ");
        sb.append(request);
        BdpLogger.i("AwemeCameraHelper", StringBuilderCache.release(sb));
        Creation creation = CreationDslKt.creation(new ALambdaS482S0200000_9((Map) customParams, (Map<String, String>) request, (BdpAwemeService.AwemeCameraRequest) 42));
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS232S0300000_9(activity, (Activity) creation, (Creation) callback, (Function1<? super Bundle, Unit>) 9));
    }
}
