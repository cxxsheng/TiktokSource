package com.bytedance.interaction.game.api.settings;

import com.bytedance.interaction.game.api.service.IInteractionService;

/* loaded from: classes4.dex */
public interface IInteractiveSettingsService extends IInteractionService {
    <T> T getSettings(Class<T> cls);
}
