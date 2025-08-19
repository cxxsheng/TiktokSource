package com.ss.android.ugc.aweme.feedback.service;

import X.AbstractC21290718Dm;
import X.C21290918Do;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feedback.IFeedbackRuntimeBehaviorService;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedbackRuntimeBehaviorService implements IFeedbackRuntimeBehaviorService {
    public static volatile FeedbackRuntimeBehaviorService LIZ;

    public static FeedbackRuntimeBehaviorService LIZJ() {
        if (LIZ == null) {
            synchronized (FeedbackRuntimeBehaviorService.class) {
                if (LIZ == null) {
                    LIZ = new FeedbackRuntimeBehaviorService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackRuntimeBehaviorService
    public final boolean LIZIZ() {
        C21290918Do.LIZ.getClass();
        return C21290918Do.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackRuntimeBehaviorService
    public final Map<String, String> LIZ() {
        C21290918Do c21290918Do = C21290918Do.LIZ;
        C21290918Do.LIZ.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (AbstractC21290718Dm abstractC21290718Dm : C21290918Do.LIZIZ) {
            String strLIZIZ = abstractC21290718Dm.LIZIZ();
            if (!TextUtils.isEmpty(strLIZIZ)) {
                linkedHashMap.put(abstractC21290718Dm.LIZJ(), strLIZIZ);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RuntimeBehaviorManager loadResultSize:");
        sb.append(linkedHashMap.size());
        ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackRuntimeBehaviorService
    public final void event(String type) throws Exception {
        Intrinsics.checkNotNullParameter(type, "type");
        C21290918Do c21290918Do = C21290918Do.LIZ;
        C21290918Do.LIZ.event(type);
    }

    @Override // com.ss.android.ugc.aweme.feedback.IFeedbackRuntimeBehaviorService
    public final void event(String type, String msg) throws Exception {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        C21290918Do c21290918Do = C21290918Do.LIZ;
        C21290918Do.LIZ.event(type, msg);
    }
}
