package com.ss.android.ugc.aweme.services.share_story.util;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes5.dex */
public final class SerializerUtilKt {
    public static final Lazy dynamicLayoutGson$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(397));

    public static final Gson getDynamicLayoutGson() {
        Object value = dynamicLayoutGson$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Gson) value;
    }

    public static final String serialize(DynamicLayout dynamicLayout) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(dynamicLayout, "<this>");
        try {
            objCreateFailure = getDynamicLayoutGson().toJson(dynamicLayout);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.sha76.uti.ser25", "ser6", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    public static final DynamicLayout toDynamicLayout(String str) {
        Object objCreateFailure;
        String pageID;
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            objCreateFailure = (DynamicLayout) getDynamicLayoutGson().fromJson(str, DynamicLayout.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.sha76.uti.ser25", "tdylay", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        DynamicLayout dynamicLayout = (DynamicLayout) objCreateFailure;
        if (dynamicLayout == null || (pageID = dynamicLayout.getPageID()) == null || StringsKt__StringsKt.isBlank(pageID)) {
            return null;
        }
        return dynamicLayout;
    }
}
