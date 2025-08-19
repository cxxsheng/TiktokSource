package com.tt.miniapp.trust;

import X.C0XNL;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterDialog;
import com.bytedance.bdp.serviceapi.hostimpl.ui.util.WindowAdapterUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.util.LargeFontModeUtil;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ServerGuranteeDetailDialog extends WindowAdapterDialog {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public TrustExtra trustExtra;
    public List<String> trustQuotasContent;

    private final void buildItemView() throws Throwable {
        int quotas;
        int quotasMeet;
        boolean z;
        Drawable drawable;
        boolean z2;
        int quotas2;
        int quotasMeet2;
        int size = BdpTrustUITextConfigHelper.INSTANCE.getQuotaTextConfig().size();
        if (this.trustQuotasContent == null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f115906));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f115907));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f115908));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f115909));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f11590a));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f11590b));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f1158ff));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f115900));
            arrayList.add(this.appContext.getApplicationContext().getString(R.string.__res_0x7f115901));
            this.trustQuotasContent = arrayList;
        }
        List<String> list = this.trustQuotasContent;
        Intrinsics.checkNotNull(list);
        if (size > 0) {
            TrustExtra trustExtra = this.trustExtra;
            boolean z3 = false;
            if (trustExtra != null) {
                quotas = trustExtra.getQuotas();
            } else {
                quotas = 0;
            }
            TrustExtra trustExtra2 = this.trustExtra;
            if (trustExtra2 != null) {
                quotasMeet = trustExtra2.getQuotasMeet();
            } else {
                quotasMeet = 0;
            }
            if ((quotas & quotasMeet) == 0) {
                z = true;
                drawable = this.appContext.getApplicationContext().getDrawable(R.drawable.__res_0x7f084620);
            } else {
                z = false;
                drawable = this.appContext.getApplicationContext().getDrawable(R.drawable.__res_0x7f084621);
            }
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#EBA825");
            StringBuilder sb = new StringBuilder();
            int i = 0;
            do {
                int i2 = i + 1;
                int i3 = i2 * 3;
                if (list.size() >= i3) {
                    TrustExtra trustExtra3 = this.trustExtra;
                    if (trustExtra3 != null) {
                        quotas2 = trustExtra3.getQuotas();
                    } else {
                        quotas2 = 0;
                    }
                    if (((quotas2 >> i) & 1) == 1) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2519, (ViewGroup) findViewById(R.id.j_o_res_0x7f0a4609), z3);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q1p);
                        int i4 = i3 - 3;
                        textView.setText(list.get(i4));
                        LargeFontModeUtil largeFontModeUtil = LargeFontModeUtil.INSTANCE;
                        textView.setTextSize(1, 14 * largeFontModeUtil.getMiddleRatio());
                        if (sb.length() > 0) {
                            sb.append("、");
                        }
                        sb.append(list.get(i4));
                        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q1n);
                        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q1o);
                        TrustExtra trustExtra4 = this.trustExtra;
                        if (trustExtra4 != null) {
                            quotasMeet2 = trustExtra4.getQuotasMeet();
                        } else {
                            quotasMeet2 = 0;
                        }
                        if (((quotasMeet2 >> i) & 1) == 1) {
                            textView2.setText(list.get(i3 - 2));
                        } else {
                            textView2.setText(list.get(i3 - 1));
                            imageView.setImageDrawable(drawable);
                            if (z) {
                                textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                            }
                        }
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        layoutParams.height = largeFontModeUtil.getMiddlePx(13.0f);
                        layoutParams.width = largeFontModeUtil.getMiddlePx(13.0f);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
                        textView2.setTextSize(1, 13 * largeFontModeUtil.getMiddleRatio());
                        ((ViewGroup) findViewById(R.id.j_o_res_0x7f0a4609)).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                }
                i = i2;
                z3 = false;
            } while (i < size);
            if (sb.length() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                findViewById(R.id.j_m_res_0x7f0a4607).setVisibility(0);
                ((TextView) findViewById(R.id.j_m_res_0x7f0a4607)).setText(getContext().getString(R.string.__res_0x7f115902, this.appContext.getAppInfo().getAppName(), sb.toString()));
            } else {
                findViewById(R.id.j_m_res_0x7f0a4607).setVisibility(8);
            }
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        int screenAvailableWidth;
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d2518);
        boolean z = true;
        setCancelable(true);
        setCanceledOnTouchOutside(true);
        Window window = getWindow();
        if (window != null) {
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (ResUtils.getResources().getConfiguration().orientation != 1 && !WindowAdapterUtil.isAdaptLargeScreen(getActivity())) {
                screenAvailableWidth = ResUtils.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0707a2);
            } else {
                screenAvailableWidth = WindowAdapterUtil.getScreenAvailableWidth(getActivity());
            }
            attributes.width = screenAvailableWidth;
            attributes.height = -1;
            window.setAttributes(attributes);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 2304);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.j_p_res_0x7f0a460a), new View.OnClickListener() { // from class: com.tt.miniapp.trust.ServerGuranteeDetailDialog.onCreate.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2__onClick$___twin___(View view) {
                ServerGuranteeDetailDialog.this.dismiss();
            }

            public static void com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tru.ServerGuranteeDetailDialog$onCreate$2", "com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.j_l_res_0x7f0a4606), new View.OnClickListener() { // from class: com.tt.miniapp.trust.ServerGuranteeDetailDialog.onCreate.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3__onClick$___twin___(View view) {
                ServerGuranteeDetailDialog.this.dismiss();
            }

            public static void com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass3.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.tru.ServerGuranteeDetailDialog$onCreate$3", "com_tt_miniapp_trust_ServerGuranteeDetailDialog$onCreate$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TrustExtra trustExtra = this.trustExtra;
        if (trustExtra != null && !trustExtra.isInTrustWhiteLevel()) {
            TrustExtra trustExtra2 = this.trustExtra;
            if (trustExtra2 == null || !trustExtra2.isInTrustBlackLevel()) {
                z = false;
            }
            if (z) {
                ((ImageView) findViewById(R.id.j_n_res_0x7f0a4608)).setImageResource(R.drawable.__res_0x7f08470f);
            } else {
                ((ImageView) findViewById(R.id.j_n_res_0x7f0a4608)).setImageResource(R.drawable.__res_0x7f084716);
            }
        }
        buildItemView();
    }

    public static final class Companion {
        public final void show(BdpAppContext context, List<String> list, TrustExtra trustExtra) {
            Intrinsics.checkNotNullParameter(context, "context");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new ServerGuranteeDetailDialog(context, list, trustExtra));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ServerGuranteeDetailDialog(BdpAppContext appContext, List<String> list, TrustExtra trustExtra) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Activity currentActivity = appContext.getCurrentActivity();
        Intrinsics.checkNotNull(currentActivity);
        super(currentActivity, R.style.__res_0x7f120983);
        this.appContext = appContext;
        this.trustQuotasContent = list;
        this.trustExtra = trustExtra;
    }
}
