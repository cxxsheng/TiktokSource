package com.tt.miniapp.permission.contextservice.manager;

import com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MediaType;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppSystemPermissionRequester extends AbsSystemPermissionRequester {
    public final AuthorizeManager mAuthManager;
    public final List<AppPermissionResult.ResultEntity> mResultList;
    public final List<MediaType> mediaTypes;

    public final List<MediaType> getMediaTypes() {
        return this.mediaTypes;
    }

    @Override // com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester
    public void request(final AbsSystemPermissionRequester.SystemAuthCallback callback) {
        List<String> mutableList;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.needAuthSystemPermissions.isEmpty()) {
            callback.onResult(this.mResultList);
            return;
        }
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
        for (BdpPermission bdpPermission : this.needAuthSystemPermissions) {
            String[] systemPermission = bdpPermission.getSystemPermission();
            if (systemPermission != null) {
                mutableList = ArraysKt___ArraysKt.toMutableList(systemPermission);
            } else {
                mutableList = null;
            }
            List<String> listMapMediaPermission = mapMediaPermission(mutableList);
            if (listMapMediaPermission != null) {
                linkedHashSet.addAll(listMapMediaPermission);
            } else {
                listMapMediaPermission = CollectionsKt__CollectionsKt.emptyList();
            }
            linkedHashMap.put(bdpPermission, listMapMediaPermission);
        }
        ((AuthorizationService) this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(linkedHashSet, new PermissionRequestAction() { // from class: com.tt.miniapp.permission.contextservice.manager.MiniAppSystemPermissionRequester.request.2
            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public boolean shouldInvokeImmediatelyWhenDenied() {
                return false;
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public void onGranted() {
                for (Map.Entry<BdpPermission, List<String>> entry : linkedHashMap.entrySet()) {
                    BdpPermission key = entry.getKey();
                    entry.getValue();
                    this.mResultList.add(new AppPermissionResult.ResultEntity(key, new AppPermissionResult.AppAuthResult(true, !this.mAuthManager.hasRequestedBefore(key)), Boolean.TRUE));
                }
                callback.onResult(this.mResultList);
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
            public void onDenied(List<BdpPermissionResult> permissions) {
                boolean z;
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                Iterator<T> it = permissions.iterator();
                while (true) {
                    boolean z2 = false;
                    if (!it.hasNext()) {
                        break;
                    }
                    BdpPermissionResult bdpPermissionResult = (BdpPermissionResult) it.next();
                    String str = bdpPermissionResult.permission;
                    if (bdpPermissionResult.resultType != BdpPermissionResult.ResultType.DENIED) {
                        z2 = true;
                    }
                    linkedHashMap2.put(str, Boolean.valueOf(z2));
                }
                for (Map.Entry<BdpPermission, List<String>> entry : linkedHashMap.entrySet()) {
                    BdpPermission key = entry.getKey();
                    Iterator<String> it2 = entry.getValue().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (!Intrinsics.areEqual(linkedHashMap2.get(it2.next()), Boolean.TRUE)) {
                                z = false;
                                break;
                            }
                        } else {
                            z = true;
                            break;
                        }
                    }
                    this.mResultList.add(new AppPermissionResult.ResultEntity(key, new AppPermissionResult.AppAuthResult(true, !this.mAuthManager.hasRequestedBefore(key)), Boolean.valueOf(z)));
                }
                callback.onResult(this.mResultList);
            }
        }, this.token);
    }

    public final List<String> mapMediaPermission(List<String> list) {
        if (list == null) {
            return null;
        }
        if (list.contains("android.permission.READ_MEDIA_IMAGES") || list.contains("android.permission.READ_MEDIA_VIDEO") || list.contains("android.permission.READ_MEDIA_AUDIO") || list.contains("android.permission.READ_EXTERNAL_STORAGE") || list.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (!this.mediaTypes.isEmpty()) {
                if (!this.mediaTypes.contains(MediaType.WRITE_MEDIA)) {
                    list.remove("android.permission.WRITE_EXTERNAL_STORAGE");
                }
                if (!this.mediaTypes.contains(MediaType.READ_AUDIO)) {
                    list.remove("android.permission.READ_MEDIA_AUDIO");
                }
                if (!this.mediaTypes.contains(MediaType.READ_VIDEO)) {
                    list.remove("android.permission.READ_MEDIA_VIDEO");
                }
                if (!this.mediaTypes.contains(MediaType.READ_IMAGE)) {
                    list.remove("android.permission.READ_MEDIA_IMAGES");
                }
                if (!list.contains("android.permission.READ_MEDIA_VIDEO") && !list.contains("android.permission.READ_MEDIA_IMAGES")) {
                    list.remove("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
                    if (!list.contains("android.permission.READ_MEDIA_AUDIO")) {
                        list.remove("android.permission.READ_EXTERNAL_STORAGE");
                    }
                }
            } else {
                throw new RuntimeException("read or write media permission need media type");
            }
        }
        return CollectionsKt___CollectionsKt.toList(list);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MiniAppSystemPermissionRequester(BdpAppContext appContext, List<? extends BdpPermission> needAuthSystemPermissions, String str, List<? extends MediaType> mediaTypes) {
        super(appContext, needAuthSystemPermissions, str);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(needAuthSystemPermissions, "needAuthSystemPermissions");
        Intrinsics.checkNotNullParameter(mediaTypes, "mediaTypes");
        this.mediaTypes = mediaTypes;
        this.mAuthManager = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager();
        this.mResultList = new ArrayList();
    }
}
