package com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.evaluate.FeedEvaluateServiceImpl;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RemainTimelessProvider implements IFeedInfoProvider {
    public static RemainTimelessProvider LIZIZ() {
        return new RemainTimelessProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final String name() {
        return "remain_timeless_in_hour";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final Object LIZ(Aweme aweme, String scene) {
        Object objCreateFailure;
        boolean z;
        Object objValueOf;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            ArrayList arrayList = (ArrayList) FeedEvaluateServiceImpl.LIZ.LIZIZ(scene, CollectionsKt__CollectionsJVMKt.listOf(aweme));
            if (arrayList.size() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                objValueOf = arrayList.get(0);
            } else {
                objValueOf = Float.valueOf(-1.0f);
            }
            objCreateFailure = Float.valueOf(((Number) objValueOf).floatValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.fi.pro4.RemainTimelessProvider", "pro12", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Float.valueOf(-1.0f);
        }
        float fFloatValue = ((Number) objCreateFailure).floatValue();
        long createdTimeInMillSec = aweme.getCreatedTimeInMillSec();
        if (fFloatValue >= 0.0f && createdTimeInMillSec >= 0) {
            float f = 60;
            return Float.valueOf((System.currentTimeMillis() - createdTimeInMillSec) - (((fFloatValue * f) * f) * 1000));
        }
        return Float.valueOf(-1.0f);
    }
}
