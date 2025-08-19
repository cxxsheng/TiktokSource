package com.ss.android.ugc.aweme.im.business.desktopfriendpage;

import X.C1849320y7D;
import X.C1866710yZG;
import X.C552500Lev;
import X.C552510Lew;
import X.InterfaceC559030LpS;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMWidgetContinuesChat;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.chat.IMFriendWidgetService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMFriendsWidgetProviderCompanion {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(236));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(235));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(234));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(231));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(233));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(232));

    public static void LIZ(Context context, AppWidgetManager appWidgetManager, int i, String source, boolean z) {
        String string;
        boolean z2;
        String strLJIJ;
        int i2;
        int i3;
        int i4;
        Bitmap bitmap;
        Bitmap bitmap2;
        Uri uriBuild;
        Uri.Builder builderBuildUpon;
        int i5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appWidgetManager, "appWidgetManager");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateUI start ");
        sb.append(i);
        sb.append(", ");
        sb.append(z);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        if (!z) {
            if (ABIMWidgetContinuesChat.LIZJ) {
                i5 = R.layout.__res_0x7f0d0038;
            } else {
                i5 = R.layout.__res_0x7f0d0037;
            }
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), i5);
            remoteViews.setViewVisibility(R.id.g9, 0);
            remoteViews.setViewVisibility(R.id.ck, 8);
            remoteViews.setViewVisibility(R.id.cj, 8);
            appWidgetManager.updateAppWidget(i, remoteViews);
            return;
        }
        IMWidgetManager iMWidgetManager = IMWidgetManager.LIZ;
        C552500Lev c552500LevLJII = IMWidgetManager.LIZLLL().LJII(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateUI:");
        sb2.append(i);
        sb2.append(", ");
        sb2.append(source);
        sb2.append(", type=");
        sb2.append(c552500LevLJII.LJIJI());
        sb2.append(", ");
        C552510Lew c552510LewLJI = c552500LevLJII.LJI();
        if (c552510LewLJI != null) {
            string = c552510LewLJI.toString();
        } else {
            string = null;
        }
        sb2.append(string);
        IMLog.i(StringBuilderCache.release(sb2));
        Integer numLJIJI = c552500LevLJII.LJIJI();
        if (numLJIJI != null && numLJIJI.intValue() == 3) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str = "";
        if (z2) {
            strLJIJ = "guide";
        } else {
            Integer numLJIJI2 = c552500LevLJII.LJIJI();
            if (numLJIJI2 != null && numLJIJI2.intValue() == 0) {
                strLJIJ = "placeholder";
            } else {
                strLJIJ = c552500LevLJII.LJIJ();
                if (strLJIJ == null) {
                    strLJIJ = "";
                }
            }
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String strLJIJJ = c552500LevLJII.LJIJJ();
        if (strLJIJJ != null) {
            str = strLJIJJ;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("show_type", strLJIJ);
        C1866710yZG.LJFF("show_desktop_im_widget_update", c1849320y7D.builder());
        Intent intent = new Intent(context, (Class<?>) IMFriendWidgetService.class);
        intent.putExtra("appWidgetId", i);
        intent.setData(Uri.parse(intent.toUri(1)));
        if (ABIMWidgetContinuesChat.LIZJ) {
            i2 = R.layout.__res_0x7f0d0038;
        } else {
            i2 = R.layout.__res_0x7f0d0037;
        }
        RemoteViews remoteViews2 = new RemoteViews(context.getPackageName(), i2);
        remoteViews2.setRemoteAdapter(i, R.id.cj, intent);
        String strLJIJJ2 = c552500LevLJII.LJIJJ();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//aweme/im/widget_splash");
        smartRouteBuildRoute.withParam("show_type", strLJIJ);
        smartRouteBuildRoute.withParam("to_user_id", strLJIJJ2);
        smartRouteBuildRoute.withParam("enter_from_widget", "IM");
        Intent intentAddFlags = smartRouteBuildRoute.buildIntent().setFlags(268435456).addFlags(67108864);
        Intrinsics.checkNotNullExpressionValue(intentAddFlags, "addFlags(...)");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getUg().LJIIL(i, source, intentAddFlags);
        if (platformAbility.getLegacy().LJJII()) {
            if (intentAddFlags.getData() != null) {
                Uri data = intentAddFlags.getData();
                if (data != null && (builderBuildUpon = data.buildUpon()) != null) {
                    builderBuildUpon.appendQueryParameter("size", "medium");
                    uriBuild = builderBuildUpon.build();
                } else {
                    uriBuild = null;
                }
                intentAddFlags.setData(uriBuild);
            } else {
                Intrinsics.checkNotNull(intentAddFlags.putExtra("size", "medium"));
            }
        }
        int iHashCode = intentAddFlags.hashCode();
        if (Build.VERSION.SDK_INT >= 31) {
            i3 = 167772160;
        } else {
            i3 = 134217728;
        }
        PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, iHashCode, intentAddFlags, i3);
        Integer numLJIJI3 = c552500LevLJII.LJIJI();
        if (numLJIJI3 != null && numLJIJI3.intValue() == 2) {
            C552510Lew c552510LewLJI2 = c552500LevLJII.LJI();
            if (c552510LewLJI2 != null && c552510LewLJI2.LJ != null) {
                C552510Lew c552510LewLJI3 = c552500LevLJII.LJI();
                if (c552510LewLJI3 != null && c552510LewLJI3.LJ != null) {
                    C552510Lew c552510LewLJI4 = c552500LevLJII.LJI();
                    if (c552510LewLJI4 != null) {
                        bitmap2 = c552510LewLJI4.LJ;
                    } else {
                        bitmap2 = null;
                    }
                    remoteViews2.setImageViewBitmap(R.id.ck, bitmap2);
                }
            } else {
                remoteViews2.setImageViewResource(R.id.ck, R.drawable.im_widget_list_bg_message);
            }
            remoteViews2.setViewVisibility(R.id.ck, 0);
        } else {
            Integer numLJIJI4 = c552500LevLJII.LJIJI();
            if (numLJIJI4 != null && numLJIJI4.intValue() == 1) {
                C552510Lew c552510LewLJI5 = c552500LevLJII.LJI();
                if (c552510LewLJI5 != null && (bitmap = c552510LewLJI5.LIZIZ) != null) {
                    remoteViews2.setImageViewBitmap(R.id.ck, bitmap);
                    remoteViews2.setViewVisibility(R.id.ck, 0);
                }
            } else {
                i4 = 8;
                remoteViews2.setViewVisibility(R.id.ck, 8);
                remoteViews2.setViewVisibility(R.id.cj, 0);
                remoteViews2.setViewVisibility(R.id.g9, i4);
                remoteViews2.setPendingIntentTemplate(R.id.cj, pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
                appWidgetManager.updateAppWidget(i, remoteViews2);
                appWidgetManager.notifyAppWidgetViewDataChanged(i, R.id.cj);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updateUI end ");
                sb3.append(i);
                IMLog.LIZJ(StringBuilderCache.release(sb3));
            }
        }
        i4 = 8;
        remoteViews2.setViewVisibility(R.id.cj, 0);
        remoteViews2.setViewVisibility(R.id.g9, i4);
        remoteViews2.setPendingIntentTemplate(R.id.cj, pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity);
        appWidgetManager.updateAppWidget(i, remoteViews2);
        appWidgetManager.notifyAppWidgetViewDataChanged(i, R.id.cj);
        StringBuilder sb32 = StringBuilderCache.get();
        sb32.append("updateUI end ");
        sb32.append(i);
        IMLog.LIZJ(StringBuilderCache.release(sb32));
    }
}
