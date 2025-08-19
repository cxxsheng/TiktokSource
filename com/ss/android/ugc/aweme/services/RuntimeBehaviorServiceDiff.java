package com.ss.android.ugc.aweme.services;

import com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService;
import com.ss.android.ugc.aweme.feedback.service.RuntimeBehaviorServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class RuntimeBehaviorServiceDiff implements IRuntimeBehaviorService {
    public static final RuntimeBehaviorServiceDiff INSTANCE = new RuntimeBehaviorServiceDiff();

    @Override // com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService
    public void event(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        RuntimeBehaviorServiceImpl.LIZ().event(type);
    }

    @Override // com.ss.android.ugc.aweme.feedback.runtime.behavior.IRuntimeBehaviorService
    public void event(String type, String msg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        RuntimeBehaviorServiceImpl.LIZ().event(type, msg);
    }
}
