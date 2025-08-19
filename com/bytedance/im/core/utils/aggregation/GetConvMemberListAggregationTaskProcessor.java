package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.exp.ImSdkGetConvInfoDowngradeSettings;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConvMemberListResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConvMemberListAggregationTaskProcessor extends BaseGetConvMemberListAggregationTaskProcessor implements AggregationTaskProcessor<GetConvMemberListTask> {
    @Override // com.bytedance.im.core.utils.aggregation.BaseGetConvMemberListAggregationTaskProcessor
    public final String i3() {
        return "GetConvMemberListAggregationTaskProcessor";
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final AggregationType k0() {
        return AggregationType.CUSTOMIZE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetConvMemberListAggregationTaskProcessor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final long LLLLLLIL(BaseAggregationTask task) {
        GetConvMemberListTask getConvMemberListTask;
        Intrinsics.checkNotNullParameter(task, "task");
        if ((task instanceof GetConvMemberListTask) && (getConvMemberListTask = (GetConvMemberListTask) task) != null) {
            return ImSdkGetConvInfoDowngradeSettings.LIZ(this.imSdkContext, getConvMemberListTask.LIZ);
        }
        return 2000L;
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final boolean y(List<? extends GetConvMemberListTask> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<? extends GetConvMemberListTask> it = taskList.iterator();
        while (it.hasNext()) {
            String conversationId = it.next().LIZ.getConversationId();
            if (conversationId == null) {
                conversationId = "";
            }
            linkedHashSet.add(conversationId);
        }
        if (linkedHashSet.size() >= 30) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final void L0(List taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = taskList.iterator();
        while (it.hasNext()) {
            GetConvMemberListTask getConvMemberListTask = (GetConvMemberListTask) it.next();
            Conversation conversation = getConvMemberListTask.LIZ;
            int inboxType = conversation.getInboxType();
            List arrayList = (List) linkedHashMap.get(Integer.valueOf(inboxType));
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(Integer.valueOf(inboxType), arrayList);
            }
            arrayList.add(conversation);
            Map linkedHashMap3 = (Map) linkedHashMap2.get(Integer.valueOf(inboxType));
            if (linkedHashMap3 == null) {
                linkedHashMap3 = new LinkedHashMap();
                linkedHashMap2.put(Integer.valueOf(inboxType), linkedHashMap3);
            }
            String conversationId = conversation.getConversationId();
            List arrayList2 = (List) linkedHashMap3.get(conversationId);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap3.put(conversationId, arrayList2);
            }
            IRequestListener<String> iRequestListener = getConvMemberListTask.LIZIZ;
            if (iRequestListener != null) {
                arrayList2.add(iRequestListener);
            }
            linkedHashMap3.put(conversationId, arrayList2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue = ((Number) entry.getKey()).intValue();
            List list = (List) entry.getValue();
            final Map mapEmptyMap = (Map) linkedHashMap2.get(Integer.valueOf(iIntValue));
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            final IRequestListener iRequestListener2 = null;
            getIMHandlerCenter().batchGetConversationMemberList(iIntValue, list, new IRequestListener<List<? extends GetConvMemberListResult>>() { // from class: com.bytedance.im.core.utils.aggregation.GetConvMemberListAggregationTaskProcessor$processTasks$2$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    GetConvMemberListAggregationTaskProcessor getConvMemberListAggregationTaskProcessor = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    this.a.getClass();
                    sb.append("GetConvMemberListAggregationTaskProcessor");
                    sb.append(" call wait conversation member list fail");
                    getConvMemberListAggregationTaskProcessor.logi(StringBuilderCache.release(sb));
                    this.a.g3(mapEmptyMap, iMError);
                    IRequestListener<Boolean> iRequestListener3 = iRequestListener2;
                    if (iRequestListener3 != null) {
                        iRequestListener3.onFailure(iMError);
                    }
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(List<? extends GetConvMemberListResult> list2) {
                    GetConvMemberListAggregationTaskProcessor getConvMemberListAggregationTaskProcessor = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    this.a.getClass();
                    sb.append("GetConvMemberListAggregationTaskProcessor");
                    sb.append(" call wait conversation member list success");
                    getConvMemberListAggregationTaskProcessor.logi(StringBuilderCache.release(sb));
                    this.a.h3(list2, mapEmptyMap);
                    IRequestListener<Boolean> iRequestListener3 = iRequestListener2;
                    if (iRequestListener3 != null) {
                        iRequestListener3.onSuccess(Boolean.TRUE);
                    }
                }
            });
        }
    }
}
