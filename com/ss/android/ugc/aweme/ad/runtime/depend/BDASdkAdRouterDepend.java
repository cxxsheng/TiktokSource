package com.ss.android.ugc.aweme.ad.runtime.depend;

import X.C2249061Cth;
import android.content.Context;
import com.bytedance.android.ad.sdk.api.router.IAdRouterDepend;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BDASdkAdRouterDepend implements IAdRouterDepend {
    @Override // com.bytedance.android.ad.sdk.api.router.IAdRouterDepend
    public final boolean isHostScheme(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        return Intrinsics.areEqual(schema, "aweme");
    }

    @Override // com.bytedance.android.ad.sdk.api.router.IAdRouterDepend
    public final boolean LIZ(Context context, String openUrl) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(openUrl, "openUrl");
        C2249061Cth.LIZLLL();
        return C2249061Cth.LJFF.LJIIJJI(null, openUrl);
    }
}
