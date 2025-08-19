package com.bytedance.bdp.appbase.auth.contextservice.manager;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.ILifecycle;
import com.bytedance.bdp.appbase.auth.contextservice.InnerAppPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.StackUtil;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public abstract class AuthorizeManager implements ILifecycle {
    public static final Companion Companion = new Companion();
    public final BdpAppContext context;
    public List<BdpPermission> mAllPermissionList;
    public final InnerAppPermissionRequester mAppPermissionRequester;
    public final IAuthStorage mAuthorizeStorage;
    public List<BdpPermission> mIndependentPermissionList;
    public Activity mInjectActivity;
    public final Object mLock;
    public List<BdpPermission> mStrictPermissionList;
    public List<BdpPermission> mUserDefinablePermissionList;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AuthorizeError.values().length];
            try {
                iArr[AuthorizeError.TYPE_MIXED.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.aut.con8.man.AuthorizeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthorizeError.NOT_LOGIN.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.aut.con8.man.AuthorizeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[AuthorizeError.EMPTY_AUTH_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.b.bd.app.aut.con8.man.AuthorizeManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filterRequestPermission(AppPermissionRequest appPermissionRequest);

    public boolean isAuthImmunity(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return false;
    }

    public boolean isMultipleAuthEnable() {
        return false;
    }

    public abstract AbsSystemPermissionRequester obtainSystemPermissionRequester(List<? extends BdpPermission> list, String str, String str2, List<? extends MediaType> list2);

    public void onAuthResult(AppPermissionRequest request, AppPermissionResult result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Deprecated(message = "不用再想服务端同步授权状态，服务端已经去掉该接口，UC中可以直接删掉")
    public void syncAuthorizeToServer(int i, boolean z) {
    }

    public List<BdpPermission> getAllPermissionList() {
        return this.mAllPermissionList;
    }

    public IAuthStorage getAuthStorage() {
        return this.mAuthorizeStorage;
    }

    public final BdpAppContext getContext() {
        return this.context;
    }

    public List<BdpPermission> getIndependentPermissionList() {
        return this.mIndependentPermissionList;
    }

    public Activity getInjectActivity() {
        return this.mInjectActivity;
    }

    public final List<BdpPermission> getMAllPermissionList() {
        return this.mAllPermissionList;
    }

    public final List<BdpPermission> getMIndependentPermissionList() {
        return this.mIndependentPermissionList;
    }

    public final Activity getMInjectActivity() {
        return this.mInjectActivity;
    }

    public final List<BdpPermission> getMStrictPermissionList() {
        return this.mStrictPermissionList;
    }

    public final List<BdpPermission> getMUserDefinablePermissionList() {
        return this.mUserDefinablePermissionList;
    }

    public List<BdpPermission> getStrictPermissionList() {
        return this.mStrictPermissionList;
    }

    public List<BdpPermission> getUserDefinablePermissionList() {
        return this.mUserDefinablePermissionList;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public void onDestroyed() {
        try {
            this.mStrictPermissionList.clear();
            this.mUserDefinablePermissionList.clear();
            this.mIndependentPermissionList.clear();
            this.mAllPermissionList.clear();
            this.mAppPermissionRequester.onDestroyed();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.aut.con8.man.aut58", "odes5", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("AuthorizeManager", e);
        }
    }

    public final void setMInjectActivity(Activity activity) {
        this.mInjectActivity = activity;
    }

    public final void setMAllPermissionList(List<BdpPermission> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mAllPermissionList = list;
    }

    public final void setMIndependentPermissionList(List<BdpPermission> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mIndependentPermissionList = list;
    }

    public final void setMStrictPermissionList(List<BdpPermission> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mStrictPermissionList = list;
    }

    public final void setMUserDefinablePermissionList(List<BdpPermission> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mUserDefinablePermissionList = list;
    }

    public boolean hasRequestedBefore(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return getAuthStorage().isAuthorizedBefore(bdpPermission);
    }

    public boolean isGranted(int i) {
        BdpPermission permissionById = getPermissionById(i);
        if (permissionById == null) {
            return false;
        }
        return isGranted(permissionById);
    }

    public boolean isIndependentPermission(BdpPermission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return getIndependentPermissionList().contains(permission);
    }

    public boolean isStrictPermission(BdpPermission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return getStrictPermissionList().contains(permission);
    }

    public void removeInjectActivity(Activity activity) {
        if (Intrinsics.areEqual(this.mInjectActivity, activity)) {
            this.mInjectActivity = null;
        }
    }

    public void removePermissionRecord(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        getAuthStorage().removePermissionRecord(bdpPermission);
    }

    public BdpPermission getPermissionById(int i) {
        for (BdpPermission bdpPermission : getAllPermissionList()) {
            if (bdpPermission.getPermissionId() == i) {
                return bdpPermission;
            }
        }
        return null;
    }

    public boolean hasRequestedBefore(int i) {
        BdpPermission permissionById = getPermissionById(i);
        if (permissionById == null) {
            return false;
        }
        return getAuthStorage().isAuthorizedBefore(permissionById);
    }

    public boolean isGranted(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return isGranted(bdpPermission, false);
    }

    public AuthorizeManager(final BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.mStrictPermissionList = new ArrayList();
        this.mUserDefinablePermissionList = new ArrayList();
        this.mIndependentPermissionList = new ArrayList();
        this.mAllPermissionList = new ArrayList();
        this.mAuthorizeStorage = new IAuthStorage(context) { // from class: X.0Ixv
            public final SharedPreferences LIZ;

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void setOpenPlatformSpecial(BdpPermission bdpPermission, boolean z) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final int getLocationAuthStatus() {
                return this.LIZ.getInt("location_auth_status", -1);
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final boolean isAuthorizedBefore(BdpPermission bdpPermission) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                return this.LIZ.contains(LIZ(bdpPermission));
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void setLocationAuthStatus(int i) {
                this.LIZ.edit().putInt("location_auth_status", i).apply();
            }

            public final String LIZ(BdpPermission bdpPermission) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission_");
                sb.append(bdpPermission.getPermissionId());
                return StringBuilderCache.release(sb);
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void removePermissionRecord(BdpPermission bdpPermission) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                this.LIZ.edit().remove(LIZ(bdpPermission)).apply();
            }

            {
                Intrinsics.checkNotNullParameter(context, "appContext");
                BdpAppKVUtil bdpAppKVUtil = BdpAppKVUtil.getInstance();
                Application applicationContext = context.getApplicationContext();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bdp_auth_permission_");
                String appId = context.getAppInfo().getAppId();
                sb.append(appId == null ? "" : appId);
                SharedPreferences sharedPreferences = bdpAppKVUtil.getSharedPreferences(applicationContext, StringBuilderCache.release(sb));
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getInstance().getSharedP…AME_PREFIX${getAppId()}\")");
                this.LIZ = sharedPreferences;
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final boolean isGranted(BdpPermission bdpPermission, boolean z) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                return this.LIZ.getBoolean(LIZ(bdpPermission), z);
            }

            @Override // com.bytedance.bdp.appbase.auth.storage.IAuthStorage
            public final void setGranted(BdpPermission bdpPermission, boolean z) {
                Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
                this.LIZ.edit().putBoolean(LIZ(bdpPermission), z).apply();
            }
        };
        this.mAppPermissionRequester = new InnerAppPermissionRequester(context);
        this.mLock = new Object();
    }

    public BdpPermission getPermissionByNameId(String nameId) {
        Intrinsics.checkNotNullParameter(nameId, "nameId");
        for (BdpPermission bdpPermission : getAllPermissionList()) {
            if (Intrinsics.areEqual(bdpPermission.getNameId(), nameId)) {
                return bdpPermission;
            }
        }
        return null;
    }

    public BdpPermission getPermissionByScope(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        for (BdpPermission bdpPermission : getAllPermissionList()) {
            if (Intrinsics.areEqual(bdpPermission.getPermissionScope(), scope)) {
                return bdpPermission;
            }
        }
        return null;
    }

    public JSONArray getAppPermissionAccessRecords(Integer num, boolean z) {
        return new JSONArray();
    }

    public void setGranted(int i, boolean z) {
        BdpPermission permissionById = getPermissionById(i);
        if (permissionById == null) {
            return;
        }
        setGranted(permissionById, z);
    }

    public boolean isGrantedAndHasAllPermissions(Context context, BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (isGranted(bdpPermission) && bdpPermission.hasAllPermissions(context)) {
            return true;
        }
        return false;
    }

    public boolean isGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (isAuthImmunity(bdpPermission)) {
            return true;
        }
        return getAuthStorage().isGranted(bdpPermission, z);
    }

    public void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (Intrinsics.areEqual(bdpPermission, MiniAppPermissions.SUBSCRIBE_MESSAGE)) {
            return;
        }
        if (bdpPermission.isStrictPermission()) {
            getAuthStorage().setOpenPlatformSpecial(bdpPermission, z);
        } else {
            getAuthStorage().setGranted(bdpPermission, z);
        }
    }

    @Deprecated(message = "涉及系统权限需接入BPEA管控", replaceWith = @ReplaceWith(expression = "requestBdpAppPermission(request, callback, null)", imports = {}))
    public void requestBdpAppPermission(AppPermissionRequest request, AppAuthorizeCallback appAuthorizeCallback) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (((BdpBpeaService) BdpManager.getInst().getService(BdpBpeaService.class)).supportBpea() && DebugUtil.DEBUG) {
            List<BdpPermission> list = request.needAuthPermissions;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    String[] systemPermission = ((BdpPermission) it.next()).getSystemPermission();
                    if (systemPermission == null || systemPermission.length != 0) {
                        ToastUtils.INSTANCE.showToast(this.context.getApplicationContext(), "[DEBUG下提示]: 涉及系统权限需接入BPEA管控!", 1);
                        break;
                    }
                }
            }
        }
        requestBdpAppPermission(request, appAuthorizeCallback, null);
    }

    public void requestSystemPermission(String token, Set<String> permissionList, AbsPermitListener callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = this.context.getCurrentActivity();
        if (currentActivity == null) {
            BdpAppMonitor.reportError(this.context.getAppInfo(), "requestSystemPermission", "Activity is null", StackUtil.getStackInfoFromThrowable(new Throwable(), 0, 5));
        } else {
            ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(currentActivity, token, permissionList, callback);
        }
    }

    public void requestSystemPermission(LinkedHashSet<String> permissionList, PermissionRequestAction callback, String str) {
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((BdpBpeaService) BdpManager.getInst().getService(BdpBpeaService.class)).supportBpea() && DebugUtil.DEBUG && str != null && str.length() == 0) {
            ToastUtils.INSTANCE.showToast(this.context.getApplicationContext(), "[DEBUG下提示]: 涉及系统权限需接入BPEA管控!", 1);
        }
        Activity currentActivity = this.mInjectActivity;
        if (currentActivity == null && (currentActivity = this.context.getCurrentActivity()) == null) {
            BdpLogger.e("AuthorizeManager", "activity is null");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(permissionList, 10));
            Iterator<String> it = permissionList.iterator();
            while (it.hasNext()) {
                arrayList.add(new BdpPermissionResult(BdpPermissionResult.ResultType.DENIED, it.next(), false));
            }
            callback.onDenied(arrayList);
            return;
        }
        ((BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class)).requestPermissions(currentActivity, permissionList, callback, str);
    }

    public void requestBdpAppPermission(AppPermissionRequest request, AppAuthorizeCallback appAuthorizeCallback, String str) {
        List<MediaType> listEmptyList;
        ExtendDataFetchResult extendDataFetchResultCreateOK;
        Intrinsics.checkNotNullParameter(request, "request");
        Activity currentActivity = this.mInjectActivity;
        if (currentActivity == null) {
            currentActivity = this.context.getCurrentActivity();
        }
        if (currentActivity == null) {
            BdpAppMonitor.reportError(this.context.getAppInfo(), "requestPermissions", "Activity is null", StackUtil.getStackInfoFromThrowable(new Throwable(), 0, 5));
            if (appAuthorizeCallback != null) {
                appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createInternalError("Activity is null", null));
                return;
            }
            return;
        }
        if (request.needAuthPermissions.isEmpty()) {
            if (appAuthorizeCallback != null) {
                appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.EMPTY_AUTH_LIST, (AuthorizeError) null));
                return;
            }
            return;
        }
        ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> extendDataFetchResultFilterRequestPermission = filterRequestPermission(request);
        if (extendDataFetchResultFilterRequestPermission.isAuthDenyError()) {
            if (appAuthorizeCallback != null) {
                ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                ResultType resultType = ResultType.ERROR_USER_AUTH_DENY;
                PermissionFilterResult data = extendDataFetchResultFilterRequestPermission.getData();
                Intrinsics.checkNotNull(data);
                appAuthorizeCallback.onCompleted(companion.createSpecifyCommonError(resultType, new AppPermissionResult(data.authedResult, null), null));
                return;
            }
            return;
        }
        if (extendDataFetchResultFilterRequestPermission.isPrivacyScopeBeyondError()) {
            if (appAuthorizeCallback != null) {
                appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_PRIVACY_SCOPE_BEYOND, null));
                return;
            }
            return;
        }
        if (extendDataFetchResultFilterRequestPermission.isCustomerBizError()) {
            AuthorizeError authorizeError = (AuthorizeError) extendDataFetchResultFilterRequestPermission.getFailType();
            if (authorizeError != null) {
                int i = WhenMappings.$EnumSwitchMapping$0[authorizeError.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && appAuthorizeCallback != null) {
                            appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.EMPTY_AUTH_LIST, (AuthorizeError) null));
                            return;
                        }
                        return;
                    }
                    if (appAuthorizeCallback == null) {
                        return;
                    }
                    appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.NOT_LOGIN, (AuthorizeError) null));
                    return;
                }
                if (appAuthorizeCallback == null) {
                    return;
                }
                appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.TYPE_MIXED, (AuthorizeError) null));
                return;
            }
            return;
        }
        if (extendDataFetchResultFilterRequestPermission.isSuccess()) {
            PermissionFilterResult data2 = extendDataFetchResultFilterRequestPermission.getData();
            Intrinsics.checkNotNull(data2);
            PermissionFilterResult permissionFilterResult = data2;
            if (permissionFilterResult.needAuthAppPermissions.isEmpty() && permissionFilterResult.needAuthSystemPermissions.isEmpty() && permissionFilterResult.privacyScopeAuthorizeStatus != PrivacyScopeAuthorizeStatus.NEED_AUTHORIZE) {
                if (appAuthorizeCallback != null) {
                    appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createOK(new AppPermissionResult(permissionFilterResult.authedResult, null)));
                    return;
                }
                return;
            }
        }
        AppPermissionRequest.RequestExtra requestExtra = request.extra;
        if (requestExtra != null && requestExtra.systemAuthOnceOnly) {
            PermissionFilterResult data3 = extendDataFetchResultFilterRequestPermission.getData();
            Intrinsics.checkNotNull(data3);
            List<BdpPermission> list = data3.needAuthSystemPermissions;
            this.mAppPermissionRequester.getClass();
            if (this.mAppPermissionRequester.LJFF.contains(InnerAppPermissionRequester.LIZ(list))) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (BdpPermission bdpPermission : list) {
                    arrayList.add(new AppPermissionResult.ResultEntity(bdpPermission, new AppPermissionResult.AppAuthResult(isGranted(bdpPermission), !((AuthorizationService) this.context.getService(AuthorizationService.class)).getAuthorizeManager().hasRequestedBefore(bdpPermission)), Boolean.FALSE));
                }
                PermissionFilterResult data4 = extendDataFetchResultFilterRequestPermission.getData();
                Intrinsics.checkNotNull(data4);
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) data4.authedResult);
                mutableList.addAll(arrayList);
                if ((mutableList instanceof Collection) && mutableList.isEmpty()) {
                    extendDataFetchResultCreateOK = ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, new AppPermissionResult(mutableList, null), null);
                } else {
                    Iterator it = mutableList.iterator();
                    while (it.hasNext()) {
                        if (((AppPermissionResult.ResultEntity) it.next()).isGranted()) {
                            extendDataFetchResultCreateOK = ExtendDataFetchResult.Companion.createOK(new AppPermissionResult(mutableList, null));
                            break;
                        }
                    }
                    extendDataFetchResultCreateOK = ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, new AppPermissionResult(mutableList, null), null);
                }
                if (appAuthorizeCallback != null) {
                    appAuthorizeCallback.onCompleted(extendDataFetchResultCreateOK);
                    return;
                }
                return;
            }
        }
        PermissionFilterResult data5 = extendDataFetchResultFilterRequestPermission.getData();
        Intrinsics.checkNotNull(data5);
        PermissionFilterResult permissionFilterResult2 = data5;
        InnerAppPermissionRequester innerAppPermissionRequester = this.mAppPermissionRequester;
        AppPermissionRequest.RequestExtra requestExtra2 = request.extra;
        if (requestExtra2 == null || (listEmptyList = requestExtra2.mediaTypes) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        innerAppPermissionRequester.LIZLLL(request, permissionFilterResult2, appAuthorizeCallback, str, listEmptyList);
    }

    public void requestSystemPermission(String[] permissionArray, PermissionRequestAction callback, String str) {
        Intrinsics.checkNotNullParameter(permissionArray, "permissionArray");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((BdpBpeaService) BdpManager.getInst().getService(BdpBpeaService.class)).supportBpea() && DebugUtil.DEBUG && str != null && str.length() == 0) {
            ToastUtils.INSTANCE.showToast(this.context.getApplicationContext(), "[DEBUG下提示]: 涉及系统权限需接入BPEA管控!", 1);
        }
        requestSystemPermission(new LinkedHashSet<>(ArraysKt___ArraysKt.toList(permissionArray)), callback, str);
    }

    public static /* synthetic */ JSONArray getAppPermissionAccessRecords$default(AuthorizeManager authorizeManager, Integer num, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                num = null;
            }
            if ((i & 2) != 0) {
                z = false;
            }
            return authorizeManager.getAppPermissionAccessRecords(num, z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAppPermissionAccessRecords");
    }
}
