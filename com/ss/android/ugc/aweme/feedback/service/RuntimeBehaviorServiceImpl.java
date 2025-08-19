package com.ss.android.ugc.aweme.feedback.service;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService;

/* loaded from: classes21.dex */
public class RuntimeBehaviorServiceImpl implements IRuntimeBehaviorService {
    public static volatile RuntimeBehaviorServiceImpl LIZ;

    public static RuntimeBehaviorServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (RuntimeBehaviorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new RuntimeBehaviorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IRuntimeBehaviorService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRuntimeBehaviorService.class, false);
        if (serviceFromMap != null) {
            return (IRuntimeBehaviorService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService
    public final void event(String str) {
        FeedbackServiceProxy.INSTANCE.getFeedbackRuntimeBehaviorService().event(str);
    }

    @Override // com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService
    public final void event(String str, String str2) {
        FeedbackServiceProxy.INSTANCE.getFeedbackRuntimeBehaviorService().event(str, str2);
    }
}
