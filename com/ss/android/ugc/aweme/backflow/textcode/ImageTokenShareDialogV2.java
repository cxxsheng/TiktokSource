package com.ss.android.ugc.aweme.backflow.textcode;

import X.C10W6;
import X.C1121080fAd;
import X.C1306704xC;
import X.C20668715nW;
import X.C20669115na;
import X.C20670115nk;
import X.C20670515no;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.OnPermissionResult;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.utils.DuxAccessibilityUtil;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.friends.model.TokenShareDialogParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes38.dex */
public final class ImageTokenShareDialogV2 extends DialogFragment {
    public static final C20669115na Companion = new C20669115na();
    public String currentChannelKey;
    public TokenShareDialogParams dialogParams;
    public final Lazy errorView$delegate;
    public final Lazy ivQrDisplay$delegate;
    public final Lazy loadingView$delegate;
    public C20670115nk platformViewFactory;
    public final Lazy qrVM$delegate;
    public final Lazy rootViewForSave$delegate;
    public final Lazy tvTokenState$delegate;

    public final RemoteImageView getSuccessContentView() {
        return getIvQrDisplay();
    }

    private final RemoteImageView getIvQrDisplay() {
        return (RemoteImageView) this.ivQrDisplay$delegate.getValue();
    }

    private final String getMEnterFrom() {
        String enterFrom;
        TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
        if (tokenShareDialogParams == null || (enterFrom = tokenShareDialogParams.getEnterFrom()) == null) {
            return "";
        }
        return enterFrom;
    }

    private final View getRootViewForSave() {
        return (View) this.rootViewForSave$delegate.getValue();
    }

    private final void initDialog() {
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(true);
        }
    }

    public final View getErrorView() {
        return (View) this.errorView$delegate.getValue();
    }

    public final View getLoadingView() {
        return (View) this.loadingView$delegate.getValue();
    }

    public final ImageTokenQRCodeViewModel getQrVM() {
        return (ImageTokenQRCodeViewModel) this.qrVM$delegate.getValue();
    }

    public final TextView getTvTokenState() {
        return (TextView) this.tvTokenState$delegate.getValue();
    }

    private final void observeTokenState() {
        getQrVM().f.observe(this, new C1306704xC(new ALambdaS926S0100000_42(this, 154)));
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismiss() {
        super.dismiss();
        if (TextUtils.equals("close_friends_moment", getMEnterFrom())) {
            EventBusWrapper.post(new C1121080fAd(false, 2));
        }
    }

    private final void addSharePlatform() {
        LinearLayout linearLayout;
        String targetChannelKey;
        View view = getView();
        if (view != null && (linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f2f)) != null) {
            C20670115nk c20670115nk = new C20670115nk(requireActivity(), true);
            this.platformViewFactory = c20670115nk;
            TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
            if (tokenShareDialogParams == null || (targetChannelKey = tokenShareDialogParams.getTargetChannelKey()) == null) {
                targetChannelKey = "";
            }
            c20670115nk.LIZ(linearLayout, targetChannelKey, Boolean.FALSE, new ALambdaS926S0100000_42(this, 153));
        }
    }

    private final void initData() {
        TextView textView;
        View view = getView();
        if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0s__res_0x7f0aae7e)) != null) {
            textView.setText(AccountProxyService.userService().getCurUser().getNickname());
        }
        observeTokenState();
        getQrVM().al1();
    }

    public ImageTokenShareDialogV2() {
        super(R.layout.__res_0x7f0d0b96);
        this.currentChannelKey = "";
        this.rootViewForSave$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 119));
        this.ivQrDisplay$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 116));
        this.tvTokenState$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 120));
        this.loadingView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 117));
        this.errorView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 115));
        this.qrVM$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 118));
    }

    private final void initView() {
        RemoteImageView remoteImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = getView();
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 1471));
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._399_res_0x7f0ac410)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04fg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, ViewOnClickListenerC1198104fg.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1198104fg viewOnClickListenerC1198104fg, View view3) {
                    String simpleName;
                    viewOnClickListenerC1198104fg.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1198104fg.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.tex15.ImageTokenShareDialogV2$initView$2", "com_ss_android_ugc_aweme_backflow_textcode_ImageTokenShareDialogV2$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View view3 = getView();
        if (view3 != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.nei);
        } else {
            remoteImageView = null;
        }
        ImageTokenQRCodeViewModel qrVM = getQrVM();
        TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
        RemoteImageView ivQrDisplay = getIvQrDisplay();
        View rootViewForSave = getRootViewForSave();
        qrVM.h = tokenShareDialogParams;
        qrVM.b = remoteImageView;
        qrVM.a = ivQrDisplay;
        qrVM.c = rootViewForSave;
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.nqi)) != null) {
            DuxAccessibilityUtil.INSTANCE.setButtonAccessibilityDelegate(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 318));
        }
        addSharePlatform();
        View errorView = getErrorView();
        if (errorView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(errorView, new ACListenerS16S0200000_2(errorView, this, 317));
        }
    }

    private final void initForSave() {
        String strLIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        TextView textView;
        TextView textView2;
        RadiusLayout radiusLayout;
        View view = getView();
        if (view != null && (radiusLayout = (RadiusLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jgb)) != null) {
            radiusLayout.setRadius(TypedValue.applyDimension(1, 24, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        View view2 = getView();
        if (view2 != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._2r__res_0x7f0abaeb)) != null) {
            textView2.setText(AccountProxyService.userService().getCurUser().getNickname());
        }
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (strLIZLLL = C10W6.LIZLLL(curUser)) == null) {
            strLIZLLL = "";
        }
        String string = getString(R.string.__res_0x7f1181d3);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        View view3 = getView();
        if (view3 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._2r9_res_0x7f0abae9)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(": ");
            sb.append(strLIZLLL);
            textView.setText(StringBuilderCache.release(sb));
        }
        float f = 375;
        int iMin = Math.min(ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) > iMin) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("update saveView width, ");
            sb2.append(iMin);
            C20670515no.LIZIZ(StringBuilderCache.release(sb2));
            View view4 = getView();
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.jgb)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.width = iMin;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120af9);
        initDialog();
        Bundle arguments = getArguments();
        TokenShareDialogParams tokenShareDialogParams = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("dialog_param");
        } else {
            serializable = null;
        }
        if (serializable instanceof TokenShareDialogParams) {
            tokenShareDialogParams = (TokenShareDialogParams) serializable;
        }
        this.dialogParams = tokenShareDialogParams;
        if (TextUtils.equals("close_friends_moment", getMEnterFrom())) {
            EventBusWrapper.post(new C1121080fAd(true, 2));
        }
    }

    public final void clickShare(final String channelKey) {
        if (getActivity() != null) {
            TokenShareDialogParams tokenShareDialogParams = this.dialogParams;
            Intrinsics.checkNotNullParameter(channelKey, "channelKey");
            if (tokenShareDialogParams != null) {
                C20668715nW.LIZ(tokenShareDialogParams, channelKey, true);
            }
        }
        this.currentChannelKey = channelKey;
        final ImageTokenQRCodeViewModel qrVM = getQrVM();
        final FragmentActivity activity = getActivity();
        final ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(this, 124);
        qrVM.getClass();
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        if (qrVM.j && activity != null) {
            if (qrVM.g) {
                C20670515no.LIZIZ("clickSaveQrImage, already save, goThirdPlatformShare");
                if (C20670515no.LIZ(activity, channelKey, true)) {
                    aLambdaS873S0100000_42.invoke();
                    return;
                }
                return;
            }
            C20670515no.LIZIZ("clickSaveQrImage, request permission");
            UGFileUtilsKt.doWithStoragePermission(activity, TokenCert.Companion.with("bpea-social_share_token_save_qr_image"), new OnPermissionResult() { // from class: com.ss.android.ugc.aweme.backflow.textcode.ImageTokenQRCodeViewModel$clickSaveQrImage$1
                @Override // com.bytedance.android.ug.OnPermissionResult
                public final void onFailed() {
                    UIUtils.displayToast(activity, R.string.__res_0x7f1181d5);
                }

                @Override // com.bytedance.android.ug.OnPermissionResult
                public final void onSuccess() {
                    qrVM.cl1(new ALambdaS123S1200000_42(activity, (Activity) channelKey, (String) aLambdaS873S0100000_42, (Function0<Unit>) 4));
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        initForSave();
        initData();
    }
}
