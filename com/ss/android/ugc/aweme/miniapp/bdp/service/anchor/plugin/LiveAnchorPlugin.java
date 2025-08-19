package com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin;

import X.C0XNL;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.account.AccountService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.router.BdpRouterService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.mmkv.KVUtil;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class LiveAnchorPlugin {
    public static final List<String> LIZIZ;
    public final BdpAppContext LIZ;

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
        LIZIZ = CollectionsKt__CollectionsJVMKt.listOf("live_room_id");
    }

    public LiveAnchorPlugin(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
    }

    public final void LIZ(Function1<? super String, Unit> onSuccess) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        BdpPool.runOnMain(new ALambdaS285S0300000_11(this, (LiveAnchorPlugin) currentActivity, (Activity) onSuccess, (Function1<? super String, Unit>) 40));
    }

    public final void LIZIZ(final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        final SharedPreferences sharedPreferences = KVUtil.getSharedPreferences(this.LIZ.getApplicationContext(), "liveAuthorize");
        final String userId = ((AccountService) this.LIZ.getService(AccountService.class)).getHostAppUserInfoFromMainProcess().getUserId();
        Activity currentActivity = this.LIZ.getCurrentActivity();
        if (currentActivity != null && !sharedPreferences.getBoolean(userId, false)) {
            final HashMap map = new HashMap();
            String appId = this.LIZ.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            map.put(Constants.APP_ID, appId);
            map.put("eventName", "onShow");
            BdpPool.execute(new ALambdaS842S0100000_11(map, (HashMap<String, String>) 481));
            final Dialog dialog = new Dialog(currentActivity, R.style.__res_0x7f120973);
            Context currentActivity2 = this.LIZ.getCurrentActivity();
            if (currentActivity2 == null) {
                currentActivity2 = this.LIZ.getApplicationContext();
            }
            View viewInflate = LayoutInflater.from(currentActivity2).inflate(R.layout.__res_0x7f0d251b, (ViewGroup) null);
            dialog.setContentView(viewInflate);
            dialog.setCancelable(false);
            dialog.setCanceledOnTouchOutside(false);
            final SpannableString spannableString = new SpannableString("《小程序分享功能服务条款》");
            ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin$liveAuthorize$clickableSpan$1
                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    ds.setUnderlineText(false);
                }

                @Override // android.text.style.ClickableSpan
                public final void onClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).jumpToWebView(this.a.LIZ.getApplicationContext(), "https://aweme.snssdk.com/falcon/ecommerce/rn/aggrement/micro_modal_legal_terms", spannableString.toString(), false);
                }
            };
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#04498d"));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, clickableSpan, 0, spannableString.length(), 33);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, foregroundColorSpan, 0, spannableString.length(), 33);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) "\n您正在使用直播间小程序分享功能，使用前请仔细阅读并同意\n");
            spannableStringBuilder.append((CharSequence) spannableString);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqx);
            textView.setGravity(17);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(spannableStringBuilder);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
            textView.setTextSize(1, 14.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nre).setVisibility(8);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqv);
            textView2.setText(UIUtils.getString(this.LIZ.getApplicationContext(), R.string.__res_0x7f11592d));
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BF161823"));
            textView2.setTextSize(1, 15.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin$liveAuthorize$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, LiveAnchorPlugin$liveAuthorize$1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(LiveAnchorPlugin$liveAuthorize$1 liveAnchorPlugin$liveAuthorize$1, View view) {
                    String simpleName;
                    dialog.dismiss();
                    LiveAnchorPlugin liveAnchorPlugin = this;
                    HashMap<String, String> map2 = map;
                    liveAnchorPlugin.getClass();
                    map2.put("eventName", "onCancel");
                    BdpPool.execute(new ALambdaS842S0100000_11(map2, (HashMap<String, String>) 481));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveAnchorPlugin$liveAuthorize$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.an.plu.LiveAnchorPlugin$liveAuthorize$1", "com_ss_android_ugc_aweme_miniapp_bdp_service_anchor_plugin_LiveAnchorPlugin$liveAuthorize$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.nqw);
            textView3.setText(UIUtils.getString(this.LIZ.getApplicationContext(), R.string.__res_0x7f11592e));
            textView3.getPaint().setFakeBoldText(true);
            textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
            textView3.setTextSize(1, 15.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.plugin.LiveAnchorPlugin$liveAuthorize$2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, LiveAnchorPlugin$liveAuthorize$2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(LiveAnchorPlugin$liveAuthorize$2 liveAnchorPlugin$liveAuthorize$2, View view) {
                    String simpleName;
                    dialog.dismiss();
                    sharedPreferences.edit().putBoolean(userId, true).apply();
                    LiveAnchorPlugin liveAnchorPlugin = this;
                    HashMap<String, String> map2 = map;
                    liveAnchorPlugin.getClass();
                    map2.put("eventName", "onConfirm");
                    BdpPool.execute(new ALambdaS842S0100000_11(map2, (HashMap<String, String>) 481));
                    action.invoke();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(liveAnchorPlugin$liveAuthorize$2.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.m.bd.se.an.plu.LiveAnchorPlugin$liveAuthorize$2", "com_ss_android_ugc_aweme_miniapp_bdp_service_anchor_plugin_LiveAnchorPlugin$liveAuthorize$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
            return;
        }
        action.invoke();
    }
}
