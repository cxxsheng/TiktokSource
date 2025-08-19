package com.ss.android.ugc.aweme.story.shootvideo;

import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class IMRecognizeSenseUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, IMRecognizeSenseEntryData entryData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        try {
            AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
            asyncServiceAsyncSpi.withDialog(activity);
            asyncServiceAsyncSpi.execute(new ALambdaS482S0200000_9(activity, entryData, 146));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.imr11", "strec18scesho4", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start camera error : ");
            sb.append(e);
            IMLog.e("ImLog_Recognize_Sense", StringBuilderCache.release(sb));
        }
    }
}
