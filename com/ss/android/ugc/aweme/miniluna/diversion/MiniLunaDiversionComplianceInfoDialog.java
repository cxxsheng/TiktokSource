package com.ss.android.ugc.aweme.miniluna.diversion;

import X.C0WFW;
import X.C1254720ieB;
import X.C12P2;
import X.C12PT;
import X.C12X8;
import X.C12XE;
import X.C2193121Alf;
import X.C2199171AvQ;
import X.DialogInterfaceOnDismissListenerC826280WMt;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.ADListenerS437S0200000_39;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaCommonParams;
import com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import com.ss.android.ugc.aweme.dsp.luna.LunaApkInfo;
import com.ss.android.ugc.aweme.dsp.luna.LunaComplianceView;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class MiniLunaDiversionComplianceInfoDialog extends AbstractDialog {
    public String clickType;
    public final MiniLunaCommonParams commonParams;
    public final C2193121Alf diversionParams;
    public LunaComplianceView mComplianceView;
    public Function0<Unit> onCancel;
    public Function0<Unit> onConfirm;

    @Override // com.bytedance.dux.dialog.base.AbstractDialog
    public int getLayout() {
        return R.layout.__res_0x7f0d242c;
    }

    public final Function0<Unit> getOnCancel() {
        return this.onCancel;
    }

    public final Function0<Unit> getOnConfirm() {
        return this.onConfirm;
    }

    public final void setOnCancel(Function0<Unit> function0) {
        this.onCancel = function0;
    }

    public final void setOnConfirm(Function0<Unit> function0) {
        this.onConfirm = function0;
    }

    @Override // com.bytedance.dux.dialog.base.AbstractDialog, android.app.Dialog
    public void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionComplianceInfoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(this, new ADListenerS437S0200000_39(this, onDismissListener, 2));
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Lifecycle lifecycle;
        super.onCreate(bundle);
        LunaComplianceView lunaComplianceView = (LunaComplianceView) findViewById(R.id.f29);
        this.mComplianceView = lunaComplianceView;
        if (lunaComplianceView != null) {
            GuideUseLunaScene guideUseLunaScene = GuideUseLunaScene.MINI_LUNA_PLAYER_DIVERSION_BOTTOM_BAR;
            C12X8 zlinkParams = C12XE.LIZLLL(C2199171AvQ.LIZ(guideUseLunaScene));
            String channelName = C2199171AvQ.LIZ(guideUseLunaScene).getChannelName();
            AFLambdaS397S0000000_39 onInfoArrived = AFLambdaS397S0000000_39.get$arr$(224);
            Intrinsics.checkNotNullParameter(zlinkParams, "zlinkParams");
            Intrinsics.checkNotNullParameter(onInfoArrived, "onInfoArrived");
            LifecycleOwner lifecycleOwner = lunaComplianceView.getLifecycleOwner();
            if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.addObserver(new C12PT());
            }
            String str = C12P2.LIZ;
            if (C12P2.LIZLLL() != null) {
                LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                LunaApkInfo lunaApkInfo = LunaDownloadUtils.LJIIIZ;
                if (lunaApkInfo == null) {
                    lunaApkInfo = new LunaApkInfo(null, null, null, null, null, NitaOptAB.OPEN_ALL);
                }
                lunaComplianceView.LJ(lunaApkInfo);
                Function2<? super LunaApkInfo, ? super LunaApkInfo, Unit> function2 = lunaComplianceView.f9591m;
                if (function2 != null) {
                    function2.invoke(lunaApkInfo, lunaComplianceView.l);
                }
            } else {
                lunaComplianceView.LJFF(zlinkParams, channelName, onInfoArrived);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._10l_res_0x7f0ab5f0), new ACListenerS50S0100000_13(this, 217));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id._1ue_res_0x7f0ab4f9), new ACListenerS40S0100000_2(this, 3156));
        MiniLunaCommonParams miniLunaCommonParams = this.commonParams;
        C2193121Alf c2193121Alf = this.diversionParams;
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        if (miniLunaCommonParams != null) {
            MiniLunaLoggerUtil.LIZ(eventMapBuilder, miniLunaCommonParams);
        }
        if (c2193121Alf != null) {
            MiniLunaLoggerUtil.LIZLLL(eventMapBuilder, c2193121Alf);
        }
        eventMapBuilder.appendParam((HashMap<? extends String, ? extends String>) null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compliance_info_dialog_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaLoggerUtil", "logComplianceInfoDialogShowEvent", "(Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaCommonParams;Lcom/ss/android/ugc/aweme/dsp/common/utils/MiniLunaDiversionParams;Ljava/util/HashMap;)V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionComplianceInfoDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(AbstractDialog abstractDialog, DialogInterface.OnDismissListener onDismissListener) {
        if (onDismissListener != null && C1254720ieB.LIZIZ) {
            onDismissListener = new DialogInterfaceOnDismissListenerC826280WMt(onDismissListener);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionComplianceInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(abstractDialog, onDismissListener);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionComplianceInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(AbstractDialog abstractDialog, DialogInterface.OnDismissListener onDismissListener) {
        try {
            if (!(onDismissListener instanceof C0WFW)) {
                onDismissListener = new C0WFW(onDismissListener);
            }
            super.setOnDismissListener(onDismissListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min4.div.MiniLunaDiversionComplianceInfoDialog", "INVOKESPECIAL_com_ss_android_ugc_aweme_miniluna_diversion_MiniLunaDiversionComplianceInfoDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener", "java/lang/Exception", ProfileManager.VERSION);
            e.printStackTrace();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniLunaDiversionComplianceInfoDialog(Context context, MiniLunaCommonParams miniLunaCommonParams, C2193121Alf c2193121Alf) {
        super(context, false, false);
        Intrinsics.checkNotNullParameter(context, "context");
        this.commonParams = miniLunaCommonParams;
        this.diversionParams = c2193121Alf;
        this.clickType = "blank";
    }
}
