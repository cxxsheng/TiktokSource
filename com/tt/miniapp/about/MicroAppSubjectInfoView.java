package com.tt.miniapp.about;

import X.C0XNL;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendOperateResult;
import com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil;
import com.bytedance.bdp.appbase.route.contextservice.entity.OpenSchemaError;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.titlemenu.item.MenuPage;
import com.tt.miniapp.view.SubPageTitleBarKt;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class MicroAppSubjectInfoView extends MenuPage implements LanguageChangeListener {
    public boolean com_tt_miniapp_about_MicroAppSubjectInfoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public void onLanguageChange() {
    }

    @Override // com.tt.miniapp.titlemenu.item.MenuPage, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_about_MicroAppSubjectInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public boolean useRawThirdPartyText() {
        return false;
    }

    private boolean showEmptyDocketNumber() {
        return SettingsDAO.getJSONObject(this.bdpAppContext.getApplicationContext(), Settings.BDP_REGISTRATION_INFO).optBoolean("is_show", true);
    }

    public void openMerchantOfficeWebsite(AboutInfo aboutInfo) throws JSONException {
        String schema = aboutInfo.merchantOfficeWebsite;
        SchemaInfo schemaInfo = SchemaInfo.parse(schema);
        if (schemaInfo != null && !TextUtils.isEmpty(schemaInfo.toSchema())) {
            JSONObject bdpLog = schemaInfo.getBdpLog();
            if (bdpLog == null) {
                bdpLog = new JSONObject();
            }
            try {
                bdpLog.put("merchant_mp_id", this.bdpAppContext.getAppInfo().getAppId());
                bdpLog.put("merchant_mp_name", this.bdpAppContext.getAppInfo().getAppName());
                bdpLog.put("merchant_from", "about_page");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.abo.mic18", "opmer5off6web2", "org/json/JSONException", ProfileManager.VERSION);
                BdpLogger.w("MicroAppSubjectInfoActivity", "append error", e);
            }
            SchemaInfo.Builder builder = new SchemaInfo.Builder(schemaInfo);
            builder.bdpLog(bdpLog);
            SchemaInfo schemaInfoBuild = builder.build();
            if (schemaInfoBuild != null && !TextUtils.isEmpty(schemaInfoBuild.toSchema())) {
                schema = schemaInfoBuild.toSchema();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openMerchantOfficeWebsite, ");
            sb.append(schema);
            BdpLogger.i("MicroAppSubjectInfoActivity", StringBuilderCache.release(sb));
            OpenSchemaUtil.openSchema(this.bdpAppContext, new OpenSchemaUtil.OpenSchemaParam(aboutInfo.merchantOfficeWebsite, "openMerchantOfficeWebsite"), new OpenSchemaUtil.OpenSchemaCallback() { // from class: com.tt.miniapp.about.MicroAppSubjectInfoView.5
                @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                public void onInvalidAppId() {
                    BdpLogger.w("MicroAppSubjectInfoActivity", "openMerchantOfficeWebsite, onInvalidAppId");
                }

                @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                public void onInvalidSchemaHost() {
                    BdpLogger.w("MicroAppSubjectInfoActivity", "openMerchantOfficeWebsite, onInvalidSchemaHost");
                }

                @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                public void onSucceed() {
                    BdpLogger.i("MicroAppSubjectInfoActivity", "openMerchantOfficeWebsite, onSucceed");
                }

                @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                public void onCommonError(ExtendOperateResult<OpenSchemaError> extendOperateResult) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openMerchantOfficeWebsite, onCommonError, ");
                    sb2.append(extendOperateResult.getErrMsg());
                    BdpLogger.w("MicroAppSubjectInfoActivity", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                public void onHostCannotOpenSchema(String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openMerchantOfficeWebsite, onHostCannotOpenSchema, ");
                    sb2.append(str);
                    BdpLogger.w("MicroAppSubjectInfoActivity", StringBuilderCache.release(sb2));
                }

                @Override // com.bytedance.bdp.appbase.cpapi.impl.common.handler.innerability.OpenSchemaUtil.OpenSchemaCallback
                public void onUnknownError(String str) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("openMerchantOfficeWebsite, onUnknownError, ");
                    sb2.append(str);
                    BdpLogger.w("MicroAppSubjectInfoActivity", StringBuilderCache.release(sb2));
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("openMerchantOfficeWebsite, invalid schema, ");
        sb2.append(schema);
        BdpLogger.e("MicroAppSubjectInfoActivity", StringBuilderCache.release(sb2));
    }

    public static boolean com_tt_miniapp_about_MicroAppSubjectInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(MicroAppSubjectInfoView microAppSubjectInfoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(microAppSubjectInfoView.com_tt_miniapp_about_MicroAppSubjectInfoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, microAppSubjectInfoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.abo.mic18", "com_tt_miniapp_about_MicroAppSubjectInfoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public MicroAppSubjectInfoView(final BdpAppContext bdpAppContext, final AboutInfo aboutInfo) {
        String string;
        super(bdpAppContext);
        final ViewGroup viewGroup = (ViewGroup) LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d24ae, this.targetView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, new FrameLayout.LayoutParams(-1, -1));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpl);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpo);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tv_version);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.yh0);
        final TextView textView5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.xpm);
        final TextView textView6 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2o0_res_0x7f0aba68);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m5p);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m5n);
        TextView textView7 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.nrd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_p_res_0x7f0a6c4d);
        TextView textView8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._15__res_0x7f0ab6d4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.p_o_res_0x7f0a6c4c);
        TextView textView9 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._2ou_res_0x7f0aba62);
        if (aboutInfo.isShowMerchant && !TextUtils.isEmpty(aboutInfo.merchantCorpName)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            textView9.setText(aboutInfo.merchantCorpName);
        }
        if (!TextUtils.isEmpty(aboutInfo.merchantOfficeWebsite)) {
            textView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060439));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView9, new View.OnClickListener() { // from class: com.tt.miniapp.about.MicroAppSubjectInfoView.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    com_tt_miniapp_about_MicroAppSubjectInfoView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public void com_tt_miniapp_about_MicroAppSubjectInfoView$1__onClick$___twin___(View view) throws JSONException {
                    AboutReporter aboutReporter = AboutReporter.INSTANCE;
                    BdpAppContext bdpAppContext2 = bdpAppContext;
                    AboutInfo aboutInfo2 = aboutInfo;
                    aboutReporter.reportMerchantClick(bdpAppContext2, aboutInfo2.name, aboutInfo2.merchantCorpName);
                    MicroAppSubjectInfoView.this.openMerchantOfficeWebsite(aboutInfo);
                }

                public static void com_tt_miniapp_about_MicroAppSubjectInfoView$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) throws JSONException {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_about_MicroAppSubjectInfoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    } else {
                        OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                        com_tt_miniapp_about_MicroAppSubjectInfoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                    }
                }

                public static void com_tt_miniapp_about_MicroAppSubjectInfoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) throws JSONException {
                    String simpleName;
                    anonymousClass1.com_tt_miniapp_about_MicroAppSubjectInfoView$1__onClick$___twin___(view);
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
                        CatcherTrace.reportThrowable(e, "c.tt.m.abo.MicroAppSubjectInfoView$1", "com_tt_miniapp_about_MicroAppSubjectInfoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (!TextUtils.isEmpty(aboutInfo.name)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(aboutInfo.name);
            sb.append(ResUtils.getString(R.string.__res_0x7f11590d));
            string = StringBuilderCache.release(sb);
        } else {
            string = ResUtils.getString(R.string.__res_0x7f11590d);
        }
        addHeader(SubPageTitleBarKt.initSubPageTitleBar(getContext(), string, new Function1<View, Unit>() { // from class: com.tt.miniapp.about.MicroAppSubjectInfoView.2
            @Override // kotlin.jvm.functions.Function1
            public Unit invoke(View view) {
                MicroAppSubjectInfoView.this.onBackPressed(100);
                return Unit.INSTANCE;
            }
        }).getRootView());
        if (TextUtils.isEmpty(aboutInfo.service_category)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        if (!TextUtils.isEmpty(aboutInfo.corp_name)) {
            textView.setText(aboutInfo.corp_name);
        }
        if (!TextUtils.isEmpty(aboutInfo.service_category) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isShown()) {
            textView2.setText(aboutInfo.service_category);
        }
        long j = aboutInfo.update_time;
        if (j != 0) {
            textView4.setText(DateUtils.parseDate(j * 1000));
        } else {
            textView4.setText(ResUtils.getString(R.string.__res_0x7f115b31));
        }
        ArrayList<String> arrayList = aboutInfo.domains;
        if (arrayList != null && arrayList.size() != 0) {
            final StringBuffer stringBuffer = new StringBuffer();
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (i > 0) {
                    stringBuffer.append("\n");
                }
                if (!viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.isShown()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
                }
                stringBuffer.append(arrayList.get(i));
            }
            if (arrayList.size() > 3) {
                final StringBuffer stringBuffer2 = new StringBuffer();
                int i2 = 0;
                while (true) {
                    stringBuffer2.append(arrayList.get(i2));
                    i2++;
                    if (i2 >= 3) {
                        break;
                    } else if (i2 > 0) {
                        stringBuffer2.append("\n");
                    }
                }
                textView5.setText(stringBuffer2);
                textView6.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView6, new View.OnClickListener() { // from class: com.tt.miniapp.about.MicroAppSubjectInfoView.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        com_tt_miniapp_about_MicroAppSubjectInfoView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                    }

                    public void com_tt_miniapp_about_MicroAppSubjectInfoView$3__onClick$___twin___(View view) {
                        if (MicroAppSubjectInfoView.this.getResources().getString(R.string.__res_0x7f1158fa).equals(textView6.getText().toString())) {
                            textView5.setText(stringBuffer);
                            textView6.setText(MicroAppSubjectInfoView.this.getResources().getString(R.string.__res_0x7f1158fb));
                        } else {
                            textView5.setText(stringBuffer2);
                            textView6.setText(MicroAppSubjectInfoView.this.getResources().getString(R.string.__res_0x7f1158fa));
                        }
                    }

                    public static void com_tt_miniapp_about_MicroAppSubjectInfoView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            com_tt_miniapp_about_MicroAppSubjectInfoView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                        } else {
                            OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                            com_tt_miniapp_about_MicroAppSubjectInfoView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                        }
                    }

                    public static void com_tt_miniapp_about_MicroAppSubjectInfoView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                        String simpleName;
                        anonymousClass3.com_tt_miniapp_about_MicroAppSubjectInfoView$3__onClick$___twin___(view);
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(System.currentTimeMillis());
                                sb2.append(",2,");
                                sb2.append(anonymousClass3.toString());
                                sb2.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb2.append(simpleName);
                                sb2.append(',');
                                sb2.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb2.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.tt.m.abo.MicroAppSubjectInfoView$3", "com_tt_miniapp_about_MicroAppSubjectInfoView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
            } else {
                textView5.setText(stringBuffer);
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        SpannableStringBuilder spannableStringBuilderCreateUserPrivacyCollectSpan = ((UserPrivacyAgreementService) bdpAppContext.getService(UserPrivacyAgreementService.class)).createUserPrivacyCollectSpan(bdpAppContext, null);
        if (spannableStringBuilderCreateUserPrivacyCollectSpan != null) {
            textView7.setText(useRawThirdPartyText() ? spannableStringBuilderCreateUserPrivacyCollectSpan.toString() : spannableStringBuilderCreateUserPrivacyCollectSpan);
            textView7.setMovementMethod(LinkMovementMethod.getInstance());
            textView7.setHighlightColor(ResUtils.getColor(R.color.__res_0x7f061367));
        }
        String str = aboutInfo.version;
        String version = bdpAppContext.getAppInfo().getVersion();
        str = TextUtils.isEmpty(version) ? str : version;
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.equals("null", str)) {
                textView3.setText(str);
            } else {
                textView3.setText(ResUtils.getString(R.string.__res_0x7f115b31));
            }
        }
        if (!TextUtils.isEmpty(aboutInfo.registrationNumber) && !"暂未查询到备案信息".equals(aboutInfo.registrationNumber)) {
            SpannableStringBuilder spannableStringBuilderCreateDocketNumberSpan = ((UserPrivacyAgreementService) bdpAppContext.getService(UserPrivacyAgreementService.class)).createDocketNumberSpan(bdpAppContext, aboutInfo.registrationNumber);
            if (spannableStringBuilderCreateDocketNumberSpan != null) {
                textView8.setText(spannableStringBuilderCreateDocketNumberSpan);
                textView8.setMovementMethod(LinkMovementMethod.getInstance());
                textView8.setHighlightColor(ResUtils.getColor(R.color.__res_0x7f061367));
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        } else if (showEmptyDocketNumber()) {
            textView8.setText("暂未查询到备案信息");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(viewGroup.getViewTreeObserver(), new ViewTreeObserver.OnScrollChangedListener() { // from class: com.tt.miniapp.about.MicroAppSubjectInfoView.4
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                MicroAppSubjectInfoView.this.mRefreshLayout.setScrollTop(!viewGroup.canScrollVertically(-1));
            }
        });
    }
}
