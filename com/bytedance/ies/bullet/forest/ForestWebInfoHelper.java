package com.bytedance.ies.bullet.forest;

import X.C1522530pc8;
import X.C1523890peK;
import X.C1531540pqf;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.argus.plugin.SecLinkPluginHandler;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.Iterator;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public interface ForestWebInfoHelper extends ForestInfoHelper {
    Pair<Boolean, Scene> canInterceptByForest(WebResourceRequest webResourceRequest, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion);

    Pair<Boolean, Scene> canInterceptByForest(String str, boolean z, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion);

    public static final class DefaultImpls {
        public static Pair<Boolean, Scene> LIZ(ForestWebInfoHelper forestWebInfoHelper, WebResourceRequest webResourceRequest, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
            Pair<Boolean, Scene> pairCanInterceptByForest;
            Scene scene;
            if (webResourceRequest != null) {
                String method = webResourceRequest.getMethod();
                Intrinsics.checkNotNullExpressionValue(method, "it.method");
                Locale ENGLISH = Locale.ENGLISH;
                Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
                String lowerCase = method.toLowerCase(ENGLISH);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (!Intrinsics.areEqual(lowerCase, FetchV3Method.METHOD_GET)) {
                    Boolean bool = Boolean.FALSE;
                    if (webResourceRequest.isForMainFrame()) {
                        scene = Scene.WEB_MAIN_DOCUMENT;
                    } else {
                        scene = Scene.WEB_CHILD_RESOURCE;
                    }
                    pairCanInterceptByForest = TuplesKt.to(bool, scene);
                } else {
                    String string = webResourceRequest.getUrl().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "it.url.toString()");
                    pairCanInterceptByForest = forestWebInfoHelper.canInterceptByForest(string, webResourceRequest.isForMainFrame(), iServiceToken, bulletContext, schemaModelUnion);
                }
                if (pairCanInterceptByForest != null) {
                    return pairCanInterceptByForest;
                }
            }
            return TuplesKt.to(Boolean.FALSE, Scene.WEB_CHILD_RESOURCE);
        }

        public static Pair<Boolean, Scene> LIZIZ(ForestWebInfoHelper forestWebInfoHelper, String url, boolean z, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
            Scene scene;
            Object next;
            Forest forest;
            Intrinsics.checkNotNullParameter(url, "url");
            if (!StringsKt__StringsKt.isBlank(url) && StringsKt__StringsJVMKt.startsWith$default(url, "http", false, 2, null)) {
                Uri uri = Uri.parse(url);
                C1522530pc8.LIZ.getClass();
                Lazy<String> lazy = SecLinkPluginHandler.LJ;
                if (C1523890peK.LIZ(url)) {
                    return TuplesKt.to(Boolean.FALSE, Scene.WEB_CHILD_RESOURCE);
                }
                if (z) {
                    return TuplesKt.to(Boolean.TRUE, Scene.WEB_MAIN_DOCUMENT);
                }
                String path = uri.getPath();
                if (path != null) {
                    if (!StringsKt__StringsJVMKt.endsWith$default(path, ".html", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(path, ".hml", false, 2, null)) {
                        scene = Scene.WEB_CHILD_RESOURCE;
                    } else {
                        scene = Scene.WEB_MAIN_DOCUMENT;
                    }
                    if (scene != null) {
                        if (scene == Scene.WEB_MAIN_DOCUMENT) {
                            return TuplesKt.to(Boolean.TRUE, scene);
                        }
                        Iterator<T> it = C1531540pqf.LIZ.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (StringsKt__StringsJVMKt.endsWith$default(path, (String) next, false, 2, null)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        if (next != null) {
                            return TuplesKt.to(Boolean.TRUE, Scene.WEB_CHILD_RESOURCE);
                        }
                        GeckoXAdapter.Companion companion = GeckoXAdapter.Companion;
                        if (companion.isCDNMultiVersionResource(url) || companion.canParsed(url) || (((forest = ForestLoader.INSTANCE.getDefault()) != null && forest.isPreloaded(url, null)) || ((bulletContext != null && forestWebInfoHelper.hasGeckoModelInfo(bulletContext)) || ((iServiceToken != null && forestWebInfoHelper.hasGeckoModelInfo(iServiceToken)) || (schemaModelUnion != null && forestWebInfoHelper.hasGeckoModelInfo(schemaModelUnion)))))) {
                            return TuplesKt.to(Boolean.TRUE, Scene.WEB_CHILD_RESOURCE);
                        }
                        return TuplesKt.to(Boolean.FALSE, Scene.WEB_CHILD_RESOURCE);
                    }
                }
                return TuplesKt.to(Boolean.FALSE, Scene.WEB_CHILD_RESOURCE);
            }
            return TuplesKt.to(Boolean.FALSE, Scene.WEB_CHILD_RESOURCE);
        }
    }
}
