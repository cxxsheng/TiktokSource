package kotlin.jvm.internal;

import X.C20346514ce;
import X.C20346614cf;
import X.C20460314v0;
import X.InterfaceC20346414cd;
import android.os.SystemClock;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.client.UnreadCountCalculator;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteConversationHandler;
import com.bytedance.im.core.internal.link.handler.conversation.BatchDeleteStrangerConversationHandler;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SPUtils;
import com.bytedance.im.core.label.LabelManager;
import com.bytedance.im.core.model.PreAsyncInfo;
import com.bytedance.im.core.model.UnReadCountHelper;
import com.bytedance.im.core.model.conversation.ConversationSyncModel;
import com.bytedance.im.core.proto.BatchDeleteConversationRequestBody;
import com.bytedance.im.core.proto.BatchDeleteStrangerConversationRequestBody;
import com.bytedance.im.core.proto.DeleteConversationRequestBody;
import com.bytedance.im.core.proto.DeleteStrangerConversationRequestBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.executor.NormalTimerTaskExecutor;
import com.bytedance.ug.sdk.luckydog.task.tasktimer.view.TimerTaskPendantState;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.widget.MonitorScrollListener;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeDiskCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class ALambdaS129S0201000_41 extends Lambda implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0201000_41(int i, GeneralNoticeCacheManager generalNoticeCacheManager, C20460314v0 c20460314v0, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l1 = generalNoticeCacheManager;
        this.l0 = c20460314v0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0201000_41(int i, int i2, List<C20346514ce<Object>> list, Object obj) {
        super(0);
        this.$t = obj;
        this.i2 = i;
        this.l1 = i2;
        this.l0 = list;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        return ((IExtendMsgHandler) aLambdaS129S0201000_41.l0).hackMessage((MessageBody) aLambdaS129S0201000_41.l1, aLambdaS129S0201000_41.i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        ((NormalTimerTaskExecutor) aLambdaS129S0201000_41.l1).LIZLLL();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        C20346614cf.LIZIZ(aLambdaS129S0201000_41.i2 + 1, (List) aLambdaS129S0201000_41.l1, (InterfaceC20346414cd) aLambdaS129S0201000_41.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        return ((LabelManager) aLambdaS129S0201000_41.l1).getIMConversationDaoDelegate().getNewestConversationByLabels((List) aLambdaS129S0201000_41.l0, aLambdaS129S0201000_41.i2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        LuckyDogLogger.i("NormalTimerTaskExecutor", "用户点击隐藏挂件");
        ((NormalTimerTaskExecutor) aLambdaS129S0201000_41.l1).LJIIJJI();
        ((NormalTimerTaskExecutor) aLambdaS129S0201000_41.l1).LJIIZILJ.compareAndSet(false, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        ((MonitorScrollListener) aLambdaS129S0201000_41.l1).a.onScrollStateChanged((RecyclerView) aLambdaS129S0201000_41.l0, aLambdaS129S0201000_41.i2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        BatchDeleteConversationHandler batchDeleteConversationHandler = (BatchDeleteConversationHandler) aLambdaS129S0201000_41.l1;
        int i = aLambdaS129S0201000_41.i2;
        List<DeleteConversationRequestBody> list = (List) aLambdaS129S0201000_41.l0;
        batchDeleteConversationHandler.getClass();
        RequestBody.Builder builder = new RequestBody.Builder();
        BatchDeleteConversationRequestBody.Builder builder2 = new BatchDeleteConversationRequestBody.Builder();
        builder2.mark_delete_requests(list);
        builder.batch_delete_conversation_body(builder2.build());
        RequestBody requestBodyBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(requestBodyBuild, "build(...)");
        batchDeleteConversationHandler.B3(i, requestBodyBuild, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        BatchDeleteStrangerConversationHandler batchDeleteStrangerConversationHandler = (BatchDeleteStrangerConversationHandler) aLambdaS129S0201000_41.l1;
        int i = aLambdaS129S0201000_41.i2;
        List<DeleteStrangerConversationRequestBody> list = (List) aLambdaS129S0201000_41.l0;
        batchDeleteStrangerConversationHandler.getClass();
        RequestBody.Builder builder = new RequestBody.Builder();
        BatchDeleteStrangerConversationRequestBody.Builder builder2 = new BatchDeleteStrangerConversationRequestBody.Builder();
        builder2.mark_delete_requests(list);
        builder.batch_delete_stranger_conversation_body(builder2.build());
        RequestBody requestBodyBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(requestBodyBuild, "build(...)");
        batchDeleteStrangerConversationHandler.B3(i, requestBodyBuild, new Object[0]);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("curIndex:");
        sb2.append(aLambdaS129S0201000_41.i2);
        sb2.append(" endIndex:");
        sb2.append(((List) aLambdaS129S0201000_41.l0).size() - 1);
        sb2.append("  还没有到最后一个位置 ");
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("对应的位置没有值或者对应的值不是map，直接return  valueInPath:");
        sb3.append(aLambdaS129S0201000_41.l1);
        sb.append(StringBuilderCache.release(sb3));
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        Set<Integer> set = GeneralNoticeDiskCache.LIZIZ;
        if (GeneralNoticeDiskCache.Companion.LIZIZ(aLambdaS129S0201000_41.i2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("saveValue invaild key:");
            sb.append(aLambdaS129S0201000_41.i2);
            IMLog.i("NoticeCache", StringBuilderCache.release(sb));
        } else {
            ((GeneralNoticeCacheManager) aLambdaS129S0201000_41.l1).LIZJ().LIZ(aLambdaS129S0201000_41.i2, (C20460314v0) aLambdaS129S0201000_41.l0);
            GeneralNoticeDiskCache generalNoticeDiskCacheLIZIZ = ((GeneralNoticeCacheManager) aLambdaS129S0201000_41.l1).LIZIZ();
            C20460314v0 value = (C20460314v0) aLambdaS129S0201000_41.l0;
            generalNoticeDiskCacheLIZIZ.getClass();
            Intrinsics.checkNotNullParameter(value, "value");
            generalNoticeDiskCacheLIZIZ.LIZ.LJI(CollectionsKt__CollectionsKt.mutableListOf(value));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS129S0201000_41 aLambdaS129S0201000_41) {
        boolean zForceUpdateBizUnreadCount;
        boolean z;
        ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper().a.LIZ("unread_count_init");
        long jUptimeMillis = SystemClock.uptimeMillis();
        SPUtils sPUtils = ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getSPUtils();
        int i = sPUtils.a.getInt(sPUtils.f4("unread_opt_version"), 0);
        UnreadCountCalculator unreadCountCalculator = ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper().d;
        if (unreadCountCalculator != null) {
            zForceUpdateBizUnreadCount = unreadCountCalculator.forceUpdateBizUnreadCount();
        } else {
            zForceUpdateBizUnreadCount = false;
        }
        if (i >= aLambdaS129S0201000_41.i2 && !zForceUpdateBizUnreadCount) {
            z = true;
        } else {
            z = false;
        }
        ConversationSyncModel conversationSyncModel = (ConversationSyncModel) aLambdaS129S0201000_41.l1;
        ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.UNREAD;
        conversationSyncModel.logI(imsdkModuleTag, "preSyncConversionList calculateUnreadCount start", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((PreAsyncInfo) aLambdaS129S0201000_41.l0).LIZLLL.LIZ)), TuplesKt.to("version", Integer.valueOf(aLambdaS129S0201000_41.i2)), TuplesKt.to("localVersion", Integer.valueOf(i)), TuplesKt.to("optEnable", Boolean.valueOf(z)), TuplesKt.to("forceUpdateBizCount", Boolean.valueOf(zForceUpdateBizUnreadCount))));
        if (z) {
            ((PreAsyncInfo) aLambdaS129S0201000_41.l0).LIZLLL.LIZIZ("pscl5", false);
            final ConversationSyncModel conversationSyncModel2 = (ConversationSyncModel) aLambdaS129S0201000_41.l1;
            conversationSyncModel2.getClass();
            Map map = (Map) conversationSyncModel2.executeReadBlock("calculateConversationBizUnreadCount", DbType.CONV, DbExePriority.NORMAL, MapsKt__MapsKt.emptyMap(), new ITaskRunnable() { // from class: com.bytedance.im.core.model.conversation.ConversationSyncModel$calculateConversationBizUnreadCount$bizUnreadCountMap$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return conversationSyncModel2.getIMConversationDaoDelegate().getBizUnreadCount();
                }
            });
            UnReadCountHelper unReadCountHelper = conversationSyncModel2.getUnReadCountHelper();
            unReadCountHelper.getClass();
            HashMap map2 = new HashMap();
            if (map != null) {
                map2.put("unreadCountMap.size", Integer.valueOf(map.size()));
            } else {
                map2.put("unreadCountMap.size", 0);
            }
            unReadCountHelper.logI(imsdkModuleTag, "UnReadCountHelper_saveUnreadCountMap", map2);
            ((ConcurrentHashMap) unReadCountHelper.b).putAll(map);
            UnReadCountHelper unReadCountHelper2 = ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper();
            unReadCountHelper2.g = true;
            if (!unReadCountHelper2.f && !unReadCountHelper2.imSdkContext.isPigeon()) {
                unReadCountHelper2.f = true;
                unReadCountHelper2.r3(true);
            }
        } else {
            ((PreAsyncInfo) aLambdaS129S0201000_41.l0).LIZLLL.LIZIZ("pscl6", false);
            ((ConversationSyncModel) aLambdaS129S0201000_41.l1).i3(true);
            UnReadCountHelper unReadCountHelper3 = ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper();
            unReadCountHelper3.getClass();
            ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getIMConversationDaoDelegate().batchUpdateConversationBizUnreadCount(new HashMap(unReadCountHelper3.b));
            UnreadCountCalculator unreadCountCalculator2 = ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper().d;
            if (unreadCountCalculator2 != null) {
                unreadCountCalculator2.updateBizUnreadCountCallBack();
            }
            ((ConversationSyncModel) aLambdaS129S0201000_41.l1).logI(imsdkModuleTag, "preSyncConversionList calculate biz unread count end", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((PreAsyncInfo) aLambdaS129S0201000_41.l0).LIZLLL.LIZ)), TuplesKt.to("version", Integer.valueOf(aLambdaS129S0201000_41.i2)), TuplesKt.to("localVersion", Integer.valueOf(i))));
        }
        if (aLambdaS129S0201000_41.i2 != i) {
            ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getSPUtils().T4(aLambdaS129S0201000_41.i2);
        }
        ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getIMPerfMonitor().Z3(SystemClock.uptimeMillis() - jUptimeMillis, "second_unread_opt", z, false);
        ((PreAsyncInfo) aLambdaS129S0201000_41.l0).LIZLLL.LIZIZ("pscl7", false);
        ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper().a.LIZIZ("unread_count_init");
        ((ConversationSyncModel) aLambdaS129S0201000_41.l1).getUnReadCountHelper().o3("calculateUnreadCount");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0201000_41(MonitorScrollListener monitorScrollListener, RecyclerView recyclerView, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = monitorScrollListener;
        this.l0 = recyclerView;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0201000_41(BatchDeleteConversationHandler batchDeleteConversationHandler, BatchDeleteConversationHandler batchDeleteConversationHandler2, int i, List<DeleteConversationRequestBody> list) {
        super(0);
        this.$t = list;
        this.l1 = batchDeleteConversationHandler;
        this.i2 = batchDeleteConversationHandler2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0201000_41(ConversationSyncModel conversationSyncModel, int i, PreAsyncInfo preAsyncInfo, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = conversationSyncModel;
        this.i2 = i;
        this.l0 = preAsyncInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0201000_41(NormalTimerTaskExecutor normalTimerTaskExecutor, TimerTaskPendantState timerTaskPendantState, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l1 = normalTimerTaskExecutor;
        this.l0 = timerTaskPendantState;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0201000_41(BatchDeleteStrangerConversationHandler batchDeleteStrangerConversationHandler, BatchDeleteStrangerConversationHandler batchDeleteStrangerConversationHandler2, int i, List<DeleteStrangerConversationRequestBody> list) {
        super(0);
        this.$t = list;
        this.l1 = batchDeleteStrangerConversationHandler;
        this.i2 = batchDeleteStrangerConversationHandler2;
        this.l0 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS129S0201000_41(LabelManager labelManager, LabelManager labelManager2, List<String> list, int i) {
        super(0);
        this.$t = i;
        this.l1 = labelManager;
        this.l0 = labelManager2;
        this.i2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0201000_41(IExtendMsgHandler iExtendMsgHandler, MessageBody messageBody, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = iExtendMsgHandler;
        this.l1 = messageBody;
        this.i2 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS129S0201000_41(int i, List list, Object obj, int i2) {
        super(0);
        this.$t = i2;
        this.i2 = i;
        this.l0 = list;
        this.l1 = obj;
    }
}
