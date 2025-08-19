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
public final class TimelessProvider implements IFeedInfoProvider {
    public static TimelessProvider LIZIZ() {
        return new TimelessProvider();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.business.experience.filter.provider.IFeedInfoProvider
    public final String name() {
        return "timeless_in_hour";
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
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.fi.pro4.TimelessProvider", "pro12", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            return Float.valueOf(-1.0f);
        }
        return objCreateFailure;
    }
}
