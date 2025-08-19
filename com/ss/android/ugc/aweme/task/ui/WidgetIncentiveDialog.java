package com.ss.android.ugc.aweme.task.ui;

import X.C1027220cjF;
import X.C1105440elP;
import X.C1106230emg;
import X.C1106240emh;
import X.C1106250emi;
import X.C1120120f95;
import X.InterfaceC1106220emf;
import Y.AConsumerS112S0100000_25;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.task.core.model.ButtonInfo;
import com.ss.android.ugc.aweme.task.core.model.IncentivePopupConfig;
import com.ss.android.ugc.aweme.task.core.model.RewardInfo;
import com.ss.android.ugc.aweme.task.core.model.WidgetIncentiveInfo;
import com.ss.android.ugc.aweme.task.widgettask.IWidgetIncentiveTaskService;
import com.ss.android.ugc.aweme.task.widgettask.WidgetIncentiveTaskServiceImpl;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import io.reactivex.Observable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetIncentiveDialog extends BottomSheetDialogFragment {
    public static final C1105440elP Companion = new C1105440elP();
    public RemoteImageView backgroundIv;
    public View cancelBtn;
    public DuxTextView cancelBtnText;
    public DuxImageView closeBtn;
    public View confirmBtn;
    public DuxTextView confirmBtnText;
    public IncentivePopupConfig dialogInfo;
    public InterfaceC1106220emf dialogListener;
    public DoubleColorBallAnimationView doubleBallLoading;
    public HashMap<String, String> extraParams;
    public String guideRes;
    public String hasReceivedAmount;
    public boolean isFromTaskPage;
    public boolean isIncreaseDialogShow;
    public View longConfirmBtn;
    public RemoteImageView longConfirmBtnIcon;
    public DuxTextView longConfirmBtnSuffix;
    public DuxTextView longConfirmBtnText;
    public FrameLayout mediaLayout;
    public C1120120f95 mediaSimPlayerProxy;
    public String schema;
    public DuxTextView subTitle;
    public RemoteImageView subTitleIcon;
    public DuxTextView subTitleSuffix;
    public DuxTextView title;
    public RemoteImageView titleIcon;
    public DuxTextView titleSuffix;
    public WidgetIncentiveInfo widgetIncentiveInfo;
    public boolean hasCancel = true;
    public boolean isClickGuide = true;
    public String mEnterFrom = "";
    public String guideType = "guide_click";

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.isClickGuide && !this.isFromTaskPage) {
            IWidgetIncentiveTaskService iWidgetIncentiveTaskServiceLJ = WidgetIncentiveTaskServiceImpl.LJ();
            if (iWidgetIncentiveTaskServiceLJ == null || (strLIZJ = iWidgetIncentiveTaskServiceLJ.LIZJ()) == null) {
                strLIZJ = "";
            }
            C1027220cjF.LIZIZ().notifyMallBlockPopups(false, strLIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dialog notifyMallBlockPopups send:");
            sb.append(strLIZJ);
            ALog.i("WidgetIncentiveDialog", StringBuilderCache.release(sb));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        String str2;
        String str3;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120690);
        if (this.dialogInfo == null) {
            dismissAllowingStateLoss();
            return;
        }
        InterfaceC1106220emf interfaceC1106220emf = this.dialogListener;
        if (interfaceC1106220emf != null) {
            interfaceC1106220emf.onShow();
        }
        boolean z = this.isClickGuide;
        if (z) {
            str = "guide_click";
        } else {
            str = "reward_preview";
        }
        this.guideType = str;
        if (!z) {
            HashMap<String, String> map = new HashMap<>();
            this.extraParams = map;
            if (this.hasCancel) {
                str3 = "double";
            } else {
                str3 = "single";
            }
            map.put("type", str3);
        }
        if (this.isClickGuide) {
            str2 = "";
        } else if (this.isFromTaskPage) {
            str2 = "task_page";
        } else {
            str2 = "mall";
        }
        C1106240emh.LIZIZ(this.guideType, this.mEnterFrom, str2, this.extraParams);
    }

    private final void initView(View view) {
        int iIntValue;
        int iIntValue2;
        RewardInfo rewardInfo;
        String icon;
        Observable<Unit> observableThrottleClick;
        Observable<Unit> observableThrottleClick2;
        Observable<Unit> observableThrottleClick3;
        Observable<Unit> observableThrottleClick4;
        RewardInfo rewardInfo2;
        String icon2;
        ButtonInfo buttonInfo;
        String defaultText;
        String confirmText;
        ButtonInfo buttonInfo2;
        String cancelText;
        ButtonInfo buttonInfo3;
        String subTitle;
        String title;
        WidgetIncentiveInfo widgetIncentiveInfo;
        List<IncentivePopupConfig> guidePopups;
        IncentivePopupConfig incentivePopupConfig;
        RewardInfo rewardInfo3;
        Integer rewardAmount;
        RewardInfo rewardInfo4;
        Integer rewardAmount2;
        RewardInfo rewardInfo5;
        Integer rewardType;
        C1120120f95 c1120120f95;
        String pic;
        RemoteImageView remoteImageView;
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        DoubleColorBallAnimationView doubleColorBallAnimationView2;
        this.mediaSimPlayerProxy = new C1120120f95();
        this.backgroundIv = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jdt);
        this.mediaLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mms);
        this.doubleBallLoading = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ga_);
        this.title = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.titleIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z4u);
        this.titleSuffix = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0qp_res_0x7f0aae05);
        this.subTitle = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uvg);
        this.subTitleIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zc__res_0x7f0aa59c);
        this.subTitleSuffix = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zdp);
        this.closeBtn = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_x_res_0x7f0a19ab);
        this.cancelBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cancel_btn);
        this.cancelBtnText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c17);
        this.confirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_b);
        this.confirmBtnText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ewm);
        this.longConfirmBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p17);
        this.longConfirmBtnText = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p1__res_0x7f0a6a7e);
        this.longConfirmBtnIcon = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p18);
        this.longConfirmBtnSuffix = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.p19);
        C1120120f95 c1120120f952 = this.mediaSimPlayerProxy;
        if (c1120120f952 != null) {
            c1120120f952.LJI = this.doubleBallLoading;
        }
        if (c1120120f952 != null && (doubleColorBallAnimationView2 = c1120120f952.LJI) != null) {
            doubleColorBallAnimationView2.setVisibility(0);
        }
        C1120120f95 c1120120f953 = this.mediaSimPlayerProxy;
        if (c1120120f953 != null && (doubleColorBallAnimationView = c1120120f953.LJI) != null) {
            doubleColorBallAnimationView.startAnimate();
        }
        C1120120f95 c1120120f954 = this.mediaSimPlayerProxy;
        if (c1120120f954 != null) {
            c1120120f954.LJFF = this.backgroundIv;
        }
        IncentivePopupConfig incentivePopupConfig2 = this.dialogInfo;
        if (incentivePopupConfig2 != null && (pic = incentivePopupConfig2.getPic()) != null && (remoteImageView = this.backgroundIv) != null) {
            remoteImageView.setImageURI(pic);
        }
        C1120120f95 c1120120f955 = this.mediaSimPlayerProxy;
        if (c1120120f955 != null) {
            c1120120f955.LIZIZ = this.mediaLayout;
            String strRelease = this.guideRes;
            if (strRelease == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("guideResource");
                sb.append(System.currentTimeMillis());
                strRelease = StringBuilderCache.release(sb);
            }
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c1120120f955.LIZ = strRelease;
        }
        float fLIZ = C1106230emg.LIZ(UIUtils.getScreenWidth(getContext()), getContext());
        float f = fLIZ / 2;
        if (StringExtKt.isNotNullOrEmpty(this.guideRes) && (c1120120f95 = this.mediaSimPlayerProxy) != null) {
            Lifecycle lifecycle = getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            c1120120f95.LIZ(lifecycle, new C1106250emi(fLIZ, f, 20.0f));
        }
        IncentivePopupConfig incentivePopupConfig3 = this.dialogInfo;
        if (incentivePopupConfig3 != null && (rewardInfo5 = incentivePopupConfig3.getRewardInfo()) != null && (rewardType = rewardInfo5.getRewardType()) != null) {
            iIntValue = rewardType.intValue();
        } else {
            iIntValue = 0;
        }
        IncentivePopupConfig incentivePopupConfig4 = this.dialogInfo;
        if (incentivePopupConfig4 != null && (rewardInfo4 = incentivePopupConfig4.getRewardInfo()) != null && (rewardAmount2 = rewardInfo4.getRewardAmount()) != null) {
            iIntValue2 = rewardAmount2.intValue();
        } else {
            iIntValue2 = 0;
        }
        try {
            if (this.isIncreaseDialogShow && (widgetIncentiveInfo = this.widgetIncentiveInfo) != null && (guidePopups = widgetIncentiveInfo.getGuidePopups()) != null && (incentivePopupConfig = guidePopups.get(1)) != null && (rewardInfo3 = incentivePopupConfig.getRewardInfo()) != null && (rewardAmount = rewardInfo3.getRewardAmount()) != null) {
                iIntValue2 = rewardAmount.intValue();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ta.ui.wid13", "inv", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get rewardAmount error:");
            sb2.append(e.getMessage());
            ALog.e("WidgetIncentiveDialog", StringBuilderCache.release(sb2));
        }
        String strValueOf = String.valueOf(iIntValue2);
        if (iIntValue == 1) {
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf((iIntValue2 * 1.0f) / 100)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append((char) 20803);
            strValueOf = StringBuilderCache.release(sb3);
            if (this.hasReceivedAmount != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(this.hasReceivedAmount);
                sb4.append((char) 20803);
                this.hasReceivedAmount = StringBuilderCache.release(sb4);
            }
        }
        if (!this.isClickGuide && this.hasCancel) {
            View view2 = this.cancelBtn;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.confirmBtn;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            View view4 = this.longConfirmBtn;
            if (view4 != null) {
                view4.setVisibility(8);
            }
        } else {
            View view5 = this.cancelBtn;
            if (view5 != null) {
                view5.setVisibility(8);
            }
            View view6 = this.confirmBtn;
            if (view6 != null) {
                view6.setVisibility(8);
            }
            View view7 = this.longConfirmBtn;
            if (view7 != null) {
                view7.setVisibility(0);
            }
        }
        DuxTextView duxTextView = this.title;
        String str2 = "";
        if (duxTextView != null) {
            IncentivePopupConfig incentivePopupConfig5 = this.dialogInfo;
            if (incentivePopupConfig5 == null || (title = incentivePopupConfig5.getTitle()) == null) {
                title = "";
            }
            duxTextView.setText(title);
        }
        DuxTextView duxTextView2 = this.subTitle;
        if (duxTextView2 != null) {
            IncentivePopupConfig incentivePopupConfig6 = this.dialogInfo;
            if (incentivePopupConfig6 == null || (subTitle = incentivePopupConfig6.getSubTitle()) == null) {
                subTitle = "";
            }
            duxTextView2.setText(subTitle);
        }
        DuxTextView duxTextView3 = this.cancelBtnText;
        if (duxTextView3 != null) {
            IncentivePopupConfig incentivePopupConfig7 = this.dialogInfo;
            if (incentivePopupConfig7 == null || (buttonInfo3 = incentivePopupConfig7.getButtonInfo()) == null || (cancelText = buttonInfo3.getCancelText()) == null) {
                cancelText = "";
            }
            duxTextView3.setText(cancelText);
        }
        DuxTextView duxTextView4 = this.confirmBtnText;
        if (duxTextView4 != null) {
            IncentivePopupConfig incentivePopupConfig8 = this.dialogInfo;
            if (incentivePopupConfig8 == null || (buttonInfo2 = incentivePopupConfig8.getButtonInfo()) == null || (confirmText = buttonInfo2.getConfirmText()) == null) {
                confirmText = "";
            }
            duxTextView4.setText(confirmText);
        }
        DuxTextView duxTextView5 = this.longConfirmBtnText;
        if (duxTextView5 != null) {
            IncentivePopupConfig incentivePopupConfig9 = this.dialogInfo;
            if (incentivePopupConfig9 != null && (buttonInfo = incentivePopupConfig9.getButtonInfo()) != null && (defaultText = buttonInfo.getDefaultText()) != null) {
                str2 = defaultText;
            }
            duxTextView5.setText(str2);
        }
        if (this.isClickGuide) {
            IncentivePopupConfig incentivePopupConfig10 = this.dialogInfo;
            if (incentivePopupConfig10 != null && (rewardInfo2 = incentivePopupConfig10.getRewardInfo()) != null && (icon2 = rewardInfo2.getIcon()) != null) {
                RemoteImageView remoteImageView2 = this.longConfirmBtnIcon;
                if (remoteImageView2 != null) {
                    remoteImageView2.setImageURI(icon2);
                }
                RemoteImageView remoteImageView3 = this.longConfirmBtnIcon;
                if (remoteImageView3 != null) {
                    remoteImageView3.setVisibility(0);
                }
            }
            DuxTextView duxTextView6 = this.longConfirmBtnSuffix;
            if (duxTextView6 != null) {
                duxTextView6.setText(strValueOf);
            }
            DuxTextView duxTextView7 = this.longConfirmBtnSuffix;
            if (duxTextView7 != null) {
                duxTextView7.setVisibility(0);
            }
        } else {
            IncentivePopupConfig incentivePopupConfig11 = this.dialogInfo;
            if (incentivePopupConfig11 != null && (rewardInfo = incentivePopupConfig11.getRewardInfo()) != null && (icon = rewardInfo.getIcon()) != null) {
                RemoteImageView remoteImageView4 = this.subTitleIcon;
                if (remoteImageView4 != null) {
                    remoteImageView4.setImageURI(icon);
                }
                RemoteImageView remoteImageView5 = this.subTitleIcon;
                if (remoteImageView5 != null) {
                    remoteImageView5.setVisibility(0);
                }
                if (this.hasReceivedAmount != null) {
                    RemoteImageView remoteImageView6 = this.titleIcon;
                    if (remoteImageView6 != null) {
                        remoteImageView6.setImageURI(icon);
                    }
                    RemoteImageView remoteImageView7 = this.titleIcon;
                    if (remoteImageView7 != null) {
                        remoteImageView7.setVisibility(0);
                    }
                    DuxTextView duxTextView8 = this.titleSuffix;
                    if (duxTextView8 != null) {
                        duxTextView8.setText(this.hasReceivedAmount);
                    }
                    DuxTextView duxTextView9 = this.titleSuffix;
                    if (duxTextView9 != null) {
                        duxTextView9.setVisibility(0);
                    }
                }
            }
            DuxTextView duxTextView10 = this.subTitleSuffix;
            if (duxTextView10 != null) {
                duxTextView10.setText(strValueOf);
            }
            DuxTextView duxTextView11 = this.subTitleSuffix;
            if (duxTextView11 != null) {
                duxTextView11.setVisibility(0);
            }
        }
        DuxImageView duxImageView = this.closeBtn;
        if (duxImageView != null && (observableThrottleClick4 = ViewKt.throttleClick(duxImageView, 1024L)) != null) {
            observableThrottleClick4.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 215), 120), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(588), 120));
        }
        View view8 = this.cancelBtn;
        if (view8 != null && (observableThrottleClick3 = ViewKt.throttleClick(view8, 1024L)) != null) {
            observableThrottleClick3.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 216), 120), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(589), 120));
        }
        View view9 = this.confirmBtn;
        if (view9 != null && (observableThrottleClick2 = ViewKt.throttleClick(view9, 1024L)) != null) {
            observableThrottleClick2.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 217), 120), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(586), 120));
        }
        View view10 = this.longConfirmBtn;
        if (view10 != null && (observableThrottleClick = ViewKt.throttleClick(view10, 1024L)) != null) {
            observableThrottleClick.subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(this, 214), 120), new AConsumerS112S0100000_25((Function1) AFLambdaS356S0000000_4.get$arr$(587), 120));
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
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44f3, viewGroup, false);
    }
}
