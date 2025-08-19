package com.ss.android.ugc.aweme.shortvideo.util.textcorrection;

import X.C1383010lz6;
import android.util.LruCache;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS44S2100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ContentCorrectionMobUtils {
    public final LruCache<C1383010lz6, Unit> LIZ = new LruCache<>(LivePhotoEditExperiments.DEFAULT);
    public final Object LIZIZ = new Object();

    public static void LIZ(final String creationId, final String actionType, final C1383010lz6 errorData) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(errorData, "errorData");
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.util.textcorrection.ContentCorrectionMobUtils$mobPopupWindowAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CreativeMonitorExperiment.LJII("text_error_floating_layer_action", new ALambdaS44S2100000_29(creationId, actionType, errorData, 1));
            }
        });
    }
}
