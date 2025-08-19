package com.ss.android.ugc.aweme.bullet.impl;

import X.C1GXQ;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.seclink.impl.SecLinkServiceImpl;
import com.bytedance.ies.security.deeplink.LynxFallbackUrlSecLinkSwitch;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.bullet.api.IBulletSecService;
import com.ss.android.ugc.aweme.bullet.experiments.ShouldResetPageUrlWhenErrorSettings;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class BulletSecService implements IBulletSecService {
    public static volatile BulletSecService singletonServiceImplInstanceOfSPI;

    public static BulletSecService createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (BulletSecService.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new BulletSecService();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletSecService
    public boolean getShouldResetPageUrlWhenErrorSettings() {
        ShouldResetPageUrlWhenErrorSettings.LIZ.getClass();
        return ((Boolean) ShouldResetPageUrlWhenErrorSettings.LIZIZ.getValue()).booleanValue();
    }

    public static IBulletSecService createIBulletSecServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IBulletSecService.class, z);
        if (serviceFromMap != null) {
            return (IBulletSecService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    @Override // com.ss.android.ugc.aweme.bullet.api.IBulletSecService
    public Uri checkSchemaSecurity(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Lazy lazy = LynxFallbackUrlSecLinkSwitch.LIZ;
        if (((Boolean) LynxFallbackUrlSecLinkSwitch.LIZ.getValue()).booleanValue() && uri.isHierarchical()) {
            String queryParameter = uri.getQueryParameter("enter_from");
            if (queryParameter == null) {
                queryParameter = "common";
            }
            return wrapSeclink(uri, queryParameter);
        }
        return uri;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0055, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r10, (java.lang.CharSequence) "://ame/webview", false, 2, (java.lang.Object) null) != false) goto L52;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean checkPrivateJSBAccessible(android.net.Uri r13) {
        /*
            r12 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            com.bytedance.ies.web.jsbridge2.PermissionConfig r7 = com.bytedance.ies.web.jsbridge2.JsBridge2.LIZIZ()
            if (r7 == 0) goto Lef
            java.lang.String r0 = r13.toString()
            boolean r0 = X.C1571470qt4.LJI(r0)
            java.lang.String r11 = "parse(...)"
            java.lang.String r9 = "chprijsbacc4"
            java.lang.String r1 = "c.s.a.u.aw.bul.im.bul7"
            java.lang.String r5 = "1"
            java.lang.String r4 = "java/lang/Throwable"
            r6 = 0
            r2 = 2
            java.lang.String r8 = "toString(...)"
            r3 = 0
            if (r0 == 0) goto L39
            java.lang.String r0 = "target"
            java.lang.String r0 = r13.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L79
            android.net.Uri r10 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L79
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)     // Catch: java.lang.Throwable -> L79
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L37
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L37
            goto L85
        L37:
            r0 = move-exception
            goto L7b
        L39:
            java.lang.String r10 = r13.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r8)
            java.lang.String r0 = "://webview"
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r0, r3, r2, r6)
            if (r0 != 0) goto L57
            java.lang.String r10 = r13.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r8)
            java.lang.String r0 = "://ame/webview"
            boolean r0 = kotlin.text.StringsKt.contains$default(r10, r0, r3, r2, r6)
            if (r0 == 0) goto L86
        L57:
            java.lang.String r0 = "url"
            java.lang.String r0 = r13.getQueryParameter(r0)     // Catch: java.lang.Throwable -> L6c
            android.net.Uri r10 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L6c
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)     // Catch: java.lang.Throwable -> L6c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6a
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6a
            goto L85
        L6a:
            r0 = move-exception
            goto L6e
        L6c:
            r0 = move-exception
            r10 = r13
        L6e:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r9, r4, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            goto L85
        L79:
            r0 = move-exception
            r10 = r13
        L7b:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r1, r9, r4, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
        L85:
            r13 = r10
        L86:
            java.lang.String r1 = r13.toString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r8)
            java.lang.String r0 = "http"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r3, r2, r6)
            if (r0 == 0) goto Lef
            java.lang.String r2 = r13.getScheme()
            java.lang.String r6 = r13.getAuthority()
            java.lang.String r1 = r13.getPath()
            android.net.Uri$Builder r0 = new android.net.Uri$Builder
            r0.<init>()
            android.net.Uri$Builder r0 = r0.scheme(r2)
            android.net.Uri$Builder r0 = r0.authority(r6)
            android.net.Uri$Builder r0 = r0.path(r1)
            java.lang.String r2 = r0.toString()
            X.0pYU r0 = new X.0pYU
            r0.<init>()
            if (r6 == 0) goto Ld4
            boolean r1 = r6.isEmpty()
            if (r1 != 0) goto Ld4
            android.util.LruCache<java.lang.String, X.0pYU> r0 = r7.LIZIZ
            java.lang.Object r0 = r0.get(r2)
            X.0pYU r0 = (X.C1520270pYU) r0
            if (r0 != 0) goto Ld8
            X.0pYU r0 = r7.LIZ(r2)     // Catch: java.lang.Throwable -> Le7
            if (r0 == 0) goto Lef
            goto Ld8
        Ld4:
            com.bytedance.ies.web.jsbridge2.PermissionGroup r1 = com.bytedance.ies.web.jsbridge2.PermissionGroup.PUBLIC
            r0.LIZ = r1
        Ld8:
            com.bytedance.ies.web.jsbridge2.PermissionGroup r0 = r0.LIZ
            int r1 = r0.ordinal()
            com.bytedance.ies.web.jsbridge2.PermissionGroup r0 = com.bytedance.ies.web.jsbridge2.PermissionGroup.PUBLIC
            int r0 = r0.ordinal()
            if (r1 > r0) goto Lef
            return r3
        Le7:
            r2 = move-exception
            java.lang.String r1 = "c.b.ie.web.jsb2.PermissionConfig"
            java.lang.String r0 = "grul"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r1, r0, r4, r5)
        Lef:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.impl.BulletSecService.checkPrivateJSBAccessible(android.net.Uri):boolean");
    }

    public final Uri wrapSeclink(Uri uri, String scene) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(scene, "scene");
        try {
            String queryParameter = uri.getQueryParameter("fallback_url");
            if (!TextUtils.isEmpty(queryParameter)) {
                String strLJIIIIZZ = SecLinkServiceImpl.LJIIJJI().LJIIIIZZ(queryParameter, scene, "bullet_sec_service");
                if (!TextUtils.isEmpty(strLJIIIIZZ)) {
                    String string = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    reportFallbackUrlInDeeplink(queryParameter, string, scene);
                    Intrinsics.checkNotNull(strLJIIIIZZ);
                    return replaceUriParameter(uri, "fallback_url", strLJIIIIZZ);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return uri;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bul.im.bul7", "wrasec5", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return uri;
        }
    }

    private final Uri replaceUriParameter(Uri uri, String str, String str2) {
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        for (String str3 : queryParameterNames) {
            if (!Intrinsics.areEqual(str3, str)) {
                builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
            }
        }
        builderClearQuery.appendQueryParameter(str, str2);
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    public final void reportFallbackUrlInDeeplink(String str, String deeplink_url, String scene) throws JSONException {
        Intrinsics.checkNotNullParameter(deeplink_url, "deeplink_url");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1GXQ c1gxq = new C1GXQ("bdx_deeplink_lynxview_fallback");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fallback_url", str);
        jSONObject.put("deeplink_url", deeplink_url);
        jSONObject.put(Scene.SCENE_SERVICE, scene);
        c1gxq.LIZLLL = jSONObject;
        c1gxq.LIZIZ = "bulletsec_deeplink";
        c1gxq.LJIIJ = new TTLiveWebViewMonitorDefault();
        HybridMonitor.getInstance().customReport(c1gxq.LIZ());
    }
}
