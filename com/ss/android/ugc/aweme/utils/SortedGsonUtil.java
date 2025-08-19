package com.ss.android.ugc.aweme.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.ugc.aweme.utils.SortedGsonUtil;
import com.ss.android.ugc.aweme.utils.SortedSerializer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SortedGsonUtil {
    public static final SortedGsonUtil LIZ = new SortedGsonUtil();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.02Lk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            SortedGsonUtil.LIZ.getClass();
            GsonBuilder gsonBuilder = new GsonBuilder();
            gsonBuilder.registerTypeAdapter(Object.class, new SortedSerializer());
            Gson gsonCreate = gsonBuilder.create();
            Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
            return gsonCreate;
        }
    });

    @JvmStatic
    public static final String toJson(Object obj) {
        Object objCreateFailure;
        try {
            objCreateFailure = ((Gson) LIZIZ.getValue()).toJson(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.sor2", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }
}
