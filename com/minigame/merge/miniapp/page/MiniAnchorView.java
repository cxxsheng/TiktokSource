package com.minigame.merge.miniapp.page;

import X.C0XNL;
import X.C482310Ip0;
import X.C496360JRv;
import Y.ACListenerS4S0300000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig;
import com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorService;
import com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.minigame.merge.miniapp.page.MiniAnchorView;
import com.minigame.merge.option.share.ShareInfoModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniAnchorView extends AppCompatButton {
    public BdpAppContext a;

    public final void LJI() {
        int i;
        int i2;
        BdpAppContext bdpAppContext = this.a;
        BdpAppContext bdpAppContext2 = null;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            bdpAppContext = null;
        }
        if (bdpAppContext.getAppInfo() != null) {
            BdpAppContext bdpAppContext3 = this.a;
            if (bdpAppContext3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                bdpAppContext3 = null;
            }
            if (bdpAppContext3.getAppInfo().getSchemeInfo() != null) {
                BdpAnchorService bdpAnchorService = (BdpAnchorService) BdpManager.getInst().getService(BdpAnchorService.class);
                BdpAppContext bdpAppContext4 = this.a;
                if (bdpAppContext4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                    bdpAppContext4 = null;
                }
                final BdpAnchorConfig anchorConfig = bdpAnchorService.getAnchorConfig(bdpAppContext4);
                if (anchorConfig == null) {
                    setVisibility(4);
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.05jR
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, ViewOnClickListenerC1476205jR.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(ViewOnClickListenerC1476205jR viewOnClickListenerC1476205jR, View view) {
                        final SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(viewOnClickListenerC1476205jR.a.getContext(), "liveAuthorize");
                        BdpAppContext bdpAppContext5 = viewOnClickListenerC1476205jR.a.a;
                        String simpleName = null;
                        if (bdpAppContext5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                            bdpAppContext5 = null;
                        }
                        final String str = ((UserInfoManager) bdpAppContext5.getService(UserInfoManager.class)).getHostClientUserInfo().LJI;
                        BdpAppContext bdpAppContext6 = viewOnClickListenerC1476205jR.a.a;
                        if (bdpAppContext6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                            bdpAppContext6 = null;
                        }
                        Activity currentActivity = bdpAppContext6.getCurrentActivity();
                        if (currentActivity != null && anchorConfig.needShowAuthDialog() && !sharedPreferencesLIZIZ.getBoolean(str, false)) {
                            final HashMap<String, String> authDialogText = anchorConfig.getAuthDialogText();
                            Intrinsics.checkNotNull(authDialogText);
                            final BdpAnchorConfig.PopupWindowListener popupWindowListener = anchorConfig.getPopupWindowListener();
                            Intrinsics.checkNotNull(popupWindowListener);
                            final HashMap<String, String> map = new HashMap<>();
                            BdpAppContext bdpAppContext7 = viewOnClickListenerC1476205jR.a.a;
                            if (bdpAppContext7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                                bdpAppContext7 = null;
                            }
                            String appId = bdpAppContext7.getAppInfo().getAppId();
                            if (appId == null) {
                                appId = "";
                            }
                            map.put(Constants.APP_ID, appId);
                            popupWindowListener.onShow(map);
                            final Dialog dialog = new Dialog(currentActivity, R.style.mgl_i_dialog);
                            View viewInflate = LayoutInflater.from(viewOnClickListenerC1476205jR.a.getContext()).inflate(R.layout.__res_0x7f0d25a8, (ViewGroup) null);
                            dialog.setContentView(viewInflate);
                            dialog.setCancelable(false);
                            dialog.setCanceledOnTouchOutside(false);
                            SpannableString spannableString = new SpannableString(authDialogText.get("linkText"));
                            final MiniAnchorView miniAnchorView = viewOnClickListenerC1476205jR.a;
                            ClickableSpan clickableSpan = new ClickableSpan() { // from class: X.0J8Q
                                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                                public final void updateDrawState(TextPaint ds) {
                                    Intrinsics.checkNotNullParameter(ds, "ds");
                                    ds.setUnderlineText(false);
                                }

                                @Override // android.text.style.ClickableSpan
                                public final void onClick(View view2) {
                                    Intrinsics.checkNotNullParameter(view2, "view");
                                    ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(miniAnchorView.getContext(), authDialogText.get("linkAddr"), authDialogText.get("linkText"), false);
                                }
                            };
                            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(authDialogText.get("linkColor")));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, 0, spannableString.length(), 33);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, spannableString.length(), 33);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                            spannableStringBuilder.append((CharSequence) authDialogText.get("prePlainText"));
                            spannableStringBuilder.append((CharSequence) spannableString);
                            spannableStringBuilder.append((CharSequence) authDialogText.get("postPlainText"));
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqx);
                            String str2 = authDialogText.get("gravity");
                            Intrinsics.checkNotNull(str2);
                            textView.setGravity(Integer.parseInt(str2));
                            textView.setMovementMethod(LinkMovementMethod.getInstance());
                            textView.setText(spannableStringBuilder);
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
                            textView.setTextSize(1, 14.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nre).setVisibility(8);
                            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqv);
                            textView2.setText(C496360JRv.LJIIJJI(R.string.__res_0x7f11592d));
                            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
                            textView2.setTextSize(1, 15.0f);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS4S0300000_2(dialog, popupWindowListener, map, 37));
                            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqw);
                            textView3.setText(C496360JRv.LJIIJJI(R.string.__res_0x7f11592e));
                            textView3.getPaint().setFakeBoldText(true);
                            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                            textView3.setTextSize(1, 15.0f);
                            final MiniAnchorView miniAnchorView2 = viewOnClickListenerC1476205jR.a;
                            final BdpAnchorConfig bdpAnchorConfig = anchorConfig;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: X.05JJ
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, C05JJ.class.getName());
                                        LIZ(this, view2);
                                    }
                                }

                                public static void LIZ(C05JJ c05jj, View view2) {
                                    String simpleName2;
                                    dialog.dismiss();
                                    sharedPreferencesLIZIZ.edit().putBoolean(str, true).apply();
                                    popupWindowListener.onConfirm(map);
                                    miniAnchorView2.LJFF(bdpAnchorConfig);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(c05jj.toString());
                                            sb.append(',');
                                            if (view2 == null) {
                                                simpleName2 = null;
                                            } else {
                                                simpleName2 = view2.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName2);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.mi.me.m.pag.MiniAnchorView$update$1$2", "com_minigame_merge_miniapp_page_MiniAnchorView$update$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
                        } else {
                            viewOnClickListenerC1476205jR.a.LJFF(anchorConfig);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1476205jR.toString());
                                sb.append(',');
                                if (view != null) {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.pag.MiniAnchorView$update$1", "com_minigame_merge_miniapp_page_MiniAnchorView$update$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    BdpAppContext bdpAppContext5 = this.a;
                    if (bdpAppContext5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                    } else {
                        bdpAppContext2 = bdpAppContext5;
                    }
                    if (bdpAppContext2.getAppInfo().isLandScape()) {
                        i2 = R.dimen.__res_0x7f070771;
                    } else {
                        i2 = R.dimen.__res_0x7f070772;
                    }
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = getResources().getDimensionPixelSize(i2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
                }
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(anchorConfig.getBackgroundColor());
                gradientDrawable.setCornerRadius(LIZJ(Float.valueOf(27.0f)));
                setBackground(gradientDrawable);
                CharSequence title = anchorConfig.getTitle();
                if (TextUtils.isEmpty(title)) {
                    if (TextUtils.equals(anchorConfig.getAction(), "ADD")) {
                        title = C496360JRv.LJIIJJI(R.string.__res_0x7f11593a);
                    } else if (TextUtils.equals(anchorConfig.getAction(), "REMOVE")) {
                        title = C496360JRv.LJIIJJI(R.string.__res_0x7f11593e);
                    } else {
                        title = anchorConfig.getAction();
                    }
                }
                setText(title);
                if (!Intrinsics.areEqual("ADD", anchorConfig.getAction()) && !Intrinsics.areEqual("REMOVE", anchorConfig.getAction()) && !Intrinsics.areEqual("REPLACE", anchorConfig.getAction())) {
                    setVisibility(8);
                    return;
                }
                setVisibility(0);
                if (!Intrinsics.areEqual("ADD", anchorConfig.getAction()) && !Intrinsics.areEqual("REPLACE", anchorConfig.getAction())) {
                    i = R.drawable.__res_0x7f0847f3;
                } else {
                    i = R.drawable.__res_0x7f0847f2;
                }
                setCompoundDrawablesWithIntrinsicBounds(i, 0, 0, 0);
                return;
            }
        }
        setVisibility(4);
    }

    public final void setAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.a = appContext;
    }

    public final int LIZJ(Number number) {
        getContext();
        return (int) C496360JRv.LIZIZ(number.floatValue());
    }

    public final void LIZIZ(final BdpAnchorConfig bdpAnchorConfig) {
        BdpAppContext bdpAppContext = this.a;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            bdpAppContext = null;
        }
        ((ShareService) bdpAppContext.getService(ShareService.class)).getShareInfo(bdpAnchorConfig.getChannel(), false, new ShareService.OnGetShareInfoListener() { // from class: com.minigame.merge.miniapp.page.MiniAnchorView$getAnchorShareInfo$1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
            public final void onFail(String errMsg) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                this.LIZ.LJ("fail", bdpAnchorConfig.getChannel());
                BdpAppContext bdpAppContext2 = this.LIZ.a;
                if (bdpAppContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                    bdpAppContext2 = null;
                }
                BasicUiService basicUiService = (BasicUiService) bdpAppContext2.getService(BasicUiService.class);
                String strLJIIJJI = C496360JRv.LJIIJJI(R.string.__res_0x7f11593f);
                Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getString(R.string.micro…_request_share_info_fail)");
                basicUiService.showToast(strLJIIJJI, 0L);
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.OnGetShareInfoListener
            public final void onSuccess(JSONObject result) throws JSONException {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpAppContext bdpAppContext2 = this.LIZ.a;
                if (bdpAppContext2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
                    bdpAppContext2 = null;
                }
                BdpPool.runOnMain(new ALambdaS285S0300000_11(this.LIZ, bdpAnchorConfig, ShareInfoModel.parse(bdpAppContext2, result), 37));
            }
        });
    }

    public final void LIZ(int i) {
        BdpAnchorService bdpAnchorService = (BdpAnchorService) BdpManager.getInst().getService(BdpAnchorService.class);
        BdpAppContext bdpAppContext = this.a;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            bdpAppContext = null;
        }
        if (bdpAnchorService.getAnchorConfig(bdpAppContext) != null) {
            if (i != 2 && i != 3 && i != 100 && i != 101) {
                return;
            }
            setVisibility(4);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.pag.min143", "com_minigame_merge_miniapp_page_MiniAnchorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJFF(final BdpAnchorConfig bdpAnchorConfig) {
        BdpAppContext bdpAppContext = null;
        if (Intrinsics.areEqual("REPLACE", bdpAnchorConfig.getAction())) {
            BdpAppContext bdpAppContext2 = this.a;
            if (bdpAppContext2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            } else {
                bdpAppContext = bdpAppContext2;
            }
            Activity currentActivity = bdpAppContext.getCurrentActivity();
            if (currentActivity != null) {
                BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
                builder.setParams("");
                builder.setTitle("");
                builder.setContent(bdpAnchorConfig.getReplaceTitle());
                builder.showCancel(true);
                builder.setCancelText(C496360JRv.LJIIJJI(R.string.__res_0x7f115a59));
                builder.setCancelColor("");
                builder.setConfirmText(C496360JRv.LJIIJJI(R.string.__res_0x7f11593a));
                builder.setConfirmColor("");
                ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).showModal(currentActivity, builder.build(), new BdpShowModalCallback() { // from class: X.0J8V
                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onCancelClick() {
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onConfirmClickWithContent(String str) {
                        BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final /* synthetic */ void onShow() {
                        BdpShowModalCallback.CC.$default$onShow(this);
                    }

                    @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                    public final void onConfirmClick() {
                        this.LIZ.LIZIZ(bdpAnchorConfig);
                    }
                });
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("ADD", bdpAnchorConfig.getAction())) {
            LIZIZ(bdpAnchorConfig);
        } else {
            if (!StringsKt__StringsJVMKt.endsWith$default("REMOVE", bdpAnchorConfig.getAction(), false, 2, null) || !LIZLLL(null, bdpAnchorConfig)) {
                return;
            }
            setVisibility(4);
        }
    }

    public final void LJ(String str, String str2) {
        BdpAppContext bdpAppContext = this.a;
        if (bdpAppContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAppContext");
            bdpAppContext = null;
        }
        C482310Ip0.LJJIZ(bdpAppContext, UGCMonitor.TYPE_VIDEO, "inside", str2, "douyin", str, "", "", 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAnchorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setId(R.id.q13);
        SceneContextHookUtil.setViewInvokePoint(this, "com.minigame.merge.miniapp.page.MiniAnchorView.<init>()");
        setBackgroundResource(R.drawable.__res_0x7f0847f4);
        setCompoundDrawablesWithIntrinsicBounds(R.drawable.__res_0x7f0847f2, 0, 0, 0);
        setCompoundDrawablePadding(LIZJ(4));
        setGravity(17);
        setElevation(LIZJ(12));
        setPadding(LIZJ(24), 0, LIZJ(24), 0);
        setSingleLine(true);
        setStateListAnimator(null);
        setText(getResources().getString(R.string.__res_0x7f11593a));
        setAllCaps(false);
        setTextColor(ResUtils.getColor(R.color.__res_0x7f061372));
        setTextSize(15.0f);
        BdpPool.execute(new Runnable() { // from class: X.0J8U
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                final MiniAnchorView miniAnchorView = this.a;
                BdpPool.postMain(new Runnable() { // from class: X.0J8W
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        miniAnchorView.setTypeface(typefaceDefaultFromStyle);
                    }
                });
            }
        });
        setVisibility(4);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.minigame.merge.option.share.ShareInfoModel r10, final com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.page.MiniAnchorView.LIZLLL(com.minigame.merge.option.share.ShareInfoModel, com.bytedance.minigame.merge.app.miniapp.bdpservice.anchor.BdpAnchorConfig):boolean");
    }
}
