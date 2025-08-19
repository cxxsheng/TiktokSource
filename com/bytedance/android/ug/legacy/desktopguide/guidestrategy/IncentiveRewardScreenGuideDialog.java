package com.bytedance.android.ug.legacy.desktopguide.guidestrategy;

import O.O;
import X.C1110730etw;
import X.C1110870euA;
import X.InterfaceC1110690ets;
import Y.ACListenerS40S0100000_2;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IncentiveRewardScreenGuideDialog extends BottomSheetDialogFragment {
    public static final C1110730etw Companion = new Object() { // from class: X.0etw
    };
    public RemoteImageView buttonIcon;
    public View closeBtn;
    public C1110870euA desktopGuideData;
    public InterfaceC1110690ets dialogListener;
    public RemoteImageView headerIcon;
    public DuxTextView headerText;
    public boolean isManualClose;
    public View longConfirmBtn;
    public DuxTextView longConfirmBtnText;
    public DuxTextView rewardUnit;
    public DuxTextView subTitle;
    public DuxTextView suffixText;
    public DuxTextView title;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120c9b);
        InterfaceC1110690ets interfaceC1110690ets = this.dialogListener;
        if (interfaceC1110690ets != null) {
            interfaceC1110690ets.onGuideShow();
        }
        if (this.desktopGuideData == null) {
            dismissAllowingStateLoss();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1110690ets interfaceC1110690ets;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.isManualClose && (interfaceC1110690ets = this.dialogListener) != null) {
            interfaceC1110690ets.LIZ("close");
        }
        super.onDismiss(dialog);
    }

    private final void initView(View view) {
        int iIntValue;
        String strLIZLLL;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String strLJII;
        String strLJIIIIZZ;
        String strLJ;
        String strLJIIIZ;
        String strLIZLLL2;
        String strLIZLLL3;
        String strLJFF;
        RemoteImageView remoteImageView;
        Integer numLJI;
        this.headerIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.klu);
        this.headerText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kmc);
        this.rewardUnit = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v8o);
        this.closeBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        this.longConfirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p17);
        this.longConfirmBtnText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1__res_0x7f0a6a7e);
        this.buttonIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cun);
        this.suffixText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zhs);
        View view2 = this.closeBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 951));
        }
        View view3 = this.longConfirmBtn;
        if (view3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS40S0100000_2(this, 952));
        }
        C1110870euA c1110870euA = this.desktopGuideData;
        if (c1110870euA != null && (numLJI = c1110870euA.LJI()) != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 0) {
            DuxTextView duxTextView = this.rewardUnit;
            if (duxTextView != null) {
                duxTextView.setText("金币");
            }
        } else {
            DuxTextView duxTextView2 = this.rewardUnit;
            if (duxTextView2 != null) {
                duxTextView2.setText("元");
            }
        }
        C1110870euA c1110870euA2 = this.desktopGuideData;
        if (c1110870euA2 != null && (strLJFF = c1110870euA2.LJFF()) != null && (remoteImageView = this.headerIcon) != null) {
            remoteImageView.setImageURI(strLJFF);
        }
        String str = "";
        if (iIntValue == 1) {
            C1110870euA c1110870euA3 = this.desktopGuideData;
            if (c1110870euA3 == null || (strLIZLLL3 = c1110870euA3.LIZLLL()) == null) {
                strLIZLLL3 = "";
            }
            strLIZLLL = strLIZLLL3.concat("元");
        } else {
            C1110870euA c1110870euA4 = this.desktopGuideData;
            if (c1110870euA4 == null || (strLIZLLL = c1110870euA4.LIZLLL()) == null) {
                strLIZLLL = "";
            }
        }
        DuxTextView duxTextView3 = this.headerText;
        if (duxTextView3 != null) {
            C1110870euA c1110870euA5 = this.desktopGuideData;
            if (c1110870euA5 == null || (strLIZLLL2 = c1110870euA5.LIZLLL()) == null) {
                strLIZLLL2 = "";
            }
            duxTextView3.setText(strLIZLLL2);
        }
        DuxTextView duxTextView4 = this.title;
        if (duxTextView4 != null) {
            C1110870euA c1110870euA6 = this.desktopGuideData;
            if (c1110870euA6 == null || (strLJIIIZ = c1110870euA6.LJIIIZ()) == null) {
                strLJIIIZ = "";
            }
            duxTextView4.setText(strLJIIIZ);
        }
        DuxTextView duxTextView5 = this.subTitle;
        if (duxTextView5 != null) {
            C1110870euA c1110870euA7 = this.desktopGuideData;
            if (c1110870euA7 == null || (strLJ = c1110870euA7.LJ()) == null) {
                strLJ = "";
            }
            duxTextView5.setText(strLJ);
        }
        C1110870euA c1110870euA8 = this.desktopGuideData;
        if (c1110870euA8 != null && (strLJIIIIZZ = c1110870euA8.LJIIIIZZ()) != null) {
            str = strLJIIIIZZ;
        }
        DuxTextView duxTextView6 = this.longConfirmBtnText;
        if (duxTextView6 != null) {
            duxTextView6.setText(str);
        }
        C1110870euA c1110870euA9 = this.desktopGuideData;
        if (c1110870euA9 != null && (strLJII = c1110870euA9.LJII()) != null) {
            RemoteImageView remoteImageView2 = this.buttonIcon;
            if (remoteImageView2 != null) {
                remoteImageView2.setImageURI(strLJII);
            }
            RemoteImageView remoteImageView3 = this.buttonIcon;
            if (remoteImageView3 != null) {
                remoteImageView3.setVisibility(0);
            }
        }
        DuxTextView duxTextView7 = this.suffixText;
        if (duxTextView7 != null) {
            duxTextView7.setText(strLIZLLL);
        }
        try {
            if (iIntValue == 0) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE1BB");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
            }
            DuxTextView duxTextView8 = this.suffixText;
            if (duxTextView8 != null) {
                duxTextView8.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.des.gui.inc18", "inv", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("IncentiveRewardScreenGuideDialog", O.C("set color error:", e.getMessage()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1d25, viewGroup, false);
    }
}
