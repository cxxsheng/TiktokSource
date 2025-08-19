package com.ss.android.ugc.aweme.projectscreen_api.init;

import X.C05DQ;
import X.C0WV8;
import X.C1385505Nq;
import X.C839480Wpj;
import X.C839520Wpn;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS567S0100000_48;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import com.bytedance.dux.dialog.alert.ButtonStyleController;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.dux.dialog.base.AbstractDialogBuilder;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelperKt;
import com.bytedance.dux.selection.DuxSelectionPanelItemView;
import com.bytedance.dux.selection.DuxSelectionPanelView;
import com.bytedance.dux.selection.DuxSingleSelectionPanelView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.bean.CastSelectionItemData;
import com.bytedance.ott.sourceui.api.bean.ICastLoadingView;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastPlaySettingView;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.IDialogClickListener;
import com.bytedance.ott.sourceui.api.common.interfaces.IGeckoDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ILongConnectionDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.INetworkDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.ITestEnvDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.OnCastItemSelectListener;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.live.option.suboption.OptionLabelInfo;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.projectscreen_api.util.CastInfoPanelUtils;
import com.ss.android.ugc.aweme.projectscreen_api.widget.CastLoadingView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS462S0000000_48;
import kotlin.jvm.internal.ALambdaS117S1300000_28;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS940S0100000_3;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastSourceUIGlobalDependImpl implements ICastSourceUIGlobalDepend {
    public static final CastSourceUIGlobalDependImpl LIZ = new CastSourceUIGlobalDependImpl();
    public static String LIZIZ;
    public static int LIZJ;

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void appendLogExtra(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getAppKey() {
        return "IidTbSdTewFuUrjB";
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void dismissHostInfoPanel() {
        CastInfoPanelUtils.LIZIZ();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final INetworkDepend getNetworkDepend() {
        return NetworkDependImpl.LIZ;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void scanQrCode() {
        ICastSourceUIGlobalDepend.DefaultImpls.scanQrCode(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final int getAppId() {
        return AppContextManager.INSTANCE.getAppId();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getCastSettings() {
        return CastSettingsManager.LIZJ();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getDeviceName() {
        return AppContextManager.INSTANCE.getStringAppName();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final IGeckoDepend getGeckoDepend() {
        return ICastSourceUIGlobalDepend.DefaultImpls.getGeckoDepend(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final ILongConnectionDepend getLongConnectionDepend() {
        return ICastSourceUIGlobalDepend.DefaultImpls.getLongConnectionDepend(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final ITestEnvDepend getTestEnvDepend() {
        return ICastSourceUIGlobalDepend.DefaultImpls.getTestEnvDepend(this);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getDeviceId() {
        String deviceId = DeviceRegisterManager.getDeviceId();
        if (deviceId == null) {
            return "";
        }
        return deviceId;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getUserId() {
        String curUserId;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService == null || (curUserId = iAccountUserServiceUserService.getCurUserId()) == null) {
            return "";
        }
        return curUserId;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final List<Activity> getAllCurrentActivitys() {
        List<Activity> list;
        Activity[] startedActivitys = ActivityStack.getStartedActivitys();
        if (startedActivitys == null || (list = ArraysKt___ArraysKt.toList(startedActivitys)) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final String getAppSecret() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = "b24ec8a1-9021-4a8a-9386-7d29a8225e47";
        }
        String str = (String) callScope.getCallResult().value;
        if (str == null) {
            return "none";
        }
        return str;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void setCustomDensity(Activity activity) {
        ICastSourceUIGlobalDepend.DefaultImpls.setCustomDensity(this, activity);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void addNpthTags(HashMap<String, String> tags) {
        Intrinsics.checkNotNullParameter(tags, "tags");
        Npth.addTags(tags);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final ICastLoadingView getHostLoadingView(Context context) {
        if (context == null) {
            return null;
        }
        return new CastLoadingView(context);
    }

    public static FragmentActivity LIZ(Context context) {
        ContextWrapper contextWrapper;
        while (context != null) {
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity.isFinishing()) {
                    return null;
                }
                return fragmentActivity;
            }
            if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null || contextWrapper.getBaseContext() == null) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static Activity LIZIZ(Context context) {
        ContextWrapper contextWrapper;
        while (context != null) {
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (activity.isFinishing()) {
                    return null;
                }
                return activity;
            }
            if (!(context instanceof ContextWrapper) || (contextWrapper = (ContextWrapper) context) == null || contextWrapper.getBaseContext() == null) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void registerSDKToNpth(int i, String str) {
        Npth.registerSdk(i, str);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void onEventV3(String eventName, JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, params, "com.ss.android.ugc.aweme.projectscreen_api.init.CastSourceUIGlobalDependImpl", "com.ss.android.ugc.aweme.projectscreen_api.init.CastSourceUIGlobalDependImpl", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void openWebPage(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        SmartRouter.buildRoute(context, url).open();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void showResizePopupView(View anchor, boolean z) {
        Activity activityLIZ;
        DuxPopover duxPopoverBuild;
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        Context context = anchor.getContext();
        if (context != null && (activityLIZ = C0WV8.LIZ(context)) != null) {
            int i = -ScreenUtils.getStatusBarHeight();
            DuxPopover.Builder builder = new DuxPopover.Builder(activityLIZ);
            builder.setBubbleText("如投屏出现黑屏，请切换分辨率至“兼容”");
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activityLIZ, R.color.__res_0x7f0601d2));
            if (z) {
                duxPopoverBuild = builder.build();
            } else {
                builder.setYOffset(i);
                duxPopoverBuild = builder.build();
            }
            duxPopoverBuild.setWindowLayoutType(1003);
            if (z) {
                PopoverHelperKt.showPopoverSmartly(duxPopoverBuild, anchor, 80, true, 0.0f, 0, i, false);
            } else {
                duxPopoverBuild.show(anchor, 80, true);
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final View getResizeTipsView(Context context, ViewGroup root, Function1<? super View, Unit> clickListener) {
        DuxTips duxTips;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2bf8, root);
        if (viewInflate != null && (duxTips = (DuxTips) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gov)) != null) {
            duxTips.setRightIconOnClickListener(new ALambdaS879S0100000_48(duxTips, 488));
            TextView tipsTv = duxTips.getTipsTv();
            if (tipsTv != null) {
                tipsTv.setText("如投屏出现黑屏，请切换分辨率或使用兼容模式");
                C05DQ.LIZ(tipsTv, "使用兼容模式", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061640), new ALambdaS515S0200000_42(duxTips, (DuxTips) clickListener, (Function1<? super View, Unit>) 77), null, 18);
            }
        }
        return viewInflate;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final ICastPlaySettingView showPlaySettingView(Context context, String title, List<CastSelectionItemData> selectItems) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(selectItems, "selectItems");
        new Ref.ObjectRef();
        LIZ.getClass();
        FragmentActivity fragmentActivityLIZ = LIZ(context);
        if (fragmentActivityLIZ == null) {
            return null;
        }
        FragmentManager supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager();
        final C839520Wpn c839520Wpn = new C839520Wpn(context, selectItems);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        C1385505Nq c1385505Nq = new C1385505Nq(context);
        c1385505Nq.LJIIIIZZ.setText(title);
        builder.header(c1385505Nq);
        builder.content(c839520Wpn.LIZ);
        builder.useToneBg(true);
        builder.LJIILL = true;
        final DuxBasicPanel duxBasicPanelBuild = builder.build();
        duxBasicPanelBuild.show(supportFragmentManager, "");
        return new ICastPlaySettingView(c839520Wpn, duxBasicPanelBuild) { // from class: X.0Wpl
            public final DuxBasicPanel LIZ;
            public final C839520Wpn LIZIZ;

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastPlaySettingView
            public final void dismiss() {
                DuxBasicPanel duxBasicPanel = this.LIZ;
                if (duxBasicPanel != null) {
                    duxBasicPanel.dismiss();
                }
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastPlaySettingView
            public final boolean isShow() {
                DuxBasicPanel duxBasicPanel = this.LIZ;
                if (duxBasicPanel == null || !duxBasicPanel.isVisible()) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastPlaySettingView
            public final void updateSettings(List<CastSelectionItemData> items) {
                C839520Wpn c839520Wpn2;
                C839510Wpm c839510Wpm;
                Intrinsics.checkNotNullParameter(items, "items");
                if (this.LIZ != null && (c839520Wpn2 = this.LIZIZ) != null && (c839510Wpm = c839520Wpn2.LIZJ) != null) {
                    for (CastSelectionItemData castSelectionItemData : c839510Wpm.a) {
                        for (CastSelectionItemData castSelectionItemData2 : items) {
                            if (TextUtils.equals(castSelectionItemData.getTitle(), castSelectionItemData2.getTitle())) {
                                castSelectionItemData.setSwitchStatus(castSelectionItemData2.getSwitchStatus());
                                castSelectionItemData.setSubTitle(castSelectionItemData2.getSubTitle());
                            }
                        }
                    }
                    c839510Wpm.notifyDataSetChanged();
                }
            }

            {
                Intrinsics.checkNotNullParameter(c839520Wpn, "castPlaySettingView");
                Intrinsics.checkNotNullParameter(duxBasicPanelBuild, "viewPanel");
                this.LIZ = duxBasicPanelBuild;
                this.LIZIZ = c839520Wpn;
            }
        };
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void showConnectFailDialog(Context context, String title, String content, DialogInterface.OnClickListener onClickListener) throws JSONException {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        String screencastSessionId = CastSourceUIApiAppLogEvent.INSTANCE.getScreencastSessionId();
        if (screencastSessionId == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_location", "showConnectFailDialog");
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "currentSessionId=null");
            CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject);
            return;
        }
        Activity activityLIZIZ = LIZIZ(context);
        if (activityLIZIZ == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("log_location", "showConnectFailDialog");
            jSONObject2.put(PushMessageHelper.ERROR_MESSAGE, "activity is null");
            CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject2);
            return;
        }
        if (!Intrinsics.areEqual(LIZIZ, screencastSessionId)) {
            LIZJ = 0;
            LIZIZ = screencastSessionId;
        }
        int i = LIZJ;
        if (i >= 2) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("log_location", "showConnectFailDialog");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showTimes=");
            sb.append(LIZJ);
            jSONObject3.put(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb));
            CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject3);
            return;
        }
        LIZJ = i + 1;
        CastSourceUIManager castSourceUIManager = CastSourceUIManager.INSTANCE;
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("type", "cancel");
        jSONObject4.put("show_num", LIZJ);
        castSourceUIManager.sendCastSDKLog("castsdk_mobile_connect_fail_alert_show", jSONObject4);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activityLIZIZ);
        duxAlertDialogBuilder.title(title);
        duxAlertDialogBuilder.message(content);
        duxAlertDialogBuilder.negativeButton("关闭", AFLambdaS462S0000000_48.get$arr$(9));
        if (onClickListener != null) {
            duxAlertDialogBuilder.positiveButton("切换设备", new ALambdaS984S0100000_48(onClickListener, 72));
        }
        duxAlertDialogBuilder.show();
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void showTOUTIAODialogVertical(Context context, String str, String str2, String str3, IDialogClickListener iDialogClickListener) {
        ICastSourceUIGlobalDepend.DefaultImpls.showTOUTIAODialogVertical(this, context, str, str2, str3, iDialogClickListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0Wpj, com.bytedance.dux.selection.DuxSelectionPanelView, com.bytedance.dux.selection.DuxSingleSelectionPanelView] */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final ICastSelectionPanelView hostSelectionPanelView(final Context context, List<CastSelectionItemData> selectItems, int i, String title, final OnCastItemSelectListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectItems, "selectItems");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(listener, "listener");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        LIZ.getClass();
        FragmentActivity fragmentActivityLIZ = LIZ(context);
        final AttributeSet attributeSet = null;
        if (fragmentActivityLIZ == null) {
            return null;
        }
        ?? r1 = new DuxSingleSelectionPanelView(context, attributeSet) { // from class: X.0Wpj
            @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView, com.bytedance.dux.selection.DuxSelectionPanelView, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.w.CastSingleSelectionPanelView", "com_ss_android_ugc_aweme_projectscreen_api_widget_CastSingleSelectionPanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            public final void setItemsAndAddTag(List<CastSelectionItemData> selectItems2) {
                Object next;
                Drawable drawable;
                Intrinsics.checkNotNullParameter(selectItems2, "selectItems");
                if (selectItems2.isEmpty()) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (CastSelectionItemData castSelectionItemData : selectItems2) {
                    arrayList.add(new DuxSelectionPanelView.SelectionItemData(castSelectionItemData.getIcon(), castSelectionItemData.getTitle(), null, 12));
                }
                setItems(arrayList);
                for (CastSelectionItemData castSelectionItemData2 : selectItems2) {
                    OptionLabelInfo tag = castSelectionItemData2.getTag();
                    if (tag != null) {
                        Iterator<T> it = getItemViews().iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (Intrinsics.areEqual(((DuxSelectionPanelItemView) next).getTextView().getText(), castSelectionItemData2.getTitle())) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        DuxSelectionPanelItemView duxSelectionPanelItemView = (DuxSelectionPanelItemView) next;
                        if (duxSelectionPanelItemView != null) {
                            Context context2 = getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            DuxTextView duxTextView = new DuxTextView(context2, null, 0);
                            duxTextView.setText(tag.getLabelText());
                            String labelTextColor = tag.getLabelTextColor();
                            if (labelTextColor != null) {
                                try {
                                    Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(labelTextColor));
                                    if (numValueOf != null) {
                                        duxTextView.setTextColor(numValueOf.intValue());
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.w.CastSingleSelectionPanelView", "safpacol", "java/lang/Exception", ProfileManager.VERSION);
                                    CastSourceUILog.INSTANCE.e("CastSourceUIExt", "safeParseColor() parse color failed, e: " + e);
                                }
                            }
                            try {
                                Integer defaultBackgroundRes = tag.getDefaultBackgroundRes();
                                if (defaultBackgroundRes != null) {
                                    drawable = getContext().getDrawable(defaultBackgroundRes.intValue());
                                } else {
                                    drawable = null;
                                }
                                duxTextView.setBackground(drawable);
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pro11.w.CastSingleSelectionPanelView", "setItemsAndAddTag", "java/lang/Exception", ProfileManager.VERSION);
                                CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("setItemsAndAddTag() getDrawable, e: ");
                                sb.append(e2);
                                castSourceUILog.e("CastSourceUIExt", StringBuilderCache.release(sb));
                            }
                            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
                            float fMeasureText = duxSelectionPanelItemView.getTextView().getPaint().measureText(duxSelectionPanelItemView.getTextView().getText().toString());
                            layoutParams.startToStart = 0;
                            layoutParams.topToTop = 0;
                            layoutParams.bottomToBottom = 0;
                            layoutParams.verticalBias = 0.5f;
                            layoutParams.setMarginStart(((int) fMeasureText) + dpToPx(18));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
                            duxSelectionPanelItemView.addView(duxTextView);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0, 52, context, attributeSet, Boolean.TRUE, false, false);
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
        r1.showDividers(true);
        r1.setItemsAndAddTag(selectItems);
        r1.select(i);
        r1.LJI();
        r1.registerItemSelectListener(new DuxSingleSelectionPanelView.OnItemSelectListener() { // from class: X.1Csm
            @Override // com.bytedance.dux.selection.DuxSingleSelectionPanelView.OnItemSelectListener
            public final void onItemSelected(DuxSelectionPanelItemView view, int i2) {
                Intrinsics.checkNotNullParameter(view, "view");
                listener.onItemSelected(i2);
                DuxBasicPanel duxBasicPanel = objectRef.element;
                if (duxBasicPanel != null) {
                    duxBasicPanel.dismiss();
                }
            }
        });
        objectRef2.element = r1;
        FragmentManager supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager();
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(context, null, null, false, false, 30, null);
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, title, null, null, 6, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(objectRef, 3600));
        builder.header(basicPanelDefaultHeader);
        T t2 = objectRef2.element;
        Intrinsics.checkNotNull(t2);
        builder.content((View) t2);
        builder.LJIIIZ = true;
        builder.useToneBg(true);
        builder.LJIILL = true;
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(supportFragmentManager, "");
        final C839480Wpj c839480Wpj = (C839480Wpj) objectRef2.element;
        if (c839480Wpj == null) {
            return null;
        }
        return new ICastSelectionPanelView(c839480Wpj) { // from class: X.0Wpk
            public final C839480Wpj LIZ;

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView
            public final int getSelectedItem() {
                C839480Wpj c839480Wpj2 = this.LIZ;
                if (c839480Wpj2 != null) {
                    return c839480Wpj2.getSelectedItem();
                }
                return -1;
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView
            public final boolean isShow() {
                C839480Wpj c839480Wpj2 = this.LIZ;
                if (c839480Wpj2 == null || c839480Wpj2.getVisibility() != 0) {
                    return false;
                }
                return true;
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView
            public final void select(int i2) {
                C839480Wpj c839480Wpj2 = this.LIZ;
                if (c839480Wpj2 != null) {
                    c839480Wpj2.select(i2);
                }
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView
            public final void setScrollViewHeight(int i2) {
                C839480Wpj c839480Wpj2 = this.LIZ;
                if (c839480Wpj2 != null) {
                    c839480Wpj2.setScrollViewHeight(i2);
                }
            }

            {
                Intrinsics.checkNotNullParameter(c839480Wpj, "viewPanel");
                this.LIZ = c839480Wpj;
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView
            public final void setItems(List<CastSelectionItemData> items) {
                Intrinsics.checkNotNullParameter(items, "items");
                ArrayList arrayList = new ArrayList();
                for (CastSelectionItemData castSelectionItemData : items) {
                    arrayList.add(new DuxSelectionPanelView.SelectionItemData(castSelectionItemData.getIcon(), castSelectionItemData.getTitle(), null, 12));
                }
                C839480Wpj c839480Wpj2 = this.LIZ;
                if (c839480Wpj2 != null) {
                    c839480Wpj2.setItems(arrayList);
                }
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSelectionPanelView
            public final void updateItemText(int i2, String text) {
                DuxSelectionPanelItemView duxSelectionPanelItemView;
                Intrinsics.checkNotNullParameter(text, "text");
                C839480Wpj c839480Wpj2 = this.LIZ;
                if (c839480Wpj2 != null && (duxSelectionPanelItemView = (DuxSelectionPanelItemView) CollectionsKt___CollectionsKt.getOrNull(c839480Wpj2.getItemViews(), i2)) != null) {
                    DuxTextView textView = duxSelectionPanelItemView.getTextView();
                    textView.setText(text);
                    textView.getLayoutParams().width = (int) textView.getPaint().measureText(text);
                    textView.requestLayout();
                }
            }
        };
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void showTOUTIAOHostCommonDialog(Context context, String str, String str2, String str3, String str4, IDialogClickListener iDialogClickListener, IDialogClickListener iDialogClickListener2) {
        ICastSourceUIGlobalDepend.DefaultImpls.showTOUTIAOHostCommonDialog(this, context, str, str2, str3, str4, iDialogClickListener, iDialogClickListener2);
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void show4KDialog(Context context, String content, ResolutionInfo resolutionInfo, String curResolution, Function0<Unit> negativeCallback, Function2<? super ResolutionInfo, ? super String, Boolean> positiveCallback, Function1<? super Boolean, Unit> show4kDialogListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(resolutionInfo, "resolutionInfo");
        Intrinsics.checkNotNullParameter(curResolution, "curResolution");
        Intrinsics.checkNotNullParameter(negativeCallback, "negativeCallback");
        Intrinsics.checkNotNullParameter(positiveCallback, "positiveCallback");
        Intrinsics.checkNotNullParameter(show4kDialogListener, "show4kDialogListener");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.message(content);
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS965S0100000_28(negativeCallback, (Function0<Unit>) 30));
        duxAlertDialogBuilder.positiveButton("我知道啦", new ALambdaS117S1300000_28(positiveCallback, resolutionInfo, curResolution, show4kDialogListener, 0));
        duxAlertDialogBuilder.show();
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_4k_dialog_show", new JSONObject());
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final boolean showHostCommonDialogVertical(Context context, String title, String content, String verticalButton, DialogInterface.OnClickListener onClickListener, boolean z, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(verticalButton, "verticalButton");
        Activity activityLIZIZ = LIZIZ(context);
        if (activityLIZIZ == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_location", "showHostCommonDialog");
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "activity is null");
            CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject);
            return false;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activityLIZIZ);
        duxAlertDialogBuilder.title(title);
        duxAlertDialogBuilder.message(content);
        duxAlertDialogBuilder.verticalButton();
        duxAlertDialogBuilder.positiveButton(verticalButton, new ALambdaS940S0100000_3(onClickListener, 35));
        AbstractDialogBuilder.LIZJ(duxAlertDialogBuilder, z2);
        duxAlertDialogBuilder.show();
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final void show4KDialog2XSG(Context context, String title, String content, ResolutionInfo resolutionInfo, String curResolution, Function0<Unit> negativeCallback, Function2<? super ResolutionInfo, ? super String, Boolean> positiveCallback, Function1<? super Boolean, Unit> show4kDialogListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(resolutionInfo, "resolutionInfo");
        Intrinsics.checkNotNullParameter(curResolution, "curResolution");
        Intrinsics.checkNotNullParameter(negativeCallback, "negativeCallback");
        Intrinsics.checkNotNullParameter(positiveCallback, "positiveCallback");
        Intrinsics.checkNotNullParameter(show4kDialogListener, "show4kDialogListener");
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context);
        duxAlertDialogBuilder.message(content);
        duxAlertDialogBuilder.title(title);
        duxAlertDialogBuilder.negativeButton("取消", new ALambdaS965S0100000_28(negativeCallback, (Function0<Unit>) 31));
        duxAlertDialogBuilder.positiveButton("确认切换", new ALambdaS117S1300000_28(positiveCallback, resolutionInfo, curResolution, show4kDialogListener, 1));
        duxAlertDialogBuilder.show();
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_mobile_4k_dialog_show", new JSONObject());
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final boolean showHostCommonDialog(Context context, String title, String content, String leftButton, String rightButton, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(leftButton, "leftButton");
        Intrinsics.checkNotNullParameter(rightButton, "rightButton");
        Activity activityLIZIZ = LIZIZ(context);
        if (activityLIZIZ == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_location", "showHostCommonDialog");
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "activity is null");
            CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject);
            return false;
        }
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activityLIZIZ);
        duxAlertDialogBuilder.title(title);
        duxAlertDialogBuilder.message(content);
        duxAlertDialogBuilder.negativeButton(leftButton, new ALambdaS940S0100000_3(onClickListener, 33));
        duxAlertDialogBuilder.positiveButton(rightButton, new ALambdaS940S0100000_3(onClickListener2, 34));
        duxAlertDialogBuilder.cancelable(z);
        duxAlertDialogBuilder.show();
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final boolean showHostInfoPanel(Context context, boolean z, Drawable drawable, int i, Pair<Integer, Integer> imageSize, String title, String desc, Map<String, ? extends Function0<Unit>> actionButtons) throws JSONException {
        FragmentActivity fragmentActivity;
        AppCompatDialogFragment appCompatDialogFragmentBuild;
        Intrinsics.checkNotNullParameter(imageSize, "imageSize");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(actionButtons, "actionButtons");
        Activity activityLIZIZ = LIZIZ(context);
        if (activityLIZIZ == null) {
            activityLIZIZ = ActivityStack.getValidTopActivity();
        }
        if ((activityLIZIZ instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityLIZIZ) != null && drawable != null) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            try {
                AppCompatDialogFragment appCompatDialogFragment = CastInfoPanelUtils.LIZ;
                if (appCompatDialogFragment != null) {
                    appCompatDialogFragment.dismiss();
                }
                if (z) {
                    appCompatDialogFragmentBuild = CastInfoPanelUtils.LIZJ(i, drawable, fragmentActivity, title, desc, actionButtons, imageSize);
                } else {
                    BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
                    basicPanelDefaultHeader.setOnCloseClickListener(new View.OnClickListener() { // from class: X.04oX
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, ViewOnClickListenerC1253004oX.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC1253004oX viewOnClickListenerC1253004oX, View view) {
                            String simpleName;
                            viewOnClickListenerC1253004oX.getClass();
                            CastInfoPanelUtils.LIZIZ();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC1253004oX.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro11.uti.CastInfoPanelUtils$showInfoPanelForBottom$1", "com_ss_android_ugc_aweme_projectscreen_api_util_CastInfoPanelUtils$showInfoPanelForBottom$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    builder.content(CastInfoPanelUtils.LIZ(i, drawable, fragmentActivity, title, desc, actionButtons, imageSize));
                    builder.allowHeaderFloating(true);
                    builder.LJIILL = true;
                    builder.header(basicPanelDefaultHeader);
                    appCompatDialogFragmentBuild = builder.build();
                }
                CastInfoPanelUtils.LIZ = appCompatDialogFragmentBuild;
                if (appCompatDialogFragmentBuild != null) {
                    appCompatDialogFragmentBuild.show(supportFragmentManager, "");
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro11.uti.cas10", "sipan", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return true;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("log_location", "showHostCommonDialog");
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "activity is null");
        CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject);
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIGlobalDepend
    public final boolean showCastPlayExitGuideDialog(Context context, String title, String content, String leftButton, String rightButton, DialogInterface.OnClickListener onClickListener, DialogInterface.OnClickListener onClickListener2, boolean z, View.OnClickListener onClickListener3, int i) throws JSONException {
        ButtonStyleController.TextColorType textColorType;
        ButtonStyleController.TextColorType textColorType2;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(leftButton, "leftButton");
        Intrinsics.checkNotNullParameter(rightButton, "rightButton");
        Activity activityLIZIZ = LIZIZ(context);
        if (activityLIZIZ == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_location", "showHostCommonDialog");
            jSONObject.put(PushMessageHelper.ERROR_MESSAGE, "activity is null");
            CastSourceUIManager.INSTANCE.sendCastSDKLog("castsdk_send_exception_log", jSONObject);
            return false;
        }
        if (i == 1) {
            textColorType = ButtonStyleController.TextColorType.TextReverse;
        } else {
            textColorType = ButtonStyleController.TextColorType.Negative;
            if (i != 1) {
                textColorType2 = ButtonStyleController.TextColorType.TextReverse2;
            }
            DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(activityLIZIZ);
            duxAlertDialogBuilder.title(title);
            duxAlertDialogBuilder.message(content);
            duxAlertDialogBuilder.LJIIJ(leftButton, new ACListenerS567S0100000_48(onClickListener, 11), textColorType2);
            duxAlertDialogBuilder.positiveButton(rightButton, new ACListenerS567S0100000_48(onClickListener2, 12), textColorType);
            duxAlertDialogBuilder.LJI = z;
            duxAlertDialogBuilder.LIZJ = onClickListener3;
            AbstractDialogBuilder.LIZIZ(duxAlertDialogBuilder, AbstractDialog.CloseIconStyle.LIGHT);
            duxAlertDialogBuilder.show();
            return true;
        }
        textColorType2 = ButtonStyleController.TextColorType.TextReverse;
        DuxAlertDialogBuilder duxAlertDialogBuilder2 = new DuxAlertDialogBuilder(activityLIZIZ);
        duxAlertDialogBuilder2.title(title);
        duxAlertDialogBuilder2.message(content);
        duxAlertDialogBuilder2.LJIIJ(leftButton, new ACListenerS567S0100000_48(onClickListener, 11), textColorType2);
        duxAlertDialogBuilder2.positiveButton(rightButton, new ACListenerS567S0100000_48(onClickListener2, 12), textColorType);
        duxAlertDialogBuilder2.LJI = z;
        duxAlertDialogBuilder2.LIZJ = onClickListener3;
        AbstractDialogBuilder.LIZIZ(duxAlertDialogBuilder2, AbstractDialog.CloseIconStyle.LIGHT);
        duxAlertDialogBuilder2.show();
        return true;
    }
}
