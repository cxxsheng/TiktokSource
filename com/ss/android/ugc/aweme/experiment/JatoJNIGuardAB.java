package com.ss.android.ugc.aweme.experiment;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@ABKey("jato_jni_guard_ab")
/* loaded from: classes.dex */
public final class JatoJNIGuardAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JatoJNIGuardAB$jniFunctions$2) new Function0<List<? extends String>>() { // from class: com.ss.android.ugc.aweme.experiment.JatoJNIGuardAB$jniFunctions$2
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.util.List] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                Lazy lazy = JatoJNIGuardAB.LIZ;
                String strLJFF = c385001UvLJ.LJFF("jato_jni_guard_ab", "com/ss/android/ugc/aweme/experiment/JatoJNIGuardAB", "", "default");
                Intrinsics.checkNotNullExpressionValue(strLJFF, "getStringValue(...)");
                callResult.value = StringsKt__StringsKt.split$default((CharSequence) strLJFF, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
            return (List) callScope.getCallResult().value;
        }
    });
}
