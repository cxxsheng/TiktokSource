package com.bytedance.widget.template;

import X.C0I28;
import X.C0I3V;
import Y.ARunnableS35S0400000_10;
import android.content.Context;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes3.dex */
public abstract class BaseAppWidgetAction {
    public static final /* synthetic */ int LIZ = 0;

    public abstract C0I3V LIZ();

    public RemoteViews LIZIZ(Context context, AppWidgetKey key, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public abstract long LIZJ();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0176  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.content.Context r12, com.bytedance.widget.template.AppWidgetKey r13, android.content.Intent r14) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.widget.template.BaseAppWidgetAction.LIZLLL(android.content.Context, com.bytedance.widget.template.AppWidgetKey, android.content.Intent):void");
    }

    public final void LJ(Context context, AppWidgetKey key, int[] widgetIds, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        C0I3V c0i3vLIZ = LIZ();
        if (c0i3vLIZ != null) {
            c0i3vLIZ.LIZLLL(context, widgetIds);
        }
        if (C0I28.LIZ()) {
            ThreadMethodProxy.start(new TransmitThread(new ARunnableS35S0400000_10(context, widgetIds, this, key, bundle, 1)));
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new BaseAppWidgetAction$refreshRemoteViews$2(context, widgetIds, this, key, bundle, null), 2, null);
        }
    }
}
