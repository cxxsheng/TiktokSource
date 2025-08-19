package kotlin.jvm.internal;

import X.C0LNW;
import X.C1104490ejs;
import X.C1104740ekH;
import X.C1107550eoo;
import X.C1114130ezQ;
import X.C112J;
import X.C112K;
import Y.AConsumerS112S0100000_25;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ug.sdk.luckydog.api.util.ToastUtil;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.popup.BigRedPacketCompensateTrigger;
import com.ss.android.ugc.aweme.goldbooster_api.popup.SignInCompensateTrigger;
import com.ss.android.ugc.aweme.task.request.RefreshTaskApi;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.campaign.api.coin.ICoinService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.android.ugc.campaign.host.CoinServiceImpl;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public class ALambdaS120S1000000_25 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return this.s0;
            case 9:
                return this.s0;
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS120S1000000_25 aLambdaS120S1000000_25) {
        String str = aLambdaS120S1000000_25.s0;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS120S1000000_25 aLambdaS120S1000000_25) {
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null) {
            ToastUtil.showToast(topActivity, aLambdaS120S1000000_25.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS120S1000000_25 aLambdaS120S1000000_25) {
        ICoinService iCoinServiceLJIIIZ = CoinServiceImpl.LJIIIZ();
        if (iCoinServiceLJIIIZ != null) {
            iCoinServiceLJIIIZ.LIZ(new C1107550eoo(aLambdaS120S1000000_25.s0, "", "", "", 3, false, ""));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS120S1000000_25 aLambdaS120S1000000_25) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != 0) {
            String str = aLambdaS120S1000000_25.s0;
            if (currentActivity instanceof LifecycleOwner) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) currentActivity;
                BigRedPacketCompensateTrigger bigRedPacketCompensateTrigger = BigRedPacketCompensateTrigger.LIZ;
                bigRedPacketCompensateTrigger.getClass();
                PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(bigRedPacketCompensateTrigger)}, AFLambdaS323S0000000_25.get$arr$(340));
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, currentActivity, lifecycleOwner), bigRedPacketCompensateTrigger);
                C1114130ezQ.LIZJ("big_red_packet", str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS120S1000000_25 aLambdaS120S1000000_25) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != 0) {
            String str = aLambdaS120S1000000_25.s0;
            if (currentActivity instanceof LifecycleOwner) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) currentActivity;
                BigRedPacketCompensateTrigger bigRedPacketCompensateTrigger = BigRedPacketCompensateTrigger.LIZ;
                bigRedPacketCompensateTrigger.getClass();
                PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(bigRedPacketCompensateTrigger)}, AFLambdaS323S0000000_25.get$arr$(341));
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, currentActivity, lifecycleOwner), bigRedPacketCompensateTrigger);
                C1114130ezQ.LIZJ("big_red_packet", str);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS120S1000000_25 aLambdaS120S1000000_25) {
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != 0) {
            String str = aLambdaS120S1000000_25.s0;
            if (currentActivity instanceof LifecycleOwner) {
                LifecycleOwner lifecycleOwner = (LifecycleOwner) currentActivity;
                SignInCompensateTrigger signInCompensateTrigger = SignInCompensateTrigger.LIZ;
                signInCompensateTrigger.getClass();
                PopViewManager.LJIIIIZZ(lifecycleOwner, new String[]{C0LNW.LIZ(signInCompensateTrigger)}, AFLambdaS323S0000000_25.get$arr$(342));
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, currentActivity, lifecycleOwner), signInCompensateTrigger);
                C1114130ezQ.LIZJ("sign_in_feed", str);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS120S1000000_25 aLambdaS120S1000000_25) throws JSONException {
        String topic = aLambdaS120S1000000_25.s0;
        Intrinsics.checkNotNullParameter(topic, "topic");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", topic);
        jSONObject.put("results_type", "snackbar");
        jSONObject.put("incentive_type", "coin");
        jSONObject.put("task_name", "serial_follow");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notify_guide_results_show", jSONObject, "com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskMobHelper", "com.ss.android.ugc.campaign.coin.task.follow.CoinFollowTaskMobHelper", "mobShowPush", "(Ljava/lang/String;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS120S1000000_25 aLambdaS120S1000000_25) throws JSONException {
        String str;
        Integer numValueOf;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", "refresh_task_request_start");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("biz_undertaking_task_monitor", jSONObject, "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "com.ss.android.ugc.aweme.task.utils.UnderTakingTaskMonitor", "mobRefreshTaskRequestStart", "()V", "0");
        C1104490ejs c1104490ejsLJJIIZ = CoinShareManagerServiceImpl.LJJIJLIJ().LJJIIZ();
        RefreshTaskApi.API api = RefreshTaskApi.LIZ;
        if (api != null) {
            String str2 = aLambdaS120S1000000_25.s0;
            Integer num = null;
            if (c1104490ejsLJJIIZ != null) {
                str = c1104490ejsLJJIIZ.LIZ;
                numValueOf = Integer.valueOf(c1104490ejsLJJIIZ.LIZJ);
                num = c1104490ejsLJJIIZ.LIZIZ;
            } else {
                str = null;
                numValueOf = null;
            }
            Observable<C1104740ekH> observableRefreshTask = api.refreshTask(str2, str, numValueOf, num);
            if (observableRefreshTask != null) {
                observableRefreshTask.subscribe(new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(555), 116), new AConsumerS112S0100000_25((Function1) AFLambdaS383S0000000_25.get$arr$(556), 116));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS120S1000000_25(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
