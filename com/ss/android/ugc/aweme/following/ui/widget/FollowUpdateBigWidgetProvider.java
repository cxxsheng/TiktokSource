package com.ss.android.ugc.aweme.following.ui.widget;

import X.C1116200f2l;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class FollowUpdateBigWidgetProvider extends AppWidgetProvider {
    public static final List<Integer> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.q), Integer.valueOf(R.id.r), Integer.valueOf(R.id.t), Integer.valueOf(R.id.u)});
    public static final List<Integer> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.dz), Integer.valueOf(R.id.d0), Integer.valueOf(R.id.d1), Integer.valueOf(R.id.d2)});
    public AsyncContext _async_context;

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(Context context, Intent intent) {
        T t2;
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (intent != null) {
                C1116200f2l.f.LJJIFFI(context, AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET, intent);
                t2 = intent;
            } else {
                t2 = 0;
            }
            callResult.value = t2;
        }
        callScope.getCallResult();
    }
}
