package com.ss.android.ugc.aweme.openauthorize;

import X.C05GI;
import X.C0H7L;
import X.C0LI7;
import X.C0LIA;
import X.C0LIF;
import X.C0LIM;
import X.C0LIT;
import X.C0LJN;
import X.C0WXF;
import X.C0X1W;
import X.C1299940jp7;
import X.C1301380jrR;
import X.C1492000oot;
import X.C14QG;
import X.C19926612r7;
import X.C19926712r8;
import X.C19927512rG;
import X.C1HKN;
import X.C20607415dd;
import X.C20608515do;
import X.C20610615e9;
import X.C20847416bF;
import X.C2334631GKc;
import X.C535900KtF;
import X.C545680LLn;
import X.C811890VmK;
import X.C813950Vpe;
import X.InterfaceC20610815eB;
import X.InterfaceC2334821GKv;
import X.InterfaceC833600WgF;
import Y.ACListenerS266S0200000_51;
import Y.ADListenerS442S0200000_51;
import Y.AFunctionS482S0100000_51;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.api.model.VerifyObject;
import com.ss.android.ugc.aweme.openplatform.auth.AuthInfoRequester;
import com.ss.android.ugc.aweme.openplatform.auth.AuthModelManager;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment;
import com.ss.android.ugc.aweme.openplatform.auth.LynxAuthFragment$Companion$newInstance$1;
import com.ss.android.ugc.aweme.openplatform.auth.RelationAuthFragment;
import com.ss.android.ugc.aweme.openplatform.entity.CheckUserTicket;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.model.AuthorizationRequest;
import com.ss.android.ugc.aweme.openplatform.settings.OpenPlatformAuthBackBean;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.RouteMonitorDefault;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.ALambdaS937S0100000_53;
import kotlin.jvm.internal.ALambdaS98S1000000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class AwemeAuthorizedActivity extends AmeActivity implements InterfaceC2334821GKv {
    public static final C0LIF Companion = new Object() { // from class: X.0LIF
    };
    public static AuthClickCallBackWeb callBackWeb;
    public AuthLevelViewModel authLevelViewModel;
    public String callPackageName;
    public boolean hasResumed;
    public Long launchTime;
    public String mCallerSignature;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy statusView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 304));
    public final Lazy authTitleBar$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 302));

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        ExportedComposeEntry.onExportedActivityInlet(this);
        com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    private final DuxTextTitleBar getAuthTitleBar() {
        return (DuxTextTitleBar) this.authTitleBar$delegate.getValue();
    }

    public void com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity__onStop$___twin___() {
        super.onStop();
        C535900KtF.LJ("AwemeAuthorizedActivity", "onStop");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        super.finish();
        C535900KtF.LJ("AwemeAuthorizedActivity", "finish");
        overridePendingTransition(0, 0);
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) this.statusView$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        C535900KtF.LJ("AwemeAuthorizedActivity", "onPause");
    }

    @Override // android.app.Activity
    public void onRestart() {
        super.onRestart();
        C535900KtF.LJ("AwemeAuthorizedActivity", "onRestart");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        C535900KtF.LJ("AwemeAuthorizedActivity", "onResume");
    }

    public final void closeActivity() {
        C1HKN c1hkn;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.Al1();
        }
        AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
        if (authLevelViewModel2 != null && (c1hkn = authLevelViewModel2.I) != null) {
            c1hkn.onBack();
        }
    }

    public final boolean isFromDouYinSchema() {
        Uri data;
        String string;
        Intent intent = getIntent();
        if (intent == null || (data = intent.getData()) == null || (string = data.toString()) == null || !StringsKt__StringsJVMKt.startsWith$default(string, "douyinopenplatform://auth_v", false, 2, null)) {
            return false;
        }
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        C535900KtF.LJ("AwemeAuthorizedActivity", "onBackPressed");
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && authLevelViewModel.gl1()) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            OpenPlatformAuthBackBean openPlatformAuthBackBean = C14QG.LIZ;
            OpenPlatformAuthBackBean openPlatformAuthBackBean2 = (OpenPlatformAuthBackBean) settingsManager.getValueSafely("openplatform_auth_back_config", OpenPlatformAuthBackBean.class, openPlatformAuthBackBean);
            if (openPlatformAuthBackBean2 != null) {
                openPlatformAuthBackBean = openPlatformAuthBackBean2;
            }
            Integer lynx = openPlatformAuthBackBean.getLynx();
            if (lynx != null && lynx.intValue() == 1) {
                closeActivity();
                return;
            }
            return;
        }
        if (!C14QG.LIZ()) {
            return;
        }
        closeActivity();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        DmtLoadingDialog dmtLoadingDialog;
        WeakReference<DmtLoadingDialog> weakReference;
        super.onDestroy();
        C535900KtF.LJ("AwemeAuthorizedActivity", "onDestroy");
        ImmersionBar.with(this).destroy();
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (weakReference = authLevelViewModel.A) != null) {
            dmtLoadingDialog = weakReference.get();
        } else {
            dmtLoadingDialog = null;
        }
        C0X1W.LIZ(dmtLoadingDialog);
        Lazy<AuthModelManager> lazy = AuthModelManager.LIZIZ;
        AuthModelManager authModelManagerLIZ = C1492000oot.LIZ();
        AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
        if (authLevelViewModel2 == null) {
            authModelManagerLIZ.getClass();
        } else {
            ((Map) authModelManagerLIZ.LIZ.getValue()).remove(authLevelViewModel2.d);
        }
    }

    public final void requestAuthInfo() throws Throwable {
        String strLIZJ;
        AuthParams authParamsCl1;
        List<String> list = Utils.LIZ;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (authParamsCl1 = authLevelViewModel.cl1()) != null) {
            strLIZJ = authParamsCl1.LIZJ();
        } else {
            strLIZJ = null;
        }
        Utils.LJIIJJI(this, strLIZJ, "aweme://authorizedy", "click_open_auth");
        if (interceptAuth()) {
            return;
        }
        C535900KtF.LJ("AwemeAuthorizedActivity", "requestAuthInfo");
        AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
        if (authLevelViewModel2 != null) {
            authLevelViewModel2.Jl1(this, this);
        }
    }

    @Override // X.InterfaceC2334821GKv
    public void showRiskAuthPage() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uje);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        C813950Vpe c813950Vpe = new C813950Vpe();
        c813950Vpe.c = authLevelViewModel;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.a_8_res_0x7f0a0c6c, c813950Vpe);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void checkShowPrivacy() throws Throwable {
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            if (PrivacyDialogBusinessService.LIZJ().enable()) {
                PrivacyDialogBusinessService.LIZJ().LIZ(this, new InterfaceC833600WgF() { // from class: X.1HKO
                    @Override // X.InterfaceC833600WgF
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LIZIZ(Activity activity) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LIZJ() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LIZLLL(boolean z, Activity activity) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJ() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJFF(Activity activity) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJI(Activity activity) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJII() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJIIIZ(Activity activity, int i) {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void onReject() {
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void LJIIIIZZ(String type) {
                        Intrinsics.checkNotNullParameter(type, "type");
                    }

                    @Override // X.InterfaceC833600WgF
                    public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
                        DmtStatusView statusView = this.LIZ.getStatusView();
                        if (statusView != null) {
                            statusView.showLoading();
                        }
                        this.LIZ.checkParamAndEnv();
                        DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS482S0100000_51((Function1) new ALambdaS937S0100000_53(this.LIZ, 81), 19)).subscribe();
                    }
                });
                return;
            }
            Dialog dialogShowPrivacyPolicyDialog = MainServiceImpl.createIMainServicebyMonsterPlugin(false).showPrivacyPolicyDialog(this, false);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowPrivacyPolicyDialog, new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.openauthorize.AwemeAuthorizedActivity$checkShowPrivacy$2$1
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) throws JSONException {
                    DmtStatusView statusView = this.a.getStatusView();
                    if (statusView != null) {
                        statusView.showLoading();
                    }
                    this.a.checkParamAndEnv();
                    DeviceidManager.INSTANCE.getValidDeviceIdAsync().observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS482S0100000_51((Function1) new ALambdaS937S0100000_53(this.a, 82), 19)).subscribe();
                }
            });
            if (dialogShowPrivacyPolicyDialog.isShowing()) {
                return;
            }
            C535900KtF.LJ("AwemeAuthorizedActivity", "privacy policy dialog show");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowPrivacyPolicyDialog);
            return;
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.showLoading();
        }
        checkParamAndEnv();
        requestAuthInfo();
    }

    private final void mobAuthStatus() {
        AuthParams authParamsCl1;
        Bundle bundle;
        AuthLevelViewModel authLevelViewModel;
        AuthParams authParamsCl12;
        AuthLevelViewModel authLevelViewModel2;
        AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
        if (authLevelViewModel3 != null && (authParamsCl12 = authLevelViewModel3.cl1()) != null && ((Boolean) authParamsCl12.LJJIJ.getValue()).booleanValue() && (authLevelViewModel2 = this.authLevelViewModel) != null) {
            authLevelViewModel2.yl1("aweme_auth_qrcode_downgrade_sdk", new ALambdaS935S0100000_51(this, 235), false);
        }
        AuthLevelViewModel authLevelViewModel4 = this.authLevelViewModel;
        if (authLevelViewModel4 != null && (authParamsCl1 = authLevelViewModel4.cl1()) != null && (bundle = authParamsCl1.LIZJ) != null && bundle.getBoolean("switch_account_status_error") && (authLevelViewModel = this.authLevelViewModel) != null) {
            authLevelViewModel.yl1("aweme_auth_switch_account_error", null, false);
        }
    }

    public boolean interceptAuth() throws JSONException {
        List<String> blockSchemeList;
        String scheme;
        String string;
        Uri data;
        Uri data2;
        if (C0LIM.LIZ().getBlockSchemeOpen() == 1 && (blockSchemeList = C0LIM.LIZ().getBlockSchemeList()) != null) {
            Intent intent = getIntent();
            if (intent != null && (data2 = intent.getData()) != null) {
                scheme = data2.getScheme();
            } else {
                scheme = null;
            }
            if (CollectionsKt___CollectionsKt.contains(blockSchemeList, scheme)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schema=");
                Intent intent2 = getIntent();
                if (intent2 != null && (data = intent2.getData()) != null) {
                    string = data.toString();
                } else {
                    string = null;
                }
                sb.append(string);
                sb.append(" int blockSchemeList");
                C535900KtF.LIZJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb), null);
                SendAuth$Response sendAuth$Response = new SendAuth$Response();
                sendAuth$Response.errorCode = 10005;
                sendAuth$Response.errorMsg = getString(R.string.__res_0x7f1164ff);
                onAuthFailed(sendAuth$Response);
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC2334821GKv
    public void showLynxAuthView() {
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel == null) {
            return;
        }
        Intrinsics.checkNotNull(authLevelViewModel);
        LynxAuthFragment lynxAuthFragment = new LynxAuthFragment();
        lynxAuthFragment.g = authLevelViewModel;
        lynxAuthFragment.d = false;
        LynxAuthFragment$Companion$newInstance$1 lynxAuthFragment$Companion$newInstance$1 = new LynxAuthFragment$Companion$newInstance$1(lynxAuthFragment, authLevelViewModel);
        AuthLevelViewModel authLevelViewModel2 = lynxAuthFragment.g;
        if (authLevelViewModel2 != null) {
            authLevelViewModel2.K = lynxAuthFragment$Companion$newInstance$1;
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setVisibility(8);
        }
        DuxTextTitleBar authTitleBar = getAuthTitleBar();
        if (authTitleBar != null) {
            authTitleBar.setVisibility(8);
        }
        try {
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("LynxAuthFragment");
            if (fragmentFindFragmentByTag != null) {
                C535900KtF.LJ("AwemeAuthorizedActivity", "showLynxAuthView remove old fragment");
                FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope18.awe57", "showLynxAuthView", "java/lang/Exception", ProfileManager.VERSION);
            C535900KtF.LIZJ("AwemeAuthorizedActivity", "showLynxAuthView remove fragment error", e);
        }
        FragmentTransaction fragmentTransactionBeginTransaction2 = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction2, "beginTransaction(...)");
        fragmentTransactionBeginTransaction2.add(R.id.a_8_res_0x7f0a0c6c, lynxAuthFragment, "LynxAuthFragment");
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
    }

    public final void checkParamAndEnv() throws JSONException {
        Bundle extras;
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        C0LI7 c0li7;
        long jCurrentTimeMillis;
        String string;
        Uri data;
        String host;
        getCallerInfo(getIntent());
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            Intent intent2 = getIntent();
            if (((intent2 != null && (data = intent2.getData()) != null && (host = data.getHost()) != null && StringsKt__StringsJVMKt.startsWith$default(host, "authorizedy", false, 2, null)) || isFromDouYinSchema()) && ((string = extras.getString("openplatform_after_switch_account")) == null || string.length() == 0)) {
                handleSchemaParams(extras);
            }
            checkQrCodeAuth(extras);
            setSessionReferrer(extras);
            this.authLevelViewModel = (AuthLevelViewModel) ViewModelProviders.of(this, new C1299940jp7(this, extras, AuthJsbType.AUTH_NORMAL, 0)).get(AuthLevelViewModel.class);
            Lazy<AuthModelManager> lazy = AuthModelManager.LIZIZ;
            AuthModelManager authModelManagerLIZ = C1492000oot.LIZ();
            AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
            if (authLevelViewModel == null) {
                authModelManagerLIZ.getClass();
            } else {
                ((Map) authModelManagerLIZ.LIZ.getValue()).put(authLevelViewModel.d, authLevelViewModel);
            }
            AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
            if (authLevelViewModel2 != null) {
                authLevelViewModel2.hl1();
            }
            AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
            if (authLevelViewModel3 != null && (authParamsCl1 = authLevelViewModel3.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null && (c0li7 = authorizationRequestLJIIJ.LJ) != null) {
                Long l = this.launchTime;
                if (l != null) {
                    jCurrentTimeMillis = l.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                c0li7.LIZIZ(new C0LIA("douyin_ability_launch", jCurrentTimeMillis), null);
            }
            checkParams(extras);
            mobAuthStatus();
        }
        if (!NetworkUtils.isNetworkAvailable(this)) {
            C535900KtF.LIZJ("AwemeAuthorizedActivity", "network not available", null);
            SendAuth$Response sendAuth$Response = new SendAuth$Response();
            sendAuth$Response.errorCode = -12;
            sendAuth$Response.errorMsg = "";
            onAuthFailed(sendAuth$Response);
        }
    }

    private final boolean isCallerValid(String str) {
        String str2 = this.mCallerSignature;
        if (str2 == null) {
            return true;
        }
        return C0H7L.LIZJ(this, str, str2);
    }

    @Override // X.InterfaceC2334821GKv
    public void onAuthSuccess(SendAuth$Response sendAuth$Response) throws JSONException {
        sendResponse(sendAuth$Response);
        Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
        C19926712r8.LIZ();
    }

    public static void com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AwemeAuthorizedActivity awemeAuthorizedActivity) {
        awemeAuthorizedActivity.com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(awemeAuthorizedActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ope18.awe57", "com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void mobSendResultError(String str) {
        C535900KtF.LJ("AwemeAuthorizedActivity", str);
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null) {
            authLevelViewModel.yl1("aweme_auth_send_response_error", new ALambdaS98S1000000_49(str, 4), true);
        }
    }

    @Override // X.InterfaceC2334821GKv
    public void onLynxAuthResult(SendAuth$Response response) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        sendResponse(response);
        if (response.isSuccess()) {
            Lazy<ConcurrentHashMap<String, C19926612r7>> lazy = AuthInfoRequester.LJI;
            C19926712r8.LIZ();
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewFindViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    private final void checkParams(Bundle bundle) throws JSONException {
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL;
        String string;
        AuthParams authParamsCl1;
        AuthParams authParamsCl12;
        AuthorizationRequest authorizationRequestLJIIJ;
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (authParamsCl12 = authLevelViewModel.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl12.LJIIJ()) != null && authorizationRequestLJIIJ.checkArgs()) {
            return;
        }
        AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
        if (authLevelViewModel2 != null && (authParamsCl1 = authLevelViewModel2.cl1()) != null) {
            authfromLJIILJJIL = authParamsCl1.LJIILJJIL();
        } else {
            authfromLJIILJJIL = null;
        }
        if (authfromLJIILJJIL == AuthLevelViewModel.AUTHFROM.QR_CODE && bundle != null && (string = bundle.getString("token", "")) != null && string.length() > 0) {
            return;
        }
        SendAuth$Response sendAuth$Response = new SendAuth$Response();
        sendAuth$Response.errorCode = 10005;
        sendAuth$Response.errorMsg = getString(R.string.__res_0x7f1164ff);
        onAuthFailed(sendAuth$Response);
    }

    private final void setSessionReferrer(Bundle bundle) {
        String string;
        String string2 = bundle.getString("session_referrer");
        if (string2 != null && string2.length() > 0 && (string = bundle.getString("openplatform_after_switch_account")) != null && string.length() > 0) {
            C535900KtF.LIZ("AwemeAuthorizedActivity", "切换账号场景，不设置sessionReferrer");
            return;
        }
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        if (iRouteMonitorApiLJJJJLL == null) {
            iRouteMonitorApiLJJJJLL = new RouteMonitorDefault();
        }
        String strLJIIJ = iRouteMonitorApiLJJJJLL.LJIIJ(getIntent());
        if (!TextUtils.isEmpty(strLJIIJ)) {
            bundle.putString("session_referrer", iRouteMonitorApiLJJJJLL.LJIJ(strLJIIJ));
            return;
        }
        String str = this.callPackageName;
        if (str == null || Intrinsics.areEqual(str, getPackageName())) {
            return;
        }
        bundle.putString("session_referrer", this.callPackageName);
    }

    @Override // X.InterfaceC2334821GKv
    public void showAuthPage(PageInfo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAuthPage, scopes=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(it.getScopes(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C535900KtF.LJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb));
        DuxTextTitleBar authTitleBar = getAuthTitleBar();
        if (authTitleBar != null) {
            authTitleBar.setVisibility(0);
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setVisibility(8);
        }
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel == null) {
            return;
        }
        C20608515do c20608515do = AwemeAuthFragment.Companion;
        Intrinsics.checkNotNull(authLevelViewModel);
        C20607415dd c20607415dd = new C20607415dd(this);
        c20608515do.getClass();
        AwemeAuthFragment awemeAuthFragment = new AwemeAuthFragment();
        awemeAuthFragment.authLevelViewModel = authLevelViewModel;
        awemeAuthFragment.showStyle = c20607415dd;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.a_8_res_0x7f0a0c6c, awemeAuthFragment);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    private final void checkQrCodeAuth(Bundle bundle) {
        if (StringExtKt.isNotNullOrEmpty(bundle.getString("openplatform_after_switch_account"))) {
            C535900KtF.LJ("AwemeAuthorizedActivity", "Switch new Account to auth");
            if (!C19927512rG.LIZ) {
                C535900KtF.LIZJ("AwemeAuthorizedActivity", "isSwitchingAccount = false", null);
                bundle.putBoolean("switch_account_status_error", true);
                if (Intrinsics.areEqual(bundle.getString("source"), AuthLevelViewModel.AUTHFROM.QR_CODE.getKey()) && C0LIM.LIZ().getQrCodeSwitchAccountDowngrade() == 1) {
                    bundle.putString("source", AuthLevelViewModel.AUTHFROM.SDK.getKey());
                    bundle.putBoolean("qrcode_downgrade_sdk", true);
                    C535900KtF.LIZJ("AwemeAuthorizedActivity", "Switch Account, source=qrCode, 降级到SDK授权", null);
                }
            }
            C19927512rG.LIZ(false);
        }
        if (C0LIM.LIZ().getQrCodeExternalPackageDowngrade() == 1 && Intrinsics.areEqual(bundle.getString("source"), AuthLevelViewModel.AUTHFROM.QR_CODE.getKey()) && !Intrinsics.areEqual(this.callPackageName, getPackageName())) {
            bundle.putString("source", AuthLevelViewModel.AUTHFROM.SDK.getKey());
            bundle.putBoolean("qrcode_downgrade_sdk", true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("source=qrCode, callPackageName=");
            sb.append(this.callPackageName);
            sb.append(" packageName=");
            sb.append(getPackageName());
            sb.append(", 降级到SDK授权");
            C535900KtF.LIZJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb), null);
        }
    }

    private final void getCallerInfo(Intent intent) {
        boolean z;
        String str;
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        AuthParams authParamsCl12;
        AuthorizationRequest authorizationRequestLJIIJ2;
        AuthParams authParamsCl13;
        AuthorizationRequest authorizationRequestLJIIJ3;
        if (intent == null) {
            return;
        }
        String strLIZ = C545680LLn.LIZ(this);
        this.callPackageName = strLIZ;
        if (strLIZ != null && strLIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && C545680LLn.LIZJ(this, strLIZ)) {
            intent.putExtra("_bytedance_params_type_caller_package", strLIZ);
            AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
            String str2 = null;
            if (authLevelViewModel != null && (authParamsCl13 = authLevelViewModel.cl1()) != null && (authorizationRequestLJIIJ3 = authParamsCl13.LJIIJ()) != null) {
                str = authorizationRequestLJIIJ3.callerPackage;
            } else {
                str = null;
            }
            AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
            if (authLevelViewModel2 != null && (authParamsCl12 = authLevelViewModel2.cl1()) != null && (authorizationRequestLJIIJ2 = authParamsCl12.LJIIJ()) != null) {
                authorizationRequestLJIIJ2.callerPackage = strLIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("referPackageName: ");
            sb.append(strLIZ);
            sb.append(" \nnewPackageName: ");
            AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
            if (authLevelViewModel3 != null && (authParamsCl1 = authLevelViewModel3.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null) {
                str2 = authorizationRequestLJIIJ.callerPackage;
            }
            sb.append(str2);
            sb.append("\noldPackageName: ");
            sb.append(str);
            C535900KtF.LJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb));
            try {
                List<String> listLIZ = C0H7L.LIZ(this, strLIZ);
                if (listLIZ != null && (!listLIZ.isEmpty())) {
                    this.mCallerSignature = listLIZ.get(0);
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ope18.awe57", "gcal7i", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (strLIZ == null) {
            strLIZ = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("openplatform_package_name", strLIZ);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_call_package", intent.getStringExtra("_bytedance_params_type_caller_package"));
        eventJsonBuilderNewBuilder.addValuePair("client_key", intent.getStringExtra("_bytedance_params_client_key"));
        TerminalMonitor.monitorStatusRate("openplatform_get_package", 1, eventJsonBuilderNewBuilder.build());
    }

    private final void handleSchemaParams(Bundle bundle) {
        if (!TextUtils.equals(bundle.getString("source"), AuthLevelViewModel.AUTHFROM.SCHEMA.getKey())) {
            bundle.putString("source", AuthLevelViewModel.AUTHFROM.QR_CODE.getKey());
        }
        if (isFromDouYinSchema()) {
            bundle.putString("source", AuthLevelViewModel.AUTHFROM.SCHEMA_DOUYIN.getKey());
        }
        AuthorizationRequest authorizationRequest = new AuthorizationRequest();
        authorizationRequest.clientKey = bundle.getString("client_key");
        authorizationRequest.scope = bundle.getString("scopes");
        authorizationRequest.optionalScope0 = bundle.getString("optional_scope_uncheck");
        authorizationRequest.optionalScope1 = bundle.getString("optional_scope_check");
        authorizationRequest.redirectUri = bundle.getString("redirect_uri");
        authorizationRequest.state = bundle.getString("state");
        String string = bundle.getString("auth_from");
        if (string == null) {
            string = "schema";
        }
        authorizationRequest.authFrom = string;
        VerifyObject verifyObject = new VerifyObject();
        verifyObject.setVerifyTic(bundle.getString("ticket"));
        verifyObject.setVerifyScope(bundle.getString("certification_scope"));
        verifyObject.setVerifyOpenId(bundle.getString("openid"));
        authorizationRequest.LIZIZ = verifyObject;
        Bundle bundle2 = new Bundle();
        authorizationRequest.extras = bundle2;
        bundle2.putBoolean("not_skip_confirm", Intrinsics.areEqual(bundle.getString("not_skip_confirm"), "true"));
        if (TextUtils.equals(bundle.getString("source"), AuthLevelViewModel.AUTHFROM.QR_CODE.getKey())) {
            authorizationRequest.extras.putBoolean("not_skip_confirm", true);
        }
        authorizationRequest.extras.putString("enter_from", bundle.getString("enter_from"));
        authorizationRequest.extras.putBoolean("show_switch_account_dialog", Intrinsics.areEqual(bundle.getString("show_switch_account_dialog"), "true"));
        authorizationRequest.toBundle(bundle);
        String string2 = bundle.getString("comment_id");
        if (string2 != null && string2.length() > 0) {
            bundle.putString("_bytedance_params_auth_comment_id", string2);
        }
    }

    public void com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity__onCreate$___twin___(Bundle bundle) throws Throwable {
        AuthParams authParamsCl1;
        String strLIZJ;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        super.onCreate(bundle);
        C535900KtF.LJ("AwemeAuthorizedActivity", "onCreate");
        this.launchTime = Long.valueOf(System.currentTimeMillis());
        if (PreinstallUtils.LIZIZ(this)) {
            try {
                PreinstallUtils.LIZLLL(this, getIntent());
                finish();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre79.pre80", "for2tra42peacwhi3noaut5", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
        }
        Window window2 = getWindow();
        if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setBackground(null);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2720);
        DuxTextTitleBar authTitleBar = getAuthTitleBar();
        String str = "";
        if (authTitleBar != null) {
            authTitleBar.setTitle("");
        }
        DuxTextTitleBar authTitleBar2 = getAuthTitleBar();
        if (authTitleBar2 != null) {
            authTitleBar2.LIZLLL(false);
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
            builderCreateDefaultBuilder.useDefaultLoadingView();
            statusView.setBuilder(builderCreateDefaultBuilder);
        }
        List<String> list = Utils.LIZ;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
        if (authLevelViewModel != null && (authParamsCl1 = authLevelViewModel.cl1()) != null && (strLIZJ = authParamsCl1.LIZJ()) != null) {
            str = strLIZJ;
        }
        Utils.LIZ(intent, "oauth", str);
        checkShowPrivacy();
        DuxTextTitleBar authTitleBar3 = getAuthTitleBar();
        if (authTitleBar3 != null) {
            authTitleBar3.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.1HKJ
                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onEndBtnClick(View view) {
                }

                @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
                public final void onBackClick(View view) {
                    if (NoDoubleClickUtils.isDoubleClick(view)) {
                        return;
                    }
                    this.a.closeActivity();
                }
            });
        }
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    public final void sendResponse(SendAuth$Response sendAuth$Response) throws JSONException {
        AuthLevelViewModel authLevelViewModel;
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL;
        String str;
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        AuthParams authParamsCl12;
        AuthorizationRequest authorizationRequestLJIIJ2;
        AuthParams authParamsCl13;
        List<String> listEl1;
        if (sendAuth$Response == null) {
            C535900KtF.LJ("AwemeAuthorizedActivity", "sendResult fail: Response is null");
        }
        AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
        if (authLevelViewModel2 != null) {
            authLevelViewModel2.ll1(sendAuth$Response);
        }
        AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
        int i = 0;
        if ((authLevelViewModel3 == null || !authLevelViewModel3.gl1()) && (authLevelViewModel = this.authLevelViewModel) != null) {
            authLevelViewModel.xl1(sendAuth$Response);
        }
        AuthLevelViewModel authLevelViewModel4 = this.authLevelViewModel;
        if (authLevelViewModel4 != null && (listEl1 = authLevelViewModel4.el1()) != null && (!listEl1.isEmpty()) && sendAuth$Response != null) {
            StringBuilder sb = StringBuilderCache.get();
            String str2 = sendAuth$Response.errorMsg;
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(" deny scopes=");
            AuthLevelViewModel authLevelViewModel5 = this.authLevelViewModel;
            Intrinsics.checkNotNull(authLevelViewModel5);
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(authLevelViewModel5.el1(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
            sendAuth$Response.errorMsg = StringBuilderCache.release(sb);
        }
        AuthLevelViewModel authLevelViewModel6 = this.authLevelViewModel;
        if (authLevelViewModel6 != null) {
            if (sendAuth$Response != null) {
                i = sendAuth$Response.errorCode;
            }
            authLevelViewModel6.jl1(i);
        }
        AuthLevelViewModel authLevelViewModel7 = this.authLevelViewModel;
        String str3 = null;
        if (authLevelViewModel7 != null && (authParamsCl13 = authLevelViewModel7.cl1()) != null) {
            authfromLJIILJJIL = authParamsCl13.LJIILJJIL();
        } else {
            authfromLJIILJJIL = null;
        }
        if (authfromLJIILJJIL != AuthLevelViewModel.AUTHFROM.QR_CODE) {
            if (sendAuth$Response != null) {
                AuthLevelViewModel authLevelViewModel8 = this.authLevelViewModel;
                if (authLevelViewModel8 != null && (authParamsCl12 = authLevelViewModel8.cl1()) != null && (authorizationRequestLJIIJ2 = authParamsCl12.LJIIJ()) != null) {
                    str = authorizationRequestLJIIJ2.state;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    AuthLevelViewModel authLevelViewModel9 = this.authLevelViewModel;
                    if (authLevelViewModel9 != null && (authParamsCl1 = authLevelViewModel9.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null) {
                        str3 = authorizationRequestLJIIJ.state;
                    }
                    sendAuth$Response.LIZ = str3;
                }
                Bundle bundle = new Bundle();
                sendAuth$Response.toBundle(bundle);
                C0LJN c0ljn = new C0LJN();
                c0ljn.fromBundle(bundle);
                sendResult(c0ljn);
            }
        } else {
            C535900KtF.LJ("AwemeAuthorizedActivity", "sendResult : isFromQrCodeScan");
        }
        Intent intent = new Intent();
        intent.putExtra("aweme_auth_host_app", C0LIT.LIZ());
        setResult(-1, intent);
        finish();
    }

    private final void sendResult(C0LJN c0ljn) {
        AuthParams authParamsCl1;
        AuthorizationRequest authorizationRequestLJIIJ;
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL;
        AuthLevelViewModel.AUTHFROM authfromLJIILJJIL2;
        AuthLevelViewModel authLevelViewModel;
        AuthParams authParamsCl12;
        String str;
        String str2;
        Intent intent;
        Uri uriBuild;
        AuthParams authParamsCl13;
        AuthParams authParamsCl14;
        AuthorizationRequest authorizationRequestLJIIJ2;
        AuthParams authParamsCl15;
        String strYk1;
        String strYk12;
        AuthParams authParamsCl16;
        AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
        if (authLevelViewModel2 != null && (authParamsCl1 = authLevelViewModel2.cl1()) != null && (authorizationRequestLJIIJ = authParamsCl1.LJIIJ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendResult: resp: ");
            sb.append(C811890VmK.LIZIZ(c0ljn));
            sb.append(", req: ");
            sb.append(C811890VmK.LIZ(authorizationRequestLJIIJ));
            C535900KtF.LJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb));
            c0ljn.LIZJ = authorizationRequestLJIIJ.LIZLLL;
            C0LI7 c0li7 = authorizationRequestLJIIJ.LJ;
            Intrinsics.checkNotNullParameter(c0li7, "<set-?>");
            c0ljn.LIZLLL = c0li7;
            AuthLevelViewModel authLevelViewModel3 = this.authLevelViewModel;
            if (authLevelViewModel3 != null && (authParamsCl16 = authLevelViewModel3.cl1()) != null) {
                authfromLJIILJJIL = authParamsCl16.LJIILJJIL();
            } else {
                authfromLJIILJJIL = null;
            }
            if (authfromLJIILJJIL == AuthLevelViewModel.AUTHFROM.JSB) {
                String strYk13 = "0";
                if (c0ljn.isSuccess()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendResult: isJSBAuth callBackWeb,autoAuth=");
                    AuthLevelViewModel authLevelViewModel4 = this.authLevelViewModel;
                    if (authLevelViewModel4 != null) {
                        strYk12 = authLevelViewModel4.Yk1();
                    } else {
                        strYk12 = null;
                    }
                    sb2.append(strYk12);
                    C535900KtF.LJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb2));
                    AuthClickCallBackWeb authClickCallBackWeb = callBackWeb;
                    if (authClickCallBackWeb != null) {
                        String str3 = c0ljn.authCode;
                        AuthLevelViewModel authLevelViewModel5 = this.authLevelViewModel;
                        if (authLevelViewModel5 != null) {
                            strYk13 = authLevelViewModel5.Yk1();
                        }
                        authClickCallBackWeb.onClick(str3, strYk13);
                    }
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("sendResult : isJSBAuth callBackWeb,autoAuth=");
                    AuthLevelViewModel authLevelViewModel6 = this.authLevelViewModel;
                    if (authLevelViewModel6 != null) {
                        strYk1 = authLevelViewModel6.Yk1();
                    } else {
                        strYk1 = null;
                    }
                    sb3.append(strYk1);
                    sb3.append(", errCode=");
                    sb3.append(c0ljn.errorCode);
                    sb3.append(", errorMsg: ");
                    sb3.append(c0ljn.errorMsg);
                    C535900KtF.LJ("AwemeAuthorizedActivity", StringBuilderCache.release(sb3));
                    AuthClickCallBackWeb authClickCallBackWeb2 = callBackWeb;
                    if (authClickCallBackWeb2 != null) {
                        String strValueOf = String.valueOf(c0ljn.errorCode);
                        String str4 = c0ljn.errorMsg;
                        AuthLevelViewModel authLevelViewModel7 = this.authLevelViewModel;
                        if (authLevelViewModel7 != null) {
                            strYk13 = authLevelViewModel7.Yk1();
                        }
                        authClickCallBackWeb2.onError(strValueOf, str4, strYk13);
                    }
                }
                callBackWeb = null;
                return;
            }
            AuthLevelViewModel authLevelViewModel8 = this.authLevelViewModel;
            if (authLevelViewModel8 != null && (authParamsCl15 = authLevelViewModel8.cl1()) != null) {
                authfromLJIILJJIL2 = authParamsCl15.LJIILJJIL();
            } else {
                authfromLJIILJJIL2 = null;
            }
            if (authfromLJIILJJIL2 == AuthLevelViewModel.AUTHFROM.SCHEMA_DOUYIN && (authLevelViewModel = this.authLevelViewModel) != null && (authParamsCl12 = authLevelViewModel.cl1()) != null && ((Boolean) authParamsCl12.LJJIIJZLJL.getValue()).booleanValue()) {
                AuthLevelViewModel authLevelViewModel9 = this.authLevelViewModel;
                if (authLevelViewModel9 != null && (authParamsCl14 = authLevelViewModel9.cl1()) != null && (authorizationRequestLJIIJ2 = authParamsCl14.LJIIJ()) != null) {
                    str = authorizationRequestLJIIJ2.redirectUri;
                } else {
                    str = null;
                }
                AuthLevelViewModel authLevelViewModel10 = this.authLevelViewModel;
                if (authLevelViewModel10 != null && (authParamsCl13 = authLevelViewModel10.cl1()) != null) {
                    str2 = (String) authParamsCl13.LJJIIZ.getValue();
                } else {
                    str2 = null;
                }
                if (!Intrinsics.areEqual(getPackageName(), str2)) {
                    try {
                        if (!c0ljn.isSuccess()) {
                            if (str2 != null) {
                                intent = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(getPackageManager(), str2);
                            } else {
                                return;
                            }
                        } else {
                            try {
                                uriBuild = Uri.parse(str).buildUpon().appendQueryParameter("code", c0ljn.authCode).appendQueryParameter("state", c0ljn.LIZ).appendQueryParameter("scopes", c0ljn.grantedPermissions).build();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.ope25", "opred1uri", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            if (uriBuild != null) {
                                intent = new Intent("android.intent.action.VIEW", uriBuild);
                                intent.addFlags(67108864);
                                intent.addFlags(268435456);
                            } else {
                                intent = null;
                            }
                            if (str2 != null) {
                                if (intent != null) {
                                    intent.setPackage(str2);
                                    if (intent.resolveActivity(getPackageManager()) == null) {
                                        if (intent != null) {
                                            intent.setPackage(null);
                                        } else {
                                            return;
                                        }
                                    }
                                } else {
                                    return;
                                }
                            }
                        }
                        if (intent != null) {
                            C0LIT.LIZIZ(intent);
                            AppJumpEntry.startActivity((Context) this, intent, (Cert) TokenCert.Companion.with("bpea-auth_response"));
                            return;
                        }
                        return;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.ope25", "opred1uri", "java/lang/Exception", ProfileManager.VERSION);
                        C535900KtF.LIZLLL("OpenResponseUtils", e2);
                        return;
                    }
                }
                return;
            }
            C0LIT.LIZJ(this, authorizationRequestLJIIJ, c0ljn, this.mCallerSignature, new ALambdaS882S0100000_51(this, 303), AFLambdaS398S0000000_40.get$arr$(93), new ALambdaS935S0100000_51(this, 236));
            return;
        }
        mobSendResultError("sendResult fail: originRequest is null");
    }

    @Override // X.InterfaceC2334821GKv
    public void onAuthFailed(SendAuth$Response response) throws JSONException {
        String name;
        CheckUserTicket.Info data;
        CheckUserTicket.User user;
        String nickname;
        CheckUserTicket.Info data2;
        CheckUserTicket.Client client;
        MutableLiveData<CheckUserTicket> mutableLiveData;
        AuthParams authParamsCl1;
        Intrinsics.checkNotNullParameter(response, "response");
        int i = response.errorCode;
        if (i != -2) {
            if (i != 10023) {
                CheckUserTicket value = null;
                authfromLJIILJJIL = null;
                AuthLevelViewModel.AUTHFROM authfromLJIILJJIL = null;
                value = null;
                if (i != 20001) {
                    if (i != 30004) {
                        switch (i) {
                            case 2190016:
                                C2334631GKc c2334631GKc = C2334631GKc.LIZ;
                                ALambdaS576S0200000_51 aLambdaS576S0200000_51 = new ALambdaS576S0200000_51(this, response, 63);
                                c2334631GKc.getClass();
                                C2334631GKc.LJII(this, R.string.__res_0x7f11656b, aLambdaS576S0200000_51);
                                break;
                            case 2190017:
                                C2334631GKc c2334631GKc2 = C2334631GKc.LIZ;
                                ALambdaS576S0200000_51 aLambdaS576S0200000_512 = new ALambdaS576S0200000_51(this, response, 64);
                                c2334631GKc2.getClass();
                                C2334631GKc.LJII(this, R.string.__res_0x7f116532, aLambdaS576S0200000_512);
                                break;
                            default:
                                AuthLevelViewModel authLevelViewModel = this.authLevelViewModel;
                                if (authLevelViewModel != null && (authParamsCl1 = authLevelViewModel.cl1()) != null) {
                                    authfromLJIILJJIL = authParamsCl1.LJIILJJIL();
                                }
                                if (authfromLJIILJJIL == AuthLevelViewModel.AUTHFROM.QR_CODE) {
                                    String str = response.errorMsg;
                                    if (str != null && str.length() != 0 && str != null) {
                                        DmtToast.makeNeutralToast(this, str).show();
                                        sendResponse(response);
                                        break;
                                    }
                                } else {
                                    C1301380jrR c1301380jrR = C1301380jrR.LIZ;
                                    String str2 = response.errorMsg;
                                    ACListenerS266S0200000_51 aCListenerS266S0200000_51 = new ACListenerS266S0200000_51(response, this, 4);
                                    c1301380jrR.getClass();
                                    C1301380jrR.LIZ(this, str2, aCListenerS266S0200000_51);
                                    break;
                                }
                                break;
                        }
                        return;
                    }
                } else {
                    DmtDialog.Builder builder = new DmtDialog.Builder(this);
                    builder.setPositiveButton(R.string.__res_0x7f116536, new DialogInterface.OnClickListener() { // from class: X.1GwP
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i2) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.setTitle(getString(R.string.__res_0x7f11652e));
                    AuthLevelViewModel authLevelViewModel2 = this.authLevelViewModel;
                    if (authLevelViewModel2 != null && (mutableLiveData = authLevelViewModel2.j) != null) {
                        value = mutableLiveData.getValue();
                    }
                    String string = getString(R.string.__res_0x7f11652d);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    Object[] objArr = new Object[3];
                    String str3 = "";
                    if (value == null || (data2 = value.getData()) == null || (client = data2.getClient()) == null || (name = client.getName()) == null) {
                        name = "";
                    }
                    objArr[0] = name;
                    if (value != null && (data = value.getData()) != null && (user = data.getUser()) != null && (nickname = user.getNickname()) != null) {
                        str3 = nickname;
                    }
                    objArr[1] = str3;
                    objArr[2] = AccountProxyService.userService().getCurUser().getNickname();
                    String str4 = String.format(string, Arrays.copyOf(objArr, 3));
                    Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                    builder.setMessage(str4);
                    Dialog dialogShowDmtDialog = builder.create().showDmtDialog();
                    dialogShowDmtDialog.setCanceledOnTouchOutside(false);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDmtDialog, new ADListenerS442S0200000_51(this, response, 1));
                    return;
                }
            } else {
                C1301380jrR c1301380jrR2 = C1301380jrR.LIZ;
                String str5 = response.errorMsg;
                ACListenerS266S0200000_51 aCListenerS266S0200000_512 = new ACListenerS266S0200000_51(response, this, 3);
                c1301380jrR2.getClass();
                C1301380jrR.LIZ(this, str5, aCListenerS266S0200000_512);
                return;
            }
        }
        sendResponse(response);
    }

    public static void com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(AwemeAuthorizedActivity awemeAuthorizedActivity, Bundle bundle) throws Throwable {
        String name = awemeAuthorizedActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(awemeAuthorizedActivity.getSupportFragmentManager());
        }
        awemeAuthorizedActivity.com_ss_android_ugc_aweme_openauthorize_AwemeAuthorizedActivity__onCreate$___twin___(bundle);
    }

    @Override // X.InterfaceC2334821GKv
    public void showRelationAuthView(C20847416bF relationAuthParams, InterfaceC20610815eB service, C05GI listener) {
        Intrinsics.checkNotNullParameter(relationAuthParams, "relationAuthParams");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.uje);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(8);
        }
        C20610615e9 c20610615e9 = RelationAuthFragment.Companion;
        C0WXF c0wxf = new C0WXF() { // from class: X.1HKI
            @Override // X.C0WXF
            public final void zG(DialogFragment dialogFragment) {
                Intrinsics.checkNotNullParameter(dialogFragment, "dialogFragment");
                dialogFragment.dismissAllowingStateLoss();
                this.a.closeActivity();
            }
        };
        c20610615e9.getClass();
        RelationAuthFragment relationAuthFragmentLIZ = C20610615e9.LIZ(relationAuthParams, service, listener, c0wxf, false);
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(relationAuthFragmentLIZ, "RelationAuthFragment");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
