package com.bytedance.ies.bullet.forest;

import X.C1529640pnb;
import android.net.Uri;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;

/* loaded from: classes26.dex */
public interface ForestInfoHelper {
    boolean delayPreload(Uri uri);

    boolean delayPreload(BulletContext bulletContext);

    boolean delayPreload(SchemaModelUnion schemaModelUnion);

    String forestDownloadEngine(Uri uri);

    String forestDownloadEngine(BulletContext bulletContext);

    String forestDownloadEngine(IServiceToken iServiceToken);

    String forestDownloadEngine(SchemaModelUnion schemaModelUnion);

    String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType);

    Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType);

    C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response);

    boolean hasGeckoModelInfo(BulletContext bulletContext);

    boolean hasGeckoModelInfo(IServiceToken iServiceToken);

    boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion);

    String preloadScope(Uri uri);

    String preloadScope(BulletContext bulletContext);

    String preloadScope(SchemaModelUnion schemaModelUnion);

    String sessionID(BulletContext bulletContext);

    String sessionID(IServiceToken iServiceToken);

    boolean useForest(Uri uri);

    boolean useForest(BulletContext bulletContext);

    boolean useForest(IServiceToken iServiceToken);

    boolean useForest(SchemaModelUnion schemaModelUnion);
}
