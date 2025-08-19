package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AnonymousClass0354;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMExternalMessageSplitService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemFamiliarUnreadDotNoticeRegistry extends AnonymousClass0354 {
    public static volatile ItemFamiliarUnreadDotNoticeRegistry LJ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ItemFamiliarUnreadDotNoticeRegistry LJI() {
        if (LJ == null) {
            synchronized (ItemFamiliarUnreadDotNoticeRegistry.class) {
                if (LJ == null) {
                    LJ = new ItemFamiliarUnreadDotNoticeRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public ItemFamiliarUnreadDotNoticeRegistry() {
        int i;
        if (IMExternalMessageSplitService.createIIMMessageSplitServicebyMonsterPlugin(false).isImPageSplitToFamiliar()) {
            i = R.string.__res_0x7f117c78;
        } else {
            i = R.string.__res_0x7f117cc0;
        }
        String title = C03BS.LIZ(i);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "item_familiar_unread_dot_notice";
        this.LIZJ = "familiar_tab_yellow_point";
        this.LIZLLL = title;
    }
}
