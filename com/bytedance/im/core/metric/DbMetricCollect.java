package com.bytedance.im.core.metric;

import com.bytedance.im.core.model.metrics.DbDetailStatics;
import com.bytedance.im.core.model.metrics.DbMetricStatics;
import com.bytedance.im.core.model.metrics.FixedSizeQueue;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* loaded from: classes37.dex */
public final class DbMetricCollect {
    public static final DbMetricCollect LIZ = new DbMetricCollect();
    public static final DbMetricStatics LIZIZ = new DbMetricStatics(0, 0, 0, 0, 0, 0);
    public static final DbDetailStatics LIZJ = new DbDetailStatics(new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT), new FixedSizeQueue(CameraPositionSearchWaitTime.DEFAULT));
}
