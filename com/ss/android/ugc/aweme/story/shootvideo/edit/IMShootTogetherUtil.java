package com.ss.android.ugc.aweme.story.shootvideo.edit;

import android.app.Activity;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class IMShootTogetherUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, ShootTogetherEntryData entryData, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(activity, (Activity) function1, (Function1<? super STShootResult, Unit>) entryData, (ShootTogetherEntryData) 84));
    }
}
