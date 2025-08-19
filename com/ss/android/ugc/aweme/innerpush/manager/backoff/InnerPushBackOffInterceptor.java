package com.ss.android.ugc.aweme.innerpush.manager.backoff;

import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.AbsInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.GroupTagInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.SetIDInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.TemplateIDInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.TemplateTagInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.interceptor.TypeTagInterceptor;
import com.ss.android.ugc.aweme.innerpush.manager.backoff.model.LaunchEngine;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushBackOffInterceptor {
    public static final InnerPushBackOffInterceptor INSTANCE = new InnerPushBackOffInterceptor();
    public static List<AbsInterceptor> interceptors = CollectionsKt__CollectionsKt.mutableListOf(new SetIDInterceptor(), new TemplateTagInterceptor(), new GroupTagInterceptor(), new TypeTagInterceptor(), new TemplateIDInterceptor());

    public final void checkAndReportExitStatus() {
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext() && !((AbsInterceptor) it.next()).checkAndReportExitStatus()) {
        }
    }

    public final void clearExitInfo() {
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            ((AbsInterceptor) it.next()).clearExitInfo();
        }
    }

    public final void addBannerStatus(InnerPushRequest innerPushRequest) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            AbsInterceptor.initQueue$default((AbsInterceptor) it.next(), innerPushRequest, false, 2, null);
        }
    }

    public final void initBannerQueue(InnerPushRequest innerPushRequest) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            ((AbsInterceptor) it.next()).initQueue(innerPushRequest, false);
        }
    }

    public final boolean intercept(InnerPushRequest innerPushRequest) {
        Intrinsics.checkNotNullParameter(innerPushRequest, "innerPushRequest");
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            ((AbsInterceptor) it.next()).injectRequest(innerPushRequest);
        }
        LaunchEngine launchEngine = new LaunchEngine(interceptors);
        launchEngine.next(0);
        if (!launchEngine.getInterceptStatus().getIntercept()) {
            return false;
        }
        InnerPushLog2.discard("exit intercept: intercept success", InnerPushLog2.INSTANCE.getPushSimpleInfo(null, innerPushRequest));
        return true;
    }

    public final void updateBannerStatus(String id, String newStatus) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(newStatus, "newStatus");
        Iterator<T> it = interceptors.iterator();
        while (it.hasNext()) {
            ((AbsInterceptor) it.next()).updateBannerStatus(id, newStatus);
        }
    }
}
