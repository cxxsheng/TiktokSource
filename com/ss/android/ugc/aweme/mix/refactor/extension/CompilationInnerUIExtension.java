package com.ss.android.ugc.aweme.mix.refactor.extension;

import X.C3117012q;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.mix.model.MixVideoParam;
import com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationBottomModule;
import com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationImmersionTopModule;
import com.ss.android.ugc.aweme.mix.refactor.param.CompilationPageParam;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CompilationInnerUIExtension extends DetailFeedUIExtension<CompilationPageParam> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        String str;
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        Boolean bool = Boolean.FALSE;
        detailUIConfig.LIZ = bool;
        MixVideoParam mixParam = ((CompilationPageParam) getFeedParam()).getMixParam();
        if (mixParam != null) {
            str = mixParam.compilationPageType;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "compilation_immersion_page")) {
            if (C3117012q.LIZ) {
                detailUIConfig.LJIILL = Integer.valueOf(R.drawable.__res_0x7f083021);
            } else {
                detailUIConfig.LJI = bool;
                return detailUIConfig;
            }
        }
        return detailUIConfig;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule topUIModule(int i) {
        return new CompilationImmersionTopModule(i, getDetailFeedContext());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, com.ss.android.ugc.aweme.mix.refactor.inner.module.CompilationBottomModule] */
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public QUIModule bottomUIModule(int i) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new CompilationBottomModule(i, getDetailFeedContext());
        }
        return (QUIModule) callScope.getCallResult().value;
    }
}
