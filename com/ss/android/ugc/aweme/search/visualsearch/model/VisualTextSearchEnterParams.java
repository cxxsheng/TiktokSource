package com.ss.android.ugc.aweme.search.visualsearch.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VisualTextSearchEnterParams implements Serializable {
    public final LaunchOption launchOption;
    public final MobParams mobParams;
    public final ResultPageConfig resultPageConfig;
    public final SugPageConfig sugPageConfig;

    public final VisualTextSearchEnterParams copy(LaunchOption launchOption, SugPageConfig sugPageConfig, ResultPageConfig resultPageConfig, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(sugPageConfig, "sugPageConfig");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        return new VisualTextSearchEnterParams(launchOption, sugPageConfig, resultPageConfig, mobParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VisualTextSearchEnterParams)) {
            return false;
        }
        VisualTextSearchEnterParams visualTextSearchEnterParams = (VisualTextSearchEnterParams) obj;
        return Intrinsics.areEqual(this.launchOption, visualTextSearchEnterParams.launchOption) && Intrinsics.areEqual(this.sugPageConfig, visualTextSearchEnterParams.sugPageConfig) && Intrinsics.areEqual(this.resultPageConfig, visualTextSearchEnterParams.resultPageConfig) && Intrinsics.areEqual(this.mobParams, visualTextSearchEnterParams.mobParams);
    }

    public int hashCode() {
        int iHashCode = ((this.launchOption.hashCode() * 31) + this.sugPageConfig.hashCode()) * 31;
        ResultPageConfig resultPageConfig = this.resultPageConfig;
        return ((iHashCode + (resultPageConfig == null ? 0 : resultPageConfig.hashCode())) * 31) + this.mobParams.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisualTextSearchEnterParams(launchOption=");
        sb.append(this.launchOption);
        sb.append(", sugPageConfig=");
        sb.append(this.sugPageConfig);
        sb.append(", resultPageConfig=");
        sb.append(this.resultPageConfig);
        sb.append(", mobParams=");
        sb.append(this.mobParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LaunchOption getLaunchOption() {
        return this.launchOption;
    }

    public final MobParams getMobParams() {
        return this.mobParams;
    }

    public final ResultPageConfig getResultPageConfig() {
        return this.resultPageConfig;
    }

    public final SugPageConfig getSugPageConfig() {
        return this.sugPageConfig;
    }

    public VisualTextSearchEnterParams(LaunchOption launchOption, SugPageConfig sugPageConfig, ResultPageConfig resultPageConfig, MobParams mobParams) {
        Intrinsics.checkNotNullParameter(launchOption, "launchOption");
        Intrinsics.checkNotNullParameter(sugPageConfig, "sugPageConfig");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.launchOption = launchOption;
        this.sugPageConfig = sugPageConfig;
        this.resultPageConfig = resultPageConfig;
        this.mobParams = mobParams;
    }
}
