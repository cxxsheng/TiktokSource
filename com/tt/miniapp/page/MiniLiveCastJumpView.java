package com.tt.miniapp.page;

import X.C0XNL;
import X.C483960Irf;
import X.InterfaceC473120IaB;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.livecast.LiveCastEventHelper;
import com.tt.miniapp.livecast.MiniAppLiveCastService;
import com.tt.miniapp.util.PageUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class MiniLiveCastJumpView extends LinearLayout {
    public final String TAG;
    public TextView jumpTextView;

    public boolean com_tt_miniapp_page_MiniLiveCastJumpView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_page_MiniLiveCastJumpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniLiveCastJumpView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void initView(final BdpAppContext appContext) {
        SchemaInfo schemeInfo;
        JSONObject bdpLog;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (((MiniAppLiveCastService) appContext.getService(MiniAppLiveCastService.class)).isLiveAudience() && (schemeInfo = appContext.getAppInfo().getSchemeInfo()) != null && (bdpLog = schemeInfo.getBdpLog()) != null && bdpLog.optInt("if_mp_live_projection") == 1) {
            final String customField = schemeInfo.getCustomField("anchor_mount_page");
            if (!TextUtils.isEmpty(customField)) {
                BdpLogger.i(this.TAG, "isLiveAudience casting, show live cast jump view");
                setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.tt.miniapp.page.MiniLiveCastJumpView.initView.1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_tt_miniapp_page_MiniLiveCastJumpView$initView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public final void com_tt_miniapp_page_MiniLiveCastJumpView$initView$1__onClick$___twin___(View view) {
                        MiniLiveCastJumpView miniLiveCastJumpView = MiniLiveCastJumpView.this;
                        BdpAppContext bdpAppContext = appContext;
                        String str = customField;
                        Intrinsics.checkNotNull(str);
                        miniLiveCastJumpView.jumpToAnchorMountPage(bdpAppContext, str);
                        LiveCastEventHelper liveCastEventHelper = LiveCastEventHelper.INSTANCE;
                        BdpAppContext bdpAppContext2 = appContext;
                        liveCastEventHelper.mpLiveProjectionReturnPageClick(bdpAppContext2, ((MiniAppLiveCastService) bdpAppContext2.getService(MiniAppLiveCastService.class)).getLiveCategory());
                    }

                    public static void com_tt_miniapp_page_MiniLiveCastJumpView$initView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436661 viewOnClickListenerC2436661, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_page_MiniLiveCastJumpView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436661, view);
                        } else {
                            OperateMonitor.onClick(view, viewOnClickListenerC2436661.getClass().getName());
                            com_tt_miniapp_page_MiniLiveCastJumpView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436661, view);
                        }
                    }

                    public static void com_tt_miniapp_page_MiniLiveCastJumpView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436661 viewOnClickListenerC2436661, View view) {
                        String simpleName;
                        viewOnClickListenerC2436661.com_tt_miniapp_page_MiniLiveCastJumpView$initView$1__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC2436661.toString());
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
                            CatcherTrace.reportThrowable(e, "c.tt.m.pag.MiniLiveCastJumpView$initView$1", "com_tt_miniapp_page_MiniLiveCastJumpView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                LiveCastEventHelper.INSTANCE.mpLiveProjectionReturnPageShow(appContext, ((MiniAppLiveCastService) appContext.getService(MiniAppLiveCastService.class)).getLiveCategory());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniLiveCastJumpView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static boolean com_tt_miniapp_page_MiniLiveCastJumpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MiniLiveCastJumpView miniLiveCastJumpView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(miniLiveCastJumpView.com_tt_miniapp_page_MiniLiveCastJumpView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, miniLiveCastJumpView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.pag.MiniLiveCastJumpView", "com_tt_miniapp_page_MiniLiveCastJumpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void jumpToAnchorMountPage(BdpAppContext bdpAppContext, String str) {
        if (PageUtil.isTabPage(str, ((AbsPkgSource) bdpAppContext.getService(AbsPkgSource.class)).getAppConfigCache())) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isTabPage, switchTab,page: ");
            sb.append(str);
            BdpLogger.i(str2, StringBuilderCache.release(sb));
            ((RouteService) bdpAppContext.getService(RouteService.class)).switchTab(str, new InterfaceC473120IaB() { // from class: com.tt.miniapp.page.MiniLiveCastJumpView.jumpToAnchorMountPage.1
                @Override // X.InterfaceC473120IaB
                public void onSucceed() {
                    BdpLogger.i(MiniLiveCastJumpView.this.TAG, "switchTab success");
                }

                @Override // X.InterfaceC473120IaB
                public void onFailed(C483960Irf error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    String str3 = MiniLiveCastJumpView.this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("switchTab fail， errType = ");
                    sb2.append(error.LIZ);
                    sb2.append("  errMessage = ");
                    sb2.append(error.LIZIZ);
                    BdpLogger.e(str3, StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        ((RouteService) bdpAppContext.getService(RouteService.class)).navigateTo(str, false, new InterfaceC473120IaB() { // from class: com.tt.miniapp.page.MiniLiveCastJumpView.jumpToAnchorMountPage.2
            @Override // X.InterfaceC473120IaB
            public void onSucceed() {
                BdpLogger.i(MiniLiveCastJumpView.this.TAG, "navigateTo success");
            }

            @Override // X.InterfaceC473120IaB
            public void onFailed(C483960Irf error) {
                Intrinsics.checkNotNullParameter(error, "error");
                String str3 = MiniLiveCastJumpView.this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("navigateTo fail,errorType =  ");
                sb2.append(error.LIZ);
                sb2.append(", errMessage = ");
                sb2.append(error.LIZIZ);
                BdpLogger.i(str3, StringBuilderCache.release(sb2));
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniLiveCastJumpView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "LiveCastJumpView";
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d24ee, this), R.id.q79);
        this.jumpTextView = textView;
        if (textView != null) {
            TimonTransmit.android_view_View_postDelayed(textView, new Runnable() { // from class: com.tt.miniapp.page.MiniLiveCastJumpView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TextView textView2 = MiniLiveCastJumpView.this.jumpTextView;
                    if (textView2 != null) {
                        textView2.setText(R.string.__res_0x7f1159e8);
                    }
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }
}
