package com.bytedance.im.core.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.aggregation.ConvKvWriteTask;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CheckDuplicateShortIdUtils extends MultiInstanceBaseObject {
    public final ArrayList<Conversation> a;

    public final void h3() {
        if (ImSdkHighFreqSqlOpt2AB.LIZ(this.imSdkContext)) {
            return;
        }
        synchronized (this.a) {
            if (this.a.size() <= 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            Iterator it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                final Conversation conversation = (Conversation) it.next();
                executeDB(new DbTaskParams("checkIfDuplicateShortId", DbType.MSG, DbAction.READ, DbExePriority.LOW, new ITaskRunnable() { // from class: com.bytedance.im.core.utils.CheckDuplicateShortIdUtils$triggerCheckWhenAppBackground$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        List<Long> listLJIIIIZZ = this.a.getIMMsgDaoDelegate().LJIIIIZZ(conversation.getConversationId());
                        if (listLJIIIIZZ.size() > 1) {
                            TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.a.imSdkContext);
                            teaEventMonitorBuilder.LIZ = "im_sdk_duplicate_conv_short_id";
                            teaEventMonitorBuilder.LIZ(conversation.getConversationId(), "conv_id");
                            teaEventMonitorBuilder.LIZ(CollectionsKt___CollectionsKt.joinToString$default(listLJIIIIZZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "all_conv_short_id");
                            teaEventMonitorBuilder.LJFF();
                        }
                        Map<String, String> localKV = conversation.getLocalKV();
                        Intrinsics.checkNotNullExpressionValue(localKV, "getLocalKV(...)");
                        localKV.put("has_check_duplicate_short_id", ProfileManager.VERSION);
                        ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(this.a, conversation, 52);
                        if (this.a.enableKVSplit()) {
                            this.a.writeKvDB("checkIfDuplicateShortId", DbExePriority.LOW, new ITaskRunnable(aLambdaS566S0200000_41) { // from class: com.bytedance.im.core.utils.CheckDuplicateShortIdUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                                public final /* synthetic */ Function0 a;

                                {
                                    Intrinsics.checkNotNullParameter(aLambdaS566S0200000_41, "function");
                                    this.a = aLambdaS566S0200000_41;
                                }

                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final /* synthetic */ Object LJLJLLL() {
                                    return this.a.invoke();
                                }
                            });
                        } else {
                            this.a.executeDB(new DbTaskParams<>("checkIfDuplicateShortId", DbType.CONV, DbAction.WRITE, DbExePriority.LOW, new ITaskRunnable(aLambdaS566S0200000_41) { // from class: com.bytedance.im.core.utils.CheckDuplicateShortIdUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                                public final /* synthetic */ Function0 a;

                                {
                                    Intrinsics.checkNotNullParameter(aLambdaS566S0200000_41, "function");
                                    this.a = aLambdaS566S0200000_41;
                                }

                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final /* synthetic */ Object LJLJLLL() {
                                    return this.a.invoke();
                                }
                            }));
                        }
                        return Unit.INSTANCE;
                    }
                }));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckDuplicateShortIdUtils(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList<>();
    }

    public final void g3(Conversation conversation, List<Message> msgList) {
        String str;
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        if (conversation != null && !msgList.isEmpty()) {
            Map<String, String> localKV = conversation.getLocalKV();
            if (localKV != null) {
                str = localKV.get("has_check_duplicate_short_id");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(ProfileManager.VERSION, str)) {
                long conversationShortId = conversation.getConversationShortId();
                boolean z = false;
                Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(Long.valueOf(conversationShortId));
                long uid = getUid();
                for (Message message : msgList) {
                    if (message.getConversationShortId() != conversationShortId) {
                        setMutableSetOf.add(Long.valueOf(message.getConversationShortId()));
                    }
                    if (message.getSender() != uid) {
                        z = true;
                    }
                }
                if (z) {
                    Map<String, String> localKV2 = conversation.getLocalKV();
                    if (localKV2 != null) {
                        localKV2.put("has_check_duplicate_short_id", ProfileManager.VERSION);
                    }
                    getAggregationManager().g3(new ConvKvWriteTask(conversation.getConversationId(), "has_check_duplicate_short_id", ProfileManager.VERSION, false, null, null, false));
                }
                if (setMutableSetOf.size() <= 1) {
                    return;
                }
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                teaEventMonitorBuilder.LIZ = "im_sdk_duplicate_conv_short_id";
                teaEventMonitorBuilder.LIZ(conversation.getConversationId(), "conv_id");
                teaEventMonitorBuilder.LIZ(CollectionsKt___CollectionsKt.joinToString$default(setMutableSetOf, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), "all_conv_short_id");
                teaEventMonitorBuilder.LJFF();
            }
        }
    }
}
