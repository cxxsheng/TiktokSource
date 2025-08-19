package com.ss.android.ugc.aweme.share.improve;

import X.C1087030eHi;
import X.C1280360jJX;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.improve.strategy.ServerControlChannelOrder;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class UniversalConfigKt {
    public static final C1087030eHi injectUniversal(C1087030eHi c1087030eHi, Activity activity) {
        Intrinsics.checkNotNullParameter(c1087030eHi, "<this>");
        c1087030eHi.LJIIIIZZ = R.string.__res_0x7f1181c2;
        c1087030eHi.LJIIJ = true;
        return c1087030eHi;
    }

    public static final SharePanelConfig.Builder injectUniversal(SharePanelConfig.Builder builder, Activity activity) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        builder.shareTitle(R.string.__res_0x7f1181c2);
        builder.cancelTitle(R.string.__res_0x7f110cca);
        builder.supportIm(true);
        builder.hideNotInstalledChannel(true);
        builder.channelComparator(new ServerControlChannelOrder());
        return builder;
    }

    public static C1087030eHi injectUniversal$default(C1087030eHi c1087030eHi, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = C1280360jJX.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        injectUniversal(c1087030eHi, activity);
        return c1087030eHi;
    }

    public static SharePanelConfig.Builder injectUniversal$default(SharePanelConfig.Builder builder, Activity activity, int i, Object obj) {
        if ((i & 1) != 0) {
            activity = C1280360jJX.LIZIZ(AppContextManager.INSTANCE.getApplicationContext());
        }
        injectUniversal(builder, activity);
        return builder;
    }
}
