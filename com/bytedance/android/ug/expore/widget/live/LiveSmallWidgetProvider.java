package com.bytedance.android.ug.expore.widget.live;

import X.AbstractC464440I3b;
import X.C1116000f2R;
import android.app.Activity;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LiveSmallWidgetProvider extends AbstractC464440I3b {
    public final BaseAppWidgetAction LIZ;
    public final String LIZIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464440I3b, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZLLL(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.AbstractC464440I3b
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZ;
    }

    public LiveSmallWidgetProvider() {
        this(C1116000f2R.f);
    }

    public LiveSmallWidgetProvider(BaseAppWidgetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.LIZ = action;
        this.LIZIZ = "LiveSmallWidgetProvider";
    }

    public final void LIZLLL(Context context, Intent intent) {
        String string;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        String action = null;
        if (intent != null) {
            action = intent.getAction();
        }
        if (Intrinsics.areEqual("com.bytedance.android.ug.expore.widget.live.ITEM_CLICK", action)) {
            int intExtra = intent.getIntExtra("item_position", -1);
            if (intExtra == -1) {
                Uri data = intent.getData();
                String str = this.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("click widget cover, schema = ");
                sb.append(data);
                ALog.i(str, StringBuilderCache.release(sb));
                if (data != null && (string = data.toString()) != null && string.length() != 0) {
                    Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
                    Intent intent2 = new Intent();
                    intent2.setData(data);
                    intent2.setPackage(context.getPackageName());
                    intent2.setComponent(new ComponentName(context.getPackageName(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getName()));
                    if (activityLIZJ == null) {
                        ALog.i(this.LIZIZ, "cold launch");
                        intent2.addFlags(268468224);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent2);
                        return;
                    } else {
                        ALog.i(this.LIZIZ, "hot launch");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activityLIZJ, intent2);
                        return;
                    }
                }
                return;
            }
            String stringExtra = intent.getStringExtra("anchor_id");
            if (stringExtra == null) {
                stringExtra = "";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("anchor_id", stringExtra);
            linkedHashMap.put("gd_label", AppWidgetKey.LIVE_SMALL_APP_WIDGET.getValue());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_widget_carousel_click", linkedHashMap, "com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetProvider", "com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetProvider", "com_bytedance_android_ug_expore_widget_live_LiveSmallWidgetProvider__onReceive$___twin___", "(Landroid/content/Context;Landroid/content/Intent;)V", "0");
            RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d2279);
            remoteViews.setDisplayedChild(R.id.syt, intExtra + 1);
            AppWidgetManager.getInstance(context).partiallyUpdateAppWidget(AppWidgetManager.getInstance(context).getAppWidgetIds(new ComponentName(context, (Class<?>) LiveSmallWidgetProvider.class)), remoteViews);
        }
    }
}
