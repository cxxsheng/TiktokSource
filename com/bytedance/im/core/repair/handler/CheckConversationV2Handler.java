package com.bytedance.im.core.repair.handler;

import android.text.TextUtils;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ConversationCheckInfo;
import com.bytedance.im.core.proto.GetConversationsCheckInfoV2RequestBody;
import com.bytedance.im.core.proto.GetConversationsCheckInfoV2RespBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class CheckConversationV2Handler extends IMBaseHandler {
    public static int n = 1;
    public long d;
    public long e;
    public long f;
    public long g;
    public int h;
    public List<String> i;
    public Map<String, Integer> j;
    public final List<ConversationCheckInfo> k;
    public final StringBuffer l;

    /* renamed from: m, reason: collision with root package name */
    public int f7865m;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.DEFAULT;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.READ, DbExePriority.LOW, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem != null && requestItem.e != null && requestItem.e.body != null && requestItem.e.body.get_conversations_checkinfo_v2 != null) {
            return true;
        }
        return false;
    }

    public CheckConversationV2Handler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATIONS_CHECKINFO_V2.getValue(), iMSdkContext);
        this.e = 0L;
        this.g = 0L;
        this.h = 1;
        this.i = new ArrayList();
        this.j = new HashMap();
        this.k = new ArrayList();
        this.l = new StringBuffer();
        this.f7865m = 0;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(RequestItem requestItem, Runnable runnable) {
        boolean z;
        int i;
        this.e = (this.e + System.currentTimeMillis()) - this.d;
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(requestItem.a);
        sb.append(", isItemSuccess:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        if (z) {
            GetConversationsCheckInfoV2RespBody getConversationsCheckInfoV2RespBody = requestItem.e.body.get_conversations_checkinfo_v2;
            List<ConversationCheckInfo> list = getConversationsCheckInfoV2RespBody.conversation_checkinfo_list;
            boolean zBooleanValue = getConversationsCheckInfoV2RespBody.has_more.booleanValue();
            long jLongValue = getConversationsCheckInfoV2RespBody.next_version.longValue();
            if (list == null || list.isEmpty()) {
                n = 4;
            }
            int iIntValue = requestItem.d.inbox_type.intValue();
            if (getCommonUtil().l3()) {
                this.f = System.currentTimeMillis();
                Map<String, Integer> map = this.j;
                if (map == null || map.isEmpty()) {
                    this.j = getIMConversationDaoDelegate().getAllConversationIdMap();
                }
                if (this.j.isEmpty()) {
                    G3(iIntValue, 0, list);
                    return;
                }
                for (ConversationCheckInfo conversationCheckInfo : list) {
                    if (conversationCheckInfo != null && !TextUtils.isEmpty(conversationCheckInfo.conversation_id)) {
                        Iterator<Map.Entry<String, Integer>> it = this.j.entrySet().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                Map.Entry<String, Integer> next = it.next();
                                if (conversationCheckInfo.conversation_id.equals(next.getKey())) {
                                    if (next.getValue().intValue() == 1) {
                                        this.l.append(next.getKey());
                                        this.f7865m++;
                                    }
                                }
                            } else {
                                ((ArrayList) this.k).add(conversationCheckInfo);
                                break;
                            }
                        }
                    }
                }
                if (zBooleanValue && this.h != this.imSdkContext.getOptions().checkConvPages) {
                    this.g = (this.g + System.currentTimeMillis()) - this.f;
                    int i2 = this.h + 1;
                    this.h = i2;
                    F3(iIntValue, i2, jLongValue);
                    return;
                }
                getIMPerfMonitor().n3(this.f7865m, this.l.toString());
                G3(iIntValue, this.j.size(), this.k);
                return;
            }
            this.f = System.currentTimeMillis();
            List<String> list2 = this.i;
            if (list2 == null || list2.isEmpty()) {
                this.i = getIMConversationDaoDelegate().getAllConversationId();
            }
            if (this.i.isEmpty()) {
                G3(iIntValue, 0, list);
                return;
            }
            for (ConversationCheckInfo conversationCheckInfo2 : list) {
                if (conversationCheckInfo2 != null && !TextUtils.isEmpty(conversationCheckInfo2.conversation_id)) {
                    Iterator<String> it2 = this.i.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (conversationCheckInfo2.conversation_id.equals(it2.next())) {
                                break;
                            }
                        } else {
                            ((ArrayList) this.k).add(conversationCheckInfo2);
                            break;
                        }
                    }
                }
            }
            if (zBooleanValue) {
                int i3 = this.h;
                IMSdkContext context = this.imSdkContext;
                Intrinsics.checkNotNullParameter(context, "context");
                if (context.isPigeon()) {
                    i = 5;
                } else {
                    i = 1;
                }
                if (i3 != i) {
                    this.g = (this.g + System.currentTimeMillis()) - this.f;
                    int i4 = this.h + 1;
                    this.h = i4;
                    F3(iIntValue, i4, jLongValue);
                    return;
                }
            }
            G3(iIntValue, this.j.size(), this.k);
        }
    }

    public final void F3(int i, int i2, long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CheckConversationV2Handler check inbox: ");
        sb.append(i);
        sb.append(" version: ");
        sb.append(j);
        sb.append(" page:");
        sb.append(i2);
        logi(StringBuilderCache.release(sb));
        GetConversationsCheckInfoV2RequestBody.Builder builder = new GetConversationsCheckInfoV2RequestBody.Builder();
        builder.page(Integer.valueOf(i2));
        if (j != -1) {
            builder.version(Long.valueOf(j));
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversations_checkinfo_v2(builder.build());
        RequestBody requestBodyBuild = builder2.build();
        this.d = System.currentTimeMillis();
        B3(i, requestBodyBuild, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.im.core.repair.handler.PullConversationInfoHandler] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G3(int r23, int r24, java.util.List r25) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.repair.handler.CheckConversationV2Handler.G3(int, int, java.util.List):void");
    }
}
