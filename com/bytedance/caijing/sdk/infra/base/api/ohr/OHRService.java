package com.bytedance.caijing.sdk.infra.base.api.ohr;

import android.view.MotionEvent;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;

/* loaded from: classes35.dex */
public interface OHRService extends ICJService {
    void feedMotionEvent(MotionEvent motionEvent);

    long getSmartOHRExperimentMinInterval();
}
