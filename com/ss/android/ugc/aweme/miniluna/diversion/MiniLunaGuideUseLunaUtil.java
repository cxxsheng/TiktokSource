package com.ss.android.ugc.aweme.miniluna.diversion;

import X.C2193121Alf;
import X.C2196381Aqv;
import android.content.Context;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.luna.BaseLunaLaunchLogParams;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MiniLunaGuideUseLunaUtil {
    public static final MiniLunaGuideUseLunaUtil LIZ = new MiniLunaGuideUseLunaUtil();

    public static void LIZJ(Context context, MiniLunaCommonParams miniLunaCommonParams, C2193121Alf c2193121Alf, Function0 onConfirm) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
        MiniLunaDiversionComplianceInfoDialog miniLunaDiversionComplianceInfoDialog = new MiniLunaDiversionComplianceInfoDialog(context, miniLunaCommonParams, c2193121Alf);
        miniLunaDiversionComplianceInfoDialog.setOnConfirm(onConfirm);
        miniLunaDiversionComplianceInfoDialog.setOnCancel(AFLambdaS337S0000000_39.get$arr$(654));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(miniLunaDiversionComplianceInfoDialog, new DialogInterface.OnDismissListener() { // from class: X.1Arn
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(miniLunaDiversionComplianceInfoDialog);
    }

    public static void LIZIZ(MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil, GuideUseLunaScene scene, BaseLunaLaunchLogParams launchLogParams, boolean z, int i) {
        boolean z2 = z;
        if ((i & 8) != 0) {
            z2 = false;
        }
        miniLunaGuideUseLunaUtil.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        HashMap<String, String> map = new HashMap<>();
        map.put("diversion_sub_scene", "mini_luna");
        GuideUseLunaUtils.LIZ.LJIIJ(scene, launchLogParams, map, z2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction r58, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene r59, com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene r60, android.content.Context r61, com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r62, com.ss.android.ugc.aweme.player.player.PageContext r63, kotlin.jvm.functions.Function1 r64, boolean r65, boolean r66, com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle r67, kotlin.jvm.functions.Function0 r68) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniluna.diversion.MiniLunaGuideUseLunaUtil.LIZLLL(com.ss.android.ugc.aweme.dsp.common.utils.DiversionFromAction, com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene, com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene, android.content.Context, com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable, com.ss.android.ugc.aweme.player.player.PageContext, kotlin.jvm.functions.Function1, boolean, boolean, com.ss.android.ugc.aweme.dsp.luna.MainTitleTagStyle, kotlin.jvm.functions.Function0):void");
    }

    public static void LIZ(MiniLunaGuideUseLunaUtil miniLunaGuideUseLunaUtil, String trackId, List list, GuideUseLunaScene scene, C2196381Aqv launchLogParams, HashMap map, boolean z, String str, String str2, String str3, HashMap map2, int i) {
        HashMap map3 = map2;
        String str4 = str2;
        String str5 = str;
        boolean z2 = z;
        String str6 = str3;
        HashMap map4 = map;
        if ((i & 64) != 0) {
            map4 = null;
        }
        if ((i & 128) != 0) {
            z2 = false;
        }
        if ((i & 512) != 0) {
            str5 = null;
        }
        if ((i & 1024) != 0) {
            str4 = null;
        }
        if ((i & 2048) != 0) {
            str6 = null;
        }
        if ((i & 4096) != 0) {
            map3 = null;
        }
        miniLunaGuideUseLunaUtil.getClass();
        Intrinsics.checkNotNullParameter(trackId, "trackId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(launchLogParams, "launchLogParams");
        GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
        if (map4 == null) {
            map4 = new HashMap();
        }
        map4.put("diversion_sub_scene", "mini_luna");
        guideUseLunaUtils.LJFF(scene, launchLogParams, null, null, trackId, str5, str4, str6, map4, map3, list, null, z2);
    }
}
