package com.bytedance.im.core.internal.utils;

import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS38S1100100_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationStartIndexUtils extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationStartIndexUtils(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final boolean h3(long j, Conversation conversation) {
        boolean z;
        boolean z2 = false;
        if (conversation == null) {
            return false;
        }
        if (j == 0) {
            z = true;
        } else {
            if (j > ConversationExtUtilKt.LJIIJ(conversation)) {
                z = true;
            } else {
                z = false;
            }
            if (!this.imSdkContext.isPigeon()) {
                long jMax = Math.max(getSPUtils().F3(conversation.getConversationId()), conversation.getMinIndex());
                if (z && j > jMax) {
                    z2 = true;
                }
                z = z2;
            }
        }
        return !z;
    }

    public final void i3(long j, Conversation conversation) {
        if (conversation == null) {
            return;
        }
        String conversationId = conversation.getConversationId();
        long jLJIIJ = ConversationExtUtilKt.LJIIJ(conversation);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationStartIndexUtils updateConversationStartIndex conversationId=");
        sb.append(conversationId);
        sb.append(", oldStartIndex=");
        sb.append(jLJIIJ);
        sb.append(", newStartIndex=");
        sb.append(j);
        logi(StringBuilderCache.release(sb));
        if (j >= 0 && j != jLJIIJ) {
            conversation.addLocalKV("start_index", String.valueOf(j));
            final ALambdaS38S1100100_41 aLambdaS38S1100100_41 = new ALambdaS38S1100100_41(this, conversationId, j, 0);
            if (enableKVSplit()) {
                writeKvDB("updateConversationStartIndex", DbExePriority.NORMAL, new ITaskRunnable(aLambdaS38S1100100_41) { // from class: com.bytedance.im.core.internal.utils.ConversationStartIndexUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS38S1100100_41, "function");
                        this.a = aLambdaS38S1100100_41;
                    }

                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final /* synthetic */ Object LJLJLLL() {
                        return this.a.invoke();
                    }
                });
                return;
            }
            IMSdkContext iMSdkContext = this.imSdkContext;
            DbType dbType = DbType.CONV;
            if (iMSdkContext.LIZIZ(dbType)) {
                executeWrite("updateConversationStartIndex", dbType, DbExePriority.NORMAL, new ITaskRunnable(aLambdaS38S1100100_41) { // from class: com.bytedance.im.core.internal.utils.ConversationStartIndexUtils$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0
                    public final /* synthetic */ Function0 a;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS38S1100100_41, "function");
                        this.a = aLambdaS38S1100100_41;
                    }

                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final /* synthetic */ Object LJLJLLL() {
                        return this.a.invoke();
                    }
                });
            } else {
                aLambdaS38S1100100_41.invoke();
            }
        }
    }

    public final long g3(long j, long j2, String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        long jMin = 0;
        if (j == 0) {
            if (!z && j2 > 0) {
                jMin = j2;
            }
        } else if (j > 0 && !z) {
            jMin = j2 > 0 ? Math.min(j, j2) : j;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationStartIndexUtils getNewStartIndex conversationId=");
        sb.append(conversationId);
        sb.append(", requestStartIndex=");
        sb.append(j);
        sb.append(", responseMinIndex=");
        sb.append(j2);
        sb.append(", hasMore=");
        sb.append(z);
        sb.append(", newStartIndex=");
        sb.append(jMin);
        logi(StringBuilderCache.release(sb));
        return jMin;
    }
}
