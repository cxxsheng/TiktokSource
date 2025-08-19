package com.ss.android.ugc.aweme.services;

import X.InterfaceC21599219Yd;
import android.view.ViewGroup;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.ui.FeedAnchorLayout;
import com.ss.android.ugc.aweme.newfollow.IFollowFeedMainService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FollowFeedMainServiceImpl implements IFollowFeedMainService {
    public static volatile FollowFeedMainServiceImpl singletonServiceImplInstanceOfSPI;

    public static FollowFeedMainServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (FollowFeedMainServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new FollowFeedMainServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public static IFollowFeedMainService createIFollowFeedMainServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowFeedMainService.class, z);
        if (serviceFromMap != null) {
            return (IFollowFeedMainService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public InterfaceC21599219Yd getFollowFeedNewAnchorView(final ViewGroup tagContainer) {
        Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
        return new InterfaceC21599219Yd(tagContainer) { // from class: X.19Yc
            public final ViewGroup LIZ;

            {
                Intrinsics.checkNotNullParameter(tagContainer, "tagContainer");
                this.LIZ = tagContainer;
                new FeedAnchorLayout(tagContainer.getContext(), null);
            }
        };
    }
}
