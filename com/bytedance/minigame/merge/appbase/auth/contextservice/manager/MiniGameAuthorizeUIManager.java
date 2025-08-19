package com.bytedance.minigame.merge.appbase.auth.contextservice.manager;

import android.app.Activity;
import android.app.Application;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.OnGlobalPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.api.router.BdpRouterService;
import com.byted.mgl.merge.service.api.ui.BdpGameHostBaseUIService;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.DefaultValueConfig;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomColorConfig;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpCustomRadiusConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.contextservice.PermissionFlavorProvider;
import com.bytedance.minigame.merge.appbase.auth.ui.BaseView;
import com.bytedance.minigame.merge.appbase.auth.ui.GeneralInfoAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.MultipleAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.NormalAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.PhoneNumberAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.RealNameAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.SubscribeMsgAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.UserInfoAuthView;
import com.bytedance.minigame.merge.appbase.auth.ui.dialog.AuthDialogImpl;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class MiniGameAuthorizeUIManager extends AuthorizeUIManager {
    public final MiniGameAuthorizeUIManager$mListener$1 mListener;
    public final Lazy uiDefaultValueConfig$delegate;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthEvent.values().length];
            try {
                iArr[AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.con8.man.MiniGameAuthorizeUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthEvent.EVENT_THIRD_PART_AUTHORIZE_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.me.app.aut.con8.man.MiniGameAuthorizeUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void handleSystemNeverShowPermissionDialog(Activity activity, String[] neverAskPermissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(neverAskPermissions, "neverAskPermissions");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public DefaultValueConfig getDefaultValueConfig() {
        return getUiDefaultValueConfig();
    }

    private final DefaultValueConfig getUiDefaultValueConfig() {
        return (DefaultValueConfig) this.uiDefaultValueConfig$delegate.getValue();
    }

    private final AuthViewProperty.Builder createCommonProperty() {
        IAppInfo appInfo = getAppContext().getAppInfo();
        AuthViewProperty.Builder builder = new AuthViewProperty.Builder();
        builder.setAppIconURL(appInfo.getIcon());
        builder.setAuthTitleText(appInfo.getAppName());
        return builder;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public Activity getCurrentActivity() {
        Activity injectActivity = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity();
        if (injectActivity == null) {
            return getAppContext().getCurrentActivity();
        }
        return injectActivity;
    }

    private final AuthViewProperty.PrivacyPolicyConfig getPrivacyPolicyConfig() {
        if (TextUtils.isEmpty(getAppContext().getAppInfo().getPrivacyPolicyUrl())) {
            return null;
        }
        return new AuthViewProperty.PrivacyPolicyConfig(getAppContext().getAppInfo().getAppName(), null, null);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public void onDestroyed() {
        try {
            ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().removePermissionResultListener(this.mListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.con8.man.min82", "odes5", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("AuthorizeUIManager", e);
        }
    }

    private final AuthViewStyle.CornerRadius createDialogRadius() {
        BdpCustomRadiusConfig bdpCustomRadiusConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig().getBdpCustomRadiusConfig();
        AuthViewStyle.CornerRadius.Builder builder = new AuthViewStyle.CornerRadius.Builder();
        builder.setAppLogoCornerRadiusRatio(bdpCustomRadiusConfig.getMicroAppLogoCornerRadiusRatio());
        builder.setAvatarCornerRadiusRatio(bdpCustomRadiusConfig.getAvatarAppLogoCornerRadiusRatio());
        builder.setButtonCornerRadius(UIUtils.dip2Px(getAppContext().getApplicationContext(), bdpCustomRadiusConfig.getBtnCornerRadius()));
        AuthViewStyle.CornerRadius cornerRadiusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(cornerRadiusBuild, "Builder().setAppLogoCorn…\n                .build()");
        return cornerRadiusBuild;
    }

    private final AuthViewStyle.Color createDialogColor() {
        BdpCustomColorConfig bdpCustomColorConfig = ((BdpGameHostBaseUIService) BdpManager.getInst().getService(BdpGameHostBaseUIService.class)).getHostCustomUiConfig().getBdpCustomColorConfig();
        AuthViewStyle.Color.Builder builder = new AuthViewStyle.Color.Builder();
        builder.setPositiveTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getPositiveItemNegativeTextColor()));
        builder.setPositiveBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getMglPositiveColor()));
        builder.setNegativeTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getMglNegativeTextColor()));
        builder.setNegativeBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getMglNegativeColor()));
        builder.setPositiveColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getMglPositiveColor()));
        builder.setRequiredCheckBoxColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getMglRequiredPositiveColor()));
        builder.setNegativeCheckBoxColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bdpCustomColorConfig.getNegativeCheckboxColor()));
        builder.setTransparentColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"));
        builder.setBlackColorArray(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#CD000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#9A000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#68000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#34000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0c000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#14000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0A000000")});
        AuthViewStyle.Color colorBuild = builder.build(getAppContext());
        Intrinsics.checkNotNullExpressionValue(colorBuild, "Builder().setPositiveTex…     )).build(appContext)");
        return colorBuild;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewStyle createAuthViewStyle(AuthViewStyle.Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        return new AuthViewStyle(createDialogColor(), createDialogRadius(), layout);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.byted.mgl.merge.service.api.privacy.permission.OnGlobalPermitListener, com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager$mListener$1] */
    public MiniGameAuthorizeUIManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ?? r2 = new OnGlobalPermitListener() { // from class: com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager$mListener$1
            @Override // com.byted.mgl.merge.service.api.privacy.permission.OnGlobalPermitListener
            public void onPermissionResult(String permission, PermitResult.Type result) {
                Intrinsics.checkNotNullParameter(permission, "permission");
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // com.byted.mgl.merge.service.api.privacy.permission.OnGlobalPermitListener
            public void onPermissionNeverAsk(String[] requestPermissions, int[] grantedResult, final String[] deniedAndNeverAskPermissions) {
                Intrinsics.checkNotNullParameter(requestPermissions, "requestPermissions");
                Intrinsics.checkNotNullParameter(grantedResult, "grantedResult");
                Intrinsics.checkNotNullParameter(deniedAndNeverAskPermissions, "deniedAndNeverAskPermissions");
                final MiniGameAuthorizeUIManager miniGameAuthorizeUIManager = this.this$0;
                BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager$mListener$1$onPermissionNeverAsk$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Activity currentActivity = miniGameAuthorizeUIManager.getCurrentActivity();
                        if (currentActivity != null) {
                            miniGameAuthorizeUIManager.handleSystemNeverShowPermissionDialog(currentActivity, deniedAndNeverAskPermissions);
                        }
                    }
                });
            }
        };
        this.mListener = r2;
        ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().addPermissionResultListener(r2);
        this.uiDefaultValueConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 197));
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public String getPermissionDesc(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        Application applicationContext = getAppContext().getApplicationContext();
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.RECORD_AUDIO)) {
            String string = UIUtils.getString(applicationContext, R.string.__res_0x7f115c56);
            Intrinsics.checkNotNullExpressionValue(string, "getString(applicationCon…rd_authorize_description)");
            return string;
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.CAMERA)) {
            String string2 = UIUtils.getString(applicationContext, R.string.__res_0x7f115c34);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(applicationCon…ra_authorize_description)");
            return string2;
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.ALBUM)) {
            String string3 = UIUtils.getString(applicationContext, R.string.__res_0x7f115c30);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(applicationCon…um_authorize_description)");
            return string3;
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.GENERAL_INFO)) {
            String string4 = UIUtils.getString(applicationContext, R.string.__res_0x7f115c3f);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(applicationCon…fo_authorize_description)");
            return string4;
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.ADDRESS)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c2d));
            sb.append((char) 8220);
            sb.append(HostAppInfoUtil.getHostInfo().getAppName());
            sb.append((char) 8221);
            sb.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c2e));
            return StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.SCREEN_RECORD)) {
            String string5 = UIUtils.getString(applicationContext, R.string.__res_0x7f115c5b);
            Intrinsics.checkNotNullExpressionValue(string5, "{\n                UIUtil…escription)\n            }");
            return string5;
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.CALENDAR_EVENT)) {
            String string6 = UIUtils.getString(applicationContext, R.string.__res_0x7f115c33);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(applicationCon…ar_authorize_description)");
            return string6;
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.FRIEND_RELATION)) {
            String string7 = UIUtils.getString(applicationContext, R.string.__res_0x7f115c3e);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(\n             …description\n            )");
            return string7;
        }
        String permissionDesc = PermissionFlavorProvider.INSTANCE.getPermissionDesc(getAppContext(), bdpPermission);
        if (permissionDesc != null) {
            return permissionDesc;
        }
        return "";
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public String getPermissionName(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        Application applicationContext = getAppContext().getApplicationContext();
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.USER_INFO)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("- ");
            sb.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c29));
            return StringBuilderCache.release(sb);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.RECORD_AUDIO)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("- ");
            sb2.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c28));
            return StringBuilderCache.release(sb2);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.CAMERA)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("- ");
            sb3.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c26));
            return StringBuilderCache.release(sb3);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.ALBUM)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("- ");
            sb4.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c24));
            return StringBuilderCache.release(sb4);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.ADDRESS)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("- ");
            sb5.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c2c));
            return StringBuilderCache.release(sb5);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.PHONE_NUMBER)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("- ");
            sb6.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c2b));
            return StringBuilderCache.release(sb6);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.SCREEN_RECORD)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("- ");
            sb7.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115c2a));
            return StringBuilderCache.release(sb7);
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.CALENDAR_EVENT)) {
            return String.valueOf(UIUtils.getString(applicationContext, R.string.__res_0x7f115c25));
        }
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.FRIEND_RELATION)) {
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(PackageUtil.getApplicationName(applicationContext));
            sb8.append(UIUtils.getString(applicationContext, R.string.__res_0x7f115508));
            return StringBuilderCache.release(sb8);
        }
        String permissionName = PermissionFlavorProvider.INSTANCE.getPermissionName(getAppContext(), bdpPermission);
        if (permissionName == null) {
            return "";
        }
        return permissionName;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void showAuthDialog(final Activity activity, final AuthViewProperty property, final AppAuthResultListener callback) {
        BdpPermission bdpPermission;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullExpressionValue(property.permissionInfo, "property.permissionInfo");
        if ((!r1.isEmpty()) && (bdpPermission = property.permissionInfo.get(0).bdpPermission) != null) {
            GameTimeline gameTimeline = (GameTimeline) getAppContext().getService(GameTimeline.class);
            gameTimeline.firstPopup(bdpPermission.getNameId(), gameTimeline.mCurRouteId);
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager.showAuthDialog.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                BaseView realNameAuthView;
                String string;
                AuthViewProperty authViewProperty = property;
                switch (authViewProperty.authViewType) {
                    case 1:
                        realNameAuthView = new NormalAuthView(activity, authViewProperty);
                        break;
                    case 2:
                        realNameAuthView = new PhoneNumberAuthView(activity, authViewProperty);
                        break;
                    case 3:
                        realNameAuthView = new UserInfoAuthView(activity, authViewProperty);
                        break;
                    case 4:
                        realNameAuthView = new SubscribeMsgAuthView(activity, authViewProperty);
                        break;
                    case 5:
                        realNameAuthView = new MultipleAuthView(activity, authViewProperty);
                        break;
                    case 6:
                    default:
                        realNameAuthView = PermissionFlavorProvider.INSTANCE.createAuthView(activity, authViewProperty);
                        if (realNameAuthView == null) {
                            return;
                        }
                        break;
                    case 7:
                        realNameAuthView = new GeneralInfoAuthView(activity, authViewProperty);
                        break;
                    case 8:
                        realNameAuthView = new NormalAuthView(activity, authViewProperty);
                        break;
                    case 9:
                        realNameAuthView = new RealNameAuthView(this.getAppContext(), activity, property);
                        break;
                }
                final MiniGameAuthorizeUIManager miniGameAuthorizeUIManager = this;
                Activity activity2 = activity;
                final AppAuthResultListener appAuthResultListener = callback;
                AuthViewProperty authViewProperty2 = property;
                final AuthDialogImpl authDialogImpl = new AuthDialogImpl(miniGameAuthorizeUIManager.getAppContext(), activity2, realNameAuthView);
                authDialogImpl.setResultListener(new AppAuthResultListener() { // from class: com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager$showAuthDialog$2$1$1
                    @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                    public void onError(String str) {
                        AppAuthResultListener.DefaultImpls.onError(this, str);
                    }

                    @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                    public void onDenied(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                        Intrinsics.checkNotNullParameter(resultList, "resultList");
                        appAuthResultListener.onDenied(resultList, sandboxJsonObject);
                        authDialogImpl.dismiss();
                    }

                    @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                    public void onGranted(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject) {
                        Intrinsics.checkNotNullParameter(resultList, "resultList");
                        appAuthResultListener.onGranted(resultList, sandboxJsonObject);
                        authDialogImpl.dismiss();
                    }
                });
                authDialogImpl.setEventListener(new IAuthDialog.OnAuthEventListener() { // from class: com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager$showAuthDialog$2$1$2
                    @Override // com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog.OnAuthEventListener
                    public final void onAuthEvent(IAuthDialog dialog, AuthEvent event, JSONObject jSONObject) {
                        Intrinsics.checkNotNullParameter(dialog, "dialog");
                        Intrinsics.checkNotNullParameter(event, "event");
                        miniGameAuthorizeUIManager.onAuthViewEvent(dialog, event, jSONObject);
                    }
                });
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("permission_id", authViewProperty2.permissionId);
                LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
                SandboxJsonObject sandboxJsonObject = authViewProperty2.permissionInfo.get(0).extraData;
                String string2 = null;
                if (sandboxJsonObject != null) {
                    string = sandboxJsonObject.getString("pay_type");
                } else {
                    string = null;
                }
                if (loaderUtil.isNotNullOrEmpty(string)) {
                    SandboxJsonObject sandboxJsonObject2 = authViewProperty2.permissionInfo.get(0).extraData;
                    if (sandboxJsonObject2 != null) {
                        string2 = sandboxJsonObject2.getString("pay_type");
                    }
                    jSONObject.put("pay_type", string2);
                }
                realNameAuthView.onShow(jSONObject);
                authDialogImpl.show();
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void onAuthViewEvent(IAuthDialog authDialog, AuthEvent eventType, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(authDialog, "authDialog");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                AppBrandLogger.i("AuthorizeUIManager", "auth view auth not handled");
                return;
            } else {
                AppBrandLogger.i("AuthorizeUIManager", "on privacy protected click");
                return;
            }
        }
        String privacyPolicyUrl = getAppContext().getAppInfo().getPrivacyPolicyUrl();
        if (privacyPolicyUrl == null) {
            privacyPolicyUrl = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Uri.encode(privacyPolicyUrl));
        sb.append("&title=");
        sb.append(Uri.encode(UIUtils.getString(getAppContext().getApplicationContext(), R.string.__res_0x7f115c4e)));
        sb.append("&hide_bar=0");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webview?url=");
        sb2.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb2);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        ((BdpRouterService) BdpManager.getInst().getService(BdpRouterService.class)).openSchema(currentActivity, strRelease2, (MiniGameAuthorizeUIManager$onAuthViewEvent$1$1) new Function2<Boolean, String, Unit>() { // from class: com.bytedance.minigame.merge.appbase.auth.contextservice.manager.MiniGameAuthorizeUIManager$onAuthViewEvent$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("open schema result=");
                sb3.append(bool);
                sb3.append(", msg=");
                sb3.append(str);
                BdpLogger.i("MiniGameAuthorizeUIManager", StringBuilderCache.release(sb3));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewProperty createAuthViewProperty(List<? extends BdpPermission> needAuthAppPermissions, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus, List<String> permissionKeyList, SandboxJsonObject sandboxJsonObject) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(needAuthAppPermissions, "needAuthAppPermissions");
        Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
        Intrinsics.checkNotNullParameter(permissionKeyList, "permissionKeyList");
        if (needAuthAppPermissions.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (needAuthAppPermissions.size() > 1) {
            int size = needAuthAppPermissions.size();
            for (int i = 0; i < size; i++) {
                BdpPermission bdpPermission = needAuthAppPermissions.get(i);
                String str = permissionKeyList.get(i);
                PermissionInfoEntity.Builder builder = new PermissionInfoEntity.Builder();
                builder.setPermissionKey(str);
                builder.setPermissionName(getPermissionName(bdpPermission));
                builder.setExtraData(sandboxJsonObject);
                PermissionInfoEntity permissionInfoEntityBuild = builder.build();
                permissionInfoEntityBuild.bdpPermission = bdpPermission;
                arrayList.add(permissionInfoEntityBuild);
            }
            return AuthorizeUIManager.createAuthViewProperty$default(this, 5, arrayList, -1, null, 8, null);
        }
        if (needAuthAppPermissions.size() != 1) {
            return null;
        }
        BdpPermission bdpPermission2 = needAuthAppPermissions.get(0);
        String str2 = permissionKeyList.get(0);
        PermissionInfoEntity.Builder builder2 = new PermissionInfoEntity.Builder();
        builder2.setPermissionKey(str2);
        builder2.setPermissionName(getPermissionName(bdpPermission2));
        builder2.setPermissionSuffix(getPermissionDesc(bdpPermission2));
        builder2.setExtraData(sandboxJsonObject);
        PermissionInfoEntity permissionInfoEntityBuild2 = builder2.build();
        permissionInfoEntityBuild2.bdpPermission = bdpPermission2;
        if (Intrinsics.areEqual(bdpPermission2, MiniGamePermissions.USER_INFO)) {
            String string = getAppContext().getApplicationContext().getResources().getString(R.string.__res_0x7f115c62);
            Intrinsics.checkNotNullExpressionValue(string, "resources.getString(R.st…fo_authorize_description)");
            SandboxJsonObject sandboxJsonObject2 = permissionInfoEntityBuild2.extraData;
            if (sandboxJsonObject2 != null) {
                sandboxJsonObject2.put("accountOrigin", string);
            }
            return AuthorizeUIManager.createAuthViewProperty$default(this, 3, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), null, 8, null);
        }
        if (Intrinsics.areEqual(bdpPermission2, MiniGamePermissions.PHONE_NUMBER)) {
            return AuthorizeUIManager.createAuthViewProperty$default(this, 2, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), null, 8, null);
        }
        if (Intrinsics.areEqual(bdpPermission2, MiniGamePermissions.SUBSCRIBE_MESSAGE)) {
            return AuthorizeUIManager.createAuthViewProperty$default(this, 4, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), null, 8, null);
        }
        if (Intrinsics.areEqual(bdpPermission2, MiniGamePermissions.GENERAL_INFO)) {
            return AuthorizeUIManager.createAuthViewProperty$default(this, 7, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), null, 8, null);
        }
        if (Intrinsics.areEqual(bdpPermission2, MiniGamePermissions.SCREEN_RECORD)) {
            return AuthorizeUIManager.createAuthViewProperty$default(this, 8, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), null, 8, null);
        }
        AuthViewProperty authViewPropertyCreateAuthViewProperty = PermissionFlavorProvider.INSTANCE.createAuthViewProperty(getAppContext(), bdpPermission2, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2));
        if (authViewPropertyCreateAuthViewProperty != null) {
            return authViewPropertyCreateAuthViewProperty;
        }
        return AuthorizeUIManager.createAuthViewProperty$default(this, 1, CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), null, 8, null);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewProperty createAuthViewProperty(int i, List<? extends PermissionInfoEntity> permissionInfoList, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus) {
        Rect rect;
        Intrinsics.checkNotNullParameter(permissionInfoList, "permissionInfoList");
        Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
        AuthViewProperty.Builder builderCreateCommonProperty = createCommonProperty();
        builderCreateCommonProperty.setPermissionInfo(permissionInfoList);
        AuthViewStyle.Layout.Builder builder = new AuthViewStyle.Layout.Builder();
        AuthViewProperty.PrivacyPolicyConfig privacyPolicyConfig = getPrivacyPolicyConfig();
        if (privacyPolicyConfig != null) {
            builderCreateCommonProperty.setPrivacyPolicyConfig(privacyPolicyConfig);
        }
        switch (i) {
            case 1:
            case 7:
            case 8:
                builder.setContentPadding(new Rect(16, 32, 16, 62));
                AuthViewStyle.Layout layoutBuild = builder.build(getAppContext());
                Intrinsics.checkNotNullExpressionValue(layoutBuild, "layoutBuilder.setContent…6, 62)).build(appContext)");
                builderCreateCommonProperty.setStyle(createAuthViewStyle(layoutBuild));
                return builderCreateCommonProperty.build(getAppContext(), i, num);
            case 2:
                builder.setContentPadding(new Rect(16, 32, 16, 22));
                AuthViewStyle.Layout layoutBuild2 = builder.build(getAppContext());
                Intrinsics.checkNotNullExpressionValue(layoutBuild2, "layoutBuilder.setContent…6, 22)).build(appContext)");
                builderCreateCommonProperty.setStyle(createAuthViewStyle(layoutBuild2));
                return builderCreateCommonProperty.build(getAppContext(), i, num);
            case 3:
                builder.setContentPadding(new Rect(16, 32, 16, 22));
                AuthViewStyle.Layout layoutBuild3 = builder.build(getAppContext());
                Intrinsics.checkNotNullExpressionValue(layoutBuild3, "layoutBuilder.setContent…6, 22)).build(appContext)");
                builderCreateCommonProperty.setStyle(createAuthViewStyle(layoutBuild3));
                return builderCreateCommonProperty.build(getAppContext(), i, num);
            case 4:
                if (getAppContext().getAppInfo().isLandScape()) {
                    rect = new Rect(0, 16, 0, 11);
                } else {
                    rect = new Rect(0, 32, 0, 22);
                }
                builder.setThirdPartAuthorityVisibility(8);
                builder.setContentPadding(rect);
                AuthViewStyle.Layout layoutBuild4 = builder.build(getAppContext());
                Intrinsics.checkNotNullExpressionValue(layoutBuild4, "layoutBuilder.setThirdPa…adding).build(appContext)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(' ');
                sb.append(UIUtils.getString(getAppContext().getApplicationContext(), R.string.__res_0x7f115c58));
                sb.append(UIUtils.getString(getAppContext().getApplicationContext(), R.string.__res_0x7f115c36));
                builderCreateCommonProperty.setAuthSubTitleText(StringBuilderCache.release(sb));
                builderCreateCommonProperty.setStyle(createAuthViewStyle(layoutBuild4));
                return builderCreateCommonProperty.build(getAppContext(), i, num);
            case 5:
                builder.setContentPadding(new Rect(16, 32, 16, 0));
                AuthViewStyle.Layout layoutBuild5 = builder.build(getAppContext());
                Intrinsics.checkNotNullExpressionValue(layoutBuild5, "layoutBuilder.setContent…16, 0)).build(appContext)");
                builderCreateCommonProperty.setStyle(createAuthViewStyle(layoutBuild5));
                return builderCreateCommonProperty.build(getAppContext(), i, num);
            case 6:
            default:
                return PermissionFlavorProvider.INSTANCE.createAuthViewProperty(getAppContext(), i, builder, builderCreateCommonProperty, num);
            case 9:
                builder.setContentPadding(new Rect(16, 0, 16, 0));
                AuthViewStyle.Layout layoutBuild6 = builder.build(getAppContext());
                Intrinsics.checkNotNullExpressionValue(layoutBuild6, "layoutBuilder.setContent…16, 0)).build(appContext)");
                builderCreateCommonProperty.setStyle(createAuthViewStyle(layoutBuild6));
                return builderCreateCommonProperty.build(getAppContext(), i, num);
        }
    }
}
