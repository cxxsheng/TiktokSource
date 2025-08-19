package kotlin.jvm.internal;

import X.AbstractC1456370ntQ;
import X.AbstractC1458910nxW;
import X.AbstractC1459050nxk;
import X.AbstractC1465510o8A;
import X.AbstractC1477020oQj;
import X.AbstractC1478310oSo;
import X.AbstractC1484310ocU;
import X.AbstractC1484320ocV;
import X.C06KA;
import X.C1428940nBB;
import X.C1433020nHl;
import X.C1443440nYZ;
import X.C1449210nhs;
import X.C1456380ntR;
import X.C1456390ntS;
import X.C1456400ntT;
import X.C1456410ntU;
import X.C1456460ntZ;
import X.C1456470nta;
import X.C1456480ntb;
import X.C1456490ntc;
import X.C1456500ntd;
import X.C1456970nuO;
import X.C1458720nxD;
import X.C1458830nxO;
import X.C1458920nxX;
import X.C1458940nxZ;
import X.C1458960nxb;
import X.C1458970nxc;
import X.C1458980nxd;
import X.C1458990nxe;
import X.C1459000nxf;
import X.C1459010nxg;
import X.C1459020nxh;
import X.C1459030nxi;
import X.C1459040nxj;
import X.C1459060nxl;
import X.C1459070nxm;
import X.C1459100nxp;
import X.C1459110nxq;
import X.C1459120nxr;
import X.C1461020o0v;
import X.C1462430o3C;
import X.C1462500o3J;
import X.C1463270o4Y;
import X.C1464280o6B;
import X.C1465070o7S;
import X.C1465090o7U;
import X.C1465500o89;
import X.C1465520o8B;
import X.C1465530o8C;
import X.C1465540o8D;
import X.C1465570o8G;
import X.C1465580o8H;
import X.C1465590o8I;
import X.C1465600o8J;
import X.C1470350oFy;
import X.C1470380oG1;
import X.C1470390oG2;
import X.C1470400oG3;
import X.C1470530oGG;
import X.C1472870oK2;
import X.C1475880oOt;
import X.C1475970oP2;
import X.C1477030oQk;
import X.C1477040oQl;
import X.C1477050oQm;
import X.C1477060oQn;
import X.C1477070oQo;
import X.C1477080oQp;
import X.C1478270oSk;
import X.C1478320oSp;
import X.C1478330oSq;
import X.C1478340oSr;
import X.C1478350oSs;
import X.C1478360oSt;
import X.C1478370oSu;
import X.C1478380oSv;
import X.C1478390oSw;
import X.C1478850oTg;
import X.C1478860oTh;
import X.C1478880oTj;
import X.C1478890oTk;
import X.C1478910oTm;
import X.C1478930oTo;
import X.C1478940oTp;
import X.C1478950oTq;
import X.C1478960oTr;
import X.C1479690oV2;
import X.C1479730oV6;
import X.C1479740oV7;
import X.C1479750oV8;
import X.C1479760oV9;
import X.C1479770oVA;
import X.C1479780oVB;
import X.C1479790oVC;
import X.C1479800oVD;
import X.C1479810oVE;
import X.C1479820oVF;
import X.C1479830oVG;
import X.C1479840oVH;
import X.C1479850oVI;
import X.C1479860oVJ;
import X.C1484290ocS;
import X.C1484300ocT;
import X.C1484360ocZ;
import X.C1621630sBy;
import X.C268930AZc;
import X.C297850BfA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1438910nRG;
import X.InterfaceC1467590oBW;
import X.InterfaceC1477950oSE;
import X.InterfaceC1481650oYC;
import Y.ACListenerS554S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.annie.api.data.subscribe.BaseDataObsProvider;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcast.api.model.StartLiveVisibilityRange;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.state.StateMachine;
import com.bytedance.android.live.broadcast.preview.container.PaidLiveTryDurationSelectView;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView;
import com.bytedance.android.live.broadcast.preview.ui.AbsLiveVisibilityDialog;
import com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserListFragment;
import com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.broadcast.utils.PaidLiveBroadcastUtils;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.opengame.cloud.CloudResultType$ClientResultType;
import com.bytedance.android.live.broadcastgame.opengame.control.report.ReportSubmitControl;
import com.bytedance.android.live.broadcastgame.opengame.openapi.BaseOpenMethod;
import com.bytedance.android.live.broadcastgame.opengame.openapi.OpenApiErrorInfo;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfRuntime;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.xplay.XplayCompositeTaskBuilderScopeImpl;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.effect.sticker.presenter.LiveInteractStickerInfoManager;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.MiniAppEntranceClickHandler;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.list.MiniAppChooseListFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchFragment;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.MiniAppChooseSearchViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.search.respository.MiniAppChooseSearchRepository;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.ExplainCardSettingDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.XplayTaskBuilderScopeImpl;
import com.bytedance.android.livesdk.chatroom.ui.EditIntroductionFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS967S0100000_30 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(C1463270o4Y c1463270o4Y, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1463270o4Y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(C1475880oOt c1475880oOt, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1475880oOt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(C1478270oSk c1478270oSk, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1478270oSk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(InterfaceC1481650oYC interfaceC1481650oYC, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1481650oYC;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS967S0100000_30(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC1456370ntQ, AbstractC1459050nxk, AbstractC1458910nxW>.StateDefinitionBuilder<C1456400ntT> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(PreviewVisibilityContainerDialog previewVisibilityContainerDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = previewVisibilityContainerDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(AbsLiveVisibilityDialog absLiveVisibilityDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = absLiveVisibilityDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(AbsStreamAllowlistDialog absStreamAllowlistDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = absStreamAllowlistDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(StartLiveVisibilityContext startLiveVisibilityContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = startLiveVisibilityContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(ReportSubmitControl reportSubmitControl, int i) {
        super(2);
        this.$t = i;
        this.l0 = reportSubmitControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(XplayCompositeTaskBuilderScopeImpl xplayCompositeTaskBuilderScopeImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = xplayCompositeTaskBuilderScopeImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(XplayMonitorSession xplayMonitorSession, int i) {
        super(2);
        this.$t = i;
        this.l0 = xplayMonitorSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS967S0100000_30(StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, StateMachine.GraphBuilder<AbstractC1478310oSo, AbstractC1465510o8A, AbstractC1477020oQj>.StateDefinitionBuilder<C1478340oSr> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(LiveInteractStickerInfoManager liveInteractStickerInfoManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveInteractStickerInfoManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(MiniAppChooseListFragment miniAppChooseListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppChooseListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(MiniAppChooseSearchFragment miniAppChooseSearchFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = miniAppChooseSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(ExplainCardSettingDialog explainCardSettingDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = explainCardSettingDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(com.bytedance.android.live.xplay.basic.XplayMonitorSession xplayMonitorSession, int i) {
        super(2);
        this.$t = i;
        this.l0 = xplayMonitorSession;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(XplayTaskBuilderScopeImpl xplayTaskBuilderScopeImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = xplayTaskBuilderScopeImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(EditIntroductionFragment editIntroductionFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = editIntroductionFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(ECReplaySettingItem eCReplaySettingItem, int i) {
        super(2);
        this.$t = i;
        this.l0 = eCReplaySettingItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS967S0100000_30(Function1 function1, Function1<? super BaseDataObsProvider<?>, ? extends Disposable> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS967S0100000_30(Function2 function2, Function2<? super InterfaceC1467590oBW, ? super C1484290ocS, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            case 51:
                return invoke$51(this, obj, obj2);
            case 52:
                return invoke$52(this, obj, obj2);
            case 53:
                return invoke$53(this, obj, obj2);
            case 54:
                return invoke$54(this, obj, obj2);
            case 55:
                return invoke$55(this, obj, obj2);
            case 56:
                return invoke$56(this, obj, obj2);
            case 57:
                return invoke$57(this, obj, obj2);
            case 58:
                return invoke$58(this, obj, obj2);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj, obj2);
            case 60:
                return invoke$60(this, obj, obj2);
            case 61:
                return invoke$61(this, obj, obj2);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj, obj2);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj, obj2);
            case 64:
                return invoke$64(this, obj, obj2);
            case 65:
                return invoke$65(this, obj, obj2);
            case 66:
                return invoke$66(this, obj, obj2);
            case 67:
                return invoke$67(this, obj, obj2);
            case 68:
                return invoke$68(this, obj, obj2);
            case 69:
                return invoke$69(this, obj, obj2);
            case 70:
                return invoke$70(this, obj, obj2);
            case 71:
                return invoke$71(this, obj, obj2);
            case 72:
                return invoke$72(this, obj, obj2);
            case 73:
                return invoke$73(this, obj, obj2);
            case 74:
                return invoke$74(this, obj, obj2);
            case 75:
                return invoke$75(this, obj, obj2);
            case 76:
                return invoke$76(this, obj, obj2);
            case 77:
                return invoke$77(this, obj, obj2);
            case 78:
                return invoke$78(this, obj, obj2);
            case 79:
                return invoke$79(this, obj, obj2);
            case 80:
                return invoke$80(this, obj, obj2);
            case 81:
                return invoke$81(this, obj, obj2);
            case 82:
                return invoke$82(this, obj, obj2);
            case 83:
                return invoke$83(this, obj, obj2);
            case 84:
                return invoke$84(this, obj, obj2);
            case 85:
                return invoke$85(this, obj, obj2);
            case 86:
                return invoke$86(this, obj, obj2);
            case 87:
                return invoke$87(this, obj, obj2);
            case 88:
                return invoke$88(this, obj, obj2);
            case 89:
                return invoke$89(this, obj, obj2);
            case 90:
                return invoke$90(this, obj, obj2);
            case 91:
                return invoke$91(this, obj, obj2);
            case 92:
                return invoke$92(this, obj, obj2);
            case 93:
                return invoke$93(this, obj, obj2);
            case 94:
                return invoke$94(this, obj, obj2);
            case 95:
                return invoke$95(this, obj, obj2);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj, obj2);
            case 97:
                return invoke$97(this, obj, obj2);
            case 98:
                return invoke$98(this, obj, obj2);
            case 99:
                return invoke$99(this, obj, obj2);
            case 100:
                return invoke$100(this, obj, obj2);
            case 101:
                return invoke$101(this, obj, obj2);
            case 102:
                return invoke$102(this, obj, obj2);
            case 103:
                return invoke$103(this, obj, obj2);
            case 104:
                return invoke$104(this, obj, obj2);
            case 105:
                return invoke$105(this, obj, obj2);
            case 106:
                return invoke$106(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS967S0100000_30(Function0 function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(com.bytedance.android.live.broadcastgame.xplay.XplayTaskBuilderScopeImpl xplayTaskBuilderScopeImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = xplayTaskBuilderScopeImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(OpenPlatformPerfRuntime openPlatformPerfRuntime, int i) {
        super(2);
        this.$t = i;
        this.l0 = openPlatformPerfRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(C1470530oGG c1470530oGG, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1470530oGG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(com.bytedance.android.live.broadcastgame.opengame.control.out_report.ReportSubmitControl reportSubmitControl, int i) {
        super(2);
        this.$t = i;
        this.l0 = reportSubmitControl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(InterfaceC1438910nRG interfaceC1438910nRG, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC1438910nRG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS967S0100000_30(BaseOpenMethod baseOpenMethod, BaseOpenMethod<P> baseOpenMethod2) {
        super(2);
        this.$t = baseOpenMethod2;
        this.l0 = baseOpenMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS967S0100000_30(ChooseLimitUserListFragment chooseLimitUserListFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = chooseLimitUserListFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1477950oSE onState = (InterfaceC1477950oSE) obj;
        AbstractC1484320ocV it = (AbstractC1484320ocV) obj2;
        Intrinsics.checkNotNullParameter(onState, "$this$onState");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1484300ocT) {
            ((Function2) aLambdaS967S0100000_30.l0).invoke(onState, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        HSImageView hSImageView = ((C1470530oGG) aLambdaS967S0100000_30.l0).h;
        if (hSImageView != null) {
            hSImageView.setVisibility(8);
        }
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        List<Sticker> list = (List) obj;
        InterfaceC1438910nRG interfaceC1438910nRG = (InterfaceC1438910nRG) aLambdaS967S0100000_30.l0;
        Intrinsics.checkNotNull(list);
        interfaceC1438910nRG.onSuccess(list);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        String errorMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ((BaseOpenMethod) aLambdaS967S0100000_30.l0).LJIIL(iIntValue, null, errorMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478350oSs on = (C1478350oSs) obj;
        C1465530o8C it = (C1465530o8C) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478360oSt c1478360oSt = C1478360oSt.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478360oSt, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478350oSs on = (C1478350oSs) obj;
        C1465500o89 it = (C1465500o89) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478320oSp c1478320oSp = C1478320oSp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478320oSp, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478350oSs on = (C1478350oSs) obj;
        C1465540o8D it = (C1465540o8D) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477030oQk c1477030oQk = C1477030oQk.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477030oQk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478350oSs on = (C1478350oSs) obj;
        C1465600o8J it = (C1465600o8J) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478390oSw c1478390oSw = C1478390oSw.LIZ;
        C1477080oQp c1477080oQp = C1477080oQp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478390oSw, c1477080oQp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478360oSt on = (C1478360oSt) obj;
        C1465500o89 it = (C1465500o89) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478380oSv c1478380oSv = C1478380oSv.LIZ;
        C1477070oQo c1477070oQo = C1477070oQo.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478380oSv, c1477070oQo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478360oSt on = (C1478360oSt) obj;
        C1465600o8J it = (C1465600o8J) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478390oSw c1478390oSw = C1478390oSw.LIZ;
        C1477080oQp c1477080oQp = C1477080oQp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478390oSw, c1477080oQp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478360oSt on = (C1478360oSt) obj;
        C1465540o8D it = (C1465540o8D) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477030oQk c1477030oQk = C1477030oQk.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477030oQk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478320oSp on = (C1478320oSp) obj;
        C1465530o8C it = (C1465530o8C) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478380oSv c1478380oSv = C1478380oSv.LIZ;
        C1477070oQo c1477070oQo = C1477070oQo.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478380oSv, c1477070oQo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478320oSp on = (C1478320oSp) obj;
        C1465600o8J it = (C1465600o8J) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478390oSw c1478390oSw = C1478390oSw.LIZ;
        C1477080oQp c1477080oQp = C1477080oQp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478390oSw, c1477080oQp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478320oSp on = (C1478320oSp) obj;
        C1465540o8D it = (C1465540o8D) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477030oQk c1477030oQk = C1477030oQk.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477030oQk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478320oSp on = (C1478320oSp) obj;
        C1465520o8B it = (C1465520o8B) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478370oSu c1478370oSu = C1478370oSu.LIZ;
        C1477060oQn c1477060oQn = C1477060oQn.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478370oSu, c1477060oQn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478380oSv on = (C1478380oSv) obj;
        C1465600o8J it = (C1465600o8J) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478390oSw c1478390oSw = C1478390oSw.LIZ;
        C1477080oQp c1477080oQp = C1477080oQp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478390oSw, c1477080oQp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478380oSv on = (C1478380oSv) obj;
        C1465520o8B it = (C1465520o8B) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478370oSu c1478370oSu = C1478370oSu.LIZ;
        C1477060oQn c1477060oQn = C1477060oQn.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478370oSu, c1477060oQn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478380oSv on = (C1478380oSv) obj;
        C1465570o8G it = (C1465570o8G) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478380oSv c1478380oSv = C1478380oSv.LIZ;
        C1477040oQl c1477040oQl = C1477040oQl.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478380oSv, c1477040oQl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478380oSv on = (C1478380oSv) obj;
        C1465540o8D it = (C1465540o8D) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477030oQk c1477030oQk = C1477030oQk.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477030oQk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478370oSu on = (C1478370oSu) obj;
        C1465600o8J it = (C1465600o8J) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478390oSw c1478390oSw = C1478390oSw.LIZ;
        C1477080oQp c1477080oQp = C1477080oQp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478390oSw, c1477080oQp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478370oSu on = (C1478370oSu) obj;
        C1465570o8G it = (C1465570o8G) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478380oSv c1478380oSv = C1478380oSv.LIZ;
        C1477040oQl c1477040oQl = C1477040oQl.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478380oSv, c1477040oQl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478370oSu on = (C1478370oSu) obj;
        C1465520o8B it = (C1465520o8B) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478370oSu c1478370oSu = C1478370oSu.LIZ;
        C1477060oQn c1477060oQn = C1477060oQn.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478370oSu, c1477060oQn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478370oSu on = (C1478370oSu) obj;
        C1465540o8D it = (C1465540o8D) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477030oQk c1477030oQk = C1477030oQk.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477030oQk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478370oSu on = (C1478370oSu) obj;
        C1465530o8C it = (C1465530o8C) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478370oSu c1478370oSu = C1478370oSu.LIZ;
        C1477070oQo c1477070oQo = C1477070oQo.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478370oSu, c1477070oQo);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478330oSq on = (C1478330oSq) obj;
        C1465590o8I it = (C1465590o8I) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478350oSs c1478350oSs = C1478350oSs.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478350oSs, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478330oSq on = (C1478330oSq) obj;
        C1465540o8D it = (C1465540o8D) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477030oQk c1477030oQk = C1477030oQk.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477030oQk);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478330oSq on = (C1478330oSq) obj;
        C1465600o8J it = (C1465600o8J) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478390oSw c1478390oSw = C1478390oSw.LIZ;
        C1477080oQp c1477080oQp = C1477080oQp.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478390oSw, c1477080oQp);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478330oSq on = (C1478330oSq) obj;
        C1465520o8B it = (C1465520o8B) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477060oQn c1477060oQn = C1477060oQn.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477060oQn);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478330oSq on = (C1478330oSq) obj;
        C1465570o8G it = (C1465570o8G) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478330oSq c1478330oSq = C1478330oSq.LIZ;
        C1477040oQl c1477040oQl = C1477040oQl.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478330oSq, c1477040oQl);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW onComplete = (InterfaceC1467590oBW) obj;
        C1484290ocS it = (C1484290ocS) obj2;
        Intrinsics.checkNotNullParameter(onComplete, "$this$onComplete");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS967S0100000_30.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW onSkip = (InterfaceC1467590oBW) obj;
        C1484360ocZ it = (C1484360ocZ) obj2;
        Intrinsics.checkNotNullParameter(onSkip, "$this$onSkip");
        Intrinsics.checkNotNullParameter(it, "it");
        ((Function0) aLambdaS967S0100000_30.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW onState = (InterfaceC1467590oBW) obj;
        AbstractC1484310ocU it = (AbstractC1484310ocU) obj2;
        Intrinsics.checkNotNullParameter(onState, "$this$onState");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1484290ocS) {
            ((Function2) aLambdaS967S0100000_30.l0).invoke(onState, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW onState = (InterfaceC1467590oBW) obj;
        AbstractC1484310ocU it = (AbstractC1484310ocU) obj2;
        Intrinsics.checkNotNullParameter(onState, "$this$onState");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it instanceof C1484360ocZ) {
            ((Function2) aLambdaS967S0100000_30.l0).invoke(onState, it);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        String str = (String) obj;
        JSONObject categoryJson = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(categoryJson, "categoryJson");
        InterfaceC1481650oYC interfaceC1481650oYC = (InterfaceC1481650oYC) aLambdaS967S0100000_30.l0;
        if (interfaceC1481650oYC != null) {
            interfaceC1481650oYC.LJIILLIIL(str, categoryJson);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        Map<? extends String, ? extends C1433020nHl> map = (Map) obj;
        LiveInteractStickerInfoManager liveInteractStickerInfoManager = (LiveInteractStickerInfoManager) aLambdaS967S0100000_30.l0;
        if (!liveInteractStickerInfoManager.LIZIZ && map != null) {
            liveInteractStickerInfoManager.LIZJ.putAll(map);
            ((LiveInteractStickerInfoManager) aLambdaS967S0100000_30.l0).LIZ = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        MiniAppEntranceCell cell = (MiniAppEntranceCell) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cell, "cell");
        MiniAppEntranceClickHandler miniAppEntranceClickHandler = C1472870oK2.LIZ;
        MiniAppChooseScope miniAppChooseScope = ((MiniAppChooseListFragment) aLambdaS967S0100000_30.l0).f;
        miniAppEntranceClickHandler.getClass();
        MiniAppEntranceClickHandler.LIZ(miniAppChooseScope, cell, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        MiniAppEntranceCell cell = (MiniAppEntranceCell) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cell, "cell");
        MiniAppEntranceClickHandler miniAppEntranceClickHandler = C1472870oK2.LIZ;
        MiniAppChooseScope miniAppChooseScope = ((MiniAppChooseListFragment) aLambdaS967S0100000_30.l0).f;
        miniAppEntranceClickHandler.getClass();
        MiniAppEntranceClickHandler.LIZ(miniAppChooseScope, cell, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        MiniAppEntranceCell cell = (MiniAppEntranceCell) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(cell, "cell");
        MiniAppEntranceClickHandler miniAppEntranceClickHandler = C1472870oK2.LIZ;
        MiniAppChooseScope miniAppChooseScope = ((MiniAppChooseSearchFragment) aLambdaS967S0100000_30.l0).d;
        miniAppEntranceClickHandler.getClass();
        MiniAppEntranceClickHandler.LIZ(miniAppChooseScope, cell, iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479840oVH on = (C1479840oVH) obj;
        C1479730oV6 it = (C1479730oV6) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479820oVF c1479820oVF = C1479820oVF.LIZ;
        C1479770oVA c1479770oVA = C1479770oVA.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479820oVF, c1479770oVA);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479840oVH on = (C1479840oVH) obj;
        C1479740oV7 it = (C1479740oV7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479840oVH c1479840oVH = C1479840oVH.LIZ;
        C1479790oVC c1479790oVC = C1479790oVC.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479840oVH, c1479790oVC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479820oVF on = (C1479820oVF) obj;
        C1479750oV8 it = (C1479750oV8) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479850oVI c1479850oVI = C1479850oVI.LIZ;
        C1479800oVD c1479800oVD = C1479800oVD.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479850oVI, c1479800oVD);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479820oVF on = (C1479820oVF) obj;
        C1479690oV2 it = (C1479690oV2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479830oVG c1479830oVG = C1479830oVG.LIZ;
        C1479780oVB c1479780oVB = C1479780oVB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479830oVG, c1479780oVB);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479820oVF on = (C1479820oVF) obj;
        C1479740oV7 it = (C1479740oV7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479840oVH c1479840oVH = C1479840oVH.LIZ;
        C1479790oVC c1479790oVC = C1479790oVC.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479840oVH, c1479790oVC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479850oVI on = (C1479850oVI) obj;
        C1479760oV9 it = (C1479760oV9) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479860oVJ c1479860oVJ = C1479860oVJ.LIZ;
        C1479810oVE c1479810oVE = C1479810oVE.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479860oVJ, c1479810oVE);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479850oVI on = (C1479850oVI) obj;
        C1479690oV2 it = (C1479690oV2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479830oVG c1479830oVG = C1479830oVG.LIZ;
        C1479780oVB c1479780oVB = C1479780oVB.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479830oVG, c1479780oVB);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479850oVI on = (C1479850oVI) obj;
        C1479740oV7 it = (C1479740oV7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479840oVH c1479840oVH = C1479840oVH.LIZ;
        C1479790oVC c1479790oVC = C1479790oVC.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479840oVH, c1479790oVC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479860oVJ on = (C1479860oVJ) obj;
        C1479740oV7 it = (C1479740oV7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479840oVH c1479840oVH = C1479840oVH.LIZ;
        C1479790oVC c1479790oVC = C1479790oVC.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479840oVH, c1479790oVC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1479830oVG on = (C1479830oVG) obj;
        C1479740oV7 it = (C1479740oV7) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1479840oVH c1479840oVH = C1479840oVH.LIZ;
        C1479790oVC c1479790oVC = C1479790oVC.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1479840oVH, c1479790oVC);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456400ntT on = (C1456400ntT) obj;
        C1456460ntZ it = (C1456460ntZ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        int i = C1458830nxO.LIZ;
        C1458970nxc c1458970nxc = new C1458970nxc(new C1458720nxD(C1621630sBy.LIZJ(44.0f), (int) ((C1458830nxO.LJFF() * 1.0d) / 2)));
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1458970nxc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1456490ntc it = (C1456490ntc) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1459030nxi c1459030nxi = new C1459030nxi();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1459030nxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1477950oSE XplaySimpleTask = (InterfaceC1477950oSE) obj;
        AbstractC1484320ocV state = (AbstractC1484320ocV) obj2;
        Intrinsics.checkNotNullParameter(XplaySimpleTask, "$this$XplaySimpleTask");
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit>> it = ((XplayTaskBuilderScopeImpl) aLambdaS967S0100000_30.l0).LIZJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(XplaySimpleTask, state);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1428940nBB RoomScope = (C1428940nBB) obj;
        BaseDataObsProvider it = (BaseDataObsProvider) obj2;
        Intrinsics.checkNotNullParameter(RoomScope, "$this$RoomScope");
        Intrinsics.checkNotNullParameter(it, "it");
        Disposable disposableRemove = RoomScope.LIZIZ.remove(it.key());
        if (disposableRemove != null) {
            disposableRemove.dispose();
        }
        return (Disposable) ((Function1) aLambdaS967S0100000_30.l0).invoke(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1459120nxr it = (C1459120nxr) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1458990nxe c1458990nxe = new C1458990nxe(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1458990nxe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1459070nxm it = (C1459070nxm) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1458940nxZ c1458940nxZ = new C1458940nxZ(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1458940nxZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1459060nxl it = (C1459060nxl) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1458920nxX c1458920nxX = new C1458920nxX(it.LIZJ, it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1458920nxX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1459100nxp it = (C1459100nxp) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1458960nxb c1458960nxb = new C1458960nxb(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1458960nxb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1456480ntb it = (C1456480ntb) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1459000nxf c1459000nxf = new C1459000nxf(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1459000nxf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1456470nta it = (C1456470nta) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1458980nxd c1458980nxd = new C1458980nxd(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1458980nxd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1456460ntZ it = (C1456460ntZ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1459040nxj c1459040nxj = new C1459040nxj();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1459040nxj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456390ntS on = (C1456390ntS) obj;
        C1456490ntc it = (C1456490ntc) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1459030nxi c1459030nxi = new C1459030nxi();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1459030nxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1459120nxr it = (C1459120nxr) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1458990nxe c1458990nxe = new C1458990nxe(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1458990nxe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1456970nuO it = (C1456970nuO) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1459020nxh c1459020nxh = new C1459020nxh(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1459020nxh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1459120nxr it = (C1459120nxr) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1458990nxe c1458990nxe = new C1458990nxe(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1458990nxe);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1459070nxm it = (C1459070nxm) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1458940nxZ c1458940nxZ = new C1458940nxZ(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1458940nxZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1459060nxl it = (C1459060nxl) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1458920nxX c1458920nxX = new C1458920nxX(it.LIZJ, it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1458920nxX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1459110nxq it = (C1459110nxq) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1458970nxc c1458970nxc = new C1458970nxc(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1458970nxc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1456480ntb it = (C1456480ntb) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1459000nxf c1459000nxf = new C1459000nxf(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1459000nxf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1456470nta it = (C1456470nta) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1458980nxd c1458980nxd = new C1458980nxd(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1458980nxd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1456460ntZ it = (C1456460ntZ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1459040nxj c1459040nxj = new C1459040nxj();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1459040nxj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456380ntR on = (C1456380ntR) obj;
        C1456490ntc it = (C1456490ntc) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1459030nxi c1459030nxi = new C1459030nxi();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1459030nxi);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1459060nxl it = (C1459060nxl) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1458920nxX c1458920nxX = new C1458920nxX(it.LIZJ, it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1458920nxX);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        final List list = (List) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        View view_$_findCachedViewById = ((ChooseLimitUserListFragment) aLambdaS967S0100000_30.l0)._$_findCachedViewById(R.id.woi);
        if (view_$_findCachedViewById != null) {
            final ChooseLimitUserListFragment chooseLimitUserListFragment = (ChooseLimitUserListFragment) aLambdaS967S0100000_30.l0;
            TimonTransmit.android_view_View_post(view_$_findCachedViewById, new Runnable() { // from class: X.0nUZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    chooseLimitUserListFragment.hideCenterStatus();
                    if (zBooleanValue) {
                        C1440940nUX c1440940nUX = chooseLimitUserListFragment.mAdapter;
                        ALogger.d(c1440940nUX.c, "reset LoadMoreStatus");
                        c1440940nUX.g.LIZ = -1;
                        c1440940nUX.LLLLL();
                    } else {
                        C1440940nUX c1440940nUX2 = chooseLimitUserListFragment.mAdapter;
                        c1440940nUX2.g.LIZ = 1;
                        c1440940nUX2.LLLLL();
                    }
                    List<?> list2 = list;
                    if (list2 != null) {
                        C1440940nUX c1440940nUX3 = chooseLimitUserListFragment.mAdapter;
                        c1440940nUX3.getClass();
                        int size = c1440940nUX3.a.size();
                        c1440940nUX3.setItems(list2);
                        c1440940nUX3.notifyItemRangeInserted(size - 1, c1440940nUX3.getItemCount() - size);
                        c1440940nUX3.notifyItemChanged(c1440940nUX3.getItemCount() - 1);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1459070nxm it = (C1459070nxm) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1458940nxZ c1458940nxZ = new C1458940nxZ(it.LIZ, it.LIZIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1458940nxZ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1162704Zy<C1465090o7U> interfaceC1162704ZyEl1;
        C1478340oSr on = (C1478340oSr) obj;
        C1465580o8H it = (C1465580o8H) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162704ZyEl1 = interactGameContextLIZJ.el1()) != null) {
            interfaceC1162704ZyEl1.setValue(new C1465070o7S(false, false, false));
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478350oSs c1478350oSs = C1478350oSs.LIZ;
        C1477050oQm c1477050oQm = C1477050oQm.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478350oSs, c1477050oQm);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1459110nxq it = (C1459110nxq) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1458970nxc c1458970nxc = new C1458970nxc(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1458970nxc);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1459100nxp it = (C1459100nxp) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1458960nxb c1458960nxb = new C1458960nxb(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1458960nxb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW interfaceC1467590oBW = (InterfaceC1467590oBW) obj;
        AbstractC1484310ocU state = (AbstractC1484310ocU) obj2;
        Intrinsics.checkNotNullParameter(interfaceC1467590oBW, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit>> it = ((XplayCompositeTaskBuilderScopeImpl) aLambdaS967S0100000_30.l0).LIZJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(interfaceC1467590oBW, state);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1456480ntb it = (C1456480ntb) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1459000nxf c1459000nxf = new C1459000nxf(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1459000nxf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW onComplete = (InterfaceC1467590oBW) obj;
        C1484290ocS it = (C1484290ocS) obj2;
        Intrinsics.checkNotNullParameter(onComplete, "$this$onComplete");
        Intrinsics.checkNotNullParameter(it, "it");
        ((XplayMonitorSession) aLambdaS967S0100000_30.l0).LJFF(it.LIZ().longValue(), onComplete.getTask().getName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1467590oBW XplaySimpleTask = (InterfaceC1467590oBW) obj;
        AbstractC1484310ocU state = (AbstractC1484310ocU) obj2;
        Intrinsics.checkNotNullParameter(XplaySimpleTask, "$this$XplaySimpleTask");
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<Function2<InterfaceC1467590oBW, AbstractC1484310ocU, Unit>> it = ((com.bytedance.android.live.broadcastgame.xplay.XplayTaskBuilderScopeImpl) aLambdaS967S0100000_30.l0).LIZJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(XplaySimpleTask, state);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1456470nta it = (C1456470nta) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1458980nxd c1458980nxd = new C1458980nxd(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1458980nxd);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        String imageUri = (String) obj;
        String imageUrl = (String) obj2;
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        ((Dialog) ((ExplainCardSettingDialog) aLambdaS967S0100000_30.l0).h.getValue()).dismiss();
        ToastUtil.centerToast(R.string.__res_0x7f11a90a);
        ((ExplainCardSettingDialog) aLambdaS967S0100000_30.l0).Y3().jl1(4, 1, new ImageModel(imageUri, CollectionsKt__CollectionsJVMKt.listOf(imageUrl)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1456410ntU on = (C1456410ntU) obj;
        C1456460ntZ it = (C1456460ntZ) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1459040nxj c1459040nxj = new C1459040nxj();
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1459040nxj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478940oTp on = (C1478940oTp) obj;
        C1470390oG2 it = (C1470390oG2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478940oTp c1478940oTp = new C1478940oTp(it.LIZ);
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478940oTp, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478940oTp on = (C1478940oTp) obj;
        C1470400oG3 it = (C1470400oG3) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1470350oFy c1470350oFy = on.LIZ;
        if (c1470350oFy == null) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
            C1478950oTq c1478950oTq = C1478950oTq.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478950oTq, null);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478910oTm c1478910oTm = new C1478910oTm(c1470350oFy, null);
        C1478860oTh c1478860oTh = C1478860oTh.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478910oTm, c1478860oTh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478940oTp on = (C1478940oTp) obj;
        C1470380oG1 it = (C1470380oG1) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        C1470350oFy c1470350oFy = on.LIZ;
        if (c1470350oFy == null) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
            C1478930oTo c1478930oTo = new C1478930oTo(it.LIZ);
            C1478890oTk c1478890oTk = C1478890oTk.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478930oTo, c1478890oTk);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478910oTm c1478910oTm = new C1478910oTm(c1470350oFy, it.LIZ);
        C1478880oTj c1478880oTj = C1478880oTj.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478910oTm, c1478880oTj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478950oTq on = (C1478950oTq) obj;
        C1470390oG2 it = (C1470390oG2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478910oTm c1478910oTm = new C1478910oTm(it.LIZ, null);
        C1478860oTh c1478860oTh = C1478860oTh.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478910oTm, c1478860oTh);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478930oTo on = (C1478930oTo) obj;
        C1470390oG2 it = (C1470390oG2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478910oTm c1478910oTm = new C1478910oTm(it.LIZ, on.LIZ);
        C1478880oTj c1478880oTj = C1478880oTj.LIZ;
        stateDefinitionBuilder.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478910oTm, c1478880oTj);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1477950oSE interfaceC1477950oSE = (InterfaceC1477950oSE) obj;
        AbstractC1484320ocV state = (AbstractC1484320ocV) obj2;
        Intrinsics.checkNotNullParameter(interfaceC1477950oSE, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Iterator<Function2<InterfaceC1477950oSE, AbstractC1484320ocV, Unit>> it = ((C1478270oSk) aLambdaS967S0100000_30.l0).LIZJ.iterator();
        while (it.hasNext()) {
            it.next().invoke(interfaceC1477950oSE, state);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        AbstractC1456370ntQ abstractC1456370ntQ;
        C1456410ntU on = (C1456410ntU) obj;
        C1456500ntd it = (C1456500ntd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
            int i = it.LIZIZ;
            if (i == 1) {
                abstractC1456370ntQ = C1456390ntS.LIZ;
            } else {
                abstractC1456370ntQ = C1456410ntU.LIZ;
            }
            C1459010nxg c1459010nxg = new C1459010nxg(true, i);
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, abstractC1456370ntQ, c1459010nxg);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456410ntU c1456410ntU = C1456410ntU.LIZ;
        C1459010nxg c1459010nxg2 = new C1459010nxg(false, it.LIZIZ);
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456410ntU, c1459010nxg2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        InterfaceC1477950oSE onComplete = (InterfaceC1477950oSE) obj;
        C1484300ocT it = (C1484300ocT) obj2;
        Intrinsics.checkNotNullParameter(onComplete, "$this$onComplete");
        Intrinsics.checkNotNullParameter(it, "it");
        com.bytedance.android.live.xplay.basic.XplayMonitorSession xplayMonitorSession = (com.bytedance.android.live.xplay.basic.XplayMonitorSession) aLambdaS967S0100000_30.l0;
        String taskName = onComplete.getTask().getName();
        long jLongValue = it.LIZ().longValue();
        xplayMonitorSession.getClass();
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        String lowerCase = taskName.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        xplayMonitorSession.d.put(com.bytedance.android.live.xplay.basic.XplayMonitorSession.e.replace(lowerCase, "_"), Long.valueOf(jLongValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        String url = (String) obj;
        Drawable d = (Drawable) obj2;
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(d, "d");
        C1449210nhs c1449210nhsRemove = ((EditIntroductionFragment) aLambdaS967S0100000_30.l0).imgParsingMap.remove(url);
        if (c1449210nhsRemove == null) {
            ((EditIntroductionFragment) aLambdaS967S0100000_30.l0).renderInitContent();
        } else {
            SpannableStringBuilder spannableStringBuilder = ((EditIntroductionFragment) aLambdaS967S0100000_30.l0).mParsingHtml;
            if (spannableStringBuilder != null) {
                spannableStringBuilder.removeSpan(c1449210nhsRemove.LIZJ);
            }
            SpannableStringBuilder spannableStringBuilder2 = ((EditIntroductionFragment) aLambdaS967S0100000_30.l0).mParsingHtml;
            if (spannableStringBuilder2 != null) {
                spannableStringBuilder2.setSpan(new ImageSpan(d, url), c1449210nhsRemove.LIZ, c1449210nhsRemove.LIZIZ, 33);
            }
            ((EditIntroductionFragment) aLambdaS967S0100000_30.l0).renderInitContent();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        LiveSwitchButton it = (LiveSwitchButton) obj;
        Context context = (Context) obj2;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = !it.isChecked();
        if (C1443440nYZ.LIZ.getValue().booleanValue()) {
            ((ECReplaySettingItem) aLambdaS967S0100000_30.l0).LIZLLL(context, z);
        } else {
            ((ECReplaySettingItem) aLambdaS967S0100000_30.l0).f6366t.setReplaySwitch(z);
            ((ECReplaySettingItem) aLambdaS967S0100000_30.l0).LIZJ(context, z);
            if (((ECReplaySettingItem) aLambdaS967S0100000_30.l0).r != null && z) {
                ToastUtil.centerToast(R.string.__res_0x7f11a388);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        AbstractC1456370ntQ abstractC1456370ntQ;
        C1456390ntS on = (C1456390ntS) obj;
        C1456500ntd it = (C1456500ntd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
            int i = it.LIZIZ;
            if (i == 1) {
                abstractC1456370ntQ = C1456390ntS.LIZ;
            } else {
                abstractC1456370ntQ = C1456410ntU.LIZ;
            }
            C1459010nxg c1459010nxg = new C1459010nxg(true, i);
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, abstractC1456370ntQ, c1459010nxg);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456390ntS c1456390ntS = C1456390ntS.LIZ;
        C1459010nxg c1459010nxg2 = new C1459010nxg(false, it.LIZIZ);
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456390ntS, c1459010nxg2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        AbstractC1456370ntQ abstractC1456370ntQ;
        C1456380ntR on = (C1456380ntR) obj;
        C1456500ntd it = (C1456500ntd) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
            int i = it.LIZIZ;
            if (i == 1) {
                abstractC1456370ntQ = C1456390ntS.LIZ;
            } else {
                abstractC1456370ntQ = C1456410ntU.LIZ;
            }
            C1459010nxg c1459010nxg = new C1459010nxg(true, i);
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, abstractC1456370ntQ, c1459010nxg);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1456380ntR c1456380ntR = C1456380ntR.LIZ;
        C1459010nxg c1459010nxg2 = new C1459010nxg(false, it.LIZIZ);
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZIZ(on, c1456380ntR, c1459010nxg2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        boolean z;
        int iIntValue = ((Number) obj).intValue();
        PreviewVisibilityContainerItemView view = (PreviewVisibilityContainerItemView) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!PaidLiveBroadcastUtils.LIZIZ() ? !((iIntValue == 12 || iIntValue == 13) && view.f) : !view.f) {
            PreviewVisibilityContainerDialog previewVisibilityContainerDialog = (PreviewVisibilityContainerDialog) aLambdaS967S0100000_30.l0;
            if (!previewVisibilityContainerDialog.showChooseLimitDialog(iIntValue, new ALambdaS174S0101000_30(previewVisibilityContainerDialog, iIntValue, 4))) {
                ((PreviewVisibilityContainerDialog) aLambdaS967S0100000_30.l0).logVisibilityRangeClick(iIntValue);
                if (PaidLiveBroadcastUtils.LIZIZ()) {
                    PaidLiveTryDurationSelectView paidLiveTryDurationSelectView = ((PreviewVisibilityContainerDialog) aLambdaS967S0100000_30.l0).paidLiveTryDurationSelectView;
                    if (paidLiveTryDurationSelectView != null) {
                        if (iIntValue != 6) {
                            z = true;
                        } else {
                            z = false;
                        }
                        paidLiveTryDurationSelectView.setPanelEnable(z);
                    }
                    PreviewVisibilityContainerDialog previewVisibilityContainerDialog2 = (PreviewVisibilityContainerDialog) aLambdaS967S0100000_30.l0;
                    previewVisibilityContainerDialog2.paidLiveVisibilityRange = iIntValue;
                    previewVisibilityContainerDialog2.setPaidLiveStatus();
                } else {
                    ((PreviewVisibilityContainerDialog) aLambdaS967S0100000_30.l0).invokePaidLiveCallback(iIntValue);
                    ((PreviewVisibilityContainerDialog) aLambdaS967S0100000_30.l0).dismiss();
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS967S0100000_30 r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            java.lang.Number r4 = (java.lang.Number) r4
            int r2 = r4.intValue()
            com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView r5 = (com.bytedance.android.live.broadcast.preview.ui.common.StartLiveVisibilityItemView) r5
            java.lang.String r0 = "<unused var>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r3.l0
            com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog r0 = (com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog) r0
            r0.logClick(r2)
            r0 = 3
            if (r2 != r0) goto L28
            java.lang.Object r3 = r3.l0
            com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog r3 = (com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog) r3
            kotlin.jvm.internal.ALambdaS174S0101000_30 r1 = new kotlin.jvm.internal.ALambdaS174S0101000_30
            r0 = 9
            r1.<init>(r3, r2, r0)
            r3.showCustomDialog(r1)
        L25:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L28:
            r1 = 5
            if (r1 == r2) goto L2e
            r0 = 6
            if (r0 != r2) goto L67
        L2e:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog r0 = (com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog) r0
            boolean r0 = r0.getMIsSecretUser()
            if (r0 == 0) goto L3f
            r0 = 2131865677(0x7f11b04d, float:1.9365347E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L25
        L3f:
            if (r1 != r2) goto L67
            X.05B5 r0 = X.C05B5.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.l0
            com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog r0 = (com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog) r0
            java.lang.Integer r0 = r0.paidLiveType()
            if (r0 == 0) goto L67
            int r1 = r0.intValue()
            r0 = 1
            if (r1 != r0) goto L67
            r0 = 2131865675(0x7f11b04b, float:1.9365342E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L25
        L67:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog r0 = (com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog) r0
            X.04Zt r1 = r0.getSelectedStartLiveVisibility()
            if (r1 == 0) goto L78
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            r1.setValue(r0)
        L78:
            java.lang.Object r0 = r3.l0
            com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog r0 = (com.bytedance.android.live.broadcast.preview.ui.AbsStreamAllowlistDialog) r0
            r0.dismiss()
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS967S0100000_30.invoke$33(kotlin.jvm.internal.ALambdaS967S0100000_30, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        ((Boolean) obj2).booleanValue();
        StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS967S0100000_30.l0;
        startLiveVisibilityContext.gl1(startLiveVisibilityContext.G, true);
        StartLiveVisibilityContext startLiveVisibilityContext2 = (StartLiveVisibilityContext) aLambdaS967S0100000_30.l0;
        startLiveVisibilityContext2.Pl1(startLiveVisibilityContext2.K.get(0).LIZ);
        StartLiveVisibilityContext startLiveVisibilityContext3 = (StartLiveVisibilityContext) aLambdaS967S0100000_30.l0;
        startLiveVisibilityContext3.L = true;
        if (startLiveVisibilityContext3.xl1()) {
            ALogger.d(((StartLiveVisibilityContext) aLambdaS967S0100000_30.l0).h, "load more FILTER_ALL");
            ((StartLiveVisibilityContext) aLambdaS967S0100000_30.l0).zl1(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) throws JSONException {
        CloudResultType$ClientResultType resultType = (CloudResultType$ClientResultType) obj;
        String errMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(resultType, "resultType");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("login fail: resultType=");
        sb.append(resultType);
        sb.append(", errMsg=");
        sb.append(errMsg);
        ALogger.i("UserLoginMethod_callLogin", StringBuilderCache.release(sb));
        int i = C1475970oP2.LIZ[resultType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    C1475880oOt c1475880oOt = (C1475880oOt) aLambdaS967S0100000_30.l0;
                    OpenApiErrorInfo openApiErrorInfo = OpenApiErrorInfo.INTERNAL_ERROR;
                    int i2 = BaseOpenMethod.g;
                    c1475880oOt.LJIILIIL(openApiErrorInfo, null);
                } else {
                    ((C1475880oOt) aLambdaS967S0100000_30.l0).LJIIL(resultType.getErrNo(), null, errMsg);
                }
            } else {
                C1475880oOt c1475880oOt2 = (C1475880oOt) aLambdaS967S0100000_30.l0;
                OpenApiErrorInfo openApiErrorInfo2 = OpenApiErrorInfo.NETWORK_ERROR;
                int i3 = BaseOpenMethod.g;
                c1475880oOt2.LJIILIIL(openApiErrorInfo2, null);
            }
        } else {
            C1475880oOt c1475880oOt3 = (C1475880oOt) aLambdaS967S0100000_30.l0;
            OpenApiErrorInfo openApiErrorInfo3 = OpenApiErrorInfo.NET_REQUEST_TIMEOUT;
            int i4 = BaseOpenMethod.g;
            c1475880oOt3.LJIILIIL(openApiErrorInfo3, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        if (iIntValue == 0) {
            ToastUtil.centerToast("当前测试任务任务未启动");
        } else {
            LiveDialog.Builder builder = new LiveDialog.Builder(((OpenPlatformPerfRuntime) aLambdaS967S0100000_30.l0).b, 0);
            builder.LIZ.LIZ = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("性能测试时长不足");
            sb.append(jLongValue);
            sb.append("分钟, \n是否继续退出性能测试？");
            String strRelease = StringBuilderCache.release(sb);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZLLL = strRelease;
            c297850BfA.LIZJ = "提示";
            c297850BfA.LJIIJJI = false;
            builder.LIZJ(0, "确定", new ACListenerS554S0100000_30((OpenPlatformPerfRuntime) aLambdaS967S0100000_30.l0, 31));
            builder.LIZJ(1, "取消", new DialogInterface.OnClickListener() { // from class: X.0lXB
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    ToastUtil.centerToast("性能测试继续");
                    dialogInterface.dismiss();
                }
            });
            builder.LIZLLL(0, true);
            builder.LJII();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        MiniAppChooseSearchRepository miniAppChooseSearchRepository;
        LinkedList<String> linkedList;
        int iIntValue = ((Number) obj).intValue();
        String text = (String) obj2;
        Intrinsics.checkNotNullParameter(text, "text");
        if (iIntValue == 1) {
            ((TextView) ((MiniAppChooseSearchFragment) aLambdaS967S0100000_30.l0)._$_findCachedViewById(R.id.w8e)).setText(text);
            ((EditText) ((MiniAppChooseSearchFragment) aLambdaS967S0100000_30.l0)._$_findCachedViewById(R.id.w8e)).setSelection(text.length());
            ((MiniAppChooseSearchFragment) aLambdaS967S0100000_30.l0).uV();
        } else {
            MiniAppChooseSearchViewModel miniAppChooseSearchViewModel = ((MiniAppChooseSearchFragment) aLambdaS967S0100000_30.l0).e;
            if (miniAppChooseSearchViewModel != null && (miniAppChooseSearchRepository = miniAppChooseSearchViewModel.c) != null && (linkedList = miniAppChooseSearchRepository.b.LIZ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete history, keyword: ");
                sb.append(text);
                C268930AZc.LIZJ("choose_search", StringBuilderCache.release(sb));
                if (linkedList.contains(text)) {
                    linkedList.remove(text);
                }
                miniAppChooseSearchRepository.b.LIZ(linkedList);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        C1478960oTr on = (C1478960oTr) obj;
        C1470390oG2 it = (C1470390oG2) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        if (C06KA.LIZ.getValue().LJIILL()) {
            StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
            C1478940oTp c1478940oTp = new C1478940oTp(it.LIZ);
            C1478850oTg c1478850oTg = C1478850oTg.LIZ;
            stateDefinitionBuilder.getClass();
            return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478940oTp, c1478850oTg);
        }
        StateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder2 = (StateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS967S0100000_30.l0;
        C1478910oTm c1478910oTm = new C1478910oTm(it.LIZ, null);
        C1478860oTh c1478860oTh = C1478860oTh.LIZ;
        stateDefinitionBuilder2.getClass();
        return StateMachine.GraphBuilder.StateDefinitionBuilder.LIZLLL(on, c1478910oTm, c1478860oTh);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$30(kotlin.jvm.internal.ALambdaS967S0100000_30 r6, java.lang.Object r7, java.lang.Object r8) {
        /*
            java.lang.Number r7 = (java.lang.Number) r7
            int r5 = r7.intValue()
            com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView r8 = (com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerItemView) r8
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r2 = r6.l0
            com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog r2 = (com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog) r2
            boolean r0 = r2.isSecretUser
            if (r0 == 0) goto L21
            r0 = 5
            if (r5 != r0) goto L21
            r0 = 2131865677(0x7f11b04d, float:1.9365347E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L1e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L21:
            r0 = 3
            r1 = 4
            if (r5 == r0) goto L74
            if (r5 == r1) goto L74
            r0 = 6
            if (r5 == r0) goto L74
            r0 = 7
            if (r5 == r0) goto L74
            switch(r5) {
                case 11: goto L74;
                case 12: goto L74;
                case 13: goto L74;
                default: goto L30;
            }
        L30:
            boolean r0 = r2.isPaidLive()
            if (r0 == 0) goto L79
            com.bytedance.android.livesdk.widget.LiveDialog$Builder r4 = new com.bytedance.android.livesdk.widget.LiveDialog$Builder
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog r0 = (com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog) r0
            androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
            r4.<init>(r0, r1)
            r0 = 2131864470(0x7f11ab96, float:1.9362898E38)
            r4.LJFF(r0)
            X.0BfA r0 = r4.LIZ
            r3 = 0
            r0.LJIIJ = r3
            r0.LJIIJJI = r3
            Y.ACListenerS55S0201000_30 r2 = new Y.ACListenerS55S0201000_30
            java.lang.Object r1 = r6.l0
            com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog r1 = (com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog) r1
            r0 = 0
            r2.<init>(r1, r5, r8, r0)
            r0 = 2131864469(0x7f11ab95, float:1.9362896E38)
            r4.LIZIZ(r3, r0, r2)
            r2 = 1
            r4.LIZLLL(r3, r2)
            X.0nUL r1 = new android.content.DialogInterface.OnClickListener() { // from class: X.0nUL
                static {
                    /*
                        X.0nUL r0 = new X.0nUL
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0nUL) X.0nUL.a X.0nUL
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1440820nUL.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1440820nUL.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        r1.dismiss()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.DialogInterfaceOnClickListenerC1440820nUL.onClick(android.content.DialogInterface, int):void");
                }
            }
            r0 = 2131864468(0x7f11ab94, float:1.9362894E38)
            r4.LIZIZ(r2, r0, r1)
            com.bytedance.android.livesdk.widget.LiveDialog r0 = r4.LIZ()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(r0)
            goto L1e
        L74:
            boolean r0 = r8.f
            if (r0 == 0) goto L30
            goto L1e
        L79:
            java.lang.Object r0 = r6.l0
            com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog r0 = (com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityContainerDialog) r0
            r0.itemClickEvent(r5, r8)
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS967S0100000_30.invoke$30(kotlin.jvm.internal.ALambdaS967S0100000_30, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        Integer value;
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter((StartLiveVisibilityItemView) obj2, "<unused var>");
        AbsLiveVisibilityDialog absLiveVisibilityDialog = (AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0;
        if (!absLiveVisibilityDialog.showChooseLimitDialog(iIntValue, new ALambdaS174S0101000_30(absLiveVisibilityDialog, iIntValue, 7))) {
            if (iIntValue == 7) {
                ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).logPaidLiveEntranceClick();
                ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).postOpenPaidLivePanelEvent("take_visible", "visibility");
                ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).dismiss();
            } else {
                InterfaceC1162204Zt<Integer> selectedStartLiveVisibility = ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).getSelectedStartLiveVisibility();
                if (selectedStartLiveVisibility != null) {
                    selectedStartLiveVisibility.setValue(Integer.valueOf(iIntValue));
                }
                InterfaceC1162204Zt<Integer> selectedStartLiveVisibility2 = ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).getSelectedStartLiveVisibility();
                if (selectedStartLiveVisibility2 != null) {
                    value = selectedStartLiveVisibility2.getValue();
                } else {
                    value = null;
                }
                String strLIZIZ = StartLiveVisibilityRange.LIZIZ(value, ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).getMIsSecretUser());
                AbsLiveVisibilityDialog absLiveVisibilityDialog2 = (AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0;
                String mCurrentUserId = absLiveVisibilityDialog2.getMCurrentUserId();
                Intrinsics.checkNotNullExpressionValue(mCurrentUserId, "access$getMCurrentUserId(...)");
                absLiveVisibilityDialog2.sendVisibleRangeSettingClickLog(strLIZIZ, mCurrentUserId);
                ((AbsLiveVisibilityDialog) aLambdaS967S0100000_30.l0).dismiss();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:13|(2:59|14)|(2:61|15)|(1:22)(7:19|(1:21)|51|33|36|(1:38)|39)|57|23|26) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.l.bro2.ope.con7.out_report.rep9", "isimsival", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.i("ReportSubmitControl", java.lang.String.valueOf(r0.getMessage()));
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.ALambdaS967S0100000_30 r8, java.lang.Object r9, java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS967S0100000_30.invoke$37(kotlin.jvm.internal.ALambdaS967S0100000_30, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:13|(2:59|14)|(2:61|15)|(1:22)(7:19|(1:21)|51|33|36|(1:38)|39)|57|23|26) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.l.bro2.ope.con7.rep1.rep9", "isimsival", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.bytedance.android.live.core.log.ALogger.i("ReportSubmitControl", java.lang.String.valueOf(r0.getMessage()));
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$38(kotlin.jvm.internal.ALambdaS967S0100000_30 r8, java.lang.Object r9, java.lang.Object r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS967S0100000_30.invoke$38(kotlin.jvm.internal.ALambdaS967S0100000_30, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS967S0100000_30 aLambdaS967S0100000_30, Object obj, Object obj2) {
        NextLiveData<List<Object>> nextLiveData;
        List<Object> value;
        C1462500o3J c1462500o3J;
        String strLIZIZ;
        C1462500o3J c1462500o3J2;
        String strLIZIZ2;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        if (iIntValue <= 0) {
            iIntValue = 0;
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = ((C1463270o4Y) aLambdaS967S0100000_30.l0).D;
        if (absOpenFeaturePanelViewModel != null && (nextLiveData = absOpenFeaturePanelViewModel.k) != null && (value = nextLiveData.getValue()) != null) {
            while (iIntValue >= 0 && iIntValue <= iIntValue2 && iIntValue < value.size()) {
                String currentSwitchSceneSource = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentSwitchSceneSource();
                String str = "";
                if (!TextUtils.equals(currentSwitchSceneSource, "link_interact_panel_tab") && !TextUtils.equals(currentSwitchSceneSource, "link_setting_panel") && !TextUtils.equals(currentSwitchSceneSource, "link_playmode_panel")) {
                    Object obj3 = value.get(iIntValue);
                    if ((obj3 instanceof C1462500o3J) && (c1462500o3J2 = (C1462500o3J) obj3) != null) {
                        C1464280o6B c1464280o6BLJ = c1462500o3J2.u.LJ();
                        if (c1464280o6BLJ != null && (strLIZIZ2 = c1464280o6BLJ.LIZIZ()) != null) {
                            str = strLIZIZ2;
                        }
                        InteractEntranceCell interactEntranceCell = c1462500o3J2.u;
                        String str2 = interactEntranceCell.b;
                        C1461020o0v c1461020o0v = InteractID.Companion;
                        int i = interactEntranceCell.a;
                        c1461020o0v.getClass();
                        InteractID interactIDLIZIZ = C1461020o0v.LIZIZ(i);
                        InteractEntranceCell interactEntranceCell2 = c1462500o3J2.u;
                        C1462430o3C.LIZJ(str, str2, interactIDLIZIZ, "use_recently", interactEntranceCell2.e, interactEntranceCell2.f5711t, interactEntranceCell2);
                    }
                } else {
                    Object obj4 = value.get(iIntValue);
                    if ((obj4 instanceof C1462500o3J) && (c1462500o3J = (C1462500o3J) obj4) != null) {
                        C1464280o6B c1464280o6BLJ2 = c1462500o3J.u.LJ();
                        if (c1464280o6BLJ2 != null && (strLIZIZ = c1464280o6BLJ2.LIZIZ()) != null) {
                            str = strLIZIZ;
                        }
                        InteractEntranceCell interactEntranceCell3 = c1462500o3J.u;
                        String str3 = interactEntranceCell3.b;
                        C1461020o0v c1461020o0v2 = InteractID.Companion;
                        int i2 = interactEntranceCell3.a;
                        c1461020o0v2.getClass();
                        InteractID interactIDLIZIZ2 = C1461020o0v.LIZIZ(i2);
                        Intrinsics.checkNotNull(currentSwitchSceneSource);
                        InteractEntranceCell interactEntranceCell4 = c1462500o3J.u;
                        C1462430o3C.LIZJ(str, str3, interactIDLIZIZ2, currentSwitchSceneSource, interactEntranceCell4.e, interactEntranceCell4.f5711t, interactEntranceCell4);
                    }
                }
                iIntValue++;
            }
        }
        return Unit.INSTANCE;
    }
}
