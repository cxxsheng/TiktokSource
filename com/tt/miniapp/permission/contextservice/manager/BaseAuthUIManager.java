package com.tt.miniapp.permission.contextservice.manager;

import O.O;
import X.C0XNL;
import X.C1800850wr2;
import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppModuleService;
import com.bytedance.bdp.app.miniapp.bdpservice.BdpMiniAppService;
import com.bytedance.bdp.app.miniapp.pkg.config.AuthorizeDescription;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.dialog.IAuthDialog;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.DefaultValueConfig;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.PackageUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener;
import com.bytedance.bdp.serviceapi.defaults.ui.BdpHostBaseUIService;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpModalConfig;
import com.bytedance.bdp.serviceapi.hostimpl.ug.BdpUGRouteService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.permission.AuthDialogUtil;
import com.tt.miniapp.permission.MIUIPermissionUtils;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.permission.ui.AuthViewHelper;
import com.tt.miniapp.permission.ui.BaseAuthView;
import com.tt.miniapp.permission.ui.view.MaxWHLinearLayout;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class BaseAuthUIManager extends AuthorizeUIManager {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> subscribeRequestNew$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(585));
    public HashSet<String> hasShownDialogPermission;
    public Stack<BaseAuthView> mAuthView;
    public final OnPermissionResultListener mListener;
    public final HashMap<String, Integer> mPermissionDescriptionMap;
    public final Lazy uiDefaultValueConfig$delegate;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthEvent.values().length];
            try {
                iArr[AuthEvent.EVENT_FACIAL_VERIFY_PROTOCOL_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.per.con8.man.BaseAuthUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthEvent.EVENT_THIRD_PART_AUTHORIZE_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.per.con8.man.BaseAuthUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.per.con8.man.BaseAuthUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthEvent.EVENT_AGREEMENT_CONFIRM_DIALOG_SHOW.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.per.con8.man.BaseAuthUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthEvent.EVENT_ALLOW_SUBSCRIBE_REMINDER.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.per.con8.man.BaseAuthUIManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public Map<String, String> getAuthDescReplacement() {
        return null;
    }

    public AuthorizeDescription getAuthorizeDescription() {
        return null;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public DefaultValueConfig getDefaultValueConfig() {
        return getUiDefaultValueConfig();
    }

    public static final class Companion {
        private final boolean getSubscribeRequestNew() {
            return BaseAuthUIManager.subscribeRequestNew$delegate.getValue().booleanValue();
        }
    }

    private final DefaultValueConfig getUiDefaultValueConfig() {
        return (DefaultValueConfig) this.uiDefaultValueConfig$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public Activity getCurrentActivity() {
        Activity injectActivity = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity();
        if (injectActivity == null) {
            return getAppContext().getCurrentActivity();
        }
        return injectActivity;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public boolean clickAuthViewAllowButton() {
        Stack<BaseAuthView> stack = this.mAuthView;
        if (stack == null) {
            return false;
        }
        Intrinsics.checkNotNull(stack);
        stack.pop().setAllow();
        Stack<BaseAuthView> stack2 = this.mAuthView;
        Intrinsics.checkNotNull(stack2);
        if (stack2.empty()) {
            this.mAuthView = null;
            return true;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public boolean clickAuthViewCancelButton() {
        Stack<BaseAuthView> stack = this.mAuthView;
        if (stack == null) {
            return false;
        }
        Intrinsics.checkNotNull(stack);
        stack.pop().setCancel();
        Stack<BaseAuthView> stack2 = this.mAuthView;
        Intrinsics.checkNotNull(stack2);
        if (stack2.empty()) {
            this.mAuthView = null;
            return true;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public void onDestroyed() {
        try {
            ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).removePermissionResultListener(this.mListener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.per.con8.man.bas49", "odes5", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniAppAuthUIManager", e);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewStyle createAuthViewStyle(AuthViewStyle.Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        AuthViewHelper authViewHelper = AuthViewHelper.INSTANCE;
        return new AuthViewStyle(authViewHelper.createDialogColor(getAppContext()), authViewHelper.createDialogRadius(getAppContext().getApplicationContext()), layout);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public String getPermissionDesc(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        String strEmpty = CharacterUtils.empty();
        AuthorizeDescription authorizeDescription = getAuthorizeDescription();
        if (authorizeDescription != null) {
            if (!Intrinsics.areEqual(bdpPermission, MiniAppPermissions.LOCATION) && !Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CACHE_LOCATION)) {
                if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.RECORD_AUDIO)) {
                    strEmpty = authorizeDescription.getRecord();
                } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CAMERA)) {
                    strEmpty = authorizeDescription.getCamera();
                } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.ALBUM)) {
                    strEmpty = authorizeDescription.getAlbum();
                } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.ADDRESS)) {
                    strEmpty = authorizeDescription.getAddress();
                }
            } else {
                strEmpty = authorizeDescription.getUserLocation();
            }
        }
        if (!TextUtils.isEmpty(strEmpty)) {
            Intrinsics.checkNotNullExpressionValue(strEmpty, "{\n            subtitle\n        }");
            return strEmpty;
        }
        return getDefaultPermissionDesc(bdpPermission);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAuthUIManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        HashMap<String, Integer> map = new HashMap<>();
        this.mPermissionDescriptionMap = map;
        this.hasShownDialogPermission = new HashSet<>();
        OnPermissionResultListener onPermissionResultListener = new OnPermissionResultListener() { // from class: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager$mListener$1
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener
            public void onPermissionResult(String permission, BdpPermissionResult.ResultType result) {
                Intrinsics.checkNotNullParameter(permission, "permission");
                Intrinsics.checkNotNullParameter(result, "result");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener
            public void onPermissionNeverAsk(String[] requestPermissions, int[] grantedResult, String[] deniedAndNeverAskPermissions) {
                Intrinsics.checkNotNullParameter(requestPermissions, "requestPermissions");
                Intrinsics.checkNotNullParameter(grantedResult, "grantedResult");
                Intrinsics.checkNotNullParameter(deniedAndNeverAskPermissions, "deniedAndNeverAskPermissions");
                BdpPool.runOnMain(new ALambdaS536S0200000_11(this.this$0, deniedAndNeverAskPermissions, 142));
            }
        };
        this.mListener = onPermissionResultListener;
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).addPermissionResultListener(onPermissionResultListener);
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f1158f3);
        map.put("android.permission.ACCESS_COARSE_LOCATION", numValueOf);
        map.put("android.permission.ACCESS_FINE_LOCATION", numValueOf);
        map.put("android.permission.READ_CONTACTS", Integer.valueOf(R.string.__res_0x7f1158f0));
        map.put("android.permission.CAMERA", Integer.valueOf(R.string.__res_0x7f1158ef));
        map.put("android.permission.RECORD_AUDIO", Integer.valueOf(R.string.__res_0x7f1158f5));
        map.put("android.permission.READ_PHONE_STATE", Integer.valueOf(R.string.__res_0x7f1158f4));
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f1158f1);
        map.put("android.permission.WRITE_EXTERNAL_STORAGE", numValueOf2);
        map.put("android.permission.READ_EXTERNAL_STORAGE", numValueOf2);
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            if (appContext.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
                map.put("android.permission.READ_MEDIA_IMAGES", Integer.valueOf(R.string.__res_0x7f1158f2));
                map.put("android.permission.READ_MEDIA_VIDEO", Integer.valueOf(R.string.__res_0x7f1158f6));
            }
            if (i >= 34) {
                map.put("android.permission.READ_MEDIA_VISUAL_USER_SELECTED", numValueOf2);
            }
        }
        this.uiDefaultValueConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(appContext, 423));
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public String getPermissionName(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        C1800850wr2 permissionCustomDialogMsgEntity = ((BdpMiniAppService) BdpManager.getInst().getService(BdpMiniAppService.class)).getPermissionCustomDialogMsgEntity();
        String strEmpty = CharacterUtils.empty();
        if (permissionCustomDialogMsgEntity != null) {
            if (!Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_INFO) && !Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_PROFILE)) {
                if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_TOTAL_INFO)) {
                    strEmpty = permissionCustomDialogMsgEntity.LIZIZ;
                } else if (!Intrinsics.areEqual(bdpPermission, MiniAppPermissions.LOCATION) && !Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CACHE_LOCATION)) {
                    if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.RECORD_AUDIO)) {
                        strEmpty = permissionCustomDialogMsgEntity.LIZLLL;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CAMERA)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJ;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.ALBUM)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJFF;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.ADDRESS)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJI;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.PHONE_NUMBER)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJII;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.FACIAL_VERIFY)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIIIIZZ;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.SUBSCRIBE_MESSAGE)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIIIZ;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.VIDEO_BACKGROUND_PLAY)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIIJ;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.GENERAL_INFO)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIIJJI;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CLIPBOARD)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIIL;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.SCREEN_RECORD)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIILIIL;
                    } else if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CALENDAR)) {
                        strEmpty = permissionCustomDialogMsgEntity.LJIILJJIL;
                    }
                } else {
                    strEmpty = permissionCustomDialogMsgEntity.LIZJ;
                }
            } else {
                strEmpty = permissionCustomDialogMsgEntity.LIZ;
            }
        }
        if (TextUtils.isEmpty(strEmpty)) {
            return super.getPermissionName(bdpPermission);
        }
        Intrinsics.checkNotNullExpressionValue(strEmpty, "{\n            msg\n        }");
        return strEmpty;
    }

    private final String getDefaultPermissionDesc(BdpPermission bdpPermission) {
        Application applicationContext = getAppContext().getApplicationContext();
        if (!Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_INFO) && !Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_PROFILE) && !Intrinsics.areEqual(bdpPermission, MiniAppPermissions.USER_TOTAL_INFO)) {
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.HOST_ID)) {
                String string = UIUtils.getString(applicationContext, R.string.__res_0x7f110c4e);
                Intrinsics.checkNotNullExpressionValue(string, "{\n                UIUtil…          )\n            }");
                return string;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.RECORD_AUDIO)) {
                String string2 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c66);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(\n             …description\n            )");
                return string2;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CAMERA)) {
                String string3 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c45);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(\n             …description\n            )");
                return string3;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.ALBUM)) {
                String string4 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c3e);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(\n             …description\n            )");
                return string4;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.GENERAL_INFO)) {
                String string5 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c4d);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(\n             …description\n            )");
                return string5;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CLIPBOARD)) {
                String string6 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c46);
                Intrinsics.checkNotNullExpressionValue(string6, "getString(\n             …ription\n                )");
                String str = String.format(string6, Arrays.copyOf(new Object[]{getAppContext().getAppInfo().getAppName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                return str;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.ADDRESS)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(UIUtils.getString(applicationContext, R.string.__res_0x7f110c3a));
                sb.append(PackageUtil.getApplicationName(getAppContext().getApplicationContext()));
                sb.append(UIUtils.getString(applicationContext, R.string.__res_0x7f110c3b));
                return StringBuilderCache.release(sb);
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.LOCATION)) {
                String string7 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c2d);
                Intrinsics.checkNotNullExpressionValue(string7, "{\n                UIUtil…          )\n            }");
                return string7;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CACHE_LOCATION)) {
                String string8 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c43);
                Intrinsics.checkNotNullExpressionValue(string8, "{\n                UIUtil…          )\n            }");
                return string8;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.FACIAL_VERIFY)) {
                String string9 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c49);
                Intrinsics.checkNotNullExpressionValue(string9, "{\n                UIUtil…erify_desc)\n            }");
                return string9;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.VIDEO_BACKGROUND_PLAY)) {
                String string10 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c72);
                Intrinsics.checkNotNullExpressionValue(string10, "getString(\n             …esc\n                    )");
                String str2 = String.format(string10, Arrays.copyOf(new Object[]{getAppContext().getAppInfo().getAppName()}, 1));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            }
            if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.CALENDAR)) {
                String string11 = UIUtils.getString(applicationContext, R.string.__res_0x7f110c44);
                Intrinsics.checkNotNullExpressionValue(string11, "getString(\n             …description\n            )");
                return string11;
            }
            return "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(UIUtils.getString(applicationContext, R.string.__res_0x7f110c70));
        sb2.append(PackageUtil.getApplicationName(getAppContext().getApplicationContext()));
        sb2.append(UIUtils.getString(applicationContext, R.string.__res_0x7f110c71));
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void handleSystemNeverShowPermissionDialog(Activity activity, String[] neverAskPermissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(neverAskPermissions, "neverAskPermissions");
        if (this.hasShownDialogPermission.containsAll(ArraysKt___ArraysKt.toSet(neverAskPermissions))) {
            return;
        }
        CollectionsKt__MutableCollectionsKt.addAll(this.hasShownDialogPermission, neverAskPermissions);
        String permissionTip = getPermissionTip(activity, ArraysKt___ArraysKt.toMutableList(neverAskPermissions));
        if (!TextUtils.isEmpty(permissionTip)) {
            Intrinsics.checkNotNull(permissionTip);
            handleNeverShowPermissionDialog(activity, permissionTip);
        }
    }

    private final void handleNeverShowPermissionDialog(final Activity activity, String str) {
        try {
            BdpModalConfig.Builder builder = new BdpModalConfig.Builder();
            builder.setParams(null);
            builder.setTitle(ResUtils.getString(R.string.__res_0x7f115a68));
            builder.setContent(str);
            builder.showCancel(true);
            builder.setCancelText(ResUtils.getString(R.string.__res_0x7f115a59));
            builder.setCancelColor(null);
            builder.setConfirmText(ResUtils.getString(R.string.__res_0x7f115a5e));
            builder.setConfirmColor(null);
            ((BdpHostBaseUIService) BdpManager.getInst().getService(BdpHostBaseUIService.class)).showModal(activity, builder.build(), new BdpShowModalCallback() { // from class: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager.handleNeverShowPermissionDialog.1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onConfirmClickWithContent(String str2) {
                    BdpShowModalCallback.CC.$default$onConfirmClickWithContent(this, str2);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public final /* synthetic */ void onShow() {
                    BdpShowModalCallback.CC.$default$onShow(this);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onCancelClick() {
                    dealModalCallback(false);
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpShowModalCallback
                public void onConfirmClick() {
                    dealModalCallback(true);
                }

                private final void dealModalCallback(boolean z) {
                    if (z) {
                        if (DevicesUtil.isMiui()) {
                            MIUIPermissionUtils.startPermissionManager(activity);
                            return;
                        }
                        try {
                            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.parse(O.C("package:", activity.getPackageName())));
                            ((BdpUGRouteService) BdpManager.getInst().getService(BdpUGRouteService.class)).injectRouteOutParamIntent("16451330", "settings", intent);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.tt.m.per.con8.man.BaseAuthUIManager$handleNeverShowPermissionDialog$1", "dealModalCallback", "java/lang/Throwable", ProfileManager.VERSION);
                            BdpLogger.e("MiniAppAuthUIManager", th);
                            return;
                        }
                    }
                    if (!DebugUtil.DEBUGLOG) {
                        return;
                    }
                    BdpLogger.d("MiniAppAuthUIManager", "user cancel never ask dialog");
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.per.con8.man.bas49", "hnevspedi", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("MiniAppAuthUIManager", th);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0098 A[Catch: Exception -> 0x012f, TryCatch #0 {Exception -> 0x012f, blocks: (B:27:0x0088, B:28:0x008f, B:29:0x0092, B:31:0x0098, B:33:0x00a0, B:35:0x00a9, B:37:0x00b1, B:39:0x00bd, B:41:0x00c5, B:43:0x00d1, B:63:0x011a, B:46:0x00da, B:48:0x00e2, B:50:0x00ee, B:52:0x00f6, B:54:0x0102, B:65:0x0123, B:57:0x0109, B:60:0x0112), top: B:70:0x0088 }] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getPermissionTip(android.content.Context r10, java.util.List<java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager.getPermissionTip(android.content.Context, java.util.List):java.lang.String");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void showAuthDialog(Activity activity, AuthViewProperty property, AppAuthResultListener callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpPool.runOnMain(new ALambdaS154S0400000_35(property, this, activity, callback, 11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v26, types: [T, android.app.Dialog] */
    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public void onAuthViewEvent(final IAuthDialog authDialog, AuthEvent eventType, JSONObject jSONObject) {
        BdpMiniAppModuleService bdpMiniAppModuleService;
        boolean zOptBoolean;
        View viewCreateJointAuthAppView;
        Activity currentActivity;
        Activity currentActivity2;
        Intrinsics.checkNotNullParameter(authDialog, "authDialog");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        int i = WhenMappings.$EnumSwitchMapping$0[eventType.ordinal()];
        if (i != 1) {
            String strOptString = null;
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && (currentActivity2 = getCurrentActivity()) != null) {
                            View view = LayoutInflater.from(currentActivity2).inflate(R.layout.__res_0x7f0d24d8, (ViewGroup) null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nxs);
                            BdpAppContext appContext = getAppContext();
                            Intrinsics.checkNotNullExpressionValue(view, "view");
                            final Dialog dialogGeneratePermissionDialog = AuthDialogUtil.generatePermissionDialog(appContext, currentActivity2, view, true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager$onAuthViewEvent$4$1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    ViewEventTracker.onViewClick(view2);
                                    com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
                                }

                                public final void com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1__onClick$___twin___(View view2) {
                                    dialogGeneratePermissionDialog.dismiss();
                                }

                                public static void com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BaseAuthUIManager$onAuthViewEvent$4$1 baseAuthUIManager$onAuthViewEvent$4$1, View view2) {
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseAuthUIManager$onAuthViewEvent$4$1, view2);
                                    } else {
                                        OperateMonitor.onClick(view2, baseAuthUIManager$onAuthViewEvent$4$1.getClass().getName());
                                        com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseAuthUIManager$onAuthViewEvent$4$1, view2);
                                    }
                                }

                                public static void com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BaseAuthUIManager$onAuthViewEvent$4$1 baseAuthUIManager$onAuthViewEvent$4$1, View view2) {
                                    String simpleName;
                                    baseAuthUIManager$onAuthViewEvent$4$1.com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1__onClick$___twin___(view2);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(baseAuthUIManager$onAuthViewEvent$4$1.toString());
                                            sb.append(',');
                                            if (view2 == null) {
                                                simpleName = null;
                                            } else {
                                                simpleName = view2.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.tt.m.per.con8.man.BaseAuthUIManager$onAuthViewEvent$4$1", "com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$4$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                            if (!currentActivity2.isFinishing()) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogGeneratePermissionDialog);
                                authDialog.dismiss();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    authDialog.dismiss();
                    return;
                }
                if (!Intrinsics.areEqual(getAppContext().getAppInfo().getTechType(), ProfileManager.VERSION) || (currentActivity = getCurrentActivity()) == null) {
                    return;
                }
                UserPrivacyAgreementService userPrivacyAgreementService = (UserPrivacyAgreementService) getAppContext().getService(UserPrivacyAgreementService.class);
                if (jSONObject != null) {
                    strOptString = jSONObject.optString("url");
                }
                userPrivacyAgreementService.openAgreementActivity(currentActivity, strOptString);
                return;
            }
            Activity currentActivity3 = getCurrentActivity();
            if (currentActivity3 == null) {
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            View view2 = LayoutInflater.from(currentActivity3).inflate(R.layout.__res_0x7f0d24d9, (ViewGroup) null);
            MaxWHLinearLayout maxWHLinearLayout = (MaxWHLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nqf);
            AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(currentActivity3);
            maxWHLinearLayout.setMaxWidthAndHeight(adjustMultiPermissionDialogStyle.getMaxWidth(), adjustMultiPermissionDialogStyle.getMaxHeight());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nqg);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nqe);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.nqd), new View.OnClickListener() { // from class: com.tt.miniapp.permission.contextservice.manager.BaseAuthUIManager$onAuthViewEvent$2$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    ViewEventTracker.onViewClick(view3);
                    com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view3);
                }

                public final void com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1__onClick$___twin___(View view3) {
                    authDialog.show();
                    Dialog dialog = objectRef.element;
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                }

                public static void com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BaseAuthUIManager$onAuthViewEvent$2$1 baseAuthUIManager$onAuthViewEvent$2$1, View view3) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseAuthUIManager$onAuthViewEvent$2$1, view3);
                    } else {
                        OperateMonitor.onClick(view3, baseAuthUIManager$onAuthViewEvent$2$1.getClass().getName());
                        com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseAuthUIManager$onAuthViewEvent$2$1, view3);
                    }
                }

                public static void com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BaseAuthUIManager$onAuthViewEvent$2$1 baseAuthUIManager$onAuthViewEvent$2$1, View view3) {
                    String simpleName;
                    baseAuthUIManager$onAuthViewEvent$2$1.com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1__onClick$___twin___(view3);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(baseAuthUIManager$onAuthViewEvent$2$1.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.per.con8.man.BaseAuthUIManager$onAuthViewEvent$2$1", "com_tt_miniapp_permission_contextservice_manager_BaseAuthUIManager$onAuthViewEvent$2$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            Resources resources = currentActivity3.getResources();
            textView.setText(resources.getString(R.string.__res_0x7f115b07));
            if (jSONObject != null) {
                zOptBoolean = jSONObject.optBoolean("joint_authorization", false);
            } else {
                zOptBoolean = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is joint authorization:");
            sb.append(zOptBoolean);
            BdpLogger.d("MiniAppAuthUIManager", StringBuilderCache.release(sb));
            if (zOptBoolean && (viewCreateJointAuthAppView = ((JointAuthorizeService) getAppContext().getService(JointAuthorizeService.class)).createJointAuthAppView()) != null) {
                textView.setText(resources.getString(R.string.__res_0x7f115b08));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q8i).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q3z).setVisibility(0);
                ((ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q3y)).addView(viewCreateJointAuthAppView);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.q7i).setVisibility(8);
            }
            textView2.setText(((UserPrivacyAgreementService) getAppContext().getService(UserPrivacyAgreementService.class)).createUserPrivacyCollectSpan(getAppContext(), getAuthDescReplacement()));
            textView2.setMovementMethod(LinkMovementMethod.getInstance());
            textView2.setHighlightColor(ResUtils.getColor(R.color.__res_0x7f061367));
            BdpAppContext appContext2 = getAppContext();
            Intrinsics.checkNotNullExpressionValue(view2, "view");
            objectRef.element = AuthDialogUtil.generatePermissionDialog(appContext2, currentActivity3, view2, true);
            if (currentActivity3.isFinishing()) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show((Dialog) objectRef.element);
            authDialog.dismiss();
            EcoCoreEvent.Companion.builder("mp_auth_question_info_push_show", getAppContext(), getAppContext().getAppInfo().getSchemeInfo(), getAppContext().getAppInfo().getMetaInfo()).flush();
            return;
        }
        Activity currentActivity4 = getCurrentActivity();
        if (currentActivity4 == null || (bdpMiniAppModuleService = (BdpMiniAppModuleService) BdpManager.getInst().getService(BdpMiniAppModuleService.class)) == null) {
            return;
        }
        bdpMiniAppModuleService.startFacialVerifyProtocolActivity(currentActivity4, getAppContext());
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewProperty createAuthViewProperty(List<? extends BdpPermission> needAuthAppPermissions, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus, List<String> permissionKeyList, SandboxJsonObject sandboxJsonObject) {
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
            return createAuthViewProperty(5, (List<? extends PermissionInfoEntity>) arrayList, (Integer) (-1), privacyScopeAuthorizeStatus);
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
        return createAuthViewProperty(bdpPermission2.getAuthViewType(), CollectionsKt__CollectionsJVMKt.listOf(permissionInfoEntityBuild2), Integer.valueOf(bdpPermission2.getPermissionId()), privacyScopeAuthorizeStatus);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager
    public AuthViewProperty createAuthViewProperty(int i, List<? extends PermissionInfoEntity> permissionInfoList, Integer num, PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus) {
        Intrinsics.checkNotNullParameter(permissionInfoList, "permissionInfoList");
        Intrinsics.checkNotNullParameter(privacyScopeAuthorizeStatus, "privacyScopeAuthorizeStatus");
        AuthViewProperty.Builder builderCreateCommonProperty = AuthViewHelper.createCommonProperty(getAppContext());
        builderCreateCommonProperty.setPermissionInfo(permissionInfoList);
        AuthViewStyle.Layout.Builder builder = new AuthViewStyle.Layout.Builder();
        if (i != 10) {
            switch (i) {
                case 2:
                case 3:
                case 7:
                    builderCreateCommonProperty.showAgreementCheckbox(true);
                    builderCreateCommonProperty.remindAgreementCheck(true);
                    break;
                case 4:
                    builder.setThirdPartAuthorityVisibility(8);
                    AuthViewStyle.Layout layoutBuild = builder.build(getAppContext());
                    Intrinsics.checkNotNullExpressionValue(layoutBuild, "layoutBuilder.setThirdPa…w.GONE).build(appContext)");
                    builderCreateCommonProperty.setStyle(AuthViewHelper.INSTANCE.createAuthViewStyle(getAppContext(), layoutBuild));
                    break;
                case 6:
                    builderCreateCommonProperty.showAgreementCheckbox(true);
                    break;
            }
            return builderCreateCommonProperty.build(getAppContext(), i, num);
        }
        return builderCreateCommonProperty.build(getAppContext(), i, num);
    }
}
