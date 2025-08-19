package com.ss.android.ugc.aweme.feed.experiment;

import X.C1670580tSv;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ABKey("feed_colouring_opt_ab")
/* loaded from: classes33.dex */
public final class FeedColouringOptExperiment {

    @Group(isDefault = true, value = "feed_colouring_opt_ab_default")
    public static final FeedColouringOptConfig LIZ = new FeedColouringOptConfig(false, null, null, null, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(276));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(277));

    public static FeedColouringOptConfig LIZ() {
        return (FeedColouringOptConfig) LIZIZ.getValue();
    }

    public static boolean LIZIZ(JSONObject jSONObject, C1670580tSv logData) {
        Intrinsics.checkNotNullParameter(logData, "logData");
        if (LIZ().getOptEnable() && jSONObject != null) {
            ScoreConfig colorDiffScoreConfig = LIZ().getColorDiffScoreConfig();
            if (colorDiffScoreConfig == null) {
                colorDiffScoreConfig = new ScoreConfig(false, 0.0d, false);
            }
            if (colorDiffScoreConfig.getEnable() && !colorDiffScoreConfig.getPreventPlayerReSize()) {
                double dOptDouble = jSONObject.optDouble("color_diff_score", -1.0d);
                if (dOptDouble >= 0.0d && colorDiffScoreConfig.getScoreLimit() > 0.0d && dOptDouble > colorDiffScoreConfig.getScoreLimit()) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("cutting_opt_color_intercept", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("color_diff_score", String.valueOf(dOptDouble)), TuplesKt.to("score_limit", String.valueOf(colorDiffScoreConfig.getScoreLimit())), TuplesKt.to("enter_from", logData.LIZJ), TuplesKt.to("group_id", logData.LIZIZ), TuplesKt.to("author_id", logData.LIZ)), "com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment", "com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment", "colorDiffPrevent", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/feed/experiment/InterceptLogData;Z)Z", "0");
                    return true;
                }
            }
            ScoreConfig frameColorScoreConfig = LIZ().getFrameColorScoreConfig();
            if (frameColorScoreConfig == null) {
                frameColorScoreConfig = new ScoreConfig(false, 0.0d, false);
            }
            if (frameColorScoreConfig.getEnable() && !frameColorScoreConfig.getPreventPlayerReSize()) {
                double dOptDouble2 = jSONObject.optDouble("top_frame_score", -1.0d);
                double dOptDouble3 = jSONObject.optDouble("bottom_frame_score", -1.0d);
                if (dOptDouble2 >= 0.0d && dOptDouble3 >= 0.0d && frameColorScoreConfig.getScoreLimit() > 0.0d && (dOptDouble2 > frameColorScoreConfig.getScoreLimit() || dOptDouble3 > frameColorScoreConfig.getScoreLimit())) {
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("cutting_opt_color_intercept", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("top_frame_score", String.valueOf(dOptDouble2)), TuplesKt.to("bottom_frame_score", String.valueOf(dOptDouble3)), TuplesKt.to("score_limit", String.valueOf(frameColorScoreConfig.getScoreLimit())), TuplesKt.to("enter_from", logData.LIZJ), TuplesKt.to("group_id", logData.LIZIZ), TuplesKt.to("author_id", logData.LIZ)), "com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment", "com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment", "frameColourPrevent", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/feed/experiment/InterceptLogData;Z)Z", "0");
                    return true;
                }
            }
            ScoreConfig blackEdgeScoreConfig = LIZ().getBlackEdgeScoreConfig();
            if (blackEdgeScoreConfig == null) {
                blackEdgeScoreConfig = new ScoreConfig(false, 0.0d, false);
            }
            if (blackEdgeScoreConfig.getEnable()) {
                double dOptDouble4 = jSONObject.optDouble("black_score", -1.0d);
                if (dOptDouble4 >= 0.0d && blackEdgeScoreConfig.getScoreLimit() > 0.0d) {
                    blackEdgeScoreConfig.getPreventPlayerReSize();
                    if (dOptDouble4 >= blackEdgeScoreConfig.getScoreLimit()) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("cutting_opt_color_intercept", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("black_score", String.valueOf(dOptDouble4)), TuplesKt.to("score_limit", String.valueOf(blackEdgeScoreConfig.getScoreLimit())), TuplesKt.to("enter_from", logData.LIZJ), TuplesKt.to("group_id", logData.LIZIZ), TuplesKt.to("author_id", logData.LIZ)), "com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment", "com.ss.android.ugc.aweme.feed.experiment.FeedColouringOptExperiment", "blackEdgePrevent", "(Lorg/json/JSONObject;Lcom/ss/android/ugc/aweme/feed/experiment/InterceptLogData;Z)Z", "0");
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
