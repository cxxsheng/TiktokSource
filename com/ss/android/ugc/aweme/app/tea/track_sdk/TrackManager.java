package com.ss.android.ugc.aweme.app.tea.track_sdk;

import X.C1013170cMa;
import X.C781060Udh;
import X.C967210bAS;
import Y.AConsumerS110S0100000_23;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class TrackManager {
    public static final Lazy<TrackManager> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(BuildConfig.VERSION_CODE));
    public final TransmitHandler LIZIZ;

    public final C1013170cMa LIZ() {
        return (C1013170cMa) this.LIZ.getValue();
    }

    public TrackManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TrackManager_<init>_handler");
        this.LIZIZ = transmitHandler;
    }

    public final void LIZJ(C967210bAS c967210bAS) {
        int iIntValue;
        C781060Udh c781060UdhLIZIZ;
        Integer numLIZ;
        HashMap map = new HashMap();
        map.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c967210bAS.LIZIZ)));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_cps_track", map, "com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager", "com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager", "reportCps", "(Lcom/ss/android/ugc/aweme/app/tea/track_sdk/TrackManager$Task;)V", "0");
        HashMap map2 = new HashMap();
        map2.put("stage", "start");
        map2.put("host", "https://report.snssdk.com");
        map2.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c967210bAS.LIZIZ)));
        map2.put("retryCount", "0");
        map2.put(Scene.SCENE_SERVICE, "router");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ies_ecom_cps_request", map2, "com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager", "com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager", "reportStart", "(Lcom/ss/android/ugc/aweme/app/tea/track_sdk/TrackManager$Task;)V", "0");
        int i = c967210bAS.LIZ;
        C1013170cMa c1013170cMaLIZ = LIZ();
        if (c1013170cMaLIZ != null && (c781060UdhLIZIZ = c1013170cMaLIZ.LIZIZ()) != null && (numLIZ = c781060UdhLIZIZ.LIZ()) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 3;
        }
        if (i < iIntValue) {
            ((EcomShowInfoUploadApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://report.snssdk.com").build().create(EcomShowInfoUploadApi.class)).requestWithParams(c967210bAS.LIZIZ, c967210bAS.LIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS496S0200000_23(this, c967210bAS, 24), 23), new AConsumerS110S0100000_23((Function1) new ALambdaS496S0200000_23(this, c967210bAS, 25), 23));
        }
    }

    public static void LIZIZ(C967210bAS c967210bAS, int i, String str, String str2) {
        HashMap map = new HashMap();
        map.put("stage", "end");
        map.put("host", "https://report.snssdk.com");
        map.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(c967210bAS.LIZIZ)));
        map.put("retryCount", String.valueOf(i));
        map.put(Scene.SCENE_SERVICE, "router");
        map.put("errorDesc", str);
        map.put("status", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ies_ecom_cps_request", map, "com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager", "com.ss.android.ugc.aweme.app.tea.track_sdk.TrackManager", "reportEnd", "(Lcom/ss/android/ugc/aweme/app/tea/track_sdk/TrackManager$Task;ILjava/lang/String;Ljava/lang/String;)V", "0");
    }
}
