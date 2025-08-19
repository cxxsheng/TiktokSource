package com.ss.android.ugc.aweme.photo;

import X.C0GHI;
import X.C1G59;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBenchV3;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("enable_1080p_photo_mv")
/* loaded from: classes9.dex */
public final class PhotoMvEnable1080p {
    public static final Lazy LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(255));
        LIZ = lazy;
        LIZIZ = ((Boolean) lazy.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    public static boolean LIZ() {
        Boolean boolValueOf;
        Boolean bool;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            Boolean boolValueOf2 = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("enable_1080p_photo_mv", false));
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                boolValueOf = Boolean.valueOf(videoQualityStrategyLIZ.enable1080pPhotoMv());
            } else {
                boolValueOf = null;
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBenchV3.LIZ();
            if (zLIZ && boolValueOf != null) {
                bool = boolValueOf;
            } else {
                bool = boolValueOf2;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: ");
            sb.append("enable_1080p_photo_mv");
            sb.append(" \n libraValue: ");
            sb.append(boolValueOf2);
            sb.append(" \n byteBenchValue: ");
            Comparable comparable = boolValueOf;
            if (boolValueOf == null) {
                comparable = "null";
            }
            sb.append(comparable);
            sb.append(" \n FinalValue: ");
            sb.append(bool);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
            callResult.value = Boolean.valueOf(bool.booleanValue());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
