package com.bytedance.im.core.customer_box.manager;

import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.csbbox.BusinessBoxType;
import com.ss.android.ugc.aweme.im.csbbox.CSBUnreadCountLimitSettings;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CSBoxCacheManager extends MultiInstanceBaseObject {
    public final ConcurrentHashMap<BusinessBoxType, BoxConversationCache> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CSBoxCacheManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
    }

    public final void h3(BusinessBoxType boxType) {
        Intrinsics.checkNotNullParameter(boxType, "boxType");
        BoxConversationCache boxConversationCache = this.a.get(boxType);
        if (boxConversationCache != null) {
            boxConversationCache.evictAll();
        }
    }

    public final BoxConversationCache g3(BusinessBoxType businessBoxType) {
        int iIntValue;
        BoxConversationCache boxConversationCachePutIfAbsent;
        if (getBridge().getCSBBoxBridge() != null) {
            iIntValue = ((Number) CSBUnreadCountLimitSettings.LIZ.getValue()).intValue();
        } else {
            iIntValue = 100;
        }
        ConcurrentHashMap<BusinessBoxType, BoxConversationCache> concurrentHashMap = this.a;
        BoxConversationCache boxConversationCache = concurrentHashMap.get(businessBoxType);
        if (boxConversationCache == null && (boxConversationCachePutIfAbsent = concurrentHashMap.putIfAbsent(businessBoxType, (boxConversationCache = new BoxConversationCache(iIntValue)))) != null) {
            boxConversationCache = boxConversationCachePutIfAbsent;
        }
        return boxConversationCache;
    }
}
