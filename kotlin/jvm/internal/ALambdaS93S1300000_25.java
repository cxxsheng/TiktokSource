package kotlin.jvm.internal;

import X.C1104300ejZ;
import X.C1104920ekZ;
import X.C1105170eky;
import X.C1134720fWd;
import X.C1137170faa;
import X.C1149970fvE;
import X.C421101de;
import X.InterfaceC1106390emw;
import X.InterfaceC1124990fGw;
import android.content.Context;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.keva.Keva;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.deeplink.route.SearchWidgetDeeplinkRoute;
import com.ss.android.ugc.aweme.poi.virgo.IVirgoService;
import com.ss.android.ugc.aweme.poi.virgo.VirgoStrategyType;
import com.ss.android.ugc.aweme.specact.pendant.ReportTaskResultManager;
import com.ss.android.ugc.aweme.task.core.api.IEventTask;
import com.ss.android.ugc.aweme.virgo.VirgoServiceImpl;
import com.ss.android.ugc.awemepushapi.IRewardInnerPushService;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.push.permission_dialog.pushnotification.RewardInnerPushServiceImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes19.dex */
public class ALambdaS93S1300000_25 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS93S1300000_25 aLambdaS93S1300000_25) {
        ((SearchWidgetDeeplinkRoute) aLambdaS93S1300000_25.l3).goToPageForDYLite(((Ref.BooleanRef) aLambdaS93S1300000_25.l2).element, (Context) aLambdaS93S1300000_25.l1, aLambdaS93S1300000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS93S1300000_25 aLambdaS93S1300000_25) {
        C1137170faa.LIZ(4, "LuckyBirdServiceImpl", "run updatePermanentPendantUIData action");
        ((LuckyBirdServiceImpl) aLambdaS93S1300000_25.l3).LJIJ(aLambdaS93S1300000_25.s0, (C1134720fWd) aLambdaS93S1300000_25.l2, (Function0) aLambdaS93S1300000_25.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS93S1300000_25 aLambdaS93S1300000_25) {
        ((SearchWidgetDeeplinkRoute) aLambdaS93S1300000_25.l3).startActivityByIntent((Context) aLambdaS93S1300000_25.l1, ((SearchWidgetDeeplinkRoute) aLambdaS93S1300000_25.l3).buildIntent(((Ref.BooleanRef) aLambdaS93S1300000_25.l2).element, (Context) aLambdaS93S1300000_25.l1, aLambdaS93S1300000_25.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS93S1300000_25 aLambdaS93S1300000_25) {
        VirgoStrategyType virgoStrategyType = VirgoStrategyType.Opti;
        IVirgoService iVirgoServiceLJIIIIZZ = VirgoServiceImpl.LJIIIIZZ();
        String str = aLambdaS93S1300000_25.s0;
        iVirgoServiceLJIIIIZZ.LJ(str, virgoStrategyType, new ALambdaS145S1100000_20((IBulletContainer) aLambdaS93S1300000_25.l2, str, 10));
        CompletionBlock completionBlock = (CompletionBlock) aLambdaS93S1300000_25.l1;
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1124990fGw.class);
        ((InterfaceC1124990fGw) xBaseModelCreateXModel).setValue((Map) aLambdaS93S1300000_25.l3);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS93S1300000_25 aLambdaS93S1300000_25) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.i("reportManager", "report: onNext: 成功，播放动画完成，开始执行回调");
        ReportTaskResultManager reportTaskResultManager = (ReportTaskResultManager) aLambdaS93S1300000_25.l3;
        InterfaceC1106390emw interfaceC1106390emw = (InterfaceC1106390emw) aLambdaS93S1300000_25.l1;
        String str = aLambdaS93S1300000_25.s0;
        C421101de c421101de = (C421101de) aLambdaS93S1300000_25.l2;
        reportTaskResultManager.getClass();
        campaignLogger.i("reportManager", "report: doWhenSuccess: 开始执行上报成功后的操作");
        reportTaskResultManager.LJ = false;
        ReportTaskResultManager.LIZJ(c421101de, interfaceC1106390emw, str);
        Keva keva = C1149970fvE.LIZ;
        campaignLogger.i("reportManager", "report: doWhenSuccess: 任务上报完成，已完成后续操作");
        campaignLogger.i("reportManager", "report: onNext: 成功，播放动画后的回调执行结束");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS93S1300000_25 aLambdaS93S1300000_25) {
        String strLJIIIIZZ;
        String str;
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(aLambdaS93S1300000_25.s0)) {
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), aLambdaS93S1300000_25.s0).show();
        } else {
            C1104300ejZ c1104300ejZ = (C1104300ejZ) aLambdaS93S1300000_25.l3;
            IEventTask iEventTask = (IEventTask) aLambdaS93S1300000_25.l2;
            C1105170eky c1105170eky = (C1105170eky) aLambdaS93S1300000_25.l1;
            c1104300ejZ.getClass();
            if (c1105170eky == null) {
                ALog.w("UploadToServerAction", "popup data is null");
            } else {
                ALog.i("UploadToServerAction", "show inner reward push");
                C1104920ekZ mModel = iEventTask.getMModel();
                if (mModel != null) {
                    strLJIIIIZZ = mModel.LJIIIIZZ();
                } else {
                    strLJIIIIZZ = null;
                }
                if (!Intrinsics.areEqual(strLJIIIIZZ, "mole_share_video") && !Intrinsics.areEqual(strLJIIIIZZ, "atom_share_video")) {
                    str = "task_system_default";
                } else {
                    str = "social_chat";
                }
                IRewardInnerPushService iRewardInnerPushServiceLIZ = RewardInnerPushServiceImpl.LIZ();
                if (iRewardInnerPushServiceLIZ != null) {
                    iRewardInnerPushServiceLIZ.showPushNotification(c1105170eky, str, null);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S1300000_25(String str, String str2, CompletionBlock<InterfaceC1124990fGw> completionBlock, IBulletContainer iBulletContainer, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
        this.l2 = completionBlock;
        this.l3 = iBulletContainer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S1300000_25(SearchWidgetDeeplinkRoute searchWidgetDeeplinkRoute, Ref.BooleanRef booleanRef, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l3 = searchWidgetDeeplinkRoute;
        this.l2 = booleanRef;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S1300000_25(ReportTaskResultManager reportTaskResultManager, InterfaceC1106390emw interfaceC1106390emw, String str, C421101de c421101de, int i) {
        super(0);
        this.$t = i;
        this.l3 = reportTaskResultManager;
        this.l1 = interfaceC1106390emw;
        this.s0 = str;
        this.l2 = c421101de;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS93S1300000_25(String str, C1104300ejZ c1104300ejZ, IEventTask iEventTask, C1105170eky c1105170eky, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = c1104300ejZ;
        this.l2 = iEventTask;
        this.l1 = c1105170eky;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS93S1300000_25(LuckyBirdServiceImpl luckyBirdServiceImpl, LuckyBirdServiceImpl luckyBirdServiceImpl2, String str, C1134720fWd c1134720fWd, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l3 = luckyBirdServiceImpl;
        this.s0 = luckyBirdServiceImpl2;
        this.l2 = str;
        this.l1 = c1134720fWd;
    }
}
