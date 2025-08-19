package com.ss.android.ugc.aweme.story.app;

import android.app.Application;
import android.content.Intent;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.ServiceProvider;
import com.ss.android.ugc.aweme.story.api.IStoryRingService;
import com.ss.android.ugc.aweme.story.api.IStoryService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class StoryInit {
    public final void init(Application application) {
        Lazy<StoryPro> lazy = StoryPro.LIZ;
        StoryPro value = StoryPro.LIZ.getValue();
        Intrinsics.checkNotNull(application);
        value.getClass();
        Intrinsics.checkNotNullParameter(application, "application");
        ServiceManager.get().bind(IStoryService.class, new ServiceProvider() { // from class: X.0iFE
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new IStoryService() { // from class: X.0iFI
                    @Override // com.ss.android.ugc.aweme.story.api.IStoryService
                    public final Intent LIZ() {
                        return new Intent();
                    }

                    @Override // com.ss.android.ugc.aweme.story.api.IStoryService
                    public final void onLogout() {
                        C20530015Ex.LIZ.LJIIIIZZ();
                        C20530015Ex.LIZIZ.LJIIIIZZ();
                    }
                };
            }
        }).asSingleton();
        ServiceManager.get().bind(IStoryRingService.class, new ServiceProvider() { // from class: X.0iFF
            @Override // com.ss.android.ugc.aweme.framework.services.ServiceProvider
            public final Object get() {
                return new IStoryRingService() { // from class: X.0iFG
                };
            }
        }).asSingleton();
    }
}
