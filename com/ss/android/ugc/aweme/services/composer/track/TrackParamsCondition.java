package com.ss.android.ugc.aweme.services.composer.track;

import java.util.Map;

/* loaded from: classes11.dex */
public interface TrackParamsCondition {
    Map<String, String> getPresetEventTrackParams(TrackingContext trackingContext);

    boolean shouldAppendParams(TrackingContext trackingContext, Map<String, String> map);
}
