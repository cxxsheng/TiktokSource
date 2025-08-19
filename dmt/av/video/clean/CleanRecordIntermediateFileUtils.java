package dmt.av.video.clean;

import X.C01Z8;
import X.C1339120kqJ;
import X.C1G59;
import com.GlobalProxyLancet;
import com.bytedance.ies.NullValueException;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes9.dex */
public final class CleanRecordIntermediateFileUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CleanRecordIntermediateFileUtils$syntheticVideoValidPeriod$2) new Function0<Long>() { // from class: dmt.av.video.clean.CleanRecordIntermediateFileUtils$syntheticVideoValidPeriod$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            long jIntValue;
            try {
                jIntValue = C01Z8.LIZIZ.LIZ.getLocalVideoCacheMaxAge().intValue() * 60000;
            } catch (NullValueException unused) {
                jIntValue = 259200000;
            }
            return Long.valueOf(jIntValue);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(864));

    @JvmStatic
    public static final void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CleanRecordIntermediateFileUtils: scene = ");
        sb.append(scene);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new CleanRecordIntermediateFileUtils$internalCleanInvalidIntermediateFile$1(scene, null), 2, null);
    }
}
