package com.ss.android.ugc.aweme.opensdk;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class OpenSDKUtilsServiceImpl implements IOpenSDKUtilsService {
    public static volatile OpenSDKUtilsServiceImpl LIZ;

    public static OpenSDKUtilsServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (OpenSDKUtilsServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new OpenSDKUtilsServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.opensdk.IOpenSDKUtilsService
    public final void LIZ(Context context, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        OpenSDKUtils.LIZ(context, aweme, aweme.getAnchorInfo(), str);
    }
}
