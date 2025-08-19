package com.ss.android.ugc.aweme.innerpush.manager.intercept;

import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.CheckResult;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors.InnerPushAccessAndUIInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors.InnerPushBaseReverseInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors.InnerPushDidReverseInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.interceptors.InnerPushOldReverseInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.model.CommonLaunchEngine;
import com.ss.android.ugc.aweme.innerpush.manager.intercept.model.ICommonInterceptor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushCommonInterceptor {
    public static final InnerPushCommonInterceptor INSTANCE = new InnerPushCommonInterceptor();
    public static final List<ICommonInterceptor> interceptors = CollectionsKt__CollectionsKt.mutableListOf(new InnerPushBaseReverseInterceptor(), new InnerPushAccessAndUIInterceptor(), new InnerPushOldReverseInterceptor(), new InnerPushDidReverseInterceptor());

    public final CheckResult intercept(InnerPushRequest innerPushRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        return new CommonLaunchEngine(interceptors).next(0, innerPushRequest, handler);
    }
}
