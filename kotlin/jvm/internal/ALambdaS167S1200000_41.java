package kotlin.jvm.internal;

import X.InterfaceC20369714gO;
import X.InterfaceC20415414nl;
import android.content.ContentValues;
import android.os.Bundle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.db.splitdb.dao.SplitDbIMConversationDao;
import com.bytedance.im.core.internal.db.splitdb.dao.delegate.IMConversationDaoSplitDelegate;
import com.bytedance.im.core.internal.mi.RetryMessageCenter;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConvertUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.base.container.LuckyDogContainerService;
import com.bytedance.ug.sdk.luckydog.service.ILuckyDogContainerLifeCycleListener;
import com.tt.miniapp.stoploss.AbsStopLossStrategyModel;
import com.tt.miniapp.stoploss.StopLossEventReport;
import com.tt.miniapp.stoploss.StopLossService;
import com.tt.miniapp.stoploss.block.BlockStrategyModel;
import com.tt.miniapp.stoploss.lineupnew.LineUpNewStrategyModel;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class ALambdaS167S1200000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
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
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        InterfaceC20415414nl interfaceC20415414nlLJ = ((RetryMessageCenter) aLambdaS167S1200000_41.l2).imSdkContext.LJ();
        DbTaskParams dbTaskParams = new DbTaskParams(aLambdaS167S1200000_41.s0, DbType.MSG, DbAction.READ, DbExePriority.LOW, (ITaskRunnable) aLambdaS167S1200000_41.l1);
        dbTaskParams.LJI = ((RetryMessageCenter) aLambdaS167S1200000_41.l2).imSdkContext.LJFF().I0();
        interfaceC20415414nlLJ.LIZLLL(dbTaskParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        IMSdkContext iMSdkContext = ((RetryMessageCenter) aLambdaS167S1200000_41.l2).imSdkContext;
        DbType dbType = DbType.MSG;
        if (iMSdkContext.LIZIZ(dbType)) {
            RetryMessageCenter retryMessageCenter = (RetryMessageCenter) aLambdaS167S1200000_41.l2;
            String str = aLambdaS167S1200000_41.s0;
            DbAction dbAction = DbAction.WRITE;
            DbExePriority dbExePriority = DbExePriority.LOW;
            final Function0 function0 = (Function0) aLambdaS167S1200000_41.l1;
            retryMessageCenter.executeDB(new DbTaskParams(str, dbType, dbAction, dbExePriority, new ITaskRunnable(function0) { // from class: com.bytedance.im.core.internal.mi.RetryMessageCenter$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(function0, "function");
                    this.a = function0;
                }

                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final /* synthetic */ Object LJLJLLL() {
                    return this.a.invoke();
                }
            }));
        } else {
            ((Function0) aLambdaS167S1200000_41.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        return Boolean.valueOf(((IMSdkContext) aLambdaS167S1200000_41.l1).LJIIIZ().LJIILLIIL().insertOrUpdateKV(((Conversation) aLambdaS167S1200000_41.l2).getConversationId(), "last_check_msg_leak_id", aLambdaS167S1200000_41.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        String conversationId;
        InterfaceC20369714gO interfaceC20369714gOLJIILLIIL = ((IMSdkContext) aLambdaS167S1200000_41.l1).LJIIIZ().LJIILLIIL();
        Conversation conversation = (Conversation) aLambdaS167S1200000_41.l2;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        return Boolean.valueOf(interfaceC20369714gOLJIILLIIL.insertOrUpdateKV(conversationId, "a:group_bots_info", aLambdaS167S1200000_41.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        AbsStopLossStrategyModel absStopLossStrategyModel = (AbsStopLossStrategyModel) aLambdaS167S1200000_41.l1;
        if (absStopLossStrategyModel instanceof LineUpNewStrategyModel) {
            StopLossEventReport stopLossEventReport = StopLossEventReport.INSTANCE;
            BdpAppContext appContext = ((StopLossService) aLambdaS167S1200000_41.l2).getAppContext();
            String issueId = ((LineUpNewStrategyModel) ((AbsStopLossStrategyModel) aLambdaS167S1200000_41.l1)).getIssueId();
            String strategyId = ((LineUpNewStrategyModel) ((AbsStopLossStrategyModel) aLambdaS167S1200000_41.l1)).getStrategyId();
            String str = aLambdaS167S1200000_41.s0;
            if (str == null) {
                str = "";
            }
            stopLossEventReport.reportLineUpEnter(appContext, new StopLossEventReport.ReportParams("", issueId, strategyId, str, ((LineUpNewStrategyModel) ((AbsStopLossStrategyModel) aLambdaS167S1200000_41.l1)).getPushSource(), "", 0L, StopLossEventReport.ExitType.DEFAULT));
        } else if (absStopLossStrategyModel instanceof BlockStrategyModel) {
            StopLossEventReport.INSTANCE.reportBlockPageShow(((StopLossService) aLambdaS167S1200000_41.l2).getAppContext(), new StopLossEventReport.ReportParams("", ((BlockStrategyModel) ((AbsStopLossStrategyModel) aLambdaS167S1200000_41.l1)).getIssueId(), "", "", ((BlockStrategyModel) ((AbsStopLossStrategyModel) aLambdaS167S1200000_41.l1)).getPushSource(), "", 0L, StopLossEventReport.ExitType.DEFAULT));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        for (ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener : ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).b) {
            ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageCreated ");
            sb.append(iLuckyDogContainerLifeCycleListener);
            sb.append(" url: ");
            sb.append(aLambdaS167S1200000_41.s0);
            LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", StringBuilderCache.release(sb));
            iLuckyDogContainerLifeCycleListener.onPageCreated(aLambdaS167S1200000_41.s0, (Bundle) aLambdaS167S1200000_41.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        for (ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener : ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).b) {
            ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageDestroy ");
            sb.append(iLuckyDogContainerLifeCycleListener);
            sb.append(" url: ");
            sb.append(aLambdaS167S1200000_41.s0);
            LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", StringBuilderCache.release(sb));
            iLuckyDogContainerLifeCycleListener.onPageDestroy(aLambdaS167S1200000_41.s0, (Bundle) aLambdaS167S1200000_41.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        for (ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener : ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).b) {
            ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageHide ");
            sb.append(iLuckyDogContainerLifeCycleListener);
            sb.append(" url: ");
            sb.append(aLambdaS167S1200000_41.s0);
            LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", StringBuilderCache.release(sb));
            iLuckyDogContainerLifeCycleListener.onPageHide(aLambdaS167S1200000_41.s0, (Bundle) aLambdaS167S1200000_41.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        for (ILuckyDogContainerLifeCycleListener iLuckyDogContainerLifeCycleListener : ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).b) {
            ((LuckyDogContainerService) aLambdaS167S1200000_41.l2).getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPageShow ");
            sb.append(iLuckyDogContainerLifeCycleListener);
            sb.append(" url: ");
            sb.append(aLambdaS167S1200000_41.s0);
            LuckyDogLogger.d("LuckyCatContainerLifeCycleManager", StringBuilderCache.release(sb));
            iLuckyDogContainerLifeCycleListener.onPageShow(aLambdaS167S1200000_41.s0, (Bundle) aLambdaS167S1200000_41.l1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0187  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS167S1200000_41 r18) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS167S1200000_41.invoke$0(kotlin.jvm.internal.ALambdaS167S1200000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS167S1200000_41 aLambdaS167S1200000_41) {
        SplitDbIMConversationDao splitDbIMConversationDaoN3 = ((IMConversationDaoSplitDelegate) aLambdaS167S1200000_41.l2).n3();
        Conversation conversation = (Conversation) aLambdaS167S1200000_41.l1;
        splitDbIMConversationDaoN3.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (conversation != null) {
            String conversationId = conversation.getConversationId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("markSoftDeleteConversation:");
            sb.append(conversationId);
            splitDbIMConversationDaoN3.logDbFlow(StringBuilderCache.release(sb));
            ContentValues contentValues = new ContentValues();
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_SHOW_MSG_UUID.getKey(), "");
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETED.getKey(), (Integer) 1);
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_DELETE_TIME.getKey(), Long.valueOf(System.currentTimeMillis()));
            String key = SplitDbIMConversationDao.DBConversationColumn.COLUMN_LOCAL_INFO.getKey();
            ConvertUtils convertUtils = splitDbIMConversationDaoN3.getConvertUtils();
            Map<String, String> localExt = conversation.getLocalExt();
            convertUtils.getClass();
            contentValues.put(key, ConvertUtils.s3(localExt));
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_HAS_MORE.getKey(), (Integer) 1);
            contentValues.putNull(SplitDbIMConversationDao.DBConversationColumn.COLUMN_LAST_HINT_MSG_UUID.getKey());
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MIN_INDEX_V1.getKey(), Long.valueOf(conversation.getMinIndex()));
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_MAX_INDEX_V2.getKey(), Long.valueOf(conversation.getMinIndexV2()));
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_BIZ_UNREAD_COUNT.getKey(), (Integer) 0);
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_DOWNGRADE_TIME.getKey(), (Integer) 0);
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_UNREAD_COUNT.getKey(), (Integer) 0);
            contentValues.put(SplitDbIMConversationDao.DBConversationColumn.COLUMN_READ_BADGE_COUNT.getKey(), Integer.valueOf(conversation.getBadgeCount()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(SplitDbIMConversationDao.DBConversationColumn.COLUMN_ID.getKey());
            sb2.append("=?");
            if (splitDbIMConversationDaoN3.h3().update("conversation_list", contentValues, StringBuilderCache.release(sb2), new String[]{conversationId}) > 0) {
                z = true;
            }
            splitDbIMConversationDaoN3.getReportManager().reportDBCost("SplitDbIMConversationDao.markSoftDeleteConversation(Conversation)", jCurrentTimeMillis);
            if (z) {
                ((IMConversationDaoSplitDelegate) aLambdaS167S1200000_41.l2).o3().deleteConversation(aLambdaS167S1200000_41.s0);
                ((IMConversationDaoSplitDelegate) aLambdaS167S1200000_41.l2).p3().deleteConversation(aLambdaS167S1200000_41.s0);
                ((IMConversationDaoSplitDelegate) aLambdaS167S1200000_41.l2).q3().delete(aLambdaS167S1200000_41.s0);
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1200000_41(LuckyDogContainerService luckyDogContainerService, String str, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = luckyDogContainerService;
        this.s0 = str;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1200000_41(CSBoxDbProcessor cSBoxDbProcessor, CSBConversationModel cSBConversationModel, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = cSBoxDbProcessor;
        this.l1 = cSBConversationModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S1200000_41(RetryMessageCenter retryMessageCenter, RetryMessageCenter retryMessageCenter2, String str, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = retryMessageCenter;
        this.s0 = retryMessageCenter2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1200000_41(IMConversationDaoSplitDelegate iMConversationDaoSplitDelegate, Conversation conversation, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = iMConversationDaoSplitDelegate;
        this.l1 = conversation;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1200000_41(AbsStopLossStrategyModel absStopLossStrategyModel, StopLossService stopLossService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = absStopLossStrategyModel;
        this.l2 = stopLossService;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS167S1200000_41(RetryMessageCenter retryMessageCenter, RetryMessageCenter retryMessageCenter2, String str, ITaskRunnable<Unit> iTaskRunnable) {
        super(0);
        this.$t = iTaskRunnable;
        this.l2 = retryMessageCenter;
        this.s0 = retryMessageCenter2;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS167S1200000_41(IMSdkContext iMSdkContext, Conversation conversation, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMSdkContext;
        this.l2 = conversation;
        this.s0 = str;
    }
}
