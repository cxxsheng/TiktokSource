package kotlin.jvm.internal;

import X.C1412905Ye;
import X.C482310Ip0;
import X.C484670Iso;
import Y.ADListenerS702S0100000_11;
import android.os.SystemClock;
import android.view.MotionEvent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bdp.app.miniapp.pkg.app.MetaSource;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.minigame.merge.appbase.sc.IBdpScGameService;
import com.bytedance.minigame.merge.appbase.service.protocol.goldcoin.GoldCoinDialogCallback;
import com.minigame.merge.miniapp.business.goldcoin.GoldCoinPayConfirmDialog;
import com.minigame.merge.miniapp.business.goldcoin.GoldCoinServiceImpl;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.tt.miniapp.view.webcore.NestWebView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS31S0300100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS31S0300100_11 aLambdaS31S0300100_11) {
        GoldCoinServiceImpl goldCoinServiceImpl = (GoldCoinServiceImpl) aLambdaS31S0300100_11.l2;
        C484670Iso c484670Iso = goldCoinServiceImpl.context;
        long j = aLambdaS31S0300100_11.j3;
        C1412905Ye c1412905Ye = (C1412905Ye) aLambdaS31S0300100_11.l1;
        GoldCoinPayConfirmDialog goldCoinPayConfirmDialog = new GoldCoinPayConfirmDialog(c484670Iso, j, c1412905Ye, new ALambdaS331S0300000_11(c1412905Ye, goldCoinServiceImpl, (GoldCoinDialogCallback) aLambdaS31S0300100_11.l0, 143));
        goldCoinPayConfirmDialog.setCustomDismissListener(new ADListenerS702S0100000_11((GoldCoinServiceImpl) aLambdaS31S0300100_11.l2, 0));
        FragmentActivity currentActivity = ((GoldCoinServiceImpl) aLambdaS31S0300100_11.l2).context.getCurrentActivity();
        if (currentActivity != null) {
            goldCoinPayConfirmDialog.show(currentActivity);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS31S0300100_11 aLambdaS31S0300100_11) {
        MotionEvent motionEventObtain = MotionEvent.obtain(aLambdaS31S0300100_11.j3, SystemClock.uptimeMillis(), 3, 10.0f, 10.0f, 0);
        ((NestWebView) aLambdaS31S0300100_11.l2).onTouchEvent(motionEventObtain);
        ((MotionEvent) aLambdaS31S0300100_11.l0).recycle();
        motionEventObtain.recycle();
        ((NestWebView) aLambdaS31S0300100_11.l2).forceStay = true;
        ((Function0) aLambdaS31S0300100_11.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS31S0300100_11 aLambdaS31S0300100_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_meta_load_end");
        jSONObject.put("timestamp", aLambdaS31S0300100_11.j3);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("params", jSONObject2);
        RequestType reqType = ((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).getReqType();
        RequestType requestType = RequestType.normal;
        if (reqType == requestType && Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).source, MetaSource.Net.INSTANCE)) {
            jSONObject2.put("request_duration", ((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).getStopTimeStamp() - ((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).getStartTimeStamp());
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject.put("common", jSONObject3);
        if (((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).getReqType() == requestType) {
            if (Intrinsics.areEqual(((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).source, MetaSource.Net.INSTANCE)) {
                jSONObject3.put("na_meta_source", LiveAudienceAvatarConfig.DEFAULT);
            } else {
                jSONObject3.put("na_meta_source", "local");
            }
        } else {
            jSONObject3.put("na_meta_source", "memory");
        }
        if (((GameTimeline) aLambdaS31S0300100_11.l2).getAppContext().getAppInfo().isSCGame()) {
            jSONObject3.put("na_engine_code", ((IBdpScGameService) BdpManager.getInst().getService(IBdpScGameService.class)).getEngineCode((MiniAppMetaInfo) aLambdaS31S0300100_11.l0));
        }
        jSONObject3.put("na_mp_name", ((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).appName);
        jSONObject3.put("na_mp_version", ((MiniAppMetaInfo) aLambdaS31S0300100_11.l0).version);
        jSONObject3.put("na_plugins", C482310Ip0.LJII(((GameTimeline) aLambdaS31S0300100_11.l2).getAppContext()));
        ((RouteIdData) aLambdaS31S0300100_11.l1).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0300100_11(GoldCoinServiceImpl goldCoinServiceImpl, long j, C1412905Ye c1412905Ye, GoldCoinDialogCallback goldCoinDialogCallback, int i) {
        super(0);
        this.$t = i;
        this.l2 = goldCoinServiceImpl;
        this.j3 = j;
        this.l1 = c1412905Ye;
        this.l0 = goldCoinDialogCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS31S0300100_11) (LINE:84082691) kotlin.jvm.internal.ALambdaS31S0300100_11.j3 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS31S0300100_11) (LINE:84082693) kotlin.jvm.internal.ALambdaS31S0300100_11.l2 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS31S0300100_11, kotlin.jvm.internal.Lambda] */
    public ALambdaS31S0300100_11(long j, long j2, NestWebView nestWebView, MotionEvent motionEvent, Function0<Unit> function0) {
        long j3;
        Object obj;
        lambda.$t = function0;
        lambda.j3 = j3;
        lambda.l2 = obj;
        lambda.l0 = nestWebView;
        lambda.l1 = motionEvent;
        ?? lambda = new Lambda(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS31S0300100_11(long j, MiniAppMetaInfo miniAppMetaInfo, GameTimeline gameTimeline, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j3 = j;
        this.l0 = miniAppMetaInfo;
        this.l2 = gameTimeline;
        this.l1 = routeIdData;
    }
}
