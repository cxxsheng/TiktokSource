package com.bytedance.ies.bullet.lynx.resource;

import X.C1526560pid;
import X.C1529640pnb;
import android.net.Uri;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.forest.ForestInfoHelper;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher;
import com.lynx.tasm.resourceprovider.media.OptionalBool;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes26.dex */
public final class DefaultMediaResourceProvider extends LynxMediaResourceFetcher implements ForestInfoHelper {
    public final IServiceToken a;
    public final String b;
    public final WeakReference<IServiceToken> c;
    public final boolean d;

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    public DefaultMediaResourceProvider(IServiceToken token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.a = token;
        this.b = "DefaultMediaResourceProvider";
        this.c = new WeakReference<>(this.a);
        this.d = C1526560pid.LJJ(this, token);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    @Override // com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher
    public final OptionalBool isLocalResource(String str) {
        if (str == null || str.length() == 0 || (!StringsKt__StringsJVMKt.startsWith$default(str, "http://", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "https://", false, 2, null))) {
            return OptionalBool.FALSE;
        }
        GeckoXAdapter.Companion companion = GeckoXAdapter.Companion;
        if (!companion.isCDNMultiVersionResource(str) && !companion.canParsed(str)) {
            return OptionalBool.FALSE;
        }
        return OptionalBool.TRUE;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public final boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x017e A[PHI: r6 r12
      0x017e: PHI (r6v13 java.lang.String) = (r6v16 java.lang.String), (r6v16 java.lang.String), (r6v17 java.lang.String) binds: [B:85:0x0176, B:87:0x017c, B:83:0x0170] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r12v5 boolean) = (r12v7 boolean), (r12v7 boolean), (r12v8 boolean) binds: [B:85:0x0176, B:87:0x017c, B:83:0x0170] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ba  */
    @Override // com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String shouldRedirectUrl(com.lynx.tasm.resourceprovider.LynxResourceRequest r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.resource.DefaultMediaResourceProvider.shouldRedirectUrl(com.lynx.tasm.resourceprovider.LynxResourceRequest):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    @Override // com.lynx.tasm.resourceprovider.media.LynxMediaResourceFetcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void fetchImage(com.lynx.tasm.resourceprovider.LynxResourceRequest r8, com.lynx.tasm.resourceprovider.LynxResourceCallback<java.io.Closeable> r9) throws java.lang.Throwable {
        /*
            r7 = this;
            boolean r0 = r7.d
            if (r0 == 0) goto L18
            r3 = 0
            r6 = 0
            if (r8 == 0) goto L19
            java.lang.String r2 = r8.getUrl()
            if (r2 == 0) goto L19
            java.lang.String r1 = "base64:"
            r0 = 2
            boolean r1 = kotlin.text.StringsKt.startsWith$default(r2, r1, r3, r0, r6)
            r0 = 1
            if (r1 != r0) goto L19
        L18:
            return
        L19:
            java.lang.ref.WeakReference<com.bytedance.ies.bullet.service.base.api.IServiceToken> r0 = r7.c
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r0.get()
            com.bytedance.ies.bullet.service.base.api.IServiceToken r0 = (com.bytedance.ies.bullet.service.base.api.IServiceToken) r0
        L23:
            java.lang.String r5 = X.C1526560pid.LJIJJ(r7, r0)
            if (r8 == 0) goto L8b
            java.lang.String r2 = r8.getUrl()
            if (r2 == 0) goto L8b
            com.bytedance.ies.bullet.forest.ForestLoader r1 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            com.bytedance.forest.model.Response r0 = r1.fetchImageCache(r5, r2)
            if (r0 == 0) goto L3d
            com.facebook.common.references.CloseableReference r4 = r0.LJ()
            if (r4 != 0) goto L4a
        L3d:
            r7.LIZ(r2, r5, r6)
            com.bytedance.forest.model.Response r0 = r1.fetchImageCache(r5, r2)
            if (r0 == 0) goto L8b
            com.facebook.common.references.CloseableReference r4 = r0.LJ()
        L4a:
            com.bytedance.ies.bullet.base.utils.logger.HybridLogger r3 = com.bytedance.ies.bullet.base.utils.logger.HybridLogger.INSTANCE
            java.lang.String r2 = r7.b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Forest preload image "
            r1.append(r0)
            if (r4 != 0) goto L88
            java.lang.String r0 = "failed"
        L5b:
            r1.append(r0)
            java.lang.String r0 = " for "
            r1.append(r0)
            if (r8 == 0) goto L69
            java.lang.String r6 = r8.getUrl()
        L69:
            r1.append(r6)
            java.lang.String r0 = " on "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r3.i(r2, r1, r0, r0)
            if (r4 == 0) goto L18
            if (r9 == 0) goto L18
            com.lynx.tasm.resourceprovider.LynxResourceResponse r0 = com.lynx.tasm.resourceprovider.LynxResourceResponse.onSuccess(r4)
            r9.onResponse(r0)
            return
        L88:
            java.lang.String r0 = "success"
            goto L5b
        L8b:
            r4 = r6
            goto L4a
        L8d:
            r0 = r6
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.resource.DefaultMediaResourceProvider.fetchImage(com.lynx.tasm.resourceprovider.LynxResourceRequest, com.lynx.tasm.resourceprovider.LynxResourceCallback):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002f A[PHI: r4
      0x002f: PHI (r4v1 com.bytedance.forest.model.Response) = (r4v0 com.bytedance.forest.model.Response), (r4v2 com.bytedance.forest.model.Response) binds: [B:3:0x000b, B:8:0x002d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(java.lang.String r16, java.lang.String r17, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r18) throws java.lang.Throwable {
        /*
            r15 = this;
            r7 = r16
            com.bytedance.ies.bullet.forest.ForestLoader r5 = com.bytedance.ies.bullet.forest.ForestLoader.INSTANCE
            r10 = r17
            com.bytedance.forest.model.Response r4 = r5.fetchImageCache(r10, r7)
            r6 = 0
            if (r4 != 0) goto L2f
            java.lang.ref.WeakReference<com.bytedance.ies.bullet.service.base.api.IServiceToken> r0 = r15.c
            if (r0 == 0) goto L58
            java.lang.Object r0 = r0.get()
            com.bytedance.ies.bullet.service.base.api.IServiceToken r0 = (com.bytedance.ies.bullet.service.base.api.IServiceToken) r0
        L17:
            java.lang.String r8 = X.C1526560pid.LJII(r15, r0)
            com.bytedance.forest.model.Scene r9 = com.bytedance.forest.model.Scene.LYNX_IMAGE
            r0 = 33
            kotlin.jvm.internal.AFLambdaS389S0000000_31 r12 = kotlin.jvm.internal.AFLambdaS389S0000000_31.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS389S0000000_31 r12 = (kotlin.jvm.internal.AFLambdaS389S0000000_31) r12
            r13 = 1
            r11 = r18
            r14 = r6
            com.bytedance.forest.model.Response r4 = com.bytedance.ies.bullet.forest.ForestLoader.loadSync$default(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r4 == 0) goto L57
        L2f:
            java.lang.String r3 = r4.getFilePath()
            if (r3 == 0) goto L54
            boolean r0 = kotlin.text.StringsKt.isBlank(r3)
            r0 = r0 ^ 1
            if (r0 == 0) goto L54
            com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager r2 = com.bytedance.ies.bullet.preloadv2.redirect.RedirectManager.INSTANCE
            com.bytedance.forest.model.ResourceFrom r1 = r4.getFrom()
            com.bytedance.forest.model.ResourceFrom r0 = com.bytedance.forest.model.ResourceFrom.MEMORY
            if (r1 == r0) goto L49
            if (r1 != 0) goto L4d
        L49:
            com.bytedance.forest.model.ResourceFrom r1 = r4.getOriginFrom()
        L4d:
            java.lang.String r6 = r2.wrapRedirectPath(r3, r1)
            if (r6 == 0) goto L54
            r7 = r6
        L54:
            r5.putImageToCache(r10, r7, r4)
        L57:
            return r6
        L58:
            r0 = r6
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.lynx.resource.DefaultMediaResourceProvider.LIZ(java.lang.String, java.lang.String, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig):java.lang.String");
    }
}
