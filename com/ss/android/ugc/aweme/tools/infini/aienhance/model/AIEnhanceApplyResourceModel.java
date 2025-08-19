package com.ss.android.ugc.aweme.tools.infini.aienhance.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ret.AigcEnhanceAlgorithmModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class AIEnhanceApplyResourceModel {
    public final AigcEnhanceAlgorithmModel LIZ;
    public final List<Effect> LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIEnhanceApplyResourceModel)) {
            return false;
        }
        AIEnhanceApplyResourceModel aIEnhanceApplyResourceModel = (AIEnhanceApplyResourceModel) obj;
        return Intrinsics.areEqual(this.LIZ, aIEnhanceApplyResourceModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, aIEnhanceApplyResourceModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, aIEnhanceApplyResourceModel.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIEnhanceApplyResourceModel(feature=");
        sb.append(this.LIZ);
        sb.append(", effects=");
        sb.append(this.LIZIZ);
        sb.append(", aipPath=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("targetEffectIds: ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZ.getEffectIds(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        sb2.append('\n');
        sb.append(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("realUsingEffectIds: ");
        sb3.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(476), 30, null));
        sb3.append('\n');
        sb.append(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("needAip: ");
        sb4.append(this.LIZ.needAip());
        sb4.append('\n');
        sb.append(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("aipPath: ");
        sb5.append(this.LIZJ);
        sb.append(StringBuilderCache.release(sb5));
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
        return strRelease;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIEnhanceApplyResourceModel(AigcEnhanceAlgorithmModel feature, List<? extends Effect> effects, String str) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        Intrinsics.checkNotNullParameter(effects, "effects");
        this.LIZ = feature;
        this.LIZIZ = effects;
        this.LIZJ = str;
    }
}
