package com.bytedance.im.core.utils.aggregation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.internal.link.handler.conversation.member.GetConvMemberListResult;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public abstract class BaseGetConvMemberListAggregationTaskProcessor extends MultiInstanceBaseObject {
    public abstract String i3();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseGetConvMemberListAggregationTaskProcessor(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    public final void g3(Map<String, ? extends List<? extends IRequestListener<String>>> callbackMap, IMError iMError) {
        Intrinsics.checkNotNullParameter(callbackMap, "callbackMap");
        Iterator<Map.Entry<String, ? extends List<? extends IRequestListener<String>>>> it = callbackMap.entrySet().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = it.next().getValue().iterator();
            while (it2.hasNext()) {
                IRequestListener iRequestListener = (IRequestListener) it2.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i3());
                sb.append(" callbackWaitConvMemberListFail ");
                sb.append(iRequestListener);
                logi(StringBuilderCache.release(sb));
                iRequestListener.onFailure(iMError);
            }
        }
    }

    public final void h3(List list, Map callbackMap) {
        Intrinsics.checkNotNullParameter(callbackMap, "callbackMap");
        if (callbackMap.isEmpty()) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GetConvMemberListResult getConvMemberListResult = (GetConvMemberListResult) it.next();
                linkedHashMap.put(getConvMemberListResult.LIZ, getConvMemberListResult);
            }
            for (Map.Entry entry : callbackMap.entrySet()) {
                GetConvMemberListResult getConvMemberListResult2 = (GetConvMemberListResult) linkedHashMap.get(entry.getKey());
                List<IRequestListener> list2 = (List) entry.getValue();
                if (!list2.isEmpty()) {
                    for (IRequestListener iRequestListener : list2) {
                        if (getConvMemberListResult2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(i3());
                            sb.append(" callbackWaitConvMemberListSuccess in callbackResult ");
                            sb.append(iRequestListener);
                            logi(StringBuilderCache.release(sb));
                            iRequestListener.onSuccess(getConvMemberListResult2.LIZ);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(i3());
                            sb2.append(" callbackWaitConvMemberListFail in callbackResult ");
                            sb2.append(iRequestListener);
                            logi(StringBuilderCache.release(sb2));
                            IMError iMError = IMError.LIZIZ().LIZ;
                            iMError.LIZ = 0;
                            iMError.LIZJ = "get conversation member list fail";
                            iRequestListener.onFailure(iMError);
                        }
                    }
                }
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(i3());
        sb3.append(" result is null or empty, callback fail");
        logi(StringBuilderCache.release(sb3));
        IMError iMError2 = IMError.LIZIZ().LIZ;
        iMError2.LIZ = -1;
        iMError2.LIZJ = "result is null or empty, callback fail";
        g3(callbackMap, iMError2);
    }
}
