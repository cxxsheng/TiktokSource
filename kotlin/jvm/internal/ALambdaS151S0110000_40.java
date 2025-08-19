package kotlin.jvm.internal;

import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.pitaya.service.AwemeAdRankPitayaService;
import com.ss.android.ugc.aweme.video.preload.DVideoPreloadManager;
import com.ss.android.ugc.aweme.video.simplayer.tt.TTAsyncSimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ALambdaS151S0110000_40 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS151S0110000_40 aLambdaS151S0110000_40) {
        ((Fragment) aLambdaS151S0110000_40.l0).setUserVisibleHint(aLambdaS151S0110000_40.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS151S0110000_40 aLambdaS151S0110000_40) {
        ((DVideoPreloadManager) aLambdaS151S0110000_40.l0).LIZLLL.updateAppState(aLambdaS151S0110000_40.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS151S0110000_40 aLambdaS151S0110000_40) {
        super/*com.ss.android.ugc.aweme.video.simplayer.SimPlayer*/.pause(aLambdaS151S0110000_40.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS151S0110000_40 aLambdaS151S0110000_40) {
        TTAsyncSimPlayer tTAsyncSimPlayer = (TTAsyncSimPlayer) aLambdaS151S0110000_40.l0;
        boolean z = aLambdaS151S0110000_40.z1;
        int i = TTAsyncSimPlayer.LJJIJ;
        tTAsyncSimPlayer.LIZJ = z;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS151S0110000_40 aLambdaS151S0110000_40) {
        JSONObject jSONObject;
        boolean z = aLambdaS151S0110000_40.z1;
        PTYTaskData pTYTaskData = (PTYTaskData) aLambdaS151S0110000_40.l0;
        if (z && pTYTaskData != null) {
            try {
                JSONObject params = pTYTaskData.getParams();
                if (params != null && params.has("message_trigger")) {
                    try {
                        JSONObject params2 = pTYTaskData.getParams();
                        if (params2 != null) {
                            jSONObject = JSONObjectProtectorUtils.getJSONObject(params2, "message_trigger");
                        } else {
                            jSONObject = null;
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.pit.se.AwemeAdRankPitayaService$onPitayaPluginInstall$2$onResult$1", "inv1", "org/json/JSONException", ProfileManager.VERSION);
                        jSONObject = new JSONObject();
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("message_trigger", jSONObject);
                    jSONObject2.put("client_side_params", jSONObject3);
                    AwemeAdRankPitayaService.LIZ.LJIJJ(6, jSONObject2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.pit.se.AwemeAdRankPitayaService$onPitayaPluginInstall$2$onResult$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS151S0110000_40 aLambdaS151S0110000_40) {
        final DVideoPreloadManager.UpdateAppStateHelper updateAppStateHelper = ((DVideoPreloadManager) aLambdaS151S0110000_40.l0).LJIIJ;
        boolean z = aLambdaS151S0110000_40.z1;
        updateAppStateHelper.getClass();
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryUpdateAppState: background = true delay ");
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            sb.append(playerSettingCenter.getDelayUpdateAppState());
            SimRadar.keyScan("DVideoPreloadManager", StringBuilderCache.release(sb), new Object[0]);
            TransmitHandler transmitHandler = updateAppStateHelper.LIZIZ;
            Runnable runnable = new Runnable() { // from class: X.13Up
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    updateAppStateHelper.LIZ(true);
                }
            };
            Long delayUpdateAppState = playerSettingCenter.getDelayUpdateAppState();
            Intrinsics.checkNotNullExpressionValue(delayUpdateAppState, "<get-delayUpdateAppState>(...)");
            transmitHandler.postDelayed(runnable, delayUpdateAppState.longValue());
        } else {
            SimRadar.keyScan("DVideoPreloadManager", "tryUpdateAppState: background = false, clear delay msg.", new Object[0]);
            QmiHandler.removeCallbacksAndMessages2(updateAppStateHelper.LIZIZ, null);
            updateAppStateHelper.LIZ(false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0110000_40(TTAsyncSimPlayer tTAsyncSimPlayer, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = tTAsyncSimPlayer;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0110000_40(DVideoPreloadManager dVideoPreloadManager, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = dVideoPreloadManager;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0110000_40(Fragment fragment, boolean z, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragment;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS151S0110000_40(boolean z, PTYTaskData pTYTaskData, int i) {
        super(0);
        this.$t = i;
        this.z1 = z;
        this.l0 = pTYTaskData;
    }
}
