package com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush;

import X.C0HDD;
import X.C157H;
import X.C15AT;
import X.C15JU;
import X.C15JV;
import X.C16ET;
import X.C1726060uuP;
import X.C1854520yFb;
import X.InterfaceC19439010uf;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes38.dex */
public final class NoticePushGuideLogic extends BasicRipsLogic<C15AT> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C15JU Companion;
    public final ReadOnlyProperty aggregatedApi$delegate;
    public final Context context;
    public boolean firstShow;
    public final ReadOnlyProperty fragmentCompactApi$delegate;

    private final C15JV getAggregatedApi() {
        return (C15JV) this.aggregatedApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FragmentCompactApi getFragmentCompactApi() {
        return (FragmentCompactApi) this.fragmentCompactApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        C1854520yFb.LIZIZ(new ALambdaS867S0100000_36(this, 623), true);
    }

    public final void tryDisplay() {
        int intValue = ABManager.getInstance().getIntValue(false, "guide_open_push", 31744, 1);
        if (intValue != 0) {
            displayWithExperiment(intValue);
        } else {
            displayWithDefault();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.15JU] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NoticePushGuideLogic.class, "aggregatedApi", "getAggregatedApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/sessionheader/aggregated/AggregatedApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NoticePushGuideLogic.class, "fragmentCompactApi", "getFragmentCompactApi()Lcom/ss/android/ugc/aweme/im/sdk/module/session/rips/FragmentCompactApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.15JU
        };
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onResume() {
        super.onResume();
        if (this.firstShow || C0HDD.LIZJ((Context) getInjectionAware().get(Context.class, null))) {
            tryDisplay();
        }
        this.firstShow = false;
    }

    private final void displayWithDefault() {
        if (C0HDD.LIZJ(this.context)) {
            setState(AFLambdaS401S0000000_42.get$arr$(55));
            return;
        }
        if (System.currentTimeMillis() - ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJII() > 1296000000 && ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJFF() <= 3) {
            setState(AFLambdaS401S0000000_42.get$arr$(57));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "displayWithDefault", "()V", "0");
            return;
        }
        setState(AFLambdaS401S0000000_42.get$arr$(56));
    }

    public final void handleOnClickClose() {
        setState(AFLambdaS401S0000000_42.get$arr$(61));
        ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJ(System.currentTimeMillis());
        ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJI(((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJFF() + 1);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "handleOnClickClose", "()V", "0");
    }

    public final void handleOnClickItem() {
        setState(AFLambdaS401S0000000_42.get$arr$(62));
        if (ABManager.getInstance().getIntValue(false, "guide_open_push", 31744, 1) != 0) {
            openPush(this.context);
        } else {
            goNoticeSetting(this.context);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "handleOnClickItem", "()V", "0");
    }

    private final void goNoticeSetting(Context context) {
        C16ET c16etLIZ = C1726060uuP.LIZ("aweme://push_setting_manager", "push_setting_manager");
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticePushGuideLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.aggregatedApi$delegate = getInjectionAware().LJIIIZ(this, C15JV.class, null);
        this.fragmentCompactApi$delegate = getInjectionAware().LJIIIZ(this, FragmentCompactApi.class, null);
        this.context = (Context) getInjectionAware().get(Context.class, null);
        this.firstShow = true;
    }

    private final void openPush(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
            intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return;
        }
        try {
            C0HDD.LIZLLL(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.ses.ri.not63.not64", "oppus", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.settings.SETTINGS"));
        }
    }

    private final void displayWithExperiment(int i) {
        CharSequence charSequence;
        String string;
        if (C0HDD.LIZJ(this.context)) {
            IMLog.i("notification enabled dismiss guide");
            setState(AFLambdaS401S0000000_42.get$arr$(58));
            return;
        }
        long jLJII = ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJII();
        int intValue = SettingsManager.getInstance().getIntValue("notice_guide_show_interval", 7);
        int intValue2 = SettingsManager.getInstance().getIntValue("notice_guide_cancel_limit", 3);
        int iLJFF = ((InterfaceC19439010uf) C157H.LIZ(InterfaceC19439010uf.class)).LJFF();
        if (System.currentTimeMillis() - jLJII > intValue * 86400000 && iLJFF < intValue2) {
            C15AT state = getState();
            if (state != null) {
                charSequence = state.b;
            } else {
                charSequence = null;
            }
            if (TextUtils.isEmpty(charSequence) || this.firstShow) {
                this.firstShow = false;
                StringBuilder sb = new StringBuilder();
                if (i == 2 && getAggregatedApi().LIZ()) {
                    string = this.context.getString(R.string.__res_0x7f1148ac);
                } else {
                    string = this.context.getString(R.string.__res_0x7f1148ab);
                }
                sb.append(string);
                sb.append(this.context.getString(R.string.__res_0x7f1148aa));
                SpannableString spannableString = new SpannableString(sb.toString());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.context.getResources(), R.color.__res_0x7f0600fd)), spannableString.length() - 3, spannableString.length(), 33);
                setState(new ALambdaS926S0100000_42(spannableString, 270));
            }
            setState(AFLambdaS401S0000000_42.get$arr$(60));
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_setting_alert_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "com.ss.android.ugc.aweme.im.sdk.module.session.rips.noticepush.NoticePushGuideLogic", "displayWithExperiment", "(I)V", "0");
            return;
        }
        IMLog.i("notification stamp:" + jLJII + " limit:" + iLJFF + " $ dismiss guide");
        setState(AFLambdaS401S0000000_42.get$arr$(59));
    }
}
