package com.bytedance.kmp.live.util;

import X.C384710Evy;
import com.bytedance.kmp.live.service.PlatformEnum;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes54.dex */
public final class LiveKMPWrapperKt {
    public static final void LIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i = C384710Evy.LIZ[PlatformEnum.Android.ordinal()];
        if (i != 1) {
            if (i == 2) {
                callback.invoke();
                return;
            }
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), null, null, new LiveKMPWrapperKt$checkMainScope$1(callback, null), 3, null);
    }

    public static final void LIZIZ(Function0<Unit> mainScopeBody, Function0<Unit> anyScopeBody) {
        Intrinsics.checkNotNullParameter(mainScopeBody, "mainScopeBody");
        Intrinsics.checkNotNullParameter(anyScopeBody, "anyScopeBody");
        int i = C384710Evy.LIZ[PlatformEnum.Android.ordinal()];
        if (i != 1) {
            if (i == 2) {
                anyScopeBody.invoke();
                return;
            }
            return;
        }
        mainScopeBody.invoke();
    }
}
