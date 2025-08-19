package com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui;

import O.O;
import X.C0XNL;
import X.C491450J8y;
import X.C496360JRv;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpAnimationConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationService;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveEventUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.entrance.GLiveConfigHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.GLiveVerifyHelper;
import com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback;
import com.bytedance.minigame.merge.app.minigame.live.module.tip.GLiveTipUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveGuideDialog extends AbsGLiveBottomDialog implements View.OnClickListener, Runnable {
    public static final Companion Companion = new Companion();
    public CallbackRunnable _d_p;
    public final BdpAnimationConfig animCfg;
    public boolean mAgreeToLive;
    public BdpAnimationView mAnimView;
    public String mCard;
    public int mDialogHeight;
    public int mDialogWith;
    public boolean mFinalCallLive;
    public boolean mHasAuthInfo;
    public boolean mHasStartBtn;
    public boolean mIsAsGuide;
    public boolean mIsLandscape;
    public String mName;
    public int mOpenLiveResultCode;
    public String mStartType;
    public boolean mTippedNoMic;
    public final Function1<Integer, Unit> onOpenLiveActed;
    public final GameLiveServiceImpl service;

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog
    public int getThemeResId() {
        return R.style.__res_0x7f120969;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    public final Function1<Integer, Unit> getOnOpenLiveActed() {
        return this.onOpenLiveActed;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    @Override // java.lang.Runnable
    public void run() {
        dismissAllowingStateLoss();
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog
    public int[] getDialogSize() {
        return new int[]{this.mDialogWith, this.mDialogHeight};
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        BdpAnimationView bdpAnimationView = this.mAnimView;
        if (bdpAnimationView != null) {
            bdpAnimationView.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        BdpAnimationView bdpAnimationView = this.mAnimView;
        if (bdpAnimationView != null) {
            bdpAnimationView.resume();
        }
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        BdpAnimationView bdpAnimationView = this.mAnimView;
        if (bdpAnimationView != null) {
            bdpAnimationView.start();
        }
        GLiveEventUtil.INSTANCE.mpLiveAuthorizeShow(this.service.getAppContext(), !this.mIsAsGuide);
        if (!this.mHasStartBtn) {
            BdpPool.cancelRunnable(this);
            BdpPool.postMain(5000L, this);
        }
    }

    public final void toStartLive() {
        BdpLogger.d("GLive.client.m.entrance.guide.dialog", "call toStartLive");
        this.mFinalCallLive = true;
        dismissAllowingStateLoss();
        this.service.startLive(this.mStartType, Boolean.valueOf(this.mIsAsGuide), this.onOpenLiveActed);
    }

    private final void clickStartLiveButton() {
        if (this.service.isLiving()) {
            dismissAllowingStateLoss();
            BdpLogger.w("GLive.client.m.entrance.guide.dialog", "clickStartLiveButton: useless click, is living now");
            return;
        }
        final Dialog loadingDialog = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getLoadingDialog(this.service.getMActivity$minigame_ext_live_stream_release(), C496360JRv.LJIIJJI(R.string.__res_0x7f1158c4));
        if (loadingDialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(loadingDialog);
        }
        BdpLogger.d("GLive.client.m.entrance.guide.dialog", "call clickStartLiveButton");
        this.service.getMPrepareHelper$minigame_ext_live_stream_release().checkLiveWithRequestMicPermission(new StartLiveCallback(this.service) { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveGuideDialog.clickStartLiveButton.1
            @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback
            public void onSuccess() {
                BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 322));
            }

            @Override // com.bytedance.minigame.merge.app.minigame.live.module.prefix.StartLiveCallback
            public void onResult(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("call clickStartLiveButton checkLiveWithRequestMicPermission result=");
                sb.append(i);
                BdpLogger.d("GLive.client.m.entrance.guide.dialog", StringBuilderCache.release(sb));
                Dialog dialog = loadingDialog;
                if (dialog != null) {
                    dialog.dismiss();
                }
                GLiveGuideDialog gLiveGuideDialog = this;
                gLiveGuideDialog.mOpenLiveResultCode = i;
                if (!gLiveGuideDialog.mTippedNoMic && -240 == i) {
                    gLiveGuideDialog.mTippedNoMic = true;
                    GLiveTipUtil gLiveTipUtil = GLiveTipUtil.INSTANCE;
                    GameLiveServiceImpl service = gLiveGuideDialog.getService();
                    String string = this.getAppContext().getString(R.string.__res_0x7f1158bd);
                    Intrinsics.checkNotNullExpressionValue(string, "appContext.getString(R.s…app_g_live_guide_mic_tip)");
                    gLiveTipUtil.showTipDialog(service, string);
                    return;
                }
                if (-240 != i) {
                    gLiveGuideDialog.mAgreeToLive = true;
                    if (2 == i) {
                        gLiveGuideDialog.getService().getMVerifyHelper$minigame_ext_live_stream_release().triggerHostLogin(new ALambdaS842S0100000_11(this, 320));
                    } else if (3 == i) {
                        GLiveVerifyHelper mVerifyHelper$minigame_ext_live_stream_release = this.getService().getMVerifyHelper$minigame_ext_live_stream_release();
                        GLiveGuideDialog gLiveGuideDialog2 = this;
                        mVerifyHelper$minigame_ext_live_stream_release.openUserVerify(gLiveGuideDialog2.mHasAuthInfo, new ALambdaS895S0100000_11(gLiveGuideDialog2, 46));
                        return;
                    }
                }
                super.onResult(i);
            }
        });
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setCanceledOnTouchOutside(!this.mHasStartBtn);
        return dialogOnCreateDialog;
    }

    public void com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.qzz) {
                dismissAllowingStateLoss();
            } else {
                if (numValueOf.intValue() != R.id.qzy) {
                    return;
                }
                clickStartLiveButton();
            }
        }
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        BdpAnimationView bdpAnimationView = this.mAnimView;
        if (bdpAnimationView != null) {
            bdpAnimationView.stop();
        }
        this.animCfg.getRes();
        if (!this.mFinalCallLive) {
            BdpPool.runOnAsyncIfMain(new ALambdaS842S0100000_11(this, 323));
        }
        GLiveEventUtil.INSTANCE.mpLiveAuthorizeResult(this.service.getAppContext(), !this.mIsAsGuide, this.mAgreeToLive, this.mFinalCallLive);
    }

    @Override // com.minigame.merge.miniapp.game.live.AbsGLiveBottomDialog, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String string;
        String string2;
        boolean z;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String string3 = null;
        if (arguments == null || (string = arguments.getString("key_start_type", this.mStartType)) == null) {
            string = this.mStartType;
        }
        this.mStartType = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("key_name", "");
        } else {
            string2 = null;
        }
        this.mName = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("key_card", "");
        }
        this.mCard = string3;
        this.mIsLandscape = this.service.getAppContext().getAppInfo().isLandScape();
        this.mIsAsGuide = Intrinsics.areEqual("guide_button", this.mStartType);
        if (!TextUtils.isEmpty(this.mName) && !TextUtils.isEmpty(this.mCard)) {
            z = true;
        } else {
            z = false;
        }
        this.mHasAuthInfo = z;
        this.mHasStartBtn = !TextUtils.isEmpty(this.mStartType);
    }

    private final void initDialogSize(View view) {
        int iLIZIZ;
        int screenWidth = DevicesUtil.getScreenWidth(getAppContext());
        if (this.mIsLandscape) {
            getAppContext();
            iLIZIZ = (int) C496360JRv.LIZIZ(375.0f);
            screenWidth = iLIZIZ;
        } else {
            iLIZIZ = -1;
        }
        this.mDialogWith = iLIZIZ;
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qz3).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.weight = 0.0f;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qz4);
        view.measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredHeight = view.getMeasuredHeight();
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.measure(View.MeasureSpec.makeMeasureSpec(screenWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
        int measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getMeasuredHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nonScrollH=");
        sb.append(measuredHeight);
        sb.append(",scrollH=");
        sb.append(measuredHeight2);
        AppBrandLogger.i("GLive.client.m.entrance.guide.dialog", StringBuilderCache.release(sb));
        int screenHeight = (int) (DevicesUtil.getScreenHeight(getAppContext()) * 0.75d);
        this.mDialogHeight = measuredHeight + measuredHeight2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("maxH=");
        sb2.append(screenHeight);
        sb2.append(", dialogH=");
        sb2.append(this.mDialogHeight);
        AppBrandLogger.i("GLive.client.m.entrance.guide.dialog", StringBuilderCache.release(sb2));
        if (this.mDialogHeight > screenHeight) {
            this.mDialogHeight = screenHeight;
        }
        layoutParams2.weight = 1.0f;
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(GLiveGuideDialog gLiveGuideDialog, View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveGuideDialog, view);
        } else {
            OperateMonitor.onClick(view, gLiveGuideDialog.getClass().getName());
            com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(gLiveGuideDialog, view);
        }
    }

    private final TextView getSubTitleView(FrameLayout frameLayout, boolean z) {
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.qz0);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.qz2);
        if (!z && (StringsKt__StringsJVMKt.equals("SAMSUNG", Build.MANUFACTURER, true) || StringsKt__StringsJVMKt.equals("SAMSUNG", Build.BRAND, true))) {
            textView.setVisibility(0);
            textView2.setVisibility(8);
            return textView;
        }
        textView.setVisibility(8);
        textView2.setVisibility(0);
        return textView2;
    }

    public static void com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(GLiveGuideDialog gLiveGuideDialog, View view) {
        String simpleName;
        gLiveGuideDialog.com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(gLiveGuideDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.mi.l.mod.ent.ui.GLiveGuideDialog", "com_bytedance_minigame_merge_app_minigame_live_module_entrance_ui_GLiveGuideDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void initMainPanel(View view, BdpCustomUiConfig bdpCustomUiConfig) {
        float fLIZIZ;
        float fLIZIZ2;
        int i;
        float fLIZIZ3;
        float fLIZIZ4;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int marginStart;
        int marginEnd;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzw);
        if (!this.mIsLandscape) {
            getAppContext();
            fLIZIZ = C496360JRv.LIZIZ(193.0f);
        } else if (!this.mHasAuthInfo) {
            getAppContext();
            fLIZIZ = C496360JRv.LIZIZ(128.0f);
        } else {
            getAppContext();
            fLIZIZ = C496360JRv.LIZIZ(102.0f);
        }
        int i2 = (int) fLIZIZ;
        if (!this.mIsLandscape) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            int iMin = Math.min(DevicesUtil.getScreenWidth(viewGroup.getContext()), DevicesUtil.getScreenHeight(viewGroup.getContext()));
            if (marginLayoutParams != null) {
                marginStart = marginLayoutParams.getMarginStart();
            } else {
                marginStart = 0;
            }
            int i3 = iMin - marginStart;
            if (marginLayoutParams != null) {
                marginEnd = marginLayoutParams.getMarginEnd();
            } else {
                marginEnd = 0;
            }
            i = i3 - marginEnd;
        } else {
            if (!this.mHasAuthInfo) {
                getAppContext();
                fLIZIZ2 = C496360JRv.LIZIZ(228.0f);
            } else {
                getAppContext();
                fLIZIZ2 = C496360JRv.LIZIZ(182.0f);
            }
            i = (int) fLIZIZ2;
        }
        this.animCfg.setTargetBounds(new Rect(0, 0, i, i2));
        BdpAnimationView bdpAnimationViewCreateBdpAnimationView = ((BdpAnimationService) BdpManager.getInst().getService(BdpAnimationService.class)).createBdpAnimationView(getAppContext(), this.animCfg);
        bdpAnimationViewCreateBdpAnimationView.setRepeatCount(-1);
        bdpAnimationViewCreateBdpAnimationView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        viewGroup.addView(bdpAnimationViewCreateBdpAnimationView, new FrameLayout.LayoutParams(-1, -1));
        this.mAnimView = bdpAnimationViewCreateBdpAnimationView;
        if (!this.mIsLandscape) {
            GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
            getAppContext();
            float fLIZIZ5 = C496360JRv.LIZIZ(32.0f);
            if (this.mHasAuthInfo) {
                getAppContext();
                fLIZIZ4 = C496360JRv.LIZIZ(16.0f);
            } else {
                getAppContext();
                fLIZIZ4 = C496360JRv.LIZIZ(20.0f);
            }
            gLiveUIUtil.setMarginVertical(viewGroup, fLIZIZ5, fLIZIZ4);
            viewGroup.getLayoutParams().height = i2;
        } else if (!this.mHasAuthInfo) {
            getAppContext();
            float fLIZIZ6 = C496360JRv.LIZIZ(12.0f);
            GLiveUIUtil.INSTANCE.setMarginVertical(viewGroup, fLIZIZ6, fLIZIZ6);
            viewGroup.getLayoutParams().width = i;
            viewGroup.getLayoutParams().height = i2;
        } else {
            getAppContext();
            float fLIZIZ7 = C496360JRv.LIZIZ(8.0f);
            GLiveUIUtil.INSTANCE.setMarginVertical(viewGroup, fLIZIZ7, fLIZIZ7);
            viewGroup.getLayoutParams().width = i;
            viewGroup.getLayoutParams().height = i2;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzx);
        if (this.mHasAuthInfo) {
            String string = getAppContext().getString(R.string.__res_0x7f1158c1, this.mName, this.mCard);
            Intrinsics.checkNotNullExpressionValue(string, "appContext.getString(R.s…ide_verify, mName, mCard)");
            String string2 = getAppContext().getString(R.string.__res_0x7f1158bf);
            Intrinsics.checkNotNullExpressionValue(string2, "appContext.getString(R.s…pp_g_live_guide_protocol)");
            SpannableString spannableString = new SpannableString(O.C(string, string2));
            final int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getMglPositiveTextColor());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.entrance.ui.GLiveGuideDialog.initMainPanel.1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    GLiveConfigHelper mCfgHelper$minigame_ext_live_stream_release = GLiveGuideDialog.this.getService().getMCfgHelper$minigame_ext_live_stream_release();
                    String string3 = GameSettings.BdpGameLiveConfig.GAME_LIVE_PROTOCOL.toString();
                    Intrinsics.checkNotNullExpressionValue(string3, "GAME_LIVE_PROTOCOL\n     …              .toString()");
                    String string4 = mCfgHelper$minigame_ext_live_stream_release.getString(string3, "");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(HostAppInfoUtil.getInstance().getHostString(1008, "sslocal"));
                    sb.append("://webview?url=");
                    sb.append(string4);
                    String strRelease = StringBuilderCache.release(sb);
                    Activity currentActivity = GLiveGuideDialog.this.getService().getAppContext().getCurrentActivity();
                    if (currentActivity != null) {
                        C491450J8y.LJIIIZ(GLiveGuideDialog.this.getService().getAppContext(), currentActivity, strRelease, null);
                    }
                }
            }, string.length(), string.length() + string2.length(), 17);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setGravity(8388627);
            textView.setText(spannableString);
            GLiveUIUtil gLiveUIUtil2 = GLiveUIUtil.INSTANCE;
            if (this.mIsLandscape) {
                getAppContext();
                fLIZIZ3 = C496360JRv.LIZIZ(12.0f);
            } else {
                getAppContext();
                fLIZIZ3 = C496360JRv.LIZIZ(20.0f);
            }
            gLiveUIUtil2.setMarginVertical(textView, 0.0f, fLIZIZ3);
            textView.setVisibility(0);
        }
    }

    private final void initBottomPart(View view, BdpCustomUiConfig bdpCustomUiConfig, JSONObject jSONObject) {
        String strOptString;
        float fLIZIZ;
        float fLIZIZ2;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzy);
        if (!this.mHasStartBtn) {
            textView.setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
            getAppContext();
            float fLIZIZ3 = C496360JRv.LIZIZ(bdpCustomUiConfig.getBdpCustomRadiusConfig().getBtnCornerRadius());
            GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
            textView.setBackground(gLiveUIUtil.createRoundedBg(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getMglPositiveColor()), new float[]{fLIZIZ3}));
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomUiConfig.getBdpCustomColorConfig().getPositiveItemNegativeTextColor()));
            if (this.mHasAuthInfo) {
                strOptString = getAppContext().getString(R.string.__res_0x7f1158c2);
            } else {
                strOptString = jSONObject.optString(GameSettings.BdpGameLiveConfig.GUIDE_BTN.toString(), getAppContext().getString(R.string.__res_0x7f1158be));
            }
            textView.setText(strOptString);
            if (this.mIsLandscape) {
                getAppContext();
                fLIZIZ = C496360JRv.LIZIZ(0.0f);
            } else {
                getAppContext();
                fLIZIZ = C496360JRv.LIZIZ(16.0f);
            }
            if (this.mIsLandscape) {
                getAppContext();
                fLIZIZ2 = C496360JRv.LIZIZ(12.0f);
            } else {
                getAppContext();
                fLIZIZ2 = C496360JRv.LIZIZ(16.0f);
            }
            gLiveUIUtil.setMarginVertical(textView, fLIZIZ, fLIZIZ2);
            textView.setVisibility(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qzp).setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        TextView textView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BdpCustomUiConfig hostUICfg = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
        JSONObject cfgFromHostFirst = this.service.getMCfgHelper$minigame_ext_live_stream_release().getCfgFromHostFirst();
        if (cfgFromHostFirst == null) {
            cfgFromHostFirst = new JSONObject();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d256a, viewGroup, false);
        getAppContext();
        float fLIZIZ = C496360JRv.LIZIZ(4.0f);
        GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
        float fLIZIZ2 = 0.0f;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(gLiveUIUtil.createRoundedBg(-1, new float[]{fLIZIZ, fLIZIZ, fLIZIZ, fLIZIZ, 0.0f, 0.0f, 0.0f, 0.0f}));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qzz), this);
        if (this.mIsLandscape) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qz6).setVisibility(8);
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qz5);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qz5).setVisibility(8);
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qz6);
        }
        textView.setVisibility(0);
        textView.setText(cfgFromHostFirst.optString(GameSettings.BdpGameLiveConfig.GUIDE_TITLE.toString(), getAppContext().getString(R.string.__res_0x7f1158c0)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.qz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.…g_live_guide_desc_layout)");
        TextView subTitleView = getSubTitleView((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this.mIsLandscape);
        if (!this.mIsLandscape) {
            getAppContext();
            fLIZIZ2 = C496360JRv.LIZIZ(8.0f);
        }
        gLiveUIUtil.setMarginTop(subTitleView, fLIZIZ2);
        subTitleView.setText(cfgFromHostFirst.optString(GameSettings.BdpGameLiveConfig.GUIDE_SUB_TITLE.toString(), getAppContext().getString(R.string.__res_0x7f1158b9)));
        if (this.mIsLandscape) {
            subTitleView.setMaxLines(1);
            subTitleView.setEllipsize(TextUtils.TruncateAt.END);
        } else {
            subTitleView.setMaxLines(UserPublishActiveness.INVALID_VALUE);
        }
        Intrinsics.checkNotNullExpressionValue(hostUICfg, "hostUICfg");
        initMainPanel(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, hostUICfg);
        initBottomPart(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, hostUICfg, cfgFromHostFirst);
        initDialogSize(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GLiveGuideDialog(Context appCtx, GameLiveServiceImpl service, BdpAnimationConfig animCfg, Function1<? super Integer, Unit> onOpenLiveActed) {
        super(appCtx);
        Intrinsics.checkNotNullParameter(appCtx, "appCtx");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(animCfg, "animCfg");
        Intrinsics.checkNotNullParameter(onOpenLiveActed, "onOpenLiveActed");
        this.service = service;
        this.animCfg = animCfg;
        this.onOpenLiveActed = onOpenLiveActed;
        this.mStartType = "";
        this.mOpenLiveResultCode = -63;
    }

    public static final class Companion {
        public final GLiveGuideDialog newInst(GameLiveServiceImpl service, String startType, BdpAnimationConfig animCfg, String str, String str2, Function1<? super Integer, Unit> onActed) {
            Intrinsics.checkNotNullParameter(service, "service");
            Intrinsics.checkNotNullParameter(startType, "startType");
            Intrinsics.checkNotNullParameter(animCfg, "animCfg");
            Intrinsics.checkNotNullParameter(onActed, "onActed");
            GLiveGuideDialog gLiveGuideDialog = new GLiveGuideDialog(service.getAppContext().getApplicationContext(), service, animCfg, onActed);
            Bundle bundle = new Bundle();
            bundle.putString("key_start_type", startType);
            bundle.putString("key_name", str);
            bundle.putString("key_card", str2);
            gLiveGuideDialog.setArguments(bundle);
            return gLiveGuideDialog;
        }
    }
}
