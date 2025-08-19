package com.ss.android.ugc.aweme.feed.fakeicon;

import X.C464030I1m;
import X.InterfaceC438410H0y;
import android.app.Application;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class AppWidgetGuideHelper {
    public static InterfaceC438410H0y LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(207));

    public static void LIZ(boolean z) {
        if (FakeIconStatusSore.LJ() && Build.VERSION.SDK_INT >= 26) {
            Application application = ApplicationHolder.getApplication();
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.LAUNCHER");
            intent.setComponent(new ComponentName(application, "com.ss.android.ugc.aweme.main.MainActivity"));
            intent.setFlags(270532608);
            intent.putExtra("fromFakeIcon", true);
            intent.putExtra("enter_from_widget", "fake_icon");
            RemoteViews remoteViews = new RemoteViews(application.getPackageName(), R.layout.__res_0x7f0d000d);
            if (z) {
                remoteViews.removeAllViews(R.id.a1);
                remoteViews.addView(R.id.a1, new RemoteViews(application.getPackageName(), R.layout.__res_0x7f0d000c));
            }
            remoteViews.setOnClickPendingIntent(R.id.root_view, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(application, 0, intent, 201326592));
            try {
                AppWidgetManager.getInstance(application).updateAppWidget(new ComponentName(application, (Class<?>) C464030I1m.class), remoteViews);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.fak2.app51", "uint2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
