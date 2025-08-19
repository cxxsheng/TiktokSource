package kotlin.jvm.internal;

import X.C13HZ;
import X.C20333714aa;
import X.C20334314ag;
import X.C20334514ai;
import X.C205137158q;
import X.InterfaceC20431714qO;
import Y.ACallableS69S0300000_41;
import Y.ARunnableS91S0300000_41;
import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.android.livesdk.gift.platform.business.giftwall.GiftWallPreRequestManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.customer_box.db.CSBoxDbProcessor;
import com.bytedance.im.core.customer_box.notify.BoxBaseNotifyUtils;
import com.bytedance.im.core.dependency.IExtendMsgHandler;
import com.bytedance.im.core.internal.db.dao.conversation.ConversationListKvQuery;
import com.bytedance.im.core.internal.link.handler.msg.GetMessageListByIdHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetRestoredMessageListByIdHandler;
import com.bytedance.im.core.internal.utils.TestUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.bytedance.im.core.model.csbbox.CSBConversationModel;
import com.bytedance.im.core.model.csbbox.CSBMessageModel;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.MessageInfo;
import com.bytedance.im.core.proto.NewCSBMessageNotify;
import com.bytedance.im.core.search.split.FtsSplitSearchGroupDao;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteTask;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import com.bytedance.ug.sdk.luckydog.api.model.ActionTaskModel;
import com.bytedance.ug.sdk.luckydog.api.task.BaseActionTaskExecutor;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ActionTaskManager;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public class ALambdaS315S0300000_41 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(GiftWallPreRequestManager giftWallPreRequestManager, GiftWallPreRequestManager giftWallPreRequestManager2, Pair<Long, JsonObject> pair, Pair<Long, JsonObject> pair2) {
        super(0);
        this.$t = pair2;
        this.l2 = giftWallPreRequestManager;
        this.l1 = giftWallPreRequestManager2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(CSBoxDbProcessor cSBoxDbProcessor, CSBoxDbProcessor cSBoxDbProcessor2, List<CSBConversationModel> list, List<CSBMessageModel> list2) {
        super(0);
        this.$t = list2;
        this.l2 = cSBoxDbProcessor;
        this.l0 = cSBoxDbProcessor2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(GetMessageListByIdHandler getMessageListByIdHandler, GetMessageListByIdHandler getMessageListByIdHandler2, List<MessageInfo> list, List<Message> list2) {
        super(0);
        this.$t = list2;
        this.l2 = getMessageListByIdHandler;
        this.l0 = getMessageListByIdHandler2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(GetRestoredMessageListByIdHandler getRestoredMessageListByIdHandler, GetRestoredMessageListByIdHandler getRestoredMessageListByIdHandler2, List<MessageInfo> list, List<Message> list2) {
        super(0);
        this.$t = list2;
        this.l2 = getRestoredMessageListByIdHandler;
        this.l0 = getRestoredMessageListByIdHandler2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS315S0300000_41(TestUtils testUtils, Conversation conversation, Message message, int i) {
        super(0);
        this.$t = i;
        this.l2 = testUtils;
        this.l0 = conversation;
        this.l1 = message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(ConvKvWriteAggregationTaskProcessor convKvWriteAggregationTaskProcessor, ConvKvWriteAggregationTaskProcessor convKvWriteAggregationTaskProcessor2, List<ConvKvWriteTask> list, IRequestListener<Boolean> iRequestListener) {
        super(0);
        this.$t = iRequestListener;
        this.l2 = convKvWriteAggregationTaskProcessor;
        this.l1 = convKvWriteAggregationTaskProcessor2;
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
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        ((DBServiceImplV4) aLambdaS315S0300000_41.l2).LJLJJLL().runInTransaction(new ARunnableS91S0300000_41((DBServiceImplV4) aLambdaS315S0300000_41.l2, (ArrayList) aLambdaS315S0300000_41.l0, (C20334314ag) aLambdaS315S0300000_41.l1, 0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        ((BoxBaseNotifyUtils) aLambdaS315S0300000_41.l2).h3((BusinessBoxType) aLambdaS315S0300000_41.l0, (NewCSBMessageNotify) aLambdaS315S0300000_41.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        Map map = (Map) aLambdaS315S0300000_41.l1;
        Map<String, Map<String, String>> allConversationKV = ((ConversationListKvQuery) aLambdaS315S0300000_41.l2).m3().getAllConversationKV((List) aLambdaS315S0300000_41.l0);
        Intrinsics.checkNotNullExpressionValue(allConversationKV, "getAllConversationKV(...)");
        map.putAll(allConversationKV);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        ((GetMessageListByIdHandler) aLambdaS315S0300000_41.l2).F3((List) aLambdaS315S0300000_41.l0, (List) aLambdaS315S0300000_41.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        ((GetRestoredMessageListByIdHandler) aLambdaS315S0300000_41.l2).F3((List) aLambdaS315S0300000_41.l0, (List) aLambdaS315S0300000_41.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        return Integer.valueOf(((IExtendMsgHandler) aLambdaS315S0300000_41.l0).genMsgSvrStatus((Message) aLambdaS315S0300000_41.l1, (MessageBody) aLambdaS315S0300000_41.l2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        GiftWallPreRequestManager giftWallPreRequestManager = (GiftWallPreRequestManager) aLambdaS315S0300000_41.l2;
        JsonObject jsonObject = (JsonObject) ((Pair) aLambdaS315S0300000_41.l1).getSecond();
        giftWallPreRequestManager.getClass();
        C13HZ c13hz = C13HZ.LIZ;
        ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(jsonObject, giftWallPreRequestManager, 8);
        c13hz.getClass();
        C13HZ.LIZIZ(aLambdaS566S0200000_41);
        GiftWallPreRequestManager giftWallPreRequestManager2 = (GiftWallPreRequestManager) aLambdaS315S0300000_41.l2;
        JsonObject jsonObject2 = (JsonObject) ((Pair) aLambdaS315S0300000_41.l0).getSecond();
        giftWallPreRequestManager2.getClass();
        ALambdaS566S0200000_41 aLambdaS566S0200000_412 = new ALambdaS566S0200000_41(jsonObject2, giftWallPreRequestManager2, 7);
        c13hz.getClass();
        C13HZ.LIZIZ(aLambdaS566S0200000_412);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        ((CSBoxDbProcessor) aLambdaS315S0300000_41.l2).g3().m3(((CSBoxDbProcessor) aLambdaS315S0300000_41.l2).a, (List) aLambdaS315S0300000_41.l0);
        return Boolean.valueOf(((CSBoxDbProcessor) aLambdaS315S0300000_41.l2).i3().m3(((CSBoxDbProcessor) aLambdaS315S0300000_41.l2).a, (List) aLambdaS315S0300000_41.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        return (Boolean) ((DBServiceImplV4) aLambdaS315S0300000_41.l2).LJLJJLL().runInTransaction(new ACallableS69S0300000_41((DBServiceImplV4) aLambdaS315S0300000_41.l2, (C20333714aa) aLambdaS315S0300000_41.l0, (List) aLambdaS315S0300000_41.l1, 0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        ActionTaskManager actionTaskManager = ActionTaskManager.INSTANCE;
        ActionTaskModel actionTaskModel = (ActionTaskModel) aLambdaS315S0300000_41.l0;
        actionTaskManager.getClass();
        ActionTaskManager.LJJIIJZLJL(actionTaskModel, "luckydog_task_manager_begin_open", null);
        BaseActionTaskExecutor baseActionTaskExecutor = (BaseActionTaskExecutor) aLambdaS315S0300000_41.l1;
        if (baseActionTaskExecutor != null) {
            ((Ref.BooleanRef) aLambdaS315S0300000_41.l2).element = true;
            ActionTaskManager.LJIJ((BaseActionTaskExecutor) aLambdaS315S0300000_41.l1, ((ActionTaskModel) aLambdaS315S0300000_41.l0).getGlobalTaskId());
            baseActionTaskExecutor.resume((ActionTaskModel) aLambdaS315S0300000_41.l0, ActionTaskManager.k);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$13(kotlin.jvm.internal.ALambdaS315S0300000_41 r2) {
        /*
            java.lang.Object r0 = r2.l2
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            r1 = 8
            if (r0 == 0) goto Lb
            r0.setVisibility(r1)
        Lb:
            java.lang.Object r0 = r2.l0
            X.158q r0 = (X.C205137158q) r0
            java.lang.String r0 = r0.LJI()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3d
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification.LIZ
            boolean r0 = com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification.LIZIZ
            if (r0 != 0) goto L3d
            java.lang.Object r1 = r2.l1
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
            if (r1 == 0) goto L29
            r0 = 0
            r1.setVisibility(r0)
        L29:
            java.lang.Object r1 = r2.l1
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
            if (r1 == 0) goto L3a
            java.lang.Object r0 = r2.l0
            X.158q r0 = (X.C205137158q) r0
            java.lang.String r0 = r0.LJI()
            r1.setText(r0)
        L3a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3d:
            java.lang.Object r0 = r2.l1
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            if (r0 == 0) goto L46
            r0.setVisibility(r1)
        L46:
            java.lang.Object r1 = r2.l1
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r1
            if (r1 == 0) goto L3a
            java.lang.String r0 = ""
            r1.setText(r0)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS315S0300000_41.invoke$13(kotlin.jvm.internal.ALambdaS315S0300000_41):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        boolean zInsertMessage;
        if (((TestUtils) aLambdaS315S0300000_41.l2).getIMMsgDaoDelegate().B(((Conversation) aLambdaS315S0300000_41.l0).getConversationId(), ((Message) aLambdaS315S0300000_41.l1).getUuid())) {
            zInsertMessage = ((TestUtils) aLambdaS315S0300000_41.l2).getIMMsgDaoDelegate().updateMessage((Message) aLambdaS315S0300000_41.l1);
        } else {
            zInsertMessage = ((TestUtils) aLambdaS315S0300000_41.l2).getIMMsgDaoDelegate().insertMessage((Message) aLambdaS315S0300000_41.l1);
        }
        return Boolean.valueOf(zInsertMessage);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS315S0300000_41 aLambdaS315S0300000_41) {
        for (ConversationCoreInfo conversationCoreInfo : (List) aLambdaS315S0300000_41.l1) {
            ((ContentValues) aLambdaS315S0300000_41.l0).clear();
            if (!TextUtils.isEmpty(conversationCoreInfo.getName())) {
                ((ContentValues) aLambdaS315S0300000_41.l0).put("rowid", conversationCoreInfo.getConversationId());
                InterfaceC20431714qO searchBridge = ((FtsSplitSearchGroupDao) aLambdaS315S0300000_41.l2).getIMClient().getBridge().getSearchBridge();
                if (searchBridge != null) {
                    ((ContentValues) aLambdaS315S0300000_41.l0).put("fts_name", searchBridge.LIZIZ(conversationCoreInfo.getName(), false));
                }
                ((FtsSplitSearchGroupDao) aLambdaS315S0300000_41.l2).g3().z3("fts_group_index_table", (ContentValues) aLambdaS315S0300000_41.l0, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS315S0300000_41 r12) {
        /*
            java.lang.Object r0 = r12.l2
            com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor r0 = (com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor) r0
            boolean r0 = r0.enableKVSplit()
            java.lang.String r10 = "1"
            java.lang.String r9 = "java/lang/Throwable"
            r8 = 1
            java.lang.String r7 = "c.b.i.co.ut.ag.ConvKvWriteAggregationTaskProcessor"
            r6 = 0
            r11 = 0
            if (r0 == 0) goto L56
            java.lang.Object r5 = r12.l2
            com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor r5 = (com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor) r5
            java.lang.Object r1 = r12.l1
            java.util.List r1 = (java.util.List) r1
            r5.getClass()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r3 = "saveConvInSplitKv"
            java.lang.Class<com.bytedance.im.core.internal.db.kv.KVDBProxy> r0 = com.bytedance.im.core.internal.db.kv.KVDBProxy.class
            java.lang.Object r0 = r5.getInstance(r0)     // Catch: java.lang.Throwable -> L37
            com.bytedance.im.core.internal.db.kv.KVDBProxy r0 = (com.bytedance.im.core.internal.db.kv.KVDBProxy) r0     // Catch: java.lang.Throwable -> L37
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r2 = r0.startTransaction(r3)     // Catch: java.lang.Throwable -> L37
            r5.g3(r1, r4)     // Catch: java.lang.Throwable -> L35
            goto L8f
        L35:
            r0 = move-exception
            goto L39
        L37:
            r0 = move-exception
            r2 = r11
        L39:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r3, r9, r10)     // Catch: java.lang.Throwable -> L49
            r5.loge(r3, r0)     // Catch: java.lang.Throwable -> L49
            java.lang.Class<com.bytedance.im.core.internal.db.kv.KVDBProxy> r0 = com.bytedance.im.core.internal.db.kv.KVDBProxy.class
            java.lang.Object r0 = r5.getInstance(r0)
            com.bytedance.im.core.internal.db.base.AbsDBProxy r0 = (com.bytedance.im.core.internal.db.base.AbsDBProxy) r0
            r8 = 0
            goto L97
        L49:
            r1 = move-exception
            java.lang.Class<com.bytedance.im.core.internal.db.kv.KVDBProxy> r0 = com.bytedance.im.core.internal.db.kv.KVDBProxy.class
            java.lang.Object r0 = r5.getInstance(r0)
            com.bytedance.im.core.internal.db.base.AbsDBProxy r0 = (com.bytedance.im.core.internal.db.base.AbsDBProxy) r0
            r0.endTransaction2(r2, r3, r6)
            throw r1
        L56:
            java.lang.Object r5 = r12.l2
            com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor r5 = (com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor) r5
            java.lang.Object r1 = r12.l1
            java.util.List r1 = (java.util.List) r1
            r5.getClass()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.lang.String r3 = "ConvKvWriteAggregationTask.processTasks"
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r5.getTransactionDelegate()     // Catch: java.lang.Throwable -> L7d
            com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase r2 = r0.g3(r3)     // Catch: java.lang.Throwable -> L7d
            r5.g3(r1, r4)     // Catch: java.lang.Throwable -> L7b
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r5.getTransactionDelegate()
            r0.h3(r2, r3, r8)
            goto L9a
        L7b:
            r1 = move-exception
            goto L7f
        L7d:
            r1 = move-exception
            r2 = r11
        L7f:
            java.lang.String r0 = "saveConvKv"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r7, r0, r9, r10)     // Catch: java.lang.Throwable -> Lbc
            r5.loge(r3, r1)     // Catch: java.lang.Throwable -> Lbc
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r5.getTransactionDelegate()
            r0.h3(r2, r3, r6)
            goto L9a
        L8f:
            java.lang.Class<com.bytedance.im.core.internal.db.kv.KVDBProxy> r0 = com.bytedance.im.core.internal.db.kv.KVDBProxy.class
            java.lang.Object r0 = r5.getInstance(r0)
            com.bytedance.im.core.internal.db.base.AbsDBProxy r0 = (com.bytedance.im.core.internal.db.base.AbsDBProxy) r0
        L97:
            r0.endTransaction2(r2, r3, r8)
        L9a:
            java.lang.Object r0 = r12.l2
            com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor r0 = (com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor) r0
            com.bytedance.im.core.internal.link.handler.IMHandlerCenter r2 = r0.getIMHandlerCenter()
            com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor$processTasks$task$1$1 r1 = new com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor$processTasks$task$1$1
            java.lang.Object r0 = r12.l2
            com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor r0 = (com.bytedance.im.core.utils.aggregation.ConvKvWriteAggregationTaskProcessor) r0
            r1.<init>()
            r2.postRunnable(r1)
            java.lang.Object r1 = r12.l0
            com.bytedance.im.core.client.callback.IRequestListener r1 = (com.bytedance.im.core.client.callback.IRequestListener) r1
            if (r1 == 0) goto Lbb
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.onSuccess(r0)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        Lbb:
            return r11
        Lbc:
            r1 = move-exception
            com.bytedance.im.core.internal.db.splitdb.transaction.TransactionDelegate r0 = r5.getTransactionDelegate()
            r0.h3(r2, r3, r6)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS315S0300000_41.invoke$9(kotlin.jvm.internal.ALambdaS315S0300000_41):java.lang.Object");
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$0, reason: not valid java name */
    public static void m3128lambda$semisugar$invoke$lambda0$0$0(DBServiceImplV4 this$0, ArrayList logs, C20334314ag newCursor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(logs, "$logs");
        Intrinsics.checkNotNullParameter(newCursor, "$newCursor");
        this$0.LJLJLJ().LIZIZ(logs);
        this$0.LJJJIL().LJI(CollectionsKt__CollectionsKt.arrayListOf(newCursor));
    }

    /* renamed from: lambda$semisugar$invoke$lambda-0$0$1, reason: not valid java name */
    public static Boolean m3129lambda$semisugar$invoke$lambda0$0$1(DBServiceImplV4 this$0, C20333714aa snapshot, List syncLogs) {
        boolean z;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(snapshot, "$snapshot");
        Intrinsics.checkNotNullParameter(syncLogs, "$syncLogs");
        if (this$0.LJLJLJ().LIZLLL(snapshot) > 0 && this$0.LJIILLIIL(syncLogs)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS315S0300000_41(IExtendMsgHandler iExtendMsgHandler, Message message, MessageBody messageBody, int i) {
        super(0);
        this.$t = i;
        this.l0 = iExtendMsgHandler;
        this.l1 = message;
        this.l2 = messageBody;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS315S0300000_41(ActionTaskModel actionTaskModel, BaseActionTaskExecutor baseActionTaskExecutor, Ref.BooleanRef booleanRef, int i) {
        super(0);
        this.$t = i;
        this.l0 = actionTaskModel;
        this.l1 = baseActionTaskExecutor;
        this.l2 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(Map map, Map<String, Map<String, String>> map2, ConversationListKvQuery conversationListKvQuery, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = conversationListKvQuery;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(List list, List<? extends ConversationCoreInfo> list2, ContentValues contentValues, FtsSplitSearchGroupDao ftsSplitSearchGroupDao) {
        super(0);
        this.$t = ftsSplitSearchGroupDao;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = contentValues;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS315S0300000_41(DmtTextView dmtTextView, C205137158q c205137158q, DmtTextView dmtTextView2, int i) {
        super(0);
        this.$t = i;
        this.l2 = dmtTextView;
        this.l0 = c205137158q;
        this.l1 = dmtTextView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS315S0300000_41(BoxBaseNotifyUtils boxBaseNotifyUtils, BusinessBoxType businessBoxType, NewCSBMessageNotify newCSBMessageNotify, int i) {
        super(0);
        this.$t = i;
        this.l2 = boxBaseNotifyUtils;
        this.l0 = businessBoxType;
        this.l1 = newCSBMessageNotify;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(DBServiceImplV4 dBServiceImplV4, DBServiceImplV4 dBServiceImplV42, C20333714aa c20333714aa, List<? extends C20334514ai> list) {
        super(0);
        this.$t = list;
        this.l2 = dBServiceImplV4;
        this.l0 = dBServiceImplV42;
        this.l1 = c20333714aa;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS315S0300000_41(DBServiceImplV4 dBServiceImplV4, DBServiceImplV4 dBServiceImplV42, ArrayList<C20334514ai> arrayList, C20334314ag c20334314ag) {
        super(0);
        this.$t = c20334314ag;
        this.l2 = dBServiceImplV4;
        this.l0 = dBServiceImplV42;
        this.l1 = arrayList;
    }
}
