package com.ss.android.ugc.aweme.fund.transfer;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1AX6;
import X.C1AX9;
import X.C1AXP;
import X.C568800MCl;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayKotlinExtensionsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferDetailStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferOpenPanel;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferReceiveNotifyPanel;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class TransferReceiveActivity extends BaseImSlideActivity {
    public static Message g;
    public Map<Integer, View> d = new LinkedHashMap();
    public BaseTransferReceivePanel e;
    public TransferReceiveParams f;

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "im_transfer_receive";
    }

    public final void closePanel() {
        finish();
        overridePendingTransition(0, R.anim.__res_0x7f0101b8);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        BaseTransferReceivePanel baseTransferReceivePanel = this.e;
        if (baseTransferReceivePanel != null) {
            baseTransferReceivePanel.LIZIZ();
        }
        TransferPaymentUtils.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        int transferStatus;
        TransferReceiveParams transferReceiveParams = this.f;
        if (transferReceiveParams != null) {
            TransferDetailResponse detailResponse = transferReceiveParams.getDetailResponse();
            if (detailResponse != null) {
                transferStatus = detailResponse.getTransferStatus();
            } else {
                transferStatus = -1;
            }
            C1AXP.LJII(transferStatus, "back", transferReceiveParams);
        }
        closePanel();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.TransferReceiveActivity", "com_ss_android_ugc_aweme_fund_transfer_TransferReceiveActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fun.tra.TransferReceiveActivity", "com_ss_android_ugc_aweme_fund_transfer_TransferReceiveActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewFindViewById = this.d.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.d.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TransferReceiveParams transferReceiveParams;
        PanelType panelType;
        BaseTransferReceivePanel transferReceiveNotifyPanel;
        String name = TransferReceiveActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        if (IMProxy.get().getMessageService().LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 3);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, 1);
        }
        super.onCreate(bundle);
        Serializable serializableExtra = getIntent().getSerializableExtra("params");
        String entrance = null;
        if (serializableExtra instanceof TransferReceiveParams) {
            transferReceiveParams = (TransferReceiveParams) serializableExtra;
        } else {
            transferReceiveParams = null;
        }
        this.f = transferReceiveParams;
        if (transferReceiveParams != null) {
            transferReceiveParams.setChatMessage(g);
        }
        g = null;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d166f);
        TransferReceiveParams transferReceiveParams2 = this.f;
        if (transferReceiveParams2 != null && transferReceiveParams2.isValid()) {
            TransferDetailResponse detailResponse = transferReceiveParams2.getDetailResponse();
            if (detailResponse == null) {
                IMLog.e("TransferReceiveActivity", "detailResponse is null");
                panelType = PanelType.UNINITIALIZED;
            } else if (transferReceiveParams2.isGroupChat()) {
                if (C568800MCl.LJII(String.valueOf(detailResponse.getCreateUid())) && detailResponse.getTransferStatus() == TransferDetailStatus.STATUS_NEW.getValue()) {
                    panelType = PanelType.SENDER_UNRECEIVE;
                } else if (C568800MCl.LJII(String.valueOf(detailResponse.getTargetUid())) && detailResponse.getTransferStatus() == TransferDetailStatus.STATUS_NEW.getValue()) {
                    panelType = PanelType.RECEIVER_UNRECEIVE;
                } else if (!C568800MCl.LJII(String.valueOf(detailResponse.getTargetUid())) && !C568800MCl.LJII(String.valueOf(detailResponse.getCreateUid()))) {
                    panelType = PanelType.GROUP_THIRDPARTY;
                } else if (detailResponse.isNotUnReceiveState()) {
                    panelType = PanelType.DETAIL;
                } else {
                    panelType = PanelType.UNINITIALIZED;
                }
            } else {
                int transferStatus = detailResponse.getTransferStatus();
                if (transferStatus == TransferDetailStatus.STATUS_NEW.getValue()) {
                    if (C568800MCl.LJII(String.valueOf(detailResponse.getCreateUid()))) {
                        panelType = PanelType.SENDER_UNRECEIVE;
                    } else {
                        panelType = PanelType.RECEIVER_UNRECEIVE;
                    }
                } else if (transferStatus != TransferDetailStatus.STATUS_SUCCESS.getValue() && transferStatus != TransferDetailStatus.STATUS_REFUSED.getValue() && transferStatus != TransferDetailStatus.STATUS_OVERDUE.getValue()) {
                    panelType = PanelType.UNINITIALIZED;
                } else {
                    panelType = PanelType.DETAIL;
                }
            }
        } else {
            IMLog.e("TransferReceiveActivity", "parsePanelType params null");
            panelType = PanelType.UNINITIALIZED;
        }
        if (this.f != null && panelType != PanelType.UNINITIALIZED) {
            int i = C1AX6.LIZ[panelType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            finish();
                            transferReceiveNotifyPanel = null;
                        } else {
                            final ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id.ezg);
                            transferReceiveNotifyPanel = new BaseTransferReceivePanel(this, viewGroup) { // from class: X.1AXA
                                public final TransferReceiveActivity LJJIIJ;
                                public final ViewGroup LJJIIJZLJL;
                                public final DuxTextView LJJIIZ;

                                @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
                                public final int LJII() {
                                    return R.layout.__res_0x7f0d1b66;
                                }

                                @Override // com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel
                                public final void LJIILIIL(TransferReceiveParams params) throws Resources.NotFoundException {
                                    Integer numValueOf;
                                    int i2;
                                    Long lValueOf;
                                    Long lValueOf2;
                                    Long lValueOf3;
                                    int transferStatus2;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    super.LJIILIIL(params);
                                    LJIIJJI().setVisibility(8);
                                    ((View) this.LJIIJJI.getValue()).setVisibility(8);
                                    this.LJJIIZ.setVisibility(8);
                                    TransferDetailResponse transferDetailResponse = this.LJJIFFI;
                                    if (transferDetailResponse != null) {
                                        numValueOf = Integer.valueOf(transferDetailResponse.getTransferStatus());
                                    } else {
                                        numValueOf = null;
                                    }
                                    int value = TransferDetailStatus.STATUS_NEW.getValue();
                                    String strLIZJ = "";
                                    if (numValueOf != null && numValueOf.intValue() == value) {
                                        String strLJIIIZ = LJIIIZ(C23435090c.LIZJ(R.string.__res_0x7f1147d3));
                                        String strLJIIJ = LJIIJ(C23435090c.LIZJ(R.string.__res_0x7f1147d3));
                                        DuxTextView duxTextViewLJIIIIZZ = LJIIIIZZ();
                                        duxTextViewLJIIIIZZ.setSingleLine(false);
                                        duxTextViewLJIIIIZZ.setMaxLines(2);
                                        duxTextViewLJIIIIZZ.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                                        duxTextViewLJIIIIZZ.setText(C23435090c.LIZLLL(R.string.__res_0x7f114c29, strLJIIIZ, strLJIIJ));
                                        duxTextViewLJIIIIZZ.setGravity(17);
                                        ((View) this.LJIIIZ.getValue()).setVisibility(8);
                                        i2 = R.drawable.__res_0x7f08288d;
                                    } else {
                                        int value2 = TransferDetailStatus.STATUS_SUCCESS.getValue();
                                        if (numValueOf != null && numValueOf.intValue() == value2) {
                                            strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c30);
                                            TransferDetailResponse transferDetailResponse2 = this.LJJIFFI;
                                            if (transferDetailResponse2 != null) {
                                                lValueOf3 = Long.valueOf(transferDetailResponse2.getSucceedTime());
                                            } else {
                                                lValueOf3 = null;
                                            }
                                            LJIILJJIL(R.string.__res_0x7f114736, lValueOf3);
                                            i2 = R.drawable.__res_0x7f08288c;
                                        } else {
                                            int value3 = TransferDetailStatus.STATUS_REFUSED.getValue();
                                            if (numValueOf != null && numValueOf.intValue() == value3) {
                                                strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c31);
                                                TransferDetailResponse transferDetailResponse3 = this.LJJIFFI;
                                                if (transferDetailResponse3 != null) {
                                                    lValueOf2 = Long.valueOf(transferDetailResponse3.getRefuseTime());
                                                } else {
                                                    lValueOf2 = null;
                                                }
                                                LJIILJJIL(R.string.__res_0x7f11486a, lValueOf2);
                                                i2 = R.drawable.__res_0x7f08288b;
                                            } else {
                                                int value4 = TransferDetailStatus.STATUS_OVERDUE.getValue();
                                                if (numValueOf != null && numValueOf.intValue() == value4) {
                                                    strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c0f);
                                                    TransferDetailResponse transferDetailResponse4 = this.LJJIFFI;
                                                    if (transferDetailResponse4 != null) {
                                                        lValueOf = Long.valueOf(transferDetailResponse4.getExpireTime());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    LJIILJJIL(R.string.__res_0x7f11486a, lValueOf);
                                                    i2 = R.drawable.__res_0x7f082889;
                                                } else {
                                                    this.LJJIIJ.onBackPressed();
                                                    i2 = 0;
                                                }
                                            }
                                        }
                                    }
                                    LJI().setBackgroundResource(i2);
                                    if (strLIZJ != null && strLIZJ.length() != 0) {
                                        Intrinsics.checkNotNull(strLIZJ);
                                        String strLJIIJ2 = LJIIJ(null);
                                        if (strLJIIJ2.length() == 0) {
                                            strLJIIJ2 = C23435090c.LIZJ(R.string.__res_0x7f1147d3);
                                        }
                                        LIZ(LJIIIIZZ(), strLJIIJ2, strLIZJ);
                                    }
                                    TransferDetailResponse transferDetailResponse5 = this.LJJIFFI;
                                    if (transferDetailResponse5 != null) {
                                        transferStatus2 = transferDetailResponse5.getTransferStatus();
                                    } else {
                                        transferStatus2 = -1;
                                    }
                                    C1AXP.LJIIIIZZ(transferStatus2, params);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(this, viewGroup);
                                    Intrinsics.checkNotNullParameter(this, "activity");
                                    Intrinsics.checkNotNullParameter(viewGroup, "rootView");
                                    this.LJJIIJ = this;
                                    this.LJJIIJZLJL = viewGroup;
                                    this.LJJIIZ = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._25c_res_0x7f0abcfd);
                                }
                            };
                        }
                    } else {
                        transferReceiveNotifyPanel = new C1AX9(this, (ViewGroup) _$_findCachedViewById(R.id.ezg));
                    }
                } else {
                    transferReceiveNotifyPanel = new TransferOpenPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1u));
                }
            } else {
                transferReceiveNotifyPanel = new TransferReceiveNotifyPanel(this, (ViewGroup) _$_findCachedViewById(R.id.e1u));
            }
            this.e = transferReceiveNotifyPanel;
            if (transferReceiveNotifyPanel != null) {
                TransferReceiveParams transferReceiveParams3 = this.f;
                Intrinsics.checkNotNull(transferReceiveParams3);
                transferReceiveNotifyPanel.LJIILIIL(transferReceiveParams3);
            }
            overridePendingTransition(R.anim.__res_0x7f0101b7, 0);
            TransferReceiveParams transferReceiveParams4 = this.f;
            if (transferReceiveParams4 != null) {
                entrance = transferReceiveParams4.getEntrance();
            }
            if (Intrinsics.areEqual(entrance, "wallet")) {
                CJPayKotlinExtensionsKt.postDelaySafely(this, new ALambdaS877S0100000_46(this, 689), 300L);
                return;
            }
            return;
        }
        finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TransferReceiveActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
