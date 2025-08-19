package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConvMemberListResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConvMemberListManualTriggerAggregationProcessor extends BaseGetConvMemberListAggregationTaskProcessor implements AggregationTaskProcessor<GetConvMemberListManualTriggerTask> {
    @Override // com.bytedance.im.core.utils.aggregation.BaseGetConvMemberListAggregationTaskProcessor
    public final String i3() {
        return "GetConvMemberListManualTriggerAggregationProcessor";
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final AggregationType k0() {
        return AggregationType.MANUAL_TRIGGER;
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final long LLLLLLIL(BaseAggregationTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return 2000L;
    }

    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final boolean y(List<? extends GetConvMemberListManualTriggerTask> taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetConvMemberListManualTriggerAggregationProcessor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.im.core.utils.aggregation.AggregationTaskProcessor
    public final void L0(List taskList) {
        Intrinsics.checkNotNullParameter(taskList, "taskList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        Iterator it = taskList.iterator();
        while (it.hasNext()) {
            GetConvMemberListManualTriggerTask getConvMemberListManualTriggerTask = (GetConvMemberListManualTriggerTask) it.next();
            Conversation conversation = getConvMemberListManualTriggerTask.LIZ;
            int inboxType = conversation.getInboxType();
            String conversationId = conversation.getConversationId();
            IRequestListener<String> iRequestListener = getConvMemberListManualTriggerTask.LIZIZ;
            Integer numValueOf = Integer.valueOf(inboxType);
            Object linkedHashMap3 = linkedHashMap.get(numValueOf);
            if (linkedHashMap3 == null) {
                linkedHashMap3 = new LinkedHashMap();
                linkedHashMap.put(numValueOf, linkedHashMap3);
            }
            ((Map) linkedHashMap3).put(conversationId, conversation);
            if (iRequestListener != null) {
                Integer numValueOf2 = Integer.valueOf(inboxType);
                Object linkedHashMap4 = linkedHashMap2.get(numValueOf2);
                if (linkedHashMap4 == null) {
                    linkedHashMap4 = new LinkedHashMap();
                    linkedHashMap2.put(numValueOf2, linkedHashMap4);
                }
                Map map = (Map) linkedHashMap4;
                Object arrayList = map.get(conversationId);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(conversationId, arrayList);
                }
                ((List) arrayList).add(iRequestListener);
            }
        }
        Pair pair = new Pair(linkedHashMap, linkedHashMap2);
        Map map2 = (Map) pair.getFirst();
        Map map3 = (Map) pair.getSecond();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        int iIntValue = 0;
        int i = 0;
        for (Map.Entry entry : map2.entrySet()) {
            iIntValue = ((Number) entry.getKey()).intValue();
            Iterator it2 = ((Map) entry.getValue()).entrySet().iterator();
            while (it2.hasNext()) {
                arrayList2.add(((Map.Entry) it2.next()).getValue());
                i++;
                if (i >= 30) {
                    Integer numValueOf3 = Integer.valueOf(iIntValue);
                    Object arrayList3 = linkedHashMap5.get(numValueOf3);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap5.put(numValueOf3, arrayList3);
                    }
                    ((List) arrayList3).add(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2));
                    arrayList2.clear();
                    i = 0;
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            Integer numValueOf4 = Integer.valueOf(iIntValue);
            Object arrayList4 = linkedHashMap5.get(numValueOf4);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap5.put(numValueOf4, arrayList4);
            }
            ((List) arrayList4).add(arrayList2);
        }
        for (Map.Entry entry2 : linkedHashMap5.entrySet()) {
            int iIntValue2 = ((Number) entry2.getKey()).intValue();
            final Map mapEmptyMap = (Map) map3.get(Integer.valueOf(iIntValue2));
            if (mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            Iterator it3 = ((Iterable) entry2.getValue()).iterator();
            while (it3.hasNext()) {
                final IRequestListener iRequestListener2 = null;
                getIMHandlerCenter().batchGetConversationMemberList(iIntValue2, (List) it3.next(), new IRequestListener<List<? extends GetConvMemberListResult>>() { // from class: com.bytedance.im.core.utils.aggregation.GetConvMemberListManualTriggerAggregationProcessor$processTasks$1$1$1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        GetConvMemberListManualTriggerAggregationProcessor getConvMemberListManualTriggerAggregationProcessor = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        this.a.getClass();
                        sb.append("GetConvMemberListManualTriggerAggregationProcessor");
                        sb.append(" call wait conversation member list fail");
                        getConvMemberListManualTriggerAggregationProcessor.logi(StringBuilderCache.release(sb));
                        this.a.g3(mapEmptyMap, iMError);
                        IRequestListener<Boolean> iRequestListener3 = iRequestListener2;
                        if (iRequestListener3 != null) {
                            iRequestListener3.onFailure(iMError);
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends GetConvMemberListResult> list) {
                        GetConvMemberListManualTriggerAggregationProcessor getConvMemberListManualTriggerAggregationProcessor = this.a;
                        StringBuilder sb = StringBuilderCache.get();
                        this.a.getClass();
                        sb.append("GetConvMemberListManualTriggerAggregationProcessor");
                        sb.append(" call wait conversation member list success");
                        getConvMemberListManualTriggerAggregationProcessor.logi(StringBuilderCache.release(sb));
                        this.a.h3(list, mapEmptyMap);
                        IRequestListener<Boolean> iRequestListener3 = iRequestListener2;
                        if (iRequestListener3 != null) {
                            iRequestListener3.onSuccess(Boolean.TRUE);
                        }
                    }
                });
            }
        }
    }
}
