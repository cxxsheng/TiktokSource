package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC768402sZ;
import com.im.platform.PlatformAbility;

/* loaded from: classes38.dex */
public final class ItemPushChatAndVoipRegistry extends AbstractC768402sZ {
    public static volatile ItemPushChatAndVoipRegistry LJI;
    public final String LIZIZ = "item_push_chat_and_voip";
    public final String LIZJ = "im_chat_and_voip";
    public final String LIZLLL = "私信通知";
    public final String LJ = "消息通知";
    public final String LJFF = "aweme://im_push_setting_manager";

    public static ItemPushChatAndVoipRegistry LJI() {
        if (LJI == null) {
            synchronized (ItemPushChatAndVoipRegistry.class) {
                if (LJI == null) {
                    LJI = new ItemPushChatAndVoipRegistry();
                }
            }
        }
        return LJI;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LJFF() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (PlatformAbility.LIZIZ.getSettings().LJIILJJIL()) {
            return true;
        }
        return false;
    }
}
