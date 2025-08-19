package com.ss.android.ugc.aweme.feed.pick;

import X.C816140VtB;
import com.ss.android.ugc.aweme.feed.quick.common.FeedRootModuleConfig;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public abstract class BaseFeedRootSubModule extends QUIModule {
    public final FeedRootModuleConfig a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFeedRootSubModule(FeedRootModuleConfig config) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        Lazy lazy = FeedFixModuleShowOpt.LIZ;
        if (((Boolean) FeedFixModuleShowOpt.LIZJ.getValue()).booleanValue()) {
            return true;
        }
        return super.handleVisibility(i);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (((Boolean) FeedFixModuleShowOpt.LIZIZ.getValue()).booleanValue()) {
            return C816140VtB.LIZIZ(qModel, this.a);
        }
        return super.visibility(qModel);
    }
}
