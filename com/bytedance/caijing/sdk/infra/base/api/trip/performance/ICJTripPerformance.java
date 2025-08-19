package com.bytedance.caijing.sdk.infra.base.api.trip.performance;

import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.container.IRelease;
import com.bytedance.caijing.sdk.infra.base.api.container.dependency.ICJContextProvider;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes26.dex */
public interface ICJTripPerformance extends ICJService, IRelease {
    MutableSharedFlow<ICJContextProvider> getAmapPreRenderFlow();

    void prefetchTrip(Context context, TripPrefetchModel tripPrefetchModel);
}
