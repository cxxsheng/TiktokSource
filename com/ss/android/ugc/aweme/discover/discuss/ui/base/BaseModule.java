package com.ss.android.ugc.aweme.discover.discuss.ui.base;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public abstract class BaseModule extends QUIModule {
    public BaseModule(int i) {
        super(-1, null);
    }

    public final View LJIIZILJ(Context context, ViewGroup viewGroup, int i) throws Throwable {
        View viewLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewLIZJ = SearchPerformanceHelper.LIZJ(i, viewGroup)) == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewLIZJ;
    }
}
