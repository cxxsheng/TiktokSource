package com.tt.miniapp.titlemenu;

import X.C0XNL;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.secrecy.ui.SecrecyUIHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class BdpNewMenuDialog extends MenuDialog {
    public TextView company;
    public final String companyName;

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public void addTrustView(ViewGroup viewGroup) {
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public List<BdpMenuItem<BdpAppContext>> createDefaultItemList() {
        return new ArrayList();
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public int getBackgroundColor() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EFEFEF");
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public List<String> getEssentialMenuItemIdList() {
        return new ArrayList();
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public float getBackgroundCorner() {
        return UIUtils.dip2Px(getContext(), 12.0f);
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public View getOneLine(Context context) {
        View view = new View(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new LinearLayout.LayoutParams(-1, 1));
        view.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        view.setAlpha(0.1f);
        return view;
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public View getSecrecyTipView(Context context) {
        final BdpMenuItem menuItemById = getMenuItemById("setting");
        if (menuItemById != null && ((SecrecyUIHelper) this.mAppContext.getService(SecrecyUIHelper.class)).getShownEntity() != null) {
            View viewCreateNewSecrecyTipView = ((SecrecyUIHelper) this.mAppContext.getService(SecrecyUIHelper.class)).createNewSecrecyTipView(context, this.useNewMenuDialog);
            if (viewCreateNewSecrecyTipView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCreateNewSecrecyTipView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpNewMenuDialog$getSecrecyTipView$1$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1__onClick$___twin___(View view) {
                        menuItemById.onItemClick();
                    }

                    public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpNewMenuDialog$getSecrecyTipView$1$1 bdpNewMenuDialog$getSecrecyTipView$1$1, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpNewMenuDialog$getSecrecyTipView$1$1, view);
                        } else {
                            OperateMonitor.onClick(view, bdpNewMenuDialog$getSecrecyTipView$1$1.getClass().getName());
                            com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpNewMenuDialog$getSecrecyTipView$1$1, view);
                        }
                    }

                    public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpNewMenuDialog$getSecrecyTipView$1$1 bdpNewMenuDialog$getSecrecyTipView$1$1, View view) {
                        String simpleName;
                        bdpNewMenuDialog$getSecrecyTipView$1$1.com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(bdpNewMenuDialog$getSecrecyTipView$1$1.toString());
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
                            CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpNewMenuDialog$getSecrecyTipView$1$1", "com_tt_miniapp_titlemenu_BdpNewMenuDialog$getSecrecyTipView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            }
            return viewCreateNewSecrecyTipView;
        }
        return null;
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public View getBottomView(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView = new TextView(context);
        if (!this.useNewMenuDialog) {
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 48.0f));
            layoutParams.topMargin = (int) UIUtils.dip2Px(context, 20.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
            textView.setBackgroundColor(-1);
            textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            textView.setTextSize(16.0f);
            textView.setText(context.getString(R.string.__res_0x7f115a29));
            textView.setGravity(17);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpNewMenuDialog.getBottomView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1__onClick$___twin___(View view) {
                    BdpNewMenuDialog.this.dismiss();
                    EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_more_selected_btn_click", BdpNewMenuDialog.this.mAppContext, null, null);
                    builder.kv("btn_type", "cancel");
                    builder.flush();
                }

                public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpNewMenuDialog$getBottomView$1", "com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return textView;
        }
        final BdpMenuDialogBottomButtonConfig menuDialogBottomButtonConfig = ((BdpMenuService) BdpManager.getInst().getService(BdpMenuService.class)).getMenuDialogBottomButtonConfig(this.mAppContext);
        Intrinsics.checkNotNullExpressionValue(menuDialogBottomButtonConfig, "getInst().getService(Bdp…ButtonConfig(mAppContext)");
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 44.0f));
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(context, 16.0f);
        layoutParams2.rightMargin = (int) UIUtils.dip2Px(context, 16.0f);
        layoutParams2.topMargin = (int) UIUtils.dip2Px(context, 26.0f);
        layoutParams2.bottomMargin = (int) UIUtils.dip2Px(context, 12.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(menuDialogBottomButtonConfig.getTextColor()));
        textView.setTextSize(15.0f);
        textView.setText(menuDialogBottomButtonConfig.getText());
        textView.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpNewMenuDialog.getBottomView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2__onClick$___twin___(View view) {
                EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_more_selected_btn_click", BdpNewMenuDialog.this.mAppContext, null, null);
                builder.kv("btn_type", "cancel");
                builder.flush();
                menuDialogBottomButtonConfig.getOnClickListener();
            }

            public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpNewMenuDialog$getBottomView$2", "com_tt_miniapp_titlemenu_BdpNewMenuDialog$getBottomView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (menuDialogBottomButtonConfig.isVisible()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        GradientDrawable gradientDrawable = new GradientDrawable();
        float fDip2Px = UIUtils.dip2Px(context, 2.0f);
        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(menuDialogBottomButtonConfig.getBackgroundColor()));
        textView.setBackground(gradientDrawable);
        return textView;
    }

    @Override // com.tt.miniapp.titlemenu.MenuDialog
    public View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LinearLayout linearLayout = new LinearLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(context, 72.0f)));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        linearLayout.setPadding((int) UIUtils.dip2Px(context, 14.0f), 0, 0, 0);
        RoundedImageView roundedImageView = new RoundedImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(roundedImageView, new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 40.0f), (int) UIUtils.dip2Px(context, 40.0f)));
        roundedImageView.setIsOval(true);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(roundedImageView, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpNewMenuDialog$getTopView$icon$1$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1__onClick$___twin___(View view) {
                BdpMenuItem menuItemById = this.this$0.getMenuItemById("about");
                if (menuItemById != null) {
                    menuItemById.onItemClick();
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BdpNewMenuDialog$getTopView$icon$1$1 bdpNewMenuDialog$getTopView$icon$1$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpNewMenuDialog$getTopView$icon$1$1, view);
                } else {
                    OperateMonitor.onClick(view, bdpNewMenuDialog$getTopView$icon$1$1.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(bdpNewMenuDialog$getTopView$icon$1$1, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BdpNewMenuDialog$getTopView$icon$1$1 bdpNewMenuDialog$getTopView$icon$1$1, View view) {
                String simpleName;
                bdpNewMenuDialog$getTopView$icon$1$1.com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(bdpNewMenuDialog$getTopView$icon$1$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpNewMenuDialog$getTopView$icon$1$1", "com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$icon$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.mAppContext.getAppInfo().getIcon());
        bdpLoadImageOptions.into(roundedImageView);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(context, bdpLoadImageOptions);
        linearLayout.addView(roundedImageView);
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setGravity(3);
        LinearLayout linearLayout3 = new LinearLayout(context);
        linearLayout3.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, new LinearLayout.LayoutParams(-2, -2));
        linearLayout3.setOrientation(0);
        TextView textView = new TextView(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.leftMargin = (int) UIUtils.dip2Px(context, 8.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setTextSize(17.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setText(this.mAppContext.getAppInfo().getAppName());
        linearLayout3.addView(textView);
        addTrustView(linearLayout3);
        ImageView imageView = new ImageView(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new LinearLayout.LayoutParams((int) UIUtils.dip2Px(context, 20.0f), (int) UIUtils.dip2Px(context, 14.0f)));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageDrawable(context.getDrawable(R.drawable.__res_0x7f0846cc));
        imageView.setContentDescription(ResUtils.getString(R.string.__res_0x7f110cbf));
        linearLayout3.addView(imageView);
        linearLayout2.addView(linearLayout3);
        TextView textView2 = new TextView(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.leftMargin = (int) UIUtils.dip2Px(context, 8.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
        textView2.setTextSize(12.0f);
        textView2.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView2.setAlpha(0.6f);
        textView2.setText(this.companyName);
        linearLayout2.addView(textView2);
        linearLayout.addView(linearLayout2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new View.OnClickListener() { // from class: com.tt.miniapp.titlemenu.BdpNewMenuDialog.getTopView.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1__onClick$___twin___(View view) {
                BdpMenuItem menuItemById = BdpNewMenuDialog.this.getMenuItemById("about");
                if (menuItemById != null) {
                    menuItemById.onItemClick();
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2437501 viewOnClickListenerC2437501, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437501, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2437501.getClass().getName());
                    com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437501, view);
                }
            }

            public static void com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2437501 viewOnClickListenerC2437501, View view) {
                String simpleName;
                viewOnClickListenerC2437501.com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2437501.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tit2.BdpNewMenuDialog$getTopView$1", "com_tt_miniapp_titlemenu_BdpNewMenuDialog$getTopView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        linearLayout.requestLayout();
        return linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BdpNewMenuDialog(BdpAppContext appContext, int i, boolean z, String companyName) {
        super(appContext, i, z);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        this.companyName = companyName;
    }
}
