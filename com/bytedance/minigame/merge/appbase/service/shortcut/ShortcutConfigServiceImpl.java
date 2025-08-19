package com.bytedance.minigame.merge.appbase.service.shortcut;

import com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService;

/* loaded from: classes4.dex */
public final class ShortcutConfigServiceImpl implements ShortcutConfigService {
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService
    public String getAuthority() {
        return "https://aweme.snssdk.com/draft/douyin_agreement/4b946eba-cd9a-4717-bdab-47d6e85b18b0.html";
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.shortcut.ShortcutConfigService
    public String getPrivacy() {
        return "https://aweme.snssdk.com/draft/douyin_agreement/privacy.html";
    }
}
