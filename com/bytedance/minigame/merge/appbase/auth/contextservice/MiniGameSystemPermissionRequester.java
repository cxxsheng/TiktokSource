package com.bytedance.minigame.merge.appbase.auth.contextservice;

import com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniGameSystemPermissionRequester extends AbsSystemPermissionRequester {
    public final String apiName;
    public final AuthorizeManager mAuthManager;
    public final List<AppPermissionResult.ResultEntity> mResultList;

    public final String getApiName() {
        return this.apiName;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    @Override // com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void request(final com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester.SystemAuthCallback r9) {
        /*
            r8 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.util.List<com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission> r0 = r8.needAuthSystemPermissions
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L13
            java.util.List<com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult$ResultEntity> r0 = r8.mResultList
            r9.onResult(r0)
            return
        L13:
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            java.util.List<com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission> r0 = r8.needAuthSystemPermissions
            java.util.Iterator r7 = r0.iterator()
        L23:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r2 = r7.next()
            com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission r2 = (com.bytedance.bdp.appbase.auth.contextservice.entity.BdpPermission) r2
            java.lang.String[] r6 = r2.getSystemPermission()
            java.lang.String r1 = r8.apiName
            java.lang.String r0 = "saveImageToPhotosAlbum"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L47
            java.lang.String r1 = r8.apiName
            java.lang.String r0 = "saveVideoToPhotosAlbum"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L63
        L47:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            if (r6 == 0) goto L5c
            kotlin.collections.CollectionsKt.addAll(r5, r6)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r1 >= r0) goto L7a
            java.lang.String r0 = "android.permission.READ_EXTERNAL_STORAGE"
            r5.remove(r0)
        L5c:
            r0 = 0
            java.lang.String[] r0 = new java.lang.String[r0]
            java.lang.Object[] r6 = r5.toArray(r0)
        L63:
            if (r6 == 0) goto L72
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r6)
            r3.addAll(r0)
            java.util.List r0 = kotlin.collections.ArraysKt.toList(r6)
            if (r0 != 0) goto L76
        L72:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L76:
            r4.put(r2, r0)
            goto L23
        L7a:
            r0 = 34
            if (r1 < r0) goto L83
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            r5.remove(r0)
        L83:
            java.lang.String r0 = "android.permission.READ_MEDIA_IMAGES"
            r5.remove(r0)
            java.lang.String r0 = "android.permission.READ_MEDIA_VIDEO"
            r5.remove(r0)
            goto L5c
        L8e:
            com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager r2 = r8.mAuthManager
            java.lang.String r1 = r8.token
            if (r1 != 0) goto L9c
            com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil r1 = com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil.INSTANCE
            java.lang.String r0 = "pe.any.game.inner"
            java.lang.String r1 = r1.getPermitToken(r0)
        L9c:
            com.bytedance.minigame.merge.appbase.auth.contextservice.MiniGameSystemPermissionRequester$request$2 r0 = new com.bytedance.minigame.merge.appbase.auth.contextservice.MiniGameSystemPermissionRequester$request$2
            r0.<init>()
            r2.requestSystemPermission(r1, r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.auth.contextservice.MiniGameSystemPermissionRequester.request(com.bytedance.bdp.appbase.auth.contextservice.AbsSystemPermissionRequester$SystemAuthCallback):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameSystemPermissionRequester(BdpAppContext appContext, List<? extends BdpPermission> needAuthSystemPermissions, String str, String str2) {
        super(appContext, needAuthSystemPermissions, str);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(needAuthSystemPermissions, "needAuthSystemPermissions");
        this.apiName = str2;
        this.mAuthManager = ((AuthorizationService) appContext.getService(AuthorizationService.class)).getAuthorizeManager();
        this.mResultList = new ArrayList();
    }
}
