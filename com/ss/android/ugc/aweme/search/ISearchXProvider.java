package com.ss.android.ugc.aweme.search;

import X.AbstractC1559250qZM;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.lynx.tasm.behavior.Behavior;
import java.util.List;

/* loaded from: classes20.dex */
public interface ISearchXProvider {
    List<AbstractC1559250qZM> getBehaviorWrappers(ContextProviderFactory contextProviderFactory);

    List<Behavior> getBehaviors(ContextProviderFactory contextProviderFactory);
}
