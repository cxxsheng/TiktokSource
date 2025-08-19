package com.tt.miniapp.trust;

import X.C0J6E;
import X.C0XNL;
import X.C483960Irf;
import X.InterfaceC473120IaB;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.launchcache.meta.TrustExtra;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView;
import com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.paas.BdpPaasService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.trust.order.OrderCommentConfig;
import com.tt.miniapp.trust.order.OrderCommentEventHelper;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class BdpTrustServiceImpl implements BdpTrustService {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DistrustUIType.values().length];
            try {
                iArr[DistrustUIType.FULL_SCREEN_H5.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.NAVIGATION_TOAST.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.ENTER_TOAST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.STRONG_BOTTOM_TOAST.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.WEEK_BOTTOM_TOAST.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.PLATFORM_IM.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.MORE_DIALOG.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[DistrustUIType.ABOUT_VIEW.ordinal()] = 8;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.tt.m.tru.BdpTrustServiceImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private final boolean orderCommentABIsOpen() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_order_comment_config_ab");
        if (settingJson == null || settingJson.optInt("type", 1) != 1) {
            return false;
        }
        return true;
    }

    public final boolean distrustABIsOpen() {
        int iOptInt;
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_trust_ui_config_ab");
        if (settingJson != null) {
            iOptInt = settingJson.optInt("type", -1);
        } else {
            iOptInt = -1;
        }
        if (iOptInt == -1) {
            if (!HostAppInfoUtil.getInstance().isDyBasedApp()) {
                return false;
            }
            return ((BdpPaasService) BdpManager.getInst().getService(BdpPaasService.class)).distrustABIsOpen();
        }
        if (iOptInt != 1) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.trust.BdpTrustService
    public boolean maybeV3(Object context) {
        MetaInfo metaInfo;
        TrustExtra trustExtra;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof BdpAppContext) || (metaInfo = ((BdpAppContext) context).getAppInfo().getMetaInfo()) == null || (trustExtra = metaInfo.trustExtra()) == null || trustExtra.getVersion() == null || !BdpTrustUITextConfigV3Helper.INSTANCE.enableRecord()) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.trust.BdpTrustService
    public void handleOrderComment(final Object context, ViewGroup containerView) throws JSONException, InterruptedException {
        JSONObject bdpLog;
        final String strOptString;
        String string;
        JSONObject bdpLog2;
        String pagePath;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        if (!orderCommentABIsOpen() || !(context instanceof BdpAppContext)) {
            return;
        }
        BdpAppContext bdpAppContext = (BdpAppContext) context;
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo != null && (bdpLog = schemeInfo.getBdpLog()) != null && Intrinsics.areEqual(bdpLog.optString("entrance_form"), "dy_mall") && Intrinsics.areEqual(bdpLog.optString("enter_from_merge"), "myorder") && Unit.INSTANCE != null) {
            if ((containerView instanceof AppbrandSinglePage) && (pagePath = ((AppbrandSinglePage) containerView).getPagePath()) != null && StringsKt__StringsKt.contains$default((CharSequence) pagePath, (CharSequence) "bdp_industry_sdk/rate-submit", false, 2, (Object) null)) {
                return;
            }
            SchemaInfo schemeInfo2 = bdpAppContext.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null && (bdpLog2 = schemeInfo2.getBdpLog()) != null) {
                strOptString = bdpLog2.optString("out_order_no", null);
            } else {
                strOptString = null;
            }
            OrderCommentConfig.Companion.CommentInfo canCommentOrder = OrderCommentConfig.Companion.getCanCommentOrder(bdpAppContext, strOptString);
            if (canCommentOrder == null) {
                return;
            }
            final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            final Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
            final View viewInflate = View.inflate(bdpAppContext.getApplicationContext(), R.layout.__res_0x7f0d24fc, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.2
                public final void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2__onClick$___twin___(View view) {
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2437562 viewOnClickListenerC2437562, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437562, view);
                    } else {
                        OperateMonitor.onClick(view, viewOnClickListenerC2437562.getClass().getName());
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437562, view);
                    }
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2437562 viewOnClickListenerC2437562, View view) {
                    String simpleName;
                    viewOnClickListenerC2437562.com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2437562.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.BdpTrustServiceImpl$handleOrderComment$2", "com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q51)).setText(canCommentOrder.title);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q55);
            if (canCommentOrder.orderSystem == 6) {
                string = containerView.getContext().getString(R.string.__res_0x7f115b2a);
            } else {
                string = containerView.getContext().getString(R.string.__res_0x7f115b29);
            }
            textView.setText(string);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q52), new View.OnClickListener() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3__onClick$___twin___(View view) {
                    BdpTrustServiceImpl.this.jumpToCommentPage((BdpAppContext) context, 3, strOptString);
                    booleanRef2.element = false;
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                    }
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    anonymousClass3.com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.BdpTrustServiceImpl$handleOrderComment$3", "com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q53), new View.OnClickListener() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4__onClick$___twin___(View view) {
                    BdpTrustServiceImpl.this.jumpToCommentPage((BdpAppContext) context, 2, strOptString);
                    booleanRef2.element = false;
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                    }
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                    String simpleName;
                    anonymousClass4.com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.BdpTrustServiceImpl$handleOrderComment$4", "com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q54), new View.OnClickListener() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5__onClick$___twin___(View view) {
                    BdpTrustServiceImpl.this.jumpToCommentPage((BdpAppContext) context, 1, strOptString);
                    booleanRef2.element = false;
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass5.getClass().getName());
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view);
                    }
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view) {
                    String simpleName;
                    anonymousClass5.com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass5.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.BdpTrustServiceImpl$handleOrderComment$5", "com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            final ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q50);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new View.OnClickListener() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6__onClick$___twin___(View view) {
                    if (viewInflate.getParent() instanceof ViewGroup) {
                        ViewParent parent = viewInflate.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewInflate);
                        if (booleanRef.element) {
                            OrderCommentEventHelper.INSTANCE.mpReviewPromptClose((BdpAppContext) context, strOptString, 1);
                            booleanRef.element = false;
                        }
                    }
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass6.getClass().getName());
                        com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                    }
                }

                public static void com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                    String simpleName;
                    anonymousClass6.com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass6.toString());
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.tru.BdpTrustServiceImpl$handleOrderComment$6", "com_tt_miniapp_trust_BdpTrustServiceImpl$handleOrderComment$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Rect rect = new Rect();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(imageView, rect);
                    float f = -6;
                    rect.inset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    if (imageView.getParent() instanceof ViewGroup) {
                        Object parent = imageView.getParent();
                        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                        ((View) parent).setTouchDelegate(new TouchDelegate(rect, imageView));
                    }
                }
            });
            viewInflate.setAlpha(0.0f);
            AnimatorSet animatorSet = new AnimatorSet();
            C0J6E c0j6e = new C0J6E();
            PointF pointF = c0j6e.LIZIZ;
            pointF.x = 0.0f;
            pointF.y = 0.0f;
            PointF pointF2 = c0j6e.LIZJ;
            pointF2.x = 0.4f;
            pointF2.y = 1.0f;
            C0J6E c0j6e2 = new C0J6E();
            PointF pointF3 = c0j6e2.LIZIZ;
            pointF3.x = 0.3f;
            pointF3.y = 0.0f;
            PointF pointF4 = c0j6e2.LIZJ;
            pointF4.x = 0.9f;
            pointF4.y = 0.6f;
            C0J6E c0j6e3 = new C0J6E();
            PointF pointF5 = c0j6e3.LIZIZ;
            pointF5.x = 0.0f;
            pointF5.y = 0.0f;
            PointF pointF6 = c0j6e3.LIZJ;
            pointF6.x = 0.0f;
            pointF6.y = 1.0f;
            ObjectAnimator duration = ObjectAnimator.ofFloat(viewInflate, "alpha", 1.0f, 0.0f).setDuration(120L);
            duration.setInterpolator(c0j6e2);
            AnimatorSet.Builder builderPlay = animatorSet.play(duration);
            ObjectAnimator duration2 = ObjectAnimator.ofFloat(viewInflate, "scaleX", 1.0f, 0.8f).setDuration(120L);
            duration2.setInterpolator(c0j6e2);
            AnimatorSet.Builder builderWith = builderPlay.with(duration2);
            ObjectAnimator duration3 = ObjectAnimator.ofFloat(viewInflate, "scaleY", 1.0f, 0.8f).setDuration(120L);
            duration3.setInterpolator(c0j6e2);
            AnimatorSet.Builder builderAfter = builderWith.with(duration3).after(3420L);
            ObjectAnimator duration4 = ObjectAnimator.ofFloat(viewInflate, "scaleX", 0.8f, 1.0f).setDuration(420L);
            duration4.setInterpolator(c0j6e3);
            AnimatorSet.Builder builderAfter2 = builderAfter.after(duration4);
            ObjectAnimator duration5 = ObjectAnimator.ofFloat(viewInflate, "scaleY", 0.8f, 1.0f).setDuration(420L);
            duration5.setInterpolator(c0j6e3);
            AnimatorSet.Builder builderAfter3 = builderAfter2.after(duration5);
            ObjectAnimator duration6 = ObjectAnimator.ofFloat(viewInflate, "alpha", 0.0f, 1.0f).setDuration(210L);
            duration6.setInterpolator(c0j6e);
            builderAfter3.after(duration6);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 359, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            layoutParams.gravity = 81;
            layoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 66, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.14
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) throws JSONException {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    if (booleanRef.element) {
                        OrderCommentEventHelper.INSTANCE.mpReviewPromptClose((BdpAppContext) context, strOptString, 0);
                        booleanRef.element = false;
                    }
                    if (booleanRef2.element) {
                        OrderCommentConfig.Companion.recordOrderCommentUserInfoIfNeed(((BdpAppContext) context).getAppInfo().getAppId());
                        booleanRef2.element = false;
                    }
                }
            });
            ((BasicUiService) bdpAppContext.getService(BasicUiService.class)).showFloatingView(new BdpFloatingView(bdpAppContext.getCurrentActivity(), new BdpFloatingView.IFloatingView() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl$handleOrderComment$targetFloatingView$1
                @Override // com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView.IFloatingView
                public String getType() {
                    return "orderCommentCard";
                }

                @Override // com.bytedance.bdp.appbase.ui.diyui.BdpFloatingView.IFloatingView
                public View getView() {
                    View targetView = viewInflate;
                    Intrinsics.checkNotNullExpressionValue(targetView, "targetView");
                    return targetView;
                }
            }, containerView, layoutParams, animatorSet, true), new FloatingViewManager.ShowFloatingViewCallback() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.handleOrderComment.15
                @Override // com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager.ShowFloatingViewCallback
                public void onFailed(String str) {
                }

                @Override // com.bytedance.bdp.appbase.ui.diyui.FloatingViewManager.ShowFloatingViewCallback
                public void onSucceed() {
                    booleanRef.element = true;
                    booleanRef2.element = true;
                    OrderCommentEventHelper.INSTANCE.mpReviewPromptShow((BdpAppContext) context, strOptString);
                }
            });
        }
    }

    public final void jumpToCommentPage(final BdpAppContext context, int i, final String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        RouteService routeService = (RouteService) context.getService(RouteService.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bdp_industry_sdk/rate-submit?orderId=");
        sb.append(str);
        sb.append("&from=review_prompt&rateRank=");
        sb.append(i);
        routeService.navigateTo(StringBuilderCache.release(sb), false, new InterfaceC473120IaB() { // from class: com.tt.miniapp.trust.BdpTrustServiceImpl.jumpToCommentPage.1
            @Override // X.InterfaceC473120IaB
            public void onSucceed() {
                OrderCommentEventHelper.INSTANCE.mpReviewPromptClick(context, str, 1);
            }

            @Override // X.InterfaceC473120IaB
            public void onFailed(C483960Irf error) {
                Intrinsics.checkNotNullParameter(error, "error");
                BdpLogger.e("BdpTrustServiceImpl", error.LIZIZ);
                OrderCommentEventHelper.INSTANCE.mpReviewPromptClick(context, str, 0);
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02b3 A[PHI: r8
      0x02b3: PHI (r8v2 boolean) = (r8v4 boolean), (r8v0 boolean) binds: [B:128:0x022e, B:145:0x0274] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0134 A[PHI: r16 r17 r18 r19 r20
      0x0134: PHI (r16v5 java.lang.String) = (r16v3 java.lang.String), (r16v6 java.lang.String) binds: [B:66:0x014e, B:60:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r17v6 java.lang.String) = (r17v4 java.lang.String), (r17v7 java.lang.String) binds: [B:66:0x014e, B:60:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r18v5 java.lang.String) = (r18v3 java.lang.String), (r18v6 java.lang.String) binds: [B:66:0x014e, B:60:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r19v5 java.lang.String) = (r19v3 java.lang.String), (r19v6 java.lang.String) binds: [B:66:0x014e, B:60:0x0132] A[DONT_GENERATE, DONT_INLINE]
      0x0134: PHI (r20v4 int) = (r20v2 int), (r20v5 int) binds: [B:66:0x014e, B:60:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0155  */
    @Override // com.tt.miniapp.trust.BdpTrustService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleAppDistrusted(final java.lang.Object r31, final java.lang.String r32, java.lang.String r33, final com.tt.miniapp.trust.DistrustUIType r34, com.bytedance.bdp.bdpbase.schema.SchemaInfo r35, final com.tt.miniapp.trust.DistrustedCallback r36) {
        /*
            Method dump skipped, instructions count: 722
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.trust.BdpTrustServiceImpl.handleAppDistrusted(java.lang.Object, java.lang.String, java.lang.String, com.tt.miniapp.trust.DistrustUIType, com.bytedance.bdp.bdpbase.schema.SchemaInfo, com.tt.miniapp.trust.DistrustedCallback):boolean");
    }
}
