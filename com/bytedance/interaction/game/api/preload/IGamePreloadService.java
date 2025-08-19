package com.bytedance.interaction.game.api.preload;

import com.bytedance.interaction.game.api.service.IInteractionService;

/* loaded from: classes6.dex */
public interface IGamePreloadService extends IInteractionService {
    void preloadLoadingView(String str);

    void preloadMeta(String str);

    void preloadSocialGameMetas();

    void preloadTmgRuntime();
}
