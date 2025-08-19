package com.tt.miniapp.permission.contextservice.manager;

import com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.filter.PermissionFilterChain;
import com.bytedance.bdp.appbase.auth.storage.IAuthStorage;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.tt.miniapp.business.permission.MultiplePermissionEntity;
import com.tt.miniapp.permission.contextservice.storage.MiniAppAuthStorageImpl;
import com.tt.miniapp.permission.filter.LoginStatusFilter;
import com.tt.miniapp.permission.filter.PermissionDuplicateFilter;
import com.tt.miniapp.permission.filter.PermissionMixedTypeFilter;
import com.tt.miniapp.permission.filter.PermissionRequestedFilter;
import com.tt.miniapp.permission.filter.PrivacyScopeFilter;
import com.tt.miniapp.process.bdpipc.host.CommonHostProcessBridge;
import com.tt.miniapp.secrecy.MiniAppSecrecyService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes30.dex */
public class MiniAppAuthManager extends AuthorizeManager {
    public final BdpAppContext appContext;
    public final Lazy mStorage$delegate;

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void onAuthResult(AppPermissionRequest request, AppPermissionResult result) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public IAuthStorage getAuthStorage() {
        return getMStorage();
    }

    public final MiniAppAuthStorageImpl getMStorage() {
        return (MiniAppAuthStorageImpl) this.mStorage$delegate.getValue();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isMultipleAuthEnable() {
        MultiplePermissionEntity polyPermissionConfig = CommonHostProcessBridge.getPolyPermissionConfig();
        if (polyPermissionConfig == null || !polyPermissionConfig.isCheckPermission()) {
            return true;
        }
        List<String> allowedAppList = polyPermissionConfig.getAllowedAppList();
        if (allowedAppList != null && !allowedAppList.isEmpty()) {
            String appId = getContext().getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            return allowedAppList.contains(appId);
        }
        return false;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public boolean isAuthImmunity(BdpPermission bdpPermission) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        if ((this.appContext.getAppInfo().getAuthPass() & bdpPermission.getAuthPass()) > 0) {
            return true;
        }
        return super.isAuthImmunity(bdpPermission);
    }

    public final void saveAppPermissionAccessRecord(AppPermissionResult appPermissionResult) {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onIO();
        builder.runnable(new ALambdaS536S0200000_11(appPermissionResult, this, 143));
        builder.build().start();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public ExtendDataFetchResult<PermissionFilterResult, AuthorizeError> filterRequestPermission(AppPermissionRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        BdpAppContext context = getContext();
        LinkedList linkedList = new LinkedList();
        linkedList.add(new PrivacyScopeFilter(this.appContext));
        linkedList.add(new PermissionDuplicateFilter(this.appContext));
        linkedList.add(new PermissionMixedTypeFilter(this.appContext));
        linkedList.add(new PermissionRequestedFilter(this.appContext));
        linkedList.add(new LoginStatusFilter(this.appContext));
        return new PermissionFilterChain(context, request, linkedList).startFilter();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppAuthManager(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
        this.mStorage$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 636));
        getMAllPermissionList().addAll(MiniAppPermissions.allPermissions());
        List<BdpPermission> mStrictPermissionList = getMStrictPermissionList();
        List<BdpPermission> mAllPermissionList = getMAllPermissionList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : mAllPermissionList) {
            if (((BdpPermission) obj).isStrictPermission()) {
                arrayList.add(obj);
            }
        }
        mStrictPermissionList.addAll(arrayList);
        List<BdpPermission> mIndependentPermissionList = getMIndependentPermissionList();
        List<BdpPermission> mAllPermissionList2 = getMAllPermissionList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : mAllPermissionList2) {
            if (((BdpPermission) obj2).isIndependentPermission()) {
                arrayList2.add(obj2);
            }
        }
        mIndependentPermissionList.addAll(arrayList2);
        List<BdpPermission> mUserDefinablePermissionList = getMUserDefinablePermissionList();
        List<BdpPermission> mAllPermissionList3 = getMAllPermissionList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : mAllPermissionList3) {
            if (((BdpPermission) obj3).isUserDefinablePermission()) {
                arrayList3.add(obj3);
            }
        }
        mUserDefinablePermissionList.addAll(arrayList3);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public JSONArray getAppPermissionAccessRecords(Integer num, boolean z) {
        return getMStorage().getAccessRecords(num, z);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void setGranted(BdpPermission bdpPermission, boolean z) {
        Intrinsics.checkNotNullParameter(bdpPermission, "bdpPermission");
        super.setGranted(bdpPermission, z);
        ((MiniAppSecrecyService) getContext().getService(MiniAppSecrecyService.class)).secrecyPermissionChanged(bdpPermission.getPermissionId(), z);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public void requestBdpAppPermission(AppPermissionRequest request, AppAuthorizeCallback appAuthorizeCallback, String str) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (appAuthorizeCallback != null) {
            appAuthorizeCallback.setResultNotifier(new ALambdaS919S0100000_35(this, 230));
        }
        super.requestBdpAppPermission(request, appAuthorizeCallback, str);
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager
    public AbsSystemPermissionRequester obtainSystemPermissionRequester(List<? extends BdpPermission> needAuthSystemPermissions, String str, String str2, List<? extends MediaType> mediaTypes) {
        Intrinsics.checkNotNullParameter(needAuthSystemPermissions, "needAuthSystemPermissions");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        return new MiniAppSystemPermissionRequester(getContext(), needAuthSystemPermissions, str, mediaTypes);
    }
}
