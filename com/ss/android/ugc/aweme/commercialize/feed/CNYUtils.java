package com.ss.android.ugc.aweme.commercialize.feed;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.ALambdaS137S0110000_24;

/* loaded from: classes18.dex */
public final class CNYUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, Aweme aweme, boolean z) {
        if (aweme == null) {
            return false;
        }
        return CommercializeGlueService.LJJIFFI().LJIJJ().LIZ(context, aweme, new ALambdaS137S0110000_24(aweme, z, 4));
    }
}
