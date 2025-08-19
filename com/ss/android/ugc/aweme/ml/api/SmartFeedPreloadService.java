package com.ss.android.ugc.aweme.ml.api;

import X.C1665880tLL;
import X.C1671170tTs;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.ab.PreloadStrategyV2Config;
import com.ss.android.ugc.aweme.ml.common.MLConstants;
import com.ss.android.ugc.aweme.video.preload.model.PreloadStrategyConfig;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes36.dex */
public abstract class SmartFeedPreloadService implements ISmartFeedPreloadService {
    public static final C1665880tLL Companion = new Object() { // from class: X.0tLL
    };
    public static final boolean debug = MLConstants.debug;

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public abstract /* synthetic */ void addResultListener(ISmartFeedPreloadResultListener iSmartFeedPreloadResultListener);

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public abstract /* synthetic */ void checkAndInit();

    public abstract /* synthetic */ boolean enable();

    public abstract /* synthetic */ void ensureEvaluatorAvailable();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public abstract /* synthetic */ PreloadStrategyConfig getCurrentSmartPreloadStrategyConfig();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public abstract /* synthetic */ String getPredictLabelResult();

    public abstract /* synthetic */ float getPredictProbabilityResult();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public abstract /* synthetic */ List<PreloadStrategyConfig> getSmartPreloadStrategyExperimentValue();

    @Override // com.ss.android.ugc.aweme.ml.api.ISmartFeedPreloadService
    public abstract /* synthetic */ String getSmartPreloadStrategyV2ExperimentJsonString();

    public abstract /* synthetic */ PreloadStrategyV2Config getSmartPreloadStrategyV2ExperimentValue();

    public abstract /* synthetic */ void removeResultListener(ISmartFeedPreloadResultListener iSmartFeedPreloadResultListener);

    public abstract /* synthetic */ void startSmartPreloadV2Judge(Aweme aweme, String str);

    public static final boolean getDebug() {
        Companion.getClass();
        return debug;
    }

    @JvmStatic
    public static final ISmartFeedPreloadService instance() {
        Companion.getClass();
        return C1671170tTs.LIZ;
    }
}
