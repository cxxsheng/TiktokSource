package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C1467810oBs;
import X.C1469540oEf;
import X.C1469690oEu;
import X.C1476950oQc;
import X.C1637570sbg;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C828000WTj;
import X.C828130WTw;
import X.C945080aal;
import X.InterfaceC1476330oPc;
import Y.AConsumerS117S0100000_30;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import com.bytedance.android.live.broadcastgame.opengame.lynx.LynxOpenPlugin;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameCardService;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.lynx.api.IOpenLynxComponent;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformMgClient;
import com.bytedance.android.live.openplatform.impl.minigameaudience.api.MiniGameAudienceApi;
import com.bytedance.android.live.openplatform.impl.minigameaudience.launch.AudienceLaunchMgContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.navigator.LynxViewCreationListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS149S0400000_30 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS149S0400000_30 aLambdaS149S0400000_30) {
        LynxView lynxView;
        InterfaceC1476330oPc interfaceC1476330oPc = ((LynxOpenPlugin) aLambdaS149S0400000_30.l3).A;
        if (interfaceC1476330oPc != null) {
            interfaceC1476330oPc.hideDoubleBallLoading();
        }
        View view = (View) aLambdaS149S0400000_30.l2;
        if ((view instanceof LynxView) && (lynxView = (LynxView) view) != null) {
            LynxViewCreationListener lynxViewCreationListener = (LynxViewCreationListener) aLambdaS149S0400000_30.l1;
            LynxOpenPlugin lynxOpenPlugin = (LynxOpenPlugin) aLambdaS149S0400000_30.l3;
            IOpenLynxComponent iOpenLynxComponent = (IOpenLynxComponent) aLambdaS149S0400000_30.l0;
            if (lynxViewCreationListener != null) {
                lynxViewCreationListener.onReady(lynxView);
            }
            lynxOpenPlugin.LJIJJ();
            lynxOpenPlugin.f5717t.push(iOpenLynxComponent);
            if (lynxOpenPlugin.f5717t.size() == 1) {
                lynxOpenPlugin.LJJ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS149S0400000_30 aLambdaS149S0400000_30) {
        boolean z;
        String str;
        ((AudienceMiniGameIntroCardService) aLambdaS149S0400000_30.l3).e = System.currentTimeMillis();
        ((AudienceMiniGameIntroCardService) aLambdaS149S0400000_30.l3).f = (C828130WTw) aLambdaS149S0400000_30.l0;
        final IntroduceCardWidget introduceCardWidget = (IntroduceCardWidget) aLambdaS149S0400000_30.l2;
        C828000WTj c828000WTj = introduceCardWidget.e;
        Intrinsics.checkNotNull(c828000WTj, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c828000WTj, "ScaleX", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(280L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        C828000WTj c828000WTj2 = introduceCardWidget.e;
        Intrinsics.checkNotNull(c828000WTj2, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(c828000WTj2, "ScaleY", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(280L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        C828000WTj c828000WTj3 = introduceCardWidget.e;
        Intrinsics.checkNotNull(c828000WTj3, "null cannot be cast to non-null type android.view.View");
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(c828000WTj3, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat3.setDuration(230L);
        final AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
        C828000WTj c828000WTj4 = introduceCardWidget.e;
        Intrinsics.checkNotNull(c828000WTj4, "null cannot be cast to non-null type android.view.View");
        TimonTransmit.android_view_View_post(c828000WTj4, new Runnable() { // from class: X.0oQd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C828000WTj c828000WTj5 = introduceCardWidget.e;
                Intrinsics.checkNotNull(c828000WTj5, "null cannot be cast to non-null type android.view.View");
                c828000WTj5.setPivotX(0.0f);
                C828000WTj c828000WTj6 = introduceCardWidget.e;
                Intrinsics.checkNotNull(c828000WTj6, "null cannot be cast to non-null type android.view.View");
                Intrinsics.checkNotNull(introduceCardWidget.e, "null cannot be cast to non-null type android.view.View");
                c828000WTj6.setPivotY(r0.getHeight());
                animatorSet.start();
            }
        });
        TrackMiniGameCardService trackMiniGameCardService = (TrackMiniGameCardService) ((AudienceMiniGameIntroCardService) aLambdaS149S0400000_30.l3).a.getService(TrackMiniGameCardService.class);
        String str2 = ((C828130WTw) aLambdaS149S0400000_30.l0).LIZJ;
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        trackMiniGameCardService.getClass();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(trackMiniGameCardService.LIZIZ());
        trackMiniGameCardService.LIZ(linkedHashMap);
        if (z) {
            str = "type1";
        } else {
            str = "type2";
        }
        linkedHashMap.put("ad_show_type", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_audience_ad_show", linkedHashMap, Room.class, C274780Aj3.class);
        ((C1476950oQc) aLambdaS149S0400000_30.l1).LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS149S0400000_30 aLambdaS149S0400000_30) {
        String str;
        String strLJII;
        String strLIZJ;
        HashMap map = (HashMap) aLambdaS149S0400000_30.l0;
        if (map == null || (str = (String) map.get("schema")) == null) {
            C1469540oEf c1469540oEf = ((CandyToolbarContextService) ((AudienceLaunchMgContextService) aLambdaS149S0400000_30.l3).getOpenPlatformContext().LIZIZ(CandyToolbarContextService.class)).b;
            if (c1469540oEf != null) {
                str = c1469540oEf.LIZLLL;
            } else {
                str = null;
            }
        }
        C1469690oEu c1469690oEu = new C1469690oEu(str);
        if (!new SSettingKey<Boolean>() { // from class: X.0OmY
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            c1469690oEu.LJFF(SchemaInfo.LaunchMode.HOST_STACK);
        }
        ((AudienceLaunchMgContextService) aLambdaS149S0400000_30.l3).getClass();
        SchemaInfo schemaInfoLIZJ = new C1469690oEu(str).LIZJ();
        if (schemaInfoLIZJ != null && (strLIZJ = schemaInfoLIZJ.LIZJ("launch_config")) != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strLIZJ).optJSONObject("xscreen_config");
                if (jSONObjectOptJSONObject != null) {
                    double dOptDouble = jSONObjectOptJSONObject.optDouble("rate");
                    if (dOptDouble > 0.0d && dOptDouble < 1.0d) {
                        c1469690oEu.LJFF(SchemaInfo.LaunchMode.HOST_STACK);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min51.lau.lau24", "isXScreenLaunch", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        SchemaInfo schemaInfoLIZJ2 = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ2 == null || (strLJII = schemaInfoLIZJ2.LJII()) == null) {
            strLJII = "";
        }
        AudienceLaunchMgContextService audienceLaunchMgContextService = (AudienceLaunchMgContextService) aLambdaS149S0400000_30.l3;
        audienceLaunchMgContextService.LJIIIZ(strLJII, audienceLaunchMgContextService.LJIIIIZZ((MountedMiniGameSource) aLambdaS149S0400000_30.l2, strLJII, (HashMap) aLambdaS149S0400000_30.l0), new ALambdaS503S0200000_30((AudienceLaunchMgContextService) aLambdaS149S0400000_30.l3, (AudienceLaunchMgContextService) aLambdaS149S0400000_30.l1, (Function1<? super String, Unit>) 114));
        AudienceLaunchMgContextService audienceLaunchMgContextService2 = (AudienceLaunchMgContextService) aLambdaS149S0400000_30.l3;
        audienceLaunchMgContextService2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = audienceLaunchMgContextService2.b;
        if (j == 0 || jCurrentTimeMillis - j > 60000) {
            audienceLaunchMgContextService2.b = jCurrentTimeMillis;
            Lazy<LiveOpenPlatformMgClient> lazy = LiveOpenPlatformMgClient.LIZJ;
            Observable<AbstractC19783912Ly> observableReportLiveSum = ((MiniGameAudienceApi) C1467810oBs.LIZ().LIZ(MiniGameAudienceApi.class)).reportLiveSum(audienceLaunchMgContextService2.getOpenPlatformContext().f, 1);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableReportLiveSum.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(239), 427), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(audienceLaunchMgContextService2, 978), 427));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            audienceLaunchMgContextService2.autoDispose(disposableSubscribe);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S0400000_30(LynxOpenPlugin lynxOpenPlugin, View view, LynxViewCreationListener lynxViewCreationListener, IOpenLynxComponent iOpenLynxComponent, int i) {
        super(0);
        this.$t = i;
        this.l3 = lynxOpenPlugin;
        this.l2 = view;
        this.l1 = lynxViewCreationListener;
        this.l0 = iOpenLynxComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS149S0400000_30(AudienceMiniGameIntroCardService audienceMiniGameIntroCardService, AudienceMiniGameIntroCardService audienceMiniGameIntroCardService2, C828130WTw c828130WTw, IntroduceCardWidget<C828130WTw> introduceCardWidget, C1476950oQc c1476950oQc) {
        super(0);
        this.$t = c1476950oQc;
        this.l3 = audienceMiniGameIntroCardService;
        this.l0 = audienceMiniGameIntroCardService2;
        this.l2 = c828130WTw;
        this.l1 = introduceCardWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS149S0400000_30(HashMap map, HashMap<String, String> map2, AudienceLaunchMgContextService audienceLaunchMgContextService, MountedMiniGameSource mountedMiniGameSource, Function1<? super String, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = map;
        this.l3 = map2;
        this.l2 = audienceLaunchMgContextService;
        this.l1 = mountedMiniGameSource;
    }
}
