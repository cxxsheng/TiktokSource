package com.ss.android.ugc.aweme.setting.services;

import X.C855730Xaq;
import Y.AObjectS310S0100000_19;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.IDppPauseSettingService;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseDefaultSetting;
import com.ss.android.ugc.aweme.setting.ui.SettingDppPauseDialog;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DppPauseSettingImpl implements IDppPauseSettingService {
    public static volatile DppPauseSettingImpl LIZ;

    public static DppPauseSettingImpl LIZJ() {
        if (LIZ == null) {
            synchronized (DppPauseSettingImpl.class) {
                if (LIZ == null) {
                    LIZ = new DppPauseSettingImpl();
                }
            }
        }
        return LIZ;
    }

    public static IDppPauseSettingService LIZIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDppPauseSettingService.class, false);
        if (serviceFromMap != null) {
            return (IDppPauseSettingService) serviceFromMap;
        }
        return LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IDppPauseSettingService
    public final boolean isOpen() {
        C855730Xaq c855730Xaq = C855730Xaq.LIZJ;
        Lazy lazy = DetailPagePauseDefaultSetting.LIZ;
        if (c855730Xaq.LIZ(((Number) DetailPagePauseDefaultSetting.LIZ.getValue()).intValue(), "show_dpp_pause_entry") == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IDppPauseSettingService
    public final SettingDppPauseDialog LIZ(Context context, AObjectS310S0100000_19 aObjectS310S0100000_19) {
        Intrinsics.checkNotNullParameter(context, "context");
        SettingDppPauseDialog settingDppPauseDialog = new SettingDppPauseDialog(context, aObjectS310S0100000_19);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(settingDppPauseDialog);
        return settingDppPauseDialog;
    }
}
