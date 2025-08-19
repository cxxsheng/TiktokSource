package com.ss.android.ugc.awemepushapi;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.MonsterSingleTon;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class DefaultHubbleIHubblePushGuideServiceImpl implements IHubblePushGuideService {
    public static DefaultHubbleIHubblePushGuideServiceImpl LIZLLL() {
        return new DefaultHubbleIHubblePushGuideServiceImpl();
    }

    @Override // com.ss.android.ugc.awemepushapi.IHubblePushGuideService
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.awemepushapi.IHubblePushGuideService
    public final void LIZIZ(Context context, LifecycleOwner owner, String triggerType, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }

    public static IHubblePushGuideService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHubblePushGuideService.class, false);
        if (serviceFromMap != null) {
            return (IHubblePushGuideService) serviceFromMap;
        }
        return new DefaultHubbleIHubblePushGuideServiceImpl();
    }
}
