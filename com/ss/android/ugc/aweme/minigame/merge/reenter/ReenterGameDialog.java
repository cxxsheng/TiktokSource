package com.ss.android.ugc.aweme.minigame.merge.reenter;

import X.C0IZ9;
import X.C0JMH;
import X.C0JML;
import X.C1261570ipE;
import X.C473260IaP;
import X.C496360JRv;
import X.C818860VxZ;
import X.RunnableC1801020wrJ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS72S0100000_35;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomUiConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.aweme.AwemeService;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.minigame.merge.reenter.ReenterGameDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.Constants;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public class ReenterGameDialog extends Dialog {
    public int countOfClickFollowOfficialAccount;
    public boolean isCheckOfficialAccount;
    public boolean isCheckSubscribe;
    public final Activity mActivity;
    public final String mAwemeSecId;
    public final String mAwemeUid;
    public final BdpAppContext mBdpAppContext;
    public final int mDialogType;
    public boolean mIsNeedShowOfficialAccountView;
    public final boolean mIsNeedShowSubscribe;
    public final C0JMH mListener;
    public int mSubscribeAction;
    public final String mSubscribeTemplateId;

    public void com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void openAwemeUserProfile() {
        ((AwemeService) this.mBdpAppContext.getService(AwemeService.class)).openAwemeUserProfile(this.mActivity, this.mAwemeUid, this.mAwemeSecId, false, new FollowAwemeCallback() { // from class: X.0wrP
            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFailure(int i, String str) {
            }

            @Override // com.byted.mgl.merge.service.api.aweme.FollowAwemeCallback
            public final void onFollowAwemeResult(Boolean bool) {
            }
        });
    }

    private void initView() {
        float fLIZIZ;
        final View viewInflate = LayoutInflater.from(this.mActivity).inflate(R.layout.__res_0x7f0d2552, (ViewGroup) null);
        setContentView(viewInflate);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ra8).setVisibility(8);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ra__res_0x7f0a72d3);
        textView.setText(R.string.__res_0x7f114b0c);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveItemNegativeTextColor()));
        GradientDrawable gradientDrawable = (GradientDrawable) textView.getBackground();
        gradientDrawable.setCornerRadius(C496360JRv.LIZIZ(4.0f));
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rbc);
        textView2.setText(R.string.__res_0x7f114b09);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getNegativeTextColor()));
        GradientDrawable gradientDrawable2 = (GradientDrawable) textView2.getBackground();
        gradientDrawable2.setCornerRadius(C496360JRv.LIZIZ(4.0f));
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getNegativeColor()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS72S0100000_35(this, 35));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS72S0100000_35(this, 36));
        final RoundedImageView roundedImageView = (RoundedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ra__res_0x7f0a72d4);
        final TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rba);
        final TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rbg);
        final float integer = this.mActivity.getResources().getInteger(R.integer.__res_0x7f0b00bd) / this.mActivity.getResources().getInteger(R.integer.__res_0x7f0b00be);
        TimonTransmit.android_view_View_post(viewInflate, new Runnable() { // from class: X.0JSJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.f.mActivity.getResources().getConfiguration().orientation == 2) {
                    viewInflate.getLayoutParams().width = (int) C496360JRv.LIZIZ(this.f.mActivity.getResources().getInteger(R.integer.__res_0x7f0b00be));
                    viewInflate.setX((DevicesUtil.getScreenWidth(this.f.mActivity) - r1) / 2);
                }
                int measuredWidth = (int) (viewInflate.getMeasuredWidth() * integer);
                if (viewInflate.getMeasuredHeight() > measuredWidth) {
                    viewInflate.getLayoutParams().height = measuredWidth;
                }
                textView3.setMaxWidth((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ra__res_0x7f0a72d4).getMeasuredWidth() - roundedImageView.getMeasuredWidth()) - textView4.getMeasuredWidth());
                ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
                layoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams);
            }
        });
        roundedImageView.setBorderColor(-1);
        roundedImageView.setBorderWidth(C496360JRv.LIZIZ(2.0f));
        int microAppLogoCornerRadiusRatio = (int) (roundedImageView.getLayoutParams().height * BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio());
        if (BdpCustomUiConfig.getMicroAppLogoCornerRadiusRatio() == 0.5d) {
            roundedImageView.setIsOval(true);
        } else {
            roundedImageView.setCornerRadius(microAppLogoCornerRadiusRatio);
        }
        TimonTransmit.android_app_Activity_runOnUiThread(this.mActivity, new RunnableC1801020wrJ(this, roundedImageView));
        textView3.setText(this.mBdpAppContext.getAppInfo().getAppName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ");
        sb.append(getContext().getResources().getString(R.string.__res_0x7f114b0f));
        sb.append(Constants.COLON_SEPARATOR);
        textView4.setText(StringBuilderCache.release(sb));
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rbe);
        int iLIZIZ = (int) C496360JRv.LIZIZ(32.0f);
        int iLIZIZ2 = (int) C496360JRv.LIZIZ(32.0f);
        boolean z = this.mIsNeedShowOfficialAccountView;
        if (z && this.mIsNeedShowSubscribe) {
            initOptionView(this.mActivity, frameLayout, textView);
        } else {
            if (this.mIsNeedShowSubscribe) {
                initSubscribeView(this.mActivity, frameLayout);
                fLIZIZ = C496360JRv.LIZIZ(67.0f);
            } else if (z) {
                initAwemeAccountView(this.mActivity, frameLayout);
                fLIZIZ = C496360JRv.LIZIZ(67.0f);
            } else {
                ((C0JML) this.mListener).LIZ(null, this.mDialogType);
                return;
            }
            iLIZIZ2 = (int) fLIZIZ;
        }
        frameLayout.setPadding(0, iLIZIZ, 0, iLIZIZ2 + frameLayout.getPaddingBottom());
        Window window = getWindow();
        if (window != null) {
            if (TextUtils.equals(DevicesUtil.getBrand().toLowerCase(), "huawei") && this.mBdpAppContext.getAppInfo().isGame()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window, 1024, 1024);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2822);
            }
            window.setLayout(-1, -2);
            window.setGravity(80);
            window.setWindowAnimations(R.style.mgl_i_anim_dialog_bottom);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ReenterGameDialog reenterGameDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(reenterGameDialog, false);
        }
        reenterGameDialog.com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ReenterGameDialog reenterGameDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(reenterGameDialog, true);
        }
        reenterGameDialog.com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ReenterGameDialog reenterGameDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(reenterGameDialog, false);
        }
        reenterGameDialog.com_ss_android_ugc_aweme_minigame_merge_reenter_ReenterGameDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (!this.mIsNeedShowOfficialAccountView && !this.mIsNeedShowSubscribe) {
                ((C0JML) this.mListener).LIZ(null, this.mDialogType);
                return;
            }
            this.isCheckSubscribe = this.mIsNeedShowSubscribe;
            setCanceledOnTouchOutside(false);
            setCancelable(false);
            initView();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.ree1.ree3", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            dismiss();
            ((C0JML) this.mListener).LIZ(null, this.mDialogType);
            AppBrandLogger.e("ReenterGameDialog", th);
        }
    }

    private void initSubscribeView(Activity activity, FrameLayout frameLayout) {
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1ff4, frameLayout);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.au9)).setText(R.string.__res_0x7f114b0e);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.au3)).setText(R.string.__res_0x7f114b0d);
    }

    private void initAwemeAccountView(Activity activity, FrameLayout frameLayout) {
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1ff4, frameLayout);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.au9)).setText(R.string.__res_0x7f114b0b);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.au3);
        textView.setText(R.string.__res_0x7f114b0a);
        SpannableString spannableStringValueOf = SpannableString.valueOf(C496360JRv.LJIIJJI(R.string.__res_0x7f114b0b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ClickableSpan() { // from class: X.0wrK
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                ReenterGameDialog reenterGameDialog = this.a;
                reenterGameDialog.countOfClickFollowOfficialAccount++;
                reenterGameDialog.openAwemeUserProfile();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
                textPaint.setUnderlineText(false);
            }
        }, 0, 6, 33);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
        textView.setText(spannableStringValueOf);
    }

    private void initOptionView(Activity activity, FrameLayout frameLayout, final TextView textView) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E8E8E8");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        BdpCustomUiConfig hostCustomUiConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig();
        gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(hostCustomUiConfig.getBdpCustomColorConfig().getNegativeCheckboxColor()));
        gradientDrawable2.setStroke((int) C496360JRv.LIZIZ(1.0f), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, gradientDrawable);
        stateListDrawable.addState(new int[]{-16842912}, gradientDrawable2);
        View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d1ff3, frameLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.no_);
        CheckBox checkBox = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.nku);
        checkBox.setBackground(stateListDrawable);
        final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.nky);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox, new CompoundButton.OnCheckedChangeListener() { // from class: X.0wrM
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    this.c.isCheckOfficialAccount = true;
                    imageView.setVisibility(0);
                } else {
                    this.c.isCheckOfficialAccount = false;
                    imageView.setVisibility(8);
                }
                ReenterGameDialog reenterGameDialog = this.c;
                if (!reenterGameDialog.isCheckSubscribe && !reenterGameDialog.isCheckOfficialAccount) {
                    textView.setEnabled(false);
                } else {
                    textView.setEnabled(true);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(checkBox, 3149));
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.noa);
        checkBox.setChecked(this.isCheckOfficialAccount);
        SpannableString spannableStringValueOf = SpannableString.valueOf(C496360JRv.LJIIJJI(R.string.__res_0x7f114b0b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, new ClickableSpan() { // from class: X.0wrL
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                ReenterGameDialog reenterGameDialog = this.a;
                reenterGameDialog.countOfClickFollowOfficialAccount++;
                reenterGameDialog.openAwemeUserProfile();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
                textPaint.setUnderlineText(false);
            }
        }, 0, 6, 33);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
        textView2.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
        textView2.setText(spannableStringValueOf);
        textView2.setTextSize(16.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.npa);
        CheckBox checkBox2 = (CheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nkw);
        GradientDrawable gradientDrawable3 = new GradientDrawable();
        gradientDrawable3.setShape(1);
        gradientDrawable3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(BdpCustomUiConfig.getPositiveColor()));
        GradientDrawable gradientDrawable4 = new GradientDrawable();
        gradientDrawable4.setShape(1);
        gradientDrawable4.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(hostCustomUiConfig.getBdpCustomColorConfig().getNegativeCheckboxColor()));
        gradientDrawable4.setStroke((int) C496360JRv.LIZIZ(1.0f), iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        StateListDrawable stateListDrawable2 = new StateListDrawable();
        stateListDrawable2.addState(new int[]{android.R.attr.state_checked}, gradientDrawable3);
        stateListDrawable2.addState(new int[]{-16842912}, gradientDrawable4);
        checkBox2.setBackground(stateListDrawable2);
        final ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nkz);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(checkBox2, new CompoundButton.OnCheckedChangeListener() { // from class: X.0wrN
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    this.c.isCheckSubscribe = true;
                    imageView2.setVisibility(0);
                } else {
                    this.c.isCheckSubscribe = false;
                    imageView2.setVisibility(8);
                }
                ReenterGameDialog reenterGameDialog = this.c;
                if (!reenterGameDialog.isCheckSubscribe && !reenterGameDialog.isCheckOfficialAccount) {
                    textView.setEnabled(false);
                } else {
                    textView.setEnabled(true);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(checkBox2, 3148));
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nob);
        checkBox2.setChecked(this.isCheckSubscribe);
        textView3.setText(C496360JRv.LJIIJJI(R.string.__res_0x7f114b0e));
        textView3.setTextSize(16.0f);
    }

    public void mpReenterDialogResult(int i, boolean z, boolean z2, int i2, String str) {
        String str2;
        if (i == 1) {
            str2 = "first_dialog";
        } else {
            str2 = "active_dialog";
        }
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_reenter_dialog_done", this.mBdpAppContext, null, null);
        c473260IaPLIZ.LIZ.kv("dialog_type", str2);
        c473260IaPLIZ.LIZ.kv("official_account_check", Boolean.valueOf(z2));
        c473260IaPLIZ.LIZ.kv("game_assistant_check", Boolean.valueOf(z));
        c473260IaPLIZ.LIZ.kv("open_aweme_profile_account", Integer.valueOf(i2));
        c473260IaPLIZ.LIZ.kv("dialog_result", str);
        c473260IaPLIZ.LIZ();
    }

    public ReenterGameDialog(BdpAppContext bdpAppContext, Activity activity, String str, String str2, boolean z, boolean z2, String str3, int i, int i2, C0JMH c0jmh) {
        super(activity, R.style.mgl_i_dialog);
        this.mBdpAppContext = bdpAppContext;
        this.mActivity = activity;
        this.mAwemeSecId = str;
        this.mAwemeUid = str2;
        this.mIsNeedShowOfficialAccountView = z;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            this.mIsNeedShowOfficialAccountView = false;
        }
        this.mIsNeedShowSubscribe = z2;
        this.mSubscribeTemplateId = str3;
        this.mSubscribeAction = i;
        this.mDialogType = i2;
        this.mListener = c0jmh;
    }
}
