package com.bytedance.bdp.appbase.auth.contextservice;

import Y.AComparatorS86S0000000_35;
import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.auth.constant.PrivacyScopeAuthorizeStatus;
import com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.InnerAppPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.UserPrivacyAgreementService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.entity.PermissionFilterResult;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeUIManager;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class InnerAppPermissionRequester implements ILifecycle {
    public final BdpAppContext LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final ConcurrentHashMap<String, List<AppAuthorizeCallback>> LIZLLL;
    public final ConcurrentHashMap<String, BdpPermission> LJ;
    public final ConcurrentSkipListSet<String> LJFF;

    public final AuthorizeManager LIZJ() {
        return (AuthorizeManager) this.LIZJ.getValue();
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.ILifecycle
    public final void onDestroyed() {
        this.LIZLLL.clear();
        this.LJ.clear();
        this.LJFF.clear();
    }

    public InnerAppPermissionRequester(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 123));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS866S0100000_35(this, 122));
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new ConcurrentHashMap<>();
        this.LJFF = new ConcurrentSkipListSet<>();
    }

    public static String LIZ(List bdpPermissionList) {
        Intrinsics.checkNotNullParameter(bdpPermissionList, "bdpPermissionList");
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(bdpPermissionList, new AComparatorS86S0000000_35(1));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
        Iterator it = listSortedWith.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((BdpPermission) it.next()).getPermissionId()));
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, "_", null, null, 0, null, null, 62, null);
    }

    public static ExtendDataFetchResult LIZIZ(List list, SandboxJsonObject sandboxJsonObject) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((AppPermissionResult.ResultEntity) it.next()).isGranted()) {
                return ExtendDataFetchResult.Companion.createOK(new AppPermissionResult(list, sandboxJsonObject));
            }
        }
        return ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_USER_AUTH_DENY, new AppPermissionResult(list, sandboxJsonObject), null);
    }

    public final void LJ(String str, List<AppPermissionResult.ResultEntity> list, SandboxJsonObject sandboxJsonObject, AppPermissionRequest appPermissionRequest) {
        for (AppPermissionResult.ResultEntity resultEntity : list) {
            LIZJ().setGranted(resultEntity.permission, resultEntity.appAuthResult.isGranted);
        }
        ExtendDataFetchResult extendDataFetchResultLIZIZ = LIZIZ(list, sandboxJsonObject);
        List<AppAuthorizeCallback> listRemove = this.LIZLLL.remove(str);
        if (listRemove != null) {
            synchronized (listRemove) {
                for (AppAuthorizeCallback appAuthorizeCallback : listRemove) {
                    if (appAuthorizeCallback != null) {
                        appAuthorizeCallback.onCompleted(extendDataFetchResultLIZIZ);
                    }
                }
            }
        }
        AuthorizeManager authorizeManagerLIZJ = LIZJ();
        Object data = extendDataFetchResultLIZIZ.getData();
        Intrinsics.checkNotNull(data);
        authorizeManagerLIZJ.onAuthResult(appPermissionRequest, (AppPermissionResult) data);
    }

    public final void LIZLLL(final AppPermissionRequest appPermissionRequest, final PermissionFilterResult filterResult, final AppAuthorizeCallback appAuthorizeCallback, final String str, final List<? extends MediaType> mediaTypes) {
        final String strRelease;
        SandboxJsonObject sandboxJsonObject;
        Intrinsics.checkNotNullParameter(appPermissionRequest, "appPermissionRequest");
        Intrinsics.checkNotNullParameter(filterResult, "filterResult");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        final List<AppPermissionResult.ResultEntity> list = filterResult.authedResult;
        if (filterResult.needAuthAppPermissions.isEmpty()) {
            ((UserPrivacyAgreementService) this.LIZ.getService(UserPrivacyAgreementService.class)).tryShowOfficialPrivacyAuthorizeDialog(new PrivacyAgreementAuthorizeCallback() { // from class: X.0wnD
                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback
                public final void onDenied() {
                    AppAuthorizeCallback appAuthorizeCallback2 = appAuthorizeCallback;
                    if (appAuthorizeCallback2 != null) {
                        appAuthorizeCallback2.onCompleted(ExtendDataFetchResult.Companion.createSpecifyCommonError(ResultType.ERROR_PRIVACY_AUTH_DENY, null));
                    }
                }

                @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.PrivacyAgreementAuthorizeCallback
                public final void onGranted() {
                    String str2 = null;
                    if (!filterResult.needAuthSystemPermissions.isEmpty()) {
                        AuthorizeManager authorizeManagerLIZJ = this.LIZJ();
                        List<BdpPermission> list2 = filterResult.needAuthSystemPermissions;
                        String str3 = str;
                        AppPermissionRequest.RequestExtra requestExtra = appPermissionRequest.extra;
                        if (requestExtra != null) {
                            str2 = requestExtra.apiName;
                        }
                        AbsSystemPermissionRequester absSystemPermissionRequesterObtainSystemPermissionRequester = authorizeManagerLIZJ.obtainSystemPermissionRequester(list2, str3, str2, mediaTypes);
                        InnerAppPermissionRequester innerAppPermissionRequester = this;
                        List<BdpPermission> list3 = absSystemPermissionRequesterObtainSystemPermissionRequester.needAuthSystemPermissions;
                        innerAppPermissionRequester.getClass();
                        final String strLIZ = InnerAppPermissionRequester.LIZ(list3);
                        final AppPermissionRequest appPermissionRequest2 = appPermissionRequest;
                        final InnerAppPermissionRequester innerAppPermissionRequester2 = this;
                        final List<AppPermissionResult.ResultEntity> list4 = list;
                        final AppAuthorizeCallback appAuthorizeCallback2 = appAuthorizeCallback;
                        absSystemPermissionRequesterObtainSystemPermissionRequester.request(new AbsSystemPermissionRequester.SystemAuthCallback() { // from class: X.0wnE
                            @Override // com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester.SystemAuthCallback
                            public final void onResult(List<AppPermissionResult.ResultEntity> resultList) {
                                Intrinsics.checkNotNullParameter(resultList, "resultList");
                                AppPermissionRequest.RequestExtra requestExtra2 = appPermissionRequest2.extra;
                                if (requestExtra2 != null && requestExtra2.systemAuthOnceOnly) {
                                    innerAppPermissionRequester2.LJFF.add(strLIZ);
                                }
                                list4.addAll(resultList);
                                AppAuthorizeCallback appAuthorizeCallback3 = appAuthorizeCallback2;
                                if (appAuthorizeCallback3 != null) {
                                    InnerAppPermissionRequester innerAppPermissionRequester3 = innerAppPermissionRequester2;
                                    List<AppPermissionResult.ResultEntity> list5 = list4;
                                    innerAppPermissionRequester3.getClass();
                                    appAuthorizeCallback3.onCompleted(InnerAppPermissionRequester.LIZIZ(list5, null));
                                }
                            }
                        });
                        return;
                    }
                    AppAuthorizeCallback appAuthorizeCallback3 = appAuthorizeCallback;
                    if (appAuthorizeCallback3 == null) {
                        return;
                    }
                    InnerAppPermissionRequester innerAppPermissionRequester3 = this;
                    List<AppPermissionResult.ResultEntity> list5 = filterResult.authedResult;
                    innerAppPermissionRequester3.getClass();
                    appAuthorizeCallback3.onCompleted(InnerAppPermissionRequester.LIZIZ(list5, null));
                }
            });
            return;
        }
        List<BdpPermission> list2 = filterResult.needAuthAppPermissions;
        if (list2.size() > 1) {
            strRelease = "permission_multiAuth";
        } else {
            BdpPermission bdpPermission = list2.get(0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("permission_");
            sb.append(bdpPermission.getPermissionId());
            strRelease = StringBuilderCache.release(sb);
        }
        List<AppAuthorizeCallback> list3 = this.LIZLLL.get(strRelease);
        if (list3 != null) {
            synchronized (list3) {
                list3.add(appAuthorizeCallback);
            }
            return;
        }
        this.LIZLLL.put(strRelease, CollectionsKt__CollectionsKt.mutableListOf(appAuthorizeCallback));
        ArrayList arrayList = new ArrayList();
        for (BdpPermission bdpPermission2 : list2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("permission_key_");
            sb2.append(bdpPermission2.getPermissionId());
            sb2.append('-');
            sb2.append(SystemClock.elapsedRealtime());
            String strRelease2 = StringBuilderCache.release(sb2);
            arrayList.add(strRelease2);
            this.LJ.put(strRelease2, bdpPermission2);
        }
        AuthorizeUIManager authorizeUIManager = (AuthorizeUIManager) this.LIZIZ.getValue();
        PrivacyScopeAuthorizeStatus privacyScopeAuthorizeStatus = filterResult.privacyScopeAuthorizeStatus;
        AppPermissionRequest.RequestExtra requestExtra = appPermissionRequest.extra;
        if (requestExtra != null) {
            sandboxJsonObject = requestExtra.extraData;
        } else {
            sandboxJsonObject = null;
        }
        final AuthViewProperty authViewPropertyCreateAuthViewProperty = authorizeUIManager.createAuthViewProperty(list2, privacyScopeAuthorizeStatus, arrayList, sandboxJsonObject);
        if (authViewPropertyCreateAuthViewProperty == null) {
            if (appAuthorizeCallback != null) {
                appAuthorizeCallback.onCompleted(ExtendDataFetchResult.Companion.createCustomizeFail((ExtendDataFetchResult.Companion) AuthorizeError.EMPTY_AUTH_LIST, (AuthorizeError) null));
            }
        } else {
            final Activity injectActivity = ((AuthorizationService) this.LIZ.getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity();
            if (injectActivity == null) {
                injectActivity = this.LIZ.getCurrentActivity();
            }
            BdpPool.runOnMain(new Function0<Unit>() { // from class: com.bytedance.bdp.appbase.auth.contextservice.InnerAppPermissionRequester$requestAppPermissionInner$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    AuthorizeUIManager authorizeUIManager2 = (AuthorizeUIManager) this.this$0.LIZIZ.getValue();
                    Activity activity = injectActivity;
                    Intrinsics.checkNotNull(activity);
                    AuthViewProperty authViewProperty = authViewPropertyCreateAuthViewProperty;
                    final PermissionFilterResult permissionFilterResult = filterResult;
                    final InnerAppPermissionRequester innerAppPermissionRequester = this.this$0;
                    final List<AppPermissionResult.ResultEntity> list4 = list;
                    final String str2 = strRelease;
                    final AppPermissionRequest appPermissionRequest2 = appPermissionRequest;
                    final String str3 = str;
                    final List<MediaType> list5 = mediaTypes;
                    authorizeUIManager2.showAuthDialog(activity, authViewProperty, new AppAuthResultListener() { // from class: X.0wnC
                        @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                        public final void onError(String str4) {
                            InnerAppPermissionRequester innerAppPermissionRequester2 = innerAppPermissionRequester;
                            String str5 = str2;
                            innerAppPermissionRequester2.getClass();
                            ExtendDataFetchResult.Companion companion = ExtendDataFetchResult.Companion;
                            if (str4 == null) {
                                str4 = "request permission fail";
                            }
                            ExtendDataFetchResult extendDataFetchResultCreateInternalError = companion.createInternalError(str4, null);
                            List<AppAuthorizeCallback> listRemove = innerAppPermissionRequester2.LIZLLL.remove(str5);
                            if (listRemove != null) {
                                synchronized (listRemove) {
                                    for (AppAuthorizeCallback appAuthorizeCallback2 : listRemove) {
                                        if (appAuthorizeCallback2 != null) {
                                            appAuthorizeCallback2.onCompleted(extendDataFetchResultCreateInternalError);
                                        }
                                    }
                                }
                            }
                        }

                        @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                        public final void onDenied(List<AppAuthResultListener.PermissionEntity> resultList, SandboxJsonObject sandboxJsonObject2) {
                            Intrinsics.checkNotNullParameter(resultList, "resultList");
                            Iterator<AppAuthResultListener.PermissionEntity> it = resultList.iterator();
                            while (it.hasNext()) {
                                BdpPermission bdpPermissionRemove = innerAppPermissionRequester.LJ.remove(it.next().permissionKey);
                                if (bdpPermissionRemove != null) {
                                    list4.add(new AppPermissionResult.ResultEntity(bdpPermissionRemove, new AppPermissionResult.AppAuthResult(false, !innerAppPermissionRequester.LIZJ().hasRequestedBefore(bdpPermissionRemove)), null));
                                }
                            }
                            innerAppPermissionRequester.LJ(str2, list4, sandboxJsonObject2, appPermissionRequest2);
                        }

                        @Override // com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener
                        public final void onGranted(List<AppAuthResultListener.PermissionEntity> resultList, final SandboxJsonObject sandboxJsonObject2) {
                            String str4;
                            Intrinsics.checkNotNullParameter(resultList, "resultList");
                            if (permissionFilterResult.privacyScopeAuthorizeStatus == PrivacyScopeAuthorizeStatus.NEED_AUTHORIZE) {
                                ((UserPrivacyAgreementService) innerAppPermissionRequester.LIZ.getService(UserPrivacyAgreementService.class)).userAuthorize();
                            }
                            ArrayList arrayList2 = new ArrayList();
                            for (AppAuthResultListener.PermissionEntity permissionEntity : resultList) {
                                BdpPermission bdpPermissionRemove = innerAppPermissionRequester.LJ.remove(permissionEntity.permissionKey);
                                if (bdpPermissionRemove != null) {
                                    boolean zHasRequestedBefore = innerAppPermissionRequester.LIZJ().hasRequestedBefore(bdpPermissionRemove);
                                    if (permissionEntity.isGranted) {
                                        String[] systemPermission = bdpPermissionRemove.getSystemPermission();
                                        if (systemPermission != null && systemPermission.length != 0) {
                                            arrayList2.add(bdpPermissionRemove);
                                        } else {
                                            list4.add(new AppPermissionResult.ResultEntity(bdpPermissionRemove, new AppPermissionResult.AppAuthResult(true, !zHasRequestedBefore), null));
                                        }
                                    } else {
                                        list4.add(new AppPermissionResult.ResultEntity(bdpPermissionRemove, new AppPermissionResult.AppAuthResult(false, !zHasRequestedBefore), null));
                                    }
                                }
                            }
                            if (!permissionFilterResult.needAuthSystemPermissions.isEmpty()) {
                                arrayList2.addAll(permissionFilterResult.needAuthSystemPermissions);
                            }
                            if (arrayList2.isEmpty()) {
                                innerAppPermissionRequester.LJ(str2, list4, sandboxJsonObject2, appPermissionRequest2);
                                return;
                            }
                            AuthorizeManager authorizeManagerLIZJ = innerAppPermissionRequester.LIZJ();
                            String str5 = str3;
                            AppPermissionRequest.RequestExtra requestExtra2 = appPermissionRequest2.extra;
                            if (requestExtra2 != null) {
                                str4 = requestExtra2.apiName;
                            } else {
                                str4 = null;
                            }
                            AbsSystemPermissionRequester absSystemPermissionRequesterObtainSystemPermissionRequester = authorizeManagerLIZJ.obtainSystemPermissionRequester(arrayList2, str5, str4, list5);
                            InnerAppPermissionRequester innerAppPermissionRequester2 = innerAppPermissionRequester;
                            List<BdpPermission> list6 = absSystemPermissionRequesterObtainSystemPermissionRequester.needAuthSystemPermissions;
                            innerAppPermissionRequester2.getClass();
                            final String strLIZ = InnerAppPermissionRequester.LIZ(list6);
                            final AppPermissionRequest appPermissionRequest3 = appPermissionRequest2;
                            final InnerAppPermissionRequester innerAppPermissionRequester3 = innerAppPermissionRequester;
                            final List<AppPermissionResult.ResultEntity> list7 = list4;
                            final String str6 = str2;
                            absSystemPermissionRequesterObtainSystemPermissionRequester.request(new AbsSystemPermissionRequester.SystemAuthCallback() { // from class: X.0wnF
                                @Override // com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester.SystemAuthCallback
                                public final void onResult(List<AppPermissionResult.ResultEntity> resultList2) {
                                    Intrinsics.checkNotNullParameter(resultList2, "resultList");
                                    AppPermissionRequest.RequestExtra requestExtra3 = appPermissionRequest3.extra;
                                    if (requestExtra3 != null && requestExtra3.systemAuthOnceOnly) {
                                        innerAppPermissionRequester3.LJFF.add(strLIZ);
                                    }
                                    list7.addAll(resultList2);
                                    innerAppPermissionRequester3.LJ(str6, list7, sandboxJsonObject2, appPermissionRequest3);
                                }
                            });
                        }
                    });
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
