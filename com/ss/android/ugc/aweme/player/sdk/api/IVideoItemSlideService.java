package com.ss.android.ugc.aweme.player.sdk.api;

import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;

/* loaded from: classes37.dex */
public interface IVideoItemSlideService {
    public static final IVideoItemSlideService DEF = new IVideoItemSlideService() { // from class: com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService.1
        @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
        public final int getFlingMinDistance(String str, boolean z, int i) {
            return i;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
        public final int getFlingMinVelocity(String str, boolean z, int i) {
            return i;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
        public final float getNextSlideDistance(String str, boolean z, float f) {
            return f;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
        public final float getPreSlideDistance(String str, boolean z, float f) {
            return f;
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService
        public final Long getFlingMaxDuration(String str, boolean z, long j) {
            return Long.valueOf(j);
        }
    };

    Long getFlingMaxDuration(String str, boolean z, long j);

    int getFlingMinDistance(String str, boolean z, int i);

    int getFlingMinVelocity(String str, boolean z, int i);

    float getNextSlideDistance(String str, boolean z, float f);

    float getPreSlideDistance(String str, boolean z, float f);

    /* renamed from: com.ss.android.ugc.aweme.player.sdk.api.IVideoItemSlideService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static IVideoItemSlideService get() {
            IVideoItemSlideService iVideoItemSlideService = (IVideoItemSlideService) InjectedConfigManager.getConfig(IVideoItemSlideService.class);
            if (iVideoItemSlideService == null) {
                return IVideoItemSlideService.DEF;
            }
            return iVideoItemSlideService;
        }
    }
}
