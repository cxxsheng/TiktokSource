package com.ss.android.ugc.aweme.marketing.impl.appwidget.provider;

import X.AbstractC464490I3g;
import X.C1112890exQ;
import X.C1112980exZ;
import X.C1113010exc;
import X.C1113030exe;
import X.C1113160exr;
import X.C464620I3t;
import android.content.Context;
import android.content.Intent;
import android.widget.RemoteViews;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.marketing.impl.WidgetDataStore;
import com.ss.android.ugc.aweme.marketing.impl.appwidget.action.BaseShoppingWidgetAction;
import com.ss.android.ugc.aweme.marketing.impl.extension.Extensions;
import com.ss.android.ugc.aweme.marketing.impl.keva.ShoppingAppWidgetKeva;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class ShoppingAppWidgetProvider extends AbstractC464490I3g {
    public final AppWidgetKey LIZ;
    public final BaseAppWidgetAction LIZIZ;
    public AsyncContext _async_context;

    @Override // X.AbstractC464490I3g, android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZLLL(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // X.AbstractC464490I3g
    public final BaseAppWidgetAction LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC464490I3g
    public final AppWidgetKey LIZJ() {
        return this.LIZ;
    }

    public ShoppingAppWidgetProvider() {
        AppWidgetKey key = AppWidgetKey.SHOPPING_APP_WIDGET;
        BaseShoppingWidgetAction baseShoppingWidgetActionLIZ = C1113030exe.LIZ();
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = baseShoppingWidgetActionLIZ;
    }

    public static int LJ(Intent intent) {
        String action;
        ShoppingAppWidgetKeva.LIZ.getClass();
        int i = 0;
        int i2 = ShoppingAppWidgetKeva.LIZJ().getInt("card_position", 0);
        int size = ((ArrayList) WidgetDataStore.LIZ()).size();
        String action2 = null;
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        if (Intrinsics.areEqual(action, "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.NEXT")) {
            int i3 = i2 + 1;
            if (i3 != size) {
                return i3;
            }
        } else {
            if (intent != null) {
                action2 = intent.getAction();
            }
            if (Intrinsics.areEqual(action2, "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.PRE") && i2 - 1 < 0) {
                return size - 1;
            }
        }
        return i;
    }

    public final void LIZLLL(Context context, Intent intent) throws JSONException {
        String action;
        String action2;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        super.onReceive(context, intent);
        if (intent != null) {
            action = intent.getAction();
        } else {
            action = null;
        }
        if (!Intrinsics.areEqual(action, "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.NEXT")) {
            if (intent != null) {
                action2 = intent.getAction();
            } else {
                action2 = null;
            }
            if (!Intrinsics.areEqual(action2, "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.PRE")) {
                return;
            }
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), R.layout.__res_0x7f0d23bb);
        if (Intrinsics.areEqual(intent.getAction(), "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.NEXT")) {
            remoteViews.showNext(R.id.hap);
            int iLIZIZ = Extensions.LIZIZ(intent);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("install_name", "ug_ecom_widget");
            jSONObject.put("install_time", C1112890exQ.LIZ(iLIZIZ).LIZ());
            jSONObject.put("action", "refresh");
            jSONObject.put("style_type", C1112980exZ.LIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_widget_click", jSONObject, "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "com.ss.android.ugc.aweme.marketing.impl.ECWidgetEventHelper", "postECWidgetClickEvent", "(ILjava/lang/String;)V", "0");
        } else if (Intrinsics.areEqual(intent.getAction(), "com.ss.android.ugc.aweme.marketing.impl.appwidget.action.PRE")) {
            remoteViews.showPrevious(R.id.hap);
        }
        AppWidgetUtils.LIZ.getClass();
        InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
        AppWidgetKey appWidgetKey = C1113010exc.o.g;
        installStatusUtilLIZIZ.getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, appWidgetKey);
        C1113010exc.LJJJJLI(remoteViews, (C1113160exr) CollectionsKt___CollectionsKt.getOrNull(WidgetDataStore.LIZ(), LJ(intent)));
        for (int i : iArrLJ) {
            C464620I3t.LJ(i, remoteViews, null);
        }
        if (C1112980exZ.LIZ() == 2 || C1112980exZ.LIZ() == 3) {
            List listLIZ = WidgetDataStore.LIZ();
            int iLJ = LJ(intent);
            ShoppingAppWidgetKeva shoppingAppWidgetKeva = ShoppingAppWidgetKeva.LIZ;
            Integer numValueOf = Integer.valueOf(iLJ);
            shoppingAppWidgetKeva.getClass();
            if (numValueOf != null) {
                numValueOf.intValue();
                shoppingAppWidgetKeva.getClass();
                ShoppingAppWidgetKeva.LIZJ().storeInt("card_position", numValueOf.intValue());
            }
            Integer numLIZJ = ((C1113160exr) ((ArrayList) listLIZ).get(iLJ)).LIZJ();
            if (numLIZJ != null) {
                numLIZJ.intValue();
                ShoppingAppWidgetKeva.LIZJ().storeInt("interest_card_type", numLIZJ.intValue());
            }
        }
    }
}
