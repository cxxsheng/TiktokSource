package com.bytedance.minigame.merge.appbase.auth.contextservice.manager;

import android.app.Activity;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.auth.contextservice.MiniGameSystemPermissionRequester;
import com.bytedance.minigame.merge.appbase.auth.contextservice.PermissionFlavorProvider;
import com.bytedance.minigame.merge.appbase.auth.filter.LoginStatusFilter;
import com.bytedance.minigame.merge.appbase.auth.filter.PermissionDuplicateFilter;
import com.bytedance.minigame.merge.appbase.auth.filter.PermissionMixedTypeFilter;
import com.bytedance.minigame.merge.appbase.auth.filter.PermissionRequestedFilter;
import com.bytedance.minigame.merge.appbase.auth.storage.BdpAppAuthStorage;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class MiniGameAuthorizeManager extends AuthorizeManager {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;
    public final List<BdpPermission> gameAllPermissionList;
    public final List<BdpPermission> gameDefinablePermissionList;
    public final List<BdpPermission> gameIndependentPermissionList;
    public List<BdpPermission> gameStrictPermissionList;
    public final IAuthStorage mAuthorizeStorage;
    public final Object mLock;
    public int mSavePermissionRetryTimes;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isAuthImmunity(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return false;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isMultipleAuthEnable() {
        return false;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void onAuthResult(AppPermissionRequest request, AppPermissionResult result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    @Deprecated(message = "不用再想服务端同步授权状态，服务端已经去掉该接口，UC中可以直接删掉")
    public void syncAuthorizeToServer(int i, boolean z) {
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public IAuthStorage getAuthStorage() {
        return this.mAuthorizeStorage;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public List<BdpPermission> getAllPermissionList() {
        return getMAllPermissionList();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public List<BdpPermission> getIndependentPermissionList() {
        return getMIndependentPermissionList();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public List<BdpPermission> getStrictPermissionList() {
        return getMStrictPermissionList();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public List<BdpPermission> getUserDefinablePermissionList() {
        return getMUserDefinablePermissionList();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager, com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public void onDestroyed() {
        try {
            getMStrictPermissionList().clear();
            getMUserDefinablePermissionList().clear();
            getMIndependentPermissionList().clear();
            getMAllPermissionList().clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.con8.man.min103", "odes5", "java/lang/Exception", ProfileManager.VERSION);
            AppBrandLogger.e("AuthorizeManager", e);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean hasRequestedBefore(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return getAuthStorage().isAuthorizedBefore(bdpPermission);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isGranted(int i) {
        BdpPermission permissionById = getPermissionById(i);
        if (permissionById == null) {
            return false;
        }
        return isGranted(permissionById);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isIndependentPermission(BdpPermission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return getIndependentPermissionList().contains(permission);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isStrictPermission(BdpPermission permission) {
        Intrinsics.checkNotNullParameter(permission, "permission");
        return getStrictPermissionList().contains(permission);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public BdpPermission getPermissionById(int i) {
        for (BdpPermission bdpPermission : getAllPermissionList()) {
            if (bdpPermission.getPermissionId() == i) {
                return bdpPermission;
            }
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean hasRequestedBefore(int i) {
        BdpPermission permissionById = getPermissionById(i);
        if (permissionById == null) {
            return false;
        }
        return getAuthStorage().isAuthorizedBefore(permissionById);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isGranted(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        return isGranted(bdpPermission, false);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filterRequestPermission(AppPermissionRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext context = getContext();
        LinkedList linkedList = new LinkedList();
        linkedList.add(new PermissionDuplicateFilter(this.appContext));
        linkedList.add(new PermissionMixedTypeFilter(this.appContext));
        linkedList.add(new PermissionRequestedFilter(this.appContext));
        linkedList.add(new LoginStatusFilter(this.appContext));
        return new PermissionFilterChain(context, request, linkedList).startFilter();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public BdpPermission getPermissionByScope(String scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        for (BdpPermission bdpPermission : getAllPermissionList()) {
            if (Intrinsics.areEqual(bdpPermission.getPermissionScope(), scope)) {
                return bdpPermission;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameAuthorizeManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        BdpPermission bdpPermission = MiniGamePermissions.PHONE_NUMBER;
        BdpPermission bdpPermission2 = MiniGamePermissions.SUBSCRIBE_MESSAGE;
        this.gameStrictPermissionList = CollectionsKt__CollectionsKt.mutableListOf(bdpPermission, bdpPermission2);
        BdpPermission bdpPermission3 = MiniGamePermissions.USER_INFO;
        BdpPermission bdpPermission4 = MiniGamePermissions.CAMERA;
        BdpPermission bdpPermission5 = MiniGamePermissions.ALBUM;
        BdpPermission bdpPermission6 = MiniGamePermissions.RECORD_AUDIO;
        BdpPermission bdpPermission7 = MiniGamePermissions.ADDRESS;
        BdpPermission bdpPermission8 = MiniGamePermissions.GENERAL_INFO;
        BdpPermission bdpPermission9 = MiniGamePermissions.CALENDAR_EVENT;
        BdpPermission bdpPermission10 = MiniGamePermissions.GOLD_COIN_PAY;
        BdpPermission bdpPermission11 = MiniGamePermissions.FRIEND_RELATION;
        List<BdpPermission> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(bdpPermission3, bdpPermission4, bdpPermission5, bdpPermission6, bdpPermission7, bdpPermission8, bdpPermission9, bdpPermission10, bdpPermission11);
        this.gameDefinablePermissionList = listMutableListOf;
        List<BdpPermission> listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(bdpPermission3, bdpPermission7, bdpPermission, bdpPermission2, bdpPermission8, bdpPermission9);
        this.gameIndependentPermissionList = listMutableListOf2;
        List<BdpPermission> listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(bdpPermission3, bdpPermission6, bdpPermission4, bdpPermission5, bdpPermission7, bdpPermission, MiniGamePermissions.SCREEN_RECORD, bdpPermission2, bdpPermission8, bdpPermission9, bdpPermission10, bdpPermission11);
        this.gameAllPermissionList = listMutableListOf3;
        getMAllPermissionList().addAll(listMutableListOf3);
        getMIndependentPermissionList().addAll(listMutableListOf2);
        getMUserDefinablePermissionList().addAll(listMutableListOf);
        getMStrictPermissionList().addAll(this.gameStrictPermissionList);
        PermissionFlavorProvider permissionFlavorProvider = PermissionFlavorProvider.INSTANCE;
        permissionFlavorProvider.initStrictPermissionList(getMStrictPermissionList());
        permissionFlavorProvider.initIndependentPermissionList(getMIndependentPermissionList());
        permissionFlavorProvider.initUserDefinablePermissionList(getMUserDefinablePermissionList());
        permissionFlavorProvider.initAllPermissionList(getMAllPermissionList());
        this.mAuthorizeStorage = new BdpAppAuthStorage(getContext());
        this.mLock = new Object();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void setGranted(int i, boolean z) {
        BdpPermission permissionById = getPermissionById(i);
        if (permissionById == null) {
            return;
        }
        setGranted(permissionById, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (Intrinsics.areEqual(bdpPermission, MiniGamePermissions.SUBSCRIBE_MESSAGE)) {
            return;
        }
        getAuthStorage().setGranted(bdpPermission, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if (!hasRequestedBefore(bdpPermission) && isAuthImmunity(bdpPermission)) {
            setGranted(bdpPermission, true);
            return true;
        }
        return getAuthStorage().isGranted(bdpPermission, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void requestSystemPermission(String token, Set<String> permissionList, AbsPermitListener callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(permissionList, "permissionList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Activity currentActivity = getContext().getCurrentActivity();
        if (currentActivity != null) {
            ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate().requestPermissions(currentActivity, token, permissionList, callback);
        }
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public AbsSystemPermissionRequester obtainSystemPermissionRequester(List<? extends BdpPermission> needAuthSystemPermissions, String str, String str2, List<? extends MediaType> mediaTypes) {
        Intrinsics.checkNotNullParameter(needAuthSystemPermissions, "needAuthSystemPermissions");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        return new MiniGameSystemPermissionRequester(this.appContext, needAuthSystemPermissions, str, str2);
    }
}
