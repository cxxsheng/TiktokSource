package com.bytedance.android.shopping.feed.utils;

import Y.ACallableS0S3100000_7;
import Y.AConsumerS92S0100000_4;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.plugin.PluginHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class DataChecker {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(79));

    public static void LIZ(Context context, String enterFrom, String enterTo, String entranceInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterTo, "enterTo");
        Intrinsics.checkNotNullParameter(entranceInfo, "entranceInfo");
        Single.fromCallable(new ACallableS0S3100000_7(entranceInfo, context, enterFrom, enterTo, 0)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS92S0100000_4((Function1) AFLambdaS359S0000000_7.get$arr$(207), 2), new AConsumerS92S0100000_4((Function1) AFLambdaS359S0000000_7.get$arr$(208), 2));
    }

    public static void LIZIZ(final Context context, String str, String str2, final String str3) {
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            ((Handler) LIZ.getValue()).post(new Runnable() { // from class: X.0DSr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder(PluginHelper.getActivity(context)).setMessage(str3).setPositiveButton(R.string.__res_0x7f113a6b, new DialogInterface.OnClickListener() { // from class: X.0DSs
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i) {
                            if (dialogInterface != null) {
                                dialogInterface.dismiss();
                            }
                        }
                    }));
                }
            });
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_type", "commerce_data");
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            jSONObject.put("enter_from", str);
            jSONObject.put("enter_to", str2);
            jSONObject.put("error_info", str3);
            ECEventService.INSTANCE.logV3("", jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ut.dat40", "rer", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
    }
}
