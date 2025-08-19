package com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils;

import X.C441100HBh;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper;
import com.google.gson.Gson;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class HangoutWidgetProcessHelper {
    public static final HangoutWidgetProcessHelper LIZ = new HangoutWidgetProcessHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(141));

    public static boolean LIZ(HangoutWidgetProcessHelper hangoutWidgetProcessHelper, String key) {
        hangoutWidgetProcessHelper.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        return WidgetProcessSPHelper.LIZJ().LIZIZ(key, false);
    }

    public static void LIZLLL(String key, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
        c441100HBhLIZ.LIZIZ(key, z);
        synchronized (c441100HBhLIZ) {
            c441100HBhLIZ.LIZ();
        }
    }

    public static void LJ(Object obj, String key) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            objCreateFailure = ((Gson) LIZIZ.getValue()).toJson(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.han.des.ut.han2", "puob", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C441100HBh c441100HBhLIZ = WidgetProcessSPHelper.LIZJ().LIZ();
        c441100HBhLIZ.LIZIZ.put(key, (String) objCreateFailure);
        synchronized (c441100HBhLIZ) {
            c441100HBhLIZ.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(X.C0FG2 r7, X.C2226908hE r8, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper$loadBitmap$1
            if (r0 == 0) goto L8b
            r3 = r9
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper$loadBitmap$1 r3 = (com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper$loadBitmap$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L8b
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            r1 = 2
            r5 = 1
            if (r0 == 0) goto L26
            if (r0 == r5) goto Lb0
            if (r0 != r1) goto L91
            kotlin.ResultKt.throwOnFailure(r2)
        L25:
            return r2
        L26:
            kotlin.ResultKt.throwOnFailure(r2)
            com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil.INSTANCE
            boolean r0 = r0.isWidgetProcess()
            if (r0 == 0) goto L59
            X.0HBi r2 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper.LIZJ()
            com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper$State r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessSPHelper.State.BASE_ABILITY_IMAGE_OPTIMIZE_EXP
            java.lang.String r1 = r0.getValue()
            r0 = 0
            boolean r0 = r2.LIZIZ(r1, r0)
            java.lang.String r2 = "first(...)"
            java.lang.String r1 = "getUrls(...)"
            if (r0 == 0) goto L99
            java.util.List<java.lang.String> r0 = r8.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r0 = (java.lang.String) r0
            android.graphics.Bitmap r0 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil.LIZIZ(r0)
            return r0
        L59:
            r3.L$0 = r7
            r3.L$1 = r8
            r3.label = r1
            kotlin.coroutines.SafeContinuation r2 = new kotlin.coroutines.SafeContinuation
            kotlin.coroutines.Continuation r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.intercepted(r3)
            r2.<init>(r0)
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.bytedance.lighten.core.Lighten.load(r8)
            java.lang.String r0 = r7.LJI()
            r1.callerId(r0)
            X.0GaI r0 = new X.0GaI
            r0.<init>()
            r1.loadBitmap(r0)
            java.lang.Object r2 = r2.getOrThrow()
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r2 != r0) goto L88
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r3)
        L88:
            if (r2 != r4) goto L25
            return r4
        L8b:
            com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper$loadBitmap$1 r3 = new com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper$loadBitmap$1
            r3.<init>(r6, r9)
            goto L12
        L91:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L99:
            java.util.List<java.lang.String> r0 = r8.LIZIZ
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            java.lang.String r0 = (java.lang.String) r0
            r3.label = r5
            java.lang.Object r2 = com.example.ug.explore.api.widget.miuiwidget.WidgetProcessUtil.LJI(r0, r3)
            if (r2 != r4) goto Lb3
            return r4
        Lb0:
            kotlin.ResultKt.throwOnFailure(r2)
        Lb3:
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r0 = r2.getSecond()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper.LIZJ(X.0FG2, X.08hE, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0112 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0113 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(X.C0FG2 r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r12) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.hangout.desktopguide.utils.HangoutWidgetProcessHelper.LIZIZ(X.0FG2, com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
