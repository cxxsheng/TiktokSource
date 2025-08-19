package com.ss.android.ugc.aweme.setting.search.registry.notification;

import X.AbstractC777402u1;
import X.C03BS;
import X.C19362310iI;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ab.MateApplyNoticeSwitchTextSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ItemPushMateApplyRegistry extends AbstractC777402u1 {
    public static volatile ItemPushMateApplyRegistry LIZLLL;
    public final String LIZIZ;
    public final String LIZJ;

    public static ItemPushMateApplyRegistry LJI() {
        if (LIZLLL == null) {
            synchronized (ItemPushMateApplyRegistry.class) {
                if (LIZLLL == null) {
                    LIZLLL = new ItemPushMateApplyRegistry();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZJ;
    }

    @Override // X.AbstractC768402sZ, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "mate_apply_notice_switch_exp", 31744, false) && C19362310iI.LIZIZ.LJIIIIZZ()) {
            return true;
        }
        return false;
    }

    public ItemPushMateApplyRegistry() {
        String title = (String) MateApplyNoticeSwitchTextSettings.LIZ.getValue();
        title = title.length() == 0 ? C03BS.LIZ(R.string.__res_0x7f117275) : title;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZIZ = "mate_apply_push";
        this.LIZJ = title;
    }
}
