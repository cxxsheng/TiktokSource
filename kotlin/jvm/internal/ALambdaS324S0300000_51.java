package kotlin.jvm.internal;

import X.AbstractC400460FgH;
import X.C1375050lmG;
import X.C14PW;
import X.C14PX;
import X.C1GLK;
import X.C1GMA;
import X.C1GMQ;
import X.C1HQH;
import X.C2341701Gej;
import X.C2341711Gek;
import X.C2342451Gfw;
import X.C2342461Gfx;
import X.C2342471Gfy;
import X.C2342481Gfz;
import X.C2344011GiS;
import X.C2344021GiT;
import X.C2344691GjY;
import X.C2345371Gke;
import X.C2350921Gtb;
import X.C2353931GyS;
import X.C2353951GyU;
import X.C2354121Gyl;
import X.C898903Wm;
import X.InterfaceC1757550vjC;
import X.InterfaceC2347751GoU;
import X.InterfaceC2361541HPp;
import X.InterfaceC537170KvI;
import X.RunnableC2350931Gtc;
import android.app.AlertDialog;
import android.media.MediaPlayer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.LiveData;
import androidx.paging.PositionalDataSource;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.ILiveCommerceService;
import com.bytedance.android.ec.core.monitor.CommerceMonitorManager;
import com.bytedance.android.ec.core.monitor.MetricNames;
import com.bytedance.android.ec.local.api.IECLocalLogApi;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.model.live.ECCustomizedElement;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.ec.yata.chain.event.EventContext;
import com.bytedance.android.ec.yata.chain.trigger.ChainCenter;
import com.bytedance.android.ec.yata.chain.trigger.EventDebugInfo;
import com.bytedance.android.ec.yata.chain.trigger.PipDataNode;
import com.bytedance.android.ec.yata.common.init.YataSDK;
import com.bytedance.android.livesdk.gamesticker.hok.HokGameRoleView;
import com.bytedance.android.livesdk.gamesticker.hok.anim.ShowEquipTask;
import com.bytedance.android.livesdk.gamesticker.hok.anim.ShowMoneyTask;
import com.bytedance.android.livesdk.gamesticker.hok.anim.ShowWinTask;
import com.bytedance.android.livesdk.gamesticker.hok.anim.TaskState;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameLiveView;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameRoleView;
import com.bytedance.android.livesdk.gamesticker.t01.anim.ShowInfoTask;
import com.bytedance.android.livesdk.livecommerce.iron.ui.TitleSwitchHelperV2;
import com.bytedance.android.livesdk.livecommerce.opt.ECLivePerformanceMonitor;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.android.monitorV2.entity.JsbErrorData;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.LynxGetDataCallback;
import com.lynx.tasm.LynxView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.presenter.BlockSwipeUpProcedure;
import com.ss.android.ugc.aweme.im.sdk.media.process.pic.PicPermissionCheckProcess;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaProcessDialogHelper;
import com.ss.android.ugc.aweme.openplatform.bulletjsb.ShowOpenAuthHalf;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.floatgroup.FloatableFloatGroup;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.GenericTemplateCutScene;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.panel.view.CenterMaskView;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class ALambdaS324S0300000_51 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(C2341701Gej c2341701Gej, C2341701Gej c2341701Gej2, PositionalDataSource.LoadRangeParams loadRangeParams, PositionalDataSource.LoadRangeCallback<C2342471Gfy> loadRangeCallback) {
        super(0);
        this.$t = loadRangeCallback;
        this.l2 = c2341701Gej;
        this.l1 = c2341701Gej2;
        this.l0 = loadRangeParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(C2341711Gek c2341711Gek, C2341711Gek c2341711Gek2, PositionalDataSource.LoadRangeParams loadRangeParams, PositionalDataSource.LoadRangeCallback<C2342481Gfz> loadRangeCallback) {
        super(0);
        this.$t = loadRangeCallback;
        this.l2 = c2341711Gek;
        this.l1 = c2341711Gek2;
        this.l0 = loadRangeParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(HokGameRoleView hokGameRoleView, C1HQH c1hqh, ShowEquipTask showEquipTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = hokGameRoleView;
        this.l1 = c1hqh;
        this.l2 = showEquipTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(HokGameRoleView hokGameRoleView, C1HQH c1hqh, ShowMoneyTask showMoneyTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = hokGameRoleView;
        this.l1 = c1hqh;
        this.l2 = showMoneyTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(HokGameRoleView hokGameRoleView, C1HQH c1hqh, ShowWinTask showWinTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = hokGameRoleView;
        this.l1 = c1hqh;
        this.l2 = showWinTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(HokGameRoleView hokGameRoleView, ShowEquipTask showEquipTask, InterfaceC2361541HPp interfaceC2361541HPp, int i) {
        super(0);
        this.$t = i;
        this.l1 = hokGameRoleView;
        this.l2 = showEquipTask;
        this.l0 = interfaceC2361541HPp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(HokGameRoleView hokGameRoleView, ShowWinTask showWinTask, InterfaceC2361541HPp interfaceC2361541HPp, int i) {
        super(0);
        this.$t = i;
        this.l1 = hokGameRoleView;
        this.l2 = showWinTask;
        this.l0 = interfaceC2361541HPp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(T01GameRoleView t01GameRoleView, T01GameLiveView t01GameLiveView, ShowInfoTask showInfoTask, int i) {
        super(0);
        this.$t = i;
        this.l1 = t01GameRoleView;
        this.l0 = t01GameLiveView;
        this.l2 = showInfoTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(TitleSwitchHelperV2 titleSwitchHelperV2, TitleSwitchHelperV2 titleSwitchHelperV22, List<ECCustomizedElement> list, C1GMA c1gma) {
        super(0);
        this.$t = c1gma;
        this.l2 = titleSwitchHelperV2;
        this.l1 = titleSwitchHelperV22;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(LivePromotionListPagingDataSource livePromotionListPagingDataSource, LivePromotionListPagingDataSource livePromotionListPagingDataSource2, PositionalDataSource.LoadRangeParams loadRangeParams, PositionalDataSource.LoadRangeCallback<C2344691GjY> loadRangeCallback) {
        super(0);
        this.$t = loadRangeCallback;
        this.l2 = livePromotionListPagingDataSource;
        this.l1 = livePromotionListPagingDataSource2;
        this.l0 = loadRangeParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(LynxView lynxView, CommonEvent commonEvent, JsbErrorData jsbErrorData, int i) {
        super(0);
        this.$t = i;
        this.l2 = lynxView;
        this.l1 = commonEvent;
        this.l0 = jsbErrorData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(BlockSwipeUpProcedure blockSwipeUpProcedure, BlockSwipeUpProcedure blockSwipeUpProcedure2, LiveData<Integer> liveData, Aweme aweme) {
        super(0);
        this.$t = aweme;
        this.l2 = blockSwipeUpProcedure;
        this.l1 = blockSwipeUpProcedure2;
        this.l0 = liveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(ShowOpenAuthHalf showOpenAuthHalf, JSONObject jSONObject, InterfaceC537170KvI interfaceC537170KvI, int i) {
        super(0);
        this.$t = i;
        this.l2 = showOpenAuthHalf;
        this.l1 = jSONObject;
        this.l0 = interfaceC537170KvI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AlertDialog> objectRef2, C1GMQ c1gmq, C2353951GyU c2353951GyU) {
        super(0);
        this.$t = c2353951GyU;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = c1gmq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AlertDialog> objectRef2, C2344011GiS c2344011GiS, C2353951GyU c2353951GyU) {
        super(0);
        this.$t = c2353951GyU;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = c2344011GiS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(Ref.ObjectRef objectRef, Ref.ObjectRef<AlertDialog> objectRef2, C2344021GiT c2344021GiT, C2353951GyU c2353951GyU) {
        super(0);
        this.$t = c2353951GyU;
        this.l1 = objectRef;
        this.l0 = objectRef2;
        this.l2 = c2344021GiT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(float[] fArr, float[] fArr2, ILiveCommerceService iLiveCommerceService, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = fArr;
        this.l2 = fArr2;
        this.l0 = iLiveCommerceService;
    }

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
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ILiveCommerceService iLiveCommerceService;
        float[] fArr = (float[]) aLambdaS324S0300000_51.l1;
        if ((fArr == null || fArr.length == 0) && (iLiveCommerceService = (ILiveCommerceService) aLambdaS324S0300000_51.l2) != null) {
            iLiveCommerceService.doPromotionListCartEntryIconMotion();
        }
        Function0 function0 = (Function0) aLambdaS324S0300000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ILiveCommerceService iLiveCommerceService;
        float[] fArr = (float[]) aLambdaS324S0300000_51.l1;
        if ((fArr == null || fArr.length == 0) && (iLiveCommerceService = (ILiveCommerceService) aLambdaS324S0300000_51.l2) != null) {
            iLiveCommerceService.doPromotionListCartEntryIconMotion();
        }
        Function0 function0 = (Function0) aLambdaS324S0300000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((LivePromotionListPagingDataSource) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((LivePromotionListPagingDataSource) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((LivePromotionListPagingDataSource) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((LivePromotionListPagingDataSource) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ILiveCommerceService iLiveCommerceService;
        float[] fArr = (float[]) aLambdaS324S0300000_51.l1;
        if ((fArr == null || fArr.length == 0) && (iLiveCommerceService = (ILiveCommerceService) aLambdaS324S0300000_51.l2) != null) {
            iLiveCommerceService.doPromotionListCartEntryIconMotion();
        }
        Function0 function0 = (Function0) aLambdaS324S0300000_51.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        final LynxView lynxView = (LynxView) aLambdaS324S0300000_51.l2;
        final CommonEvent commonEvent = (CommonEvent) aLambdaS324S0300000_51.l1;
        final JsbErrorData jsbErrorData = (JsbErrorData) aLambdaS324S0300000_51.l0;
        lynxView.getCurrentData(new LynxGetDataCallback() { // from class: X.1GY8
            @Override // com.lynx.tasm.LynxGetDataCallback
            public final void onFail(String str) {
                LynxViewDataManager.j.LIZIZ(lynxView, commonEvent);
                LynxViewDataManager.j.LIZJ(lynxView, commonEvent, jsbErrorData.getErrorCode(), jsbErrorData.getErrorMessage());
            }

            @Override // com.lynx.tasm.LynxGetDataCallback
            public final void onSuccess(JavaOnlyMap javaOnlyMap) throws JSONException {
                JSONObject jSONObject;
                CommonEvent commonEvent2 = commonEvent;
                if (javaOnlyMap != null) {
                    jSONObject = javaOnlyMap.toJSONObject();
                } else {
                    jSONObject = null;
                }
                commonEvent2.LJFF("state_info", jSONObject);
                LynxViewDataManager.j.LIZIZ(lynxView, commonEvent);
                LynxViewDataManager.j.LIZJ(lynxView, commonEvent, jsbErrorData.getErrorCode(), jsbErrorData.getErrorMessage());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((HokGameRoleView) aLambdaS324S0300000_51.l0).setRoleInfo(null);
        ((C1HQH) aLambdaS324S0300000_51.l1).LLILLJJLI();
        ((ShowEquipTask) aLambdaS324S0300000_51.l2).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341701Gej) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341701Gej) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341701Gej) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341701Gej) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.app.AlertDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((Ref.ObjectRef) aLambdaS324S0300000_51.l1).element = MediaProcessDialogHelper.LIZ.LIZIZ((C2344021GiT) aLambdaS324S0300000_51.l0, new ALambdaS882S0100000_51((C2353951GyU) aLambdaS324S0300000_51.l2, 261));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.app.AlertDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((Ref.ObjectRef) aLambdaS324S0300000_51.l1).element = MediaProcessDialogHelper.LIZ.LIZIZ((C2344011GiS) aLambdaS324S0300000_51.l0, new ALambdaS882S0100000_51((C2353951GyU) aLambdaS324S0300000_51.l2, 261));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.app.AlertDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((Ref.ObjectRef) aLambdaS324S0300000_51.l1).element = MediaProcessDialogHelper.LIZ.LIZIZ((C1GMQ) aLambdaS324S0300000_51.l0, new ALambdaS882S0100000_51((C2353951GyU) aLambdaS324S0300000_51.l2, 261));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        PicPermissionCheckProcess picPermissionCheckProcess = (PicPermissionCheckProcess) aLambdaS324S0300000_51.l2;
        C2353931GyS c2353931GyS = (C2353931GyS) aLambdaS324S0300000_51.l0;
        picPermissionCheckProcess.LIZ(c2353931GyS, new ALambdaS523S0200000_51(c2353931GyS, (C2353931GyS) aLambdaS324S0300000_51.l1, (Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit>) 28));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, android.app.AlertDialog] */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((Ref.ObjectRef) aLambdaS324S0300000_51.l1).element = MediaProcessDialogHelper.LIZ.LIZIZ((C2344011GiS) aLambdaS324S0300000_51.l0, new ALambdaS882S0100000_51((C2353951GyU) aLambdaS324S0300000_51.l2, 261));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341711Gek) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341711Gek) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341711Gek) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((C2341711Gek) aLambdaS324S0300000_51.l2).LJIIJJI((PositionalDataSource.LoadRangeParams) aLambdaS324S0300000_51.l1, (PositionalDataSource.LoadRangeCallback) aLambdaS324S0300000_51.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((ShowOpenAuthHalf) aLambdaS324S0300000_51.l2).LIZIZ((InterfaceC537170KvI) aLambdaS324S0300000_51.l0, (JSONObject) aLambdaS324S0300000_51.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((HokGameRoleView) aLambdaS324S0300000_51.l0).setRoleInfo(null);
        ((C1HQH) aLambdaS324S0300000_51.l1).LLILLJJLI();
        ((ShowMoneyTask) aLambdaS324S0300000_51.l2).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((HokGameRoleView) aLambdaS324S0300000_51.l0).setRoleInfo(null);
        ((C1HQH) aLambdaS324S0300000_51.l1).LLILLJJLI();
        ((ShowWinTask) aLambdaS324S0300000_51.l2).LIZJ(TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((T01GameRoleView) aLambdaS324S0300000_51.l1).setRoleInfo(((ShowInfoTask) aLambdaS324S0300000_51.l2).LJ);
        ((T01GameLiveView) aLambdaS324S0300000_51.l0).setLiveInfo(((ShowInfoTask) aLambdaS324S0300000_51.l2).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((T01GameRoleView) aLambdaS324S0300000_51.l1).setRoleInfo(null);
        ((T01GameLiveView) aLambdaS324S0300000_51.l0).setLiveInfo(null);
        ((ShowInfoTask) aLambdaS324S0300000_51.l2).LIZIZ(com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState.END);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((HokGameRoleView) aLambdaS324S0300000_51.l1).setRoleInfo(((ShowEquipTask) aLambdaS324S0300000_51.l2).LJ);
        ((InterfaceC2361541HPp) aLambdaS324S0300000_51.l0).LJ().setEquipState(((ShowEquipTask) aLambdaS324S0300000_51.l2).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((HokGameRoleView) aLambdaS324S0300000_51.l1).setRoleInfo(((ShowMoneyTask) aLambdaS324S0300000_51.l2).LJ);
        ((InterfaceC2361541HPp) aLambdaS324S0300000_51.l0).LIZLLL().setMoneyCount(((ShowMoneyTask) aLambdaS324S0300000_51.l2).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ViewGroup viewGroup;
        ViewParent parent = ((View) aLambdaS324S0300000_51.l0).getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, (View) aLambdaS324S0300000_51.l0);
        }
        ((FloatableFloatGroup) aLambdaS324S0300000_51.l2).LIZIZ.addView((View) aLambdaS324S0300000_51.l0);
        View view = (View) aLambdaS324S0300000_51.l1;
        if (view != null) {
            view.requestFocus();
        }
        InterfaceC2347751GoU interfaceC2347751GoU = ((FloatableFloatGroup) aLambdaS324S0300000_51.l2).LIZLLL;
        if (interfaceC2347751GoU != null) {
            interfaceC2347751GoU.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        CenterMaskView centerMaskView = ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).d;
        if (centerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            centerMaskView = null;
        }
        TimonTransmit.android_view_View_postDelayed(centerMaskView, ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).D, 300L);
        ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).getUiActions().LJ.invoke(Boolean.valueOf(((Ref.BooleanRef) aLambdaS324S0300000_51.l0).element), Boolean.valueOf(((Ref.BooleanRef) aLambdaS324S0300000_51.l1).element));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        ((HokGameRoleView) aLambdaS324S0300000_51.l1).setRoleInfo(((ShowWinTask) aLambdaS324S0300000_51.l2).LJ);
        ((InterfaceC2361541HPp) aLambdaS324S0300000_51.l0).LIZIZ().setLiveInfo(((ShowWinTask) aLambdaS324S0300000_51.l2).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        CenterMaskView centerMaskView = ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).d;
        CenterMaskView centerMaskView2 = null;
        if (centerMaskView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            centerMaskView = null;
        }
        TimonTransmit.android_view_View_removeCallbacks(centerMaskView, ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).D);
        CenterMaskView centerMaskView3 = ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).d;
        if (centerMaskView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
        } else {
            centerMaskView2 = centerMaskView3;
        }
        centerMaskView2.LIZIZ();
        ((Ref.BooleanRef) aLambdaS324S0300000_51.l0).element = ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).getUiStates().getState().LJ.peekContent().booleanValue();
        ((Ref.BooleanRef) aLambdaS324S0300000_51.l1).element = false;
        ((GenericTemplateCutScene) aLambdaS324S0300000_51.l2).getUiActions().LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        Integer num = ((TitleSwitchHelperV2) aLambdaS324S0300000_51.l2).LJFF;
        if (num != null && num.intValue() > 0) {
            TitleSwitchHelperV2 titleSwitchHelperV2 = (TitleSwitchHelperV2) aLambdaS324S0300000_51.l2;
            List list = (List) aLambdaS324S0300000_51.l1;
            titleSwitchHelperV2.LIZ.LIZIZ(num.intValue(), list);
        } else {
            ((TitleSwitchHelperV2) aLambdaS324S0300000_51.l2).LIZ.LIZ((List) aLambdaS324S0300000_51.l1, true);
        }
        TitleSwitchHelperV2 titleSwitchHelperV22 = (TitleSwitchHelperV2) aLambdaS324S0300000_51.l2;
        titleSwitchHelperV22.LIZLLL.invoke((C1GMA) aLambdaS324S0300000_51.l0, titleSwitchHelperV22.LIZ.getShowContent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        AbstractC400460FgH abstractC400460FgHLIZ;
        PipDataNode pipDataNode;
        PipDataNode pipDataNode2;
        AbstractC400460FgH abstractC400460FgH;
        EventContext eventContext = ((C1GLK) aLambdaS324S0300000_51.l0).LJ;
        EventDebugInfo eventDebugInfo = null;
        if (eventContext == null || (abstractC400460FgH = eventContext.LJIIJJI) == null || (abstractC400460FgHLIZ = abstractC400460FgH.LIZ()) == null) {
            abstractC400460FgHLIZ = ((ChainCenter) aLambdaS324S0300000_51.l2).LIZ.LJIIIIZZ.LIZ((C1GLK) aLambdaS324S0300000_51.l0);
        }
        YataSDK.INSTANCE.getClass();
        if (YataSDK.LIZIZ()) {
            eventDebugInfo = new EventDebugInfo(new LinkedHashMap());
        }
        EventContext eventContext2 = ((C1GLK) aLambdaS324S0300000_51.l0).LJ;
        if (eventContext2 == null || (pipDataNode2 = eventContext2.LJIIL) == null || (pipDataNode = pipDataNode2.copy(pipDataNode2.key, pipDataNode2.data, pipDataNode2.previous, pipDataNode2.next)) == null) {
            pipDataNode = new PipDataNode(null, ((C1GLK) aLambdaS324S0300000_51.l0).LIZLLL.LIZ.LIZJ, null, null);
        }
        EventContext eventContext3 = new EventContext(((ChainCenter) aLambdaS324S0300000_51.l2).LIZ, (InterfaceC1757550vjC) aLambdaS324S0300000_51.l1, (C1GLK) aLambdaS324S0300000_51.l0, eventDebugInfo, abstractC400460FgHLIZ, pipDataNode);
        eventContext3.LIZIZ(new ALambdaS523S0200000_51(aLambdaS324S0300000_51, eventContext3, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        IECLocalLogApi iECLocalLogApiLocalLog;
        String str;
        String str2;
        String str3;
        ECLivePerformanceMonitor eCLivePerformanceMonitor = (ECLivePerformanceMonitor) aLambdaS324S0300000_51.l0;
        if (eCLivePerformanceMonitor != null) {
            C2345371Gke c2345371Gke = (C2345371Gke) aLambdaS324S0300000_51.l2;
            PromotionListController promotionListController = (PromotionListController) aLambdaS324S0300000_51.l1;
            boolean z = c2345371Gke.f;
            boolean z2 = c2345371Gke.e;
            String str4 = eCLivePerformanceMonitor.LJIILL;
            if (str4 != null) {
                CommerceMonitorManager commerceMonitorManager = CommerceMonitorManager.INSTANCE;
                commerceMonitorManager.stopMetricDurationMonitor(str4, MetricNames.DURATION);
                commerceMonitorManager.stopMetricDurationMonitor(str4, MetricNames.RENDER_DURATION);
                String str5 = ProfileManager.VERSION;
                if (!z) {
                    str3 = "0";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                commerceMonitorManager.setCategory(str4, "use_cache", str3);
                if (!z2) {
                    str5 = "0";
                }
                commerceMonitorManager.setCategory(str4, "use_layout_cache", str5);
                commerceMonitorManager.setCategory(str4, Scene.SCENE_SERVICE, eCLivePerformanceMonitor.LIZJ);
                commerceMonitorManager.reportAndRemoveDurationMonitor(str4);
            }
            if (eCLivePerformanceMonitor.LJ == 1) {
                promotionListController.LLIIIL(c2345371Gke.f);
                promotionListController.LLIIIZ(c2345371Gke.e);
            }
        }
        C2345371Gke c2345371Gke2 = (C2345371Gke) aLambdaS324S0300000_51.l2;
        c2345371Gke2.getClass();
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iECLocalLogApiLocalLog = eCLocalService.localLog()) != null) {
            if (c2345371Gke2.f) {
                str = "商列命中缓存数据,";
            } else {
                str = "商列未命中缓存数据,";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            if (c2345371Gke2.e) {
                str2 = "命中缓存布局";
            } else {
                str2 = "未命中缓存布局";
            }
            sb.append(str2);
            iECLocalLogApiLocalLog.log(4, "LIVE_PROMOTION_LIST", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$19(kotlin.jvm.internal.ALambdaS324S0300000_51 r12) {
        /*
            java.lang.Object r2 = r12.l2
            com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter r2 = (com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter) r2
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r2.j
            if (r4 == 0) goto L44
            java.lang.Object r3 = r12.l0
            X.1Gfw r3 = (X.C2342451Gfw) r3
            java.lang.Object r6 = r12.l1
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r6 = (com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard) r6
            boolean r0 = r4 instanceof X.C2342431Gfu
            r12 = 0
            if (r0 == 0) goto L47
            r1 = r4
            X.1Gfu r1 = (X.C2342431Gfu) r1
            boolean r0 = r1.f
            if (r0 != 0) goto L47
            int r0 = r1.h
            if (r0 != 0) goto L47
            java.util.Map r3 = X.C02MG.LJII(r3)
            java.lang.String r2 = "receiveRoomUpdateMessage"
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r1.f
            if (r0 != 0) goto L44
            X.0pK9 r0 = r1.d
            if (r0 == 0) goto L44
            android.view.View r1 = r0.itemView
            boolean r0 = r1 instanceof X.C2321541FnJ
            if (r0 == 0) goto L44
            X.1FnJ r1 = (X.C2321541FnJ) r1
            if (r1 == 0) goto L44
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r3)
            r1.onEvent(r2, r0)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            boolean r0 = r4 instanceof X.C2343031Ggs
            if (r0 == 0) goto L44
            X.1Ggs r4 = (X.C2343031Ggs) r4
            int r0 = r4.j
            if (r0 != 0) goto L44
            X.1Gfa r1 = r2.f
            if (r1 == 0) goto L44
            r0 = 0
            boolean r0 = r1.LJFF(r0)
            if (r0 == 0) goto L81
            java.util.List r0 = r1.LIZJ()
            if (r0 == 0) goto L44
        L62:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L44
            r7 = 0
            androidx.fragment.app.FragmentActivity r8 = r2.h
            int r9 = r2.d
            int r10 = r2.i
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesResponse r1 = r2.e
            X.1Gcl r0 = X.C2340481Gcl.LIZ
            X.1GSS r11 = r2.f8003m
            if (r1 == 0) goto L7d
            java.lang.Boolean r12 = r1.isTalentShowcase()
        L7d:
            r4.m2(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L44
        L81:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS324S0300000_51.invoke$19(kotlin.jvm.internal.ALambdaS324S0300000_51):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS324S0300000_51 r12) {
        /*
            java.lang.Object r2 = r12.l2
            com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter r2 = (com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter) r2
            androidx.recyclerview.widget.RecyclerView$ViewHolder r4 = r2.j
            if (r4 == 0) goto L44
            java.lang.Object r3 = r12.l0
            X.1Gfx r3 = (X.C2342461Gfx) r3
            java.lang.Object r6 = r12.l1
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r6 = (com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard) r6
            boolean r0 = r4 instanceof X.C2342441Gfv
            r12 = 0
            if (r0 == 0) goto L47
            r1 = r4
            X.1Gfv r1 = (X.C2342441Gfv) r1
            boolean r0 = r1.f
            if (r0 != 0) goto L47
            int r0 = r1.h
            if (r0 != 0) goto L47
            java.util.Map r3 = X.C513001sT.LJII(r3)
            java.lang.String r2 = "receiveRoomUpdateMessage"
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            boolean r0 = r1.f
            if (r0 != 0) goto L44
            X.0pKB r0 = r1.d
            if (r0 == 0) goto L44
            android.view.View r1 = r0.itemView
            boolean r0 = r1 instanceof X.C2321491FnE
            if (r0 == 0) goto L44
            X.1FnE r1 = (X.C2321491FnE) r1
            if (r1 == 0) goto L44
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r3)
            r1.onEvent(r2, r0)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            boolean r0 = r4 instanceof X.C2343021Ggr
            if (r0 == 0) goto L44
            X.1Ggr r4 = (X.C2343021Ggr) r4
            int r0 = r4.j
            if (r0 != 0) goto L44
            X.1Gfb r1 = r2.f
            if (r1 == 0) goto L44
            r0 = 0
            boolean r0 = r1.LJFF(r0)
            if (r0 == 0) goto L81
            java.util.List r0 = r1.LIZJ()
            if (r0 == 0) goto L44
        L62:
            java.lang.Object r5 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.util.Map r5 = (java.util.Map) r5
            if (r5 == 0) goto L44
            r7 = 0
            androidx.fragment.app.FragmentActivity r8 = r2.h
            int r9 = r2.d
            int r10 = r2.i
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse r1 = r2.e
            com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil r0 = com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil.LIZ
            X.1GS9 r11 = r2.f11038m
            if (r1 == 0) goto L7d
            java.lang.Boolean r12 = r1.isTalentShowcase()
        L7d:
            r4.m2(r5, r6, r7, r8, r9, r10, r11, r12)
            goto L44
        L81:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS324S0300000_51.invoke$30(kotlin.jvm.internal.ALambdaS324S0300000_51):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS324S0300000_51 aLambdaS324S0300000_51) {
        Object value;
        Boolean boolValueOf;
        Integer num;
        int iLIZJ;
        long j;
        Integer num2;
        Map<String, C14PW> mapLIZIZ;
        C14PW c14pw;
        String str = ((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LJIJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnSwipedListener >>> progress=");
        LiveData liveData = (LiveData) aLambdaS324S0300000_51.l1;
        if (liveData != null) {
            value = liveData.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", playDurationLimitation=");
        sb.append(((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LJ);
        sb.append(", dontShowTipPoint=");
        sb.append(((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LJFF);
        sb.append(", isShowing=");
        C1375050lmG c1375050lmG = ((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LJIIJ;
        if (c1375050lmG != null) {
            boolValueOf = Boolean.valueOf(c1375050lmG.LIZLLL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALog.i(str, StringBuilderCache.release(sb));
        BlockSwipeUpProcedure blockSwipeUpProcedure = (BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2;
        int iIntValue = 0;
        if (!blockSwipeUpProcedure.LJIIJJI) {
            blockSwipeUpProcedure.LJIIJJI = true;
            Aweme aweme = (Aweme) aLambdaS324S0300000_51.l0;
            LiveData liveData2 = (LiveData) aLambdaS324S0300000_51.l1;
            C14PX c14px = C14PX.LIZ;
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            c14px.getClass();
            C898903Wm c898903Wm = C14PX.LIZLLL;
            if (c898903Wm != null && (mapLIZIZ = c898903Wm.LIZIZ()) != null && (c14pw = mapLIZIZ.get(aid)) != null) {
                iLIZJ = c14pw.LIZJ();
            } else {
                iLIZJ = C14PX.LIZIZ.LIZJ();
            }
            long millis = TimeUnit.SECONDS.toMillis(iLIZJ);
            if (liveData2 != null && (num2 = (Integer) liveData2.getValue()) != null) {
                iIntValue = num2.intValue();
            }
            long j2 = iIntValue + millis;
            if (blockSwipeUpProcedure.LJIIJ != null) {
                j = 1730;
            } else {
                j = 0;
            }
            long j3 = j2 + j;
            blockSwipeUpProcedure.LJ = j3;
            blockSwipeUpProcedure.LJFF = j3 - Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            String str2 = blockSwipeUpProcedure.LJIJI;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSwipeUp >>> set to playDurationLimitation=");
            sb2.append(blockSwipeUpProcedure.LJ);
            sb2.append(", dontShowTipPoint=");
            sb2.append(blockSwipeUpProcedure.LJFF);
            ALog.i(str2, StringBuilderCache.release(sb2));
            ((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LIZIZ.mFeedContext.feedPlayerContext();
            BlockSwipeUpProcedure blockSwipeUpProcedure2 = (BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2;
            C1375050lmG c1375050lmG2 = blockSwipeUpProcedure2.LJIIJ;
            if (c1375050lmG2 != null) {
                c1375050lmG2.LJFF();
            }
            C1375050lmG c1375050lmG3 = blockSwipeUpProcedure2.LJIIJ;
            if (c1375050lmG3 != null) {
                c1375050lmG3.LJI(blockSwipeUpProcedure2.LIZ());
            }
            ((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LIZIZ.mFeedContext.feedPlayerContext().LJIIJ().LJLJLJ();
            final C2350921Gtb c2350921Gtb = ((BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2).LJIIIZ;
            if (c2350921Gtb != null) {
                try {
                    c2350921Gtb.LIZIZ.setVolume(1.0f, 1.0f);
                    IPlayerManager iPlayerManager = c2350921Gtb.LIZ;
                    if (iPlayerManager != null) {
                        iPlayerManager.LJFF();
                    }
                    c2350921Gtb.LIZJ = new RunnableC2350931Gtc(c2350921Gtb);
                    c2350921Gtb.LIZIZ.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1Gtd
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer mediaPlayer) {
                            RunnableC2350931Gtc runnableC2350931Gtc = c2350921Gtb.LIZJ;
                            if (runnableC2350931Gtc != null) {
                                runnableC2350931Gtc.run();
                            }
                            c2350921Gtb.LIZJ = null;
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2350921Gtb.LIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.mai1.uns.h.rel10", "pl", "java/lang/Exception", ProfileManager.VERSION);
                    RunnableC2350931Gtc runnableC2350931Gtc = c2350921Gtb.LIZJ;
                    if (runnableC2350931Gtc != null) {
                        runnableC2350931Gtc.run();
                    }
                    c2350921Gtb.LIZJ = null;
                }
            }
        } else {
            LiveData liveData3 = (LiveData) aLambdaS324S0300000_51.l1;
            if (liveData3 != null && (num = (Integer) liveData3.getValue()) != null) {
                iIntValue = num.intValue();
            }
            long j4 = iIntValue;
            BlockSwipeUpProcedure blockSwipeUpProcedure3 = (BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2;
            if (j4 < blockSwipeUpProcedure3.LJFF) {
                ALog.i(blockSwipeUpProcedure3.LJIJI, "onSwipeUp >>> show tips again");
                BlockSwipeUpProcedure blockSwipeUpProcedure4 = (BlockSwipeUpProcedure) aLambdaS324S0300000_51.l2;
                C1375050lmG c1375050lmG4 = blockSwipeUpProcedure4.LJIIJ;
                if (c1375050lmG4 != null) {
                    c1375050lmG4.LJFF();
                }
                C1375050lmG c1375050lmG5 = blockSwipeUpProcedure4.LJIIJ;
                if (c1375050lmG5 != null) {
                    c1375050lmG5.LJI(blockSwipeUpProcedure4.LIZ());
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS324S0300000_51(PicPermissionCheckProcess picPermissionCheckProcess, PicPermissionCheckProcess picPermissionCheckProcess2, C2353931GyS c2353931GyS, Function1<? super Pair<C2354121Gyl, ? extends Map<String, String>>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = picPermissionCheckProcess;
        this.l0 = picPermissionCheckProcess2;
        this.l1 = c2353931GyS;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, C2342451Gfw c2342451Gfw, LiveGoodsShelvesCard liveGoodsShelvesCard, int i) {
        super(0);
        this.$t = i;
        this.l2 = liveLocalLifeGoodsAdapter;
        this.l0 = c2342451Gfw;
        this.l1 = liveGoodsShelvesCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(GenericTemplateCutScene genericTemplateCutScene, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, int i) {
        super(0);
        this.$t = i;
        this.l2 = genericTemplateCutScene;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter, C2342461Gfx c2342461Gfx, com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard liveGoodsShelvesCard, int i) {
        super(0);
        this.$t = i;
        this.l2 = liveLocalLifeGoodsAdapter;
        this.l0 = c2342461Gfx;
        this.l1 = liveGoodsShelvesCard;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(ChainCenter chainCenter, C1GLK c1glk, InterfaceC1757550vjC interfaceC1757550vjC, int i) {
        super(0);
        this.$t = i;
        this.l2 = chainCenter;
        this.l0 = c1glk;
        this.l1 = interfaceC1757550vjC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(ECLivePerformanceMonitor eCLivePerformanceMonitor, C2345371Gke c2345371Gke, PromotionListController promotionListController, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCLivePerformanceMonitor;
        this.l2 = c2345371Gke;
        this.l1 = promotionListController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(View view, FloatableFloatGroup floatableFloatGroup, View view2, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l2 = floatableFloatGroup;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(T01GameRoleView t01GameRoleView, ShowInfoTask showInfoTask, T01GameLiveView t01GameLiveView, int i) {
        super(0);
        this.$t = i;
        this.l1 = t01GameRoleView;
        this.l2 = showInfoTask;
        this.l0 = t01GameLiveView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS324S0300000_51(HokGameRoleView hokGameRoleView, ShowMoneyTask showMoneyTask, InterfaceC2361541HPp interfaceC2361541HPp, int i) {
        super(0);
        this.$t = i;
        this.l1 = hokGameRoleView;
        this.l2 = showMoneyTask;
        this.l0 = interfaceC2361541HPp;
    }
}
