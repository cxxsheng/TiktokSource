package com.ss.android.ugc.aweme.setting.services;

import X.C1BJV;
import X.C855730Xaq;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.api.IC2PreviewSettingService;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingSwitchExp;
import com.ss.android.ugc.aweme.setting.ui.ShowC2HomePageClickEntrySettingDialog;
import com.ss.android.ugc.aweme.setting.ui.ShowC2PreviewEntrySettingDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class C2PreviewSettingImpl implements IC2PreviewSettingService {
    public static volatile C2PreviewSettingImpl LIZ;

    public static C2PreviewSettingImpl LJFF() {
        if (LIZ == null) {
            synchronized (C2PreviewSettingImpl.class) {
                if (LIZ == null) {
                    LIZ = new C2PreviewSettingImpl();
                }
            }
        }
        return LIZ;
    }

    public static IC2PreviewSettingService LJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IC2PreviewSettingService.class, false);
        if (serviceFromMap != null) {
            return (IC2PreviewSettingService) serviceFromMap;
        }
        return LJFF();
    }

    @Override // com.ss.android.ugc.aweme.api.IC2PreviewSettingService
    public final boolean LIZJ() {
        if (C855730Xaq.LIZJ.LIZ(!C2PreviewEntrySettingSwitchExp.LIZ() ? 1 : 0, "show_c2_preview_entry") == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IC2PreviewSettingService
    public final boolean LIZ() {
        if (C2HomePageLongPressExp.LIZJ()) {
            if (Intrinsics.areEqual(getSetting(), "preview_mode") || Intrinsics.areEqual(getSetting(), "direct_switch_c2")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IC2PreviewSettingService
    public final boolean isOpen() {
        if (C2HomePageLongPressExp.LIZIZ()) {
            return Intrinsics.areEqual(getSetting(), "preview_mode");
        }
        if (C855730Xaq.LIZJ.LIZ(!C2PreviewEntrySettingSwitchExp.LIZ() ? 1 : 0, "show_c2_preview_entry") == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.api.IC2PreviewSettingService
    public final String getSetting() {
        String strLIZLLL;
        int i;
        int iLJIIIIZZ;
        if (!C2HomePageLongPressExp.LIZJ()) {
            return "";
        }
        if (!LJ().LIZJ()) {
            strLIZLLL = "refresh";
        } else {
            strLIZLLL = C2HomePageLongPressExp.LIZLLL().LIZLLL();
            if (strLIZLLL == null || !C2HomePageLongPressExp.LIZ.contains(strLIZLLL)) {
                if (C2HomePageLongPressExp.LIZ()) {
                    strLIZLLL = "direct_switch_c2";
                } else {
                    strLIZLLL = "preview_mode";
                }
            }
        }
        C1BJV.LIZ.getClass();
        Keva keva = C1BJV.LIZJ;
        boolean z = false;
        if (keva != null) {
            i = keva.getInt("version", 0);
        } else {
            i = 0;
        }
        if (C2HomePageLongPressExp.LIZJ()) {
            iLJIIIIZZ = C2HomePageLongPressExp.LIZLLL().LJIIIIZZ();
        } else {
            iLJIIIIZZ = 0;
        }
        if (iLJIIIIZZ > i) {
            if (keva != null) {
                keva.storeInt("version", iLJIIIIZZ);
            }
            z = true;
        }
        if (z) {
            C855730Xaq.LIZJ.LIZ.erase("show_c2_longpress_entry");
            return strLIZLLL;
        }
        String strLIZIZ = C855730Xaq.LIZJ.LIZIZ("show_c2_longpress_entry", strLIZLLL);
        Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getGeneralSettingStatus(...)");
        return strLIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.api.IC2PreviewSettingService
    public final ShowC2PreviewEntrySettingDialog LIZLLL(Context context, boolean z, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        ShowC2PreviewEntrySettingDialog showC2PreviewEntrySettingDialog = new ShowC2PreviewEntrySettingDialog(context, z, function1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(showC2PreviewEntrySettingDialog);
        return showC2PreviewEntrySettingDialog;
    }

    @Override // com.ss.android.ugc.aweme.api.IC2PreviewSettingService
    public final ShowC2HomePageClickEntrySettingDialog LIZIZ(Context context, boolean z, boolean z2, String enterMethod, Function2 function2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!C2HomePageLongPressExp.LIZIZ()) {
            return null;
        }
        ShowC2HomePageClickEntrySettingDialog showC2HomePageClickEntrySettingDialog = new ShowC2HomePageClickEntrySettingDialog(context, z, z2, enterMethod, function2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(showC2HomePageClickEntrySettingDialog);
        return showC2HomePageClickEntrySettingDialog;
    }
}
