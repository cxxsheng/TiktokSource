package com.ss.android.ugc.aweme.services;

import X.AbstractC1270880j4F;
import X.C1570710qrq;
import X.C19512111Fk;
import X.C337610D5g;
import X.InterfaceC1546630qF0;
import X.InterfaceC537170KvI;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ICrossPlatformLegacyService;
import com.ss.android.ugc.aweme.commercialize.feed.FeedLandPageClickUploadExp;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.fe.method.ShareMethod;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class CrossPlatformLegacyServiceImpl implements ICrossPlatformLegacyService {
    public static volatile CrossPlatformLegacyServiceImpl singletonServiceImplInstanceOfSPI;

    public static CrossPlatformLegacyServiceImpl createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (CrossPlatformLegacyServiceImpl.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new CrossPlatformLegacyServiceImpl();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    public void onLandPageContentLoaded() {
        FeedLandPageClickUploadExp.onLandPageContentLoaded();
    }

    @Override // com.ss.android.ugc.aweme.ICrossPlatformLegacyService
    public String getSettingsString() {
        return SettingManager.inst().getSettingsString();
    }

    @Override // com.ss.android.ugc.aweme.ICrossPlatformLegacyService
    public int getWebViewDestroyMode() {
        int i = AbstractC1270880j4F.LIZ().LIZJ;
        if (i != 1 && i != 0 && i != 2) {
            return 2;
        }
        return i;
    }

    public static ICrossPlatformLegacyService createICrossPlatformLegacyServicebyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICrossPlatformLegacyService.class, z);
        if (serviceFromMap != null) {
            return (ICrossPlatformLegacyService) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }

    public void addSettingChangeListener(InterfaceC1546630qF0 interfaceC1546630qF0) {
        SettingManager.inst().addListener(new SettingManager.SetSettingCallback(interfaceC1546630qF0) { // from class: com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl.1
            public final /* synthetic */ InterfaceC1546630qF0 val$callback;

            @Override // com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
            public void setServerSetting(AwemeSettings awemeSettings) {
                throw null;
            }
        });
    }

    public void addPreloadedDebugInfoForBullet(String str, String str2) {
    }

    @Override // com.ss.android.ugc.aweme.ICrossPlatformLegacyService
    public User queryUser(String str, String str2) {
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        return c19512111Fk.queryUser(c19512111Fk.userUrl(str, str2, null, 0), false, null);
    }

    @Override // com.ss.android.ugc.aweme.ICrossPlatformLegacyService
    public boolean directlyShare(WeakReference<Context> contextWeakReference, JSONObject params) {
        ShareMethod shareMethod = new ShareMethod(null);
        Intrinsics.checkNotNullParameter(contextWeakReference, "contextWeakReference");
        Intrinsics.checkNotNullParameter(params, "params");
        return shareMethod.LJIIIIZZ(contextWeakReference, params, null, null, null);
    }

    public String handleRifleMegaObject(String str, String str2) {
        String strLIZIZ;
        if (str != null && (strLIZIZ = C337610D5g.LIZIZ(str)) != null) {
            Uri uri = Uri.parse(strLIZIZ);
            Uri uri2 = Uri.parse(str2);
            Uri.Builder builderBuildUpon = uri2.buildUpon();
            String queryParameter = uri.getQueryParameter("rifle_mega_object_id");
            if (queryParameter != null && uri2.isHierarchical() && uri2.getQueryParameter("rifle_mega_object_id") == null) {
                builderBuildUpon.appendQueryParameter("rifle_mega_object_id", queryParameter);
            }
            return builderBuildUpon.build().toString();
        }
        return str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean hasAppWithoutHttp(android.content.Context r14, android.net.Uri r15) {
        /*
            r13 = this;
            r4 = 0
            if (r14 == 0) goto La8
            if (r15 == 0) goto La8
            java.lang.String r1 = "http"
            java.lang.String r0 = r15.getScheme()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r5 = 1
            if (r0 != 0) goto La8
            java.lang.String r1 = "https"
            java.lang.String r0 = r15.getScheme()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto La8
            android.content.pm.PackageManager r9 = r14.getPackageManager()
            android.content.Intent r2 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r2.<init>(r0)
            r2.setData(r15)
            r1 = 101311(0x18bbf, float:1.41967E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9)
            r3 = 65536(0x10000, float:9.18355E-41)
            if (r0 != 0) goto L9d
            r0 = 2
            java.lang.Object[] r10 = new java.lang.Object[r0]
            r10[r4] = r2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r10[r5] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r9, r10)
            if (r0 != 0) goto L9d
            com.bytedance.helios.statichook.api.HeliosApiHook r5 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r5.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r12 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Landroid/content/Intent;I)Ljava/util/List;"
            r12.<init>(r4, r0)
            r0 = 1219408165(0x48aeb125, float:357769.16)
            r12.setHashTokenValue(r0)
            r12.psm = r4
            r6 = 101311(0x18bbf, float:1.41967E-40)
            java.lang.String r7 = "android/content/pm/PackageManager"
            java.lang.String r8 = "queryIntentActivities"
            java.lang.String r11 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r5.preInvoke(r6, r7, r8, r9, r10, r11, r12)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L75:
            java.lang.String r1 = "queryIntentActivities(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            java.util.ArrayList r2 = new java.util.ArrayList
            r1 = 10
            int r1 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r0, r1)
            r2.<init>(r1)
            java.util.Iterator r1 = r0.iterator()
        L89:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r1.next()
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.pm.ActivityInfo r0 = r0.activityInfo
            java.lang.String r0 = r0.packageName
            r2.add(r0)
            goto L89
        L9d:
            java.util.List r0 = r9.queryIntentActivities(r2, r3)
            goto L75
        La2:
            boolean r0 = r2.isEmpty()
            r4 = r0 ^ 1
        La8:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl.hasAppWithoutHttp(android.content.Context, android.net.Uri):boolean");
    }

    @Override // com.ss.android.ugc.aweme.ICrossPlatformLegacyService
    public HashMap<String, BaseCommonJavaMethod> getCJPayHostJsbMethod(final Activity activity, WebView webView, IESJsBridge iESJsBridge) {
        HashMap<String, BaseCommonJavaMethod> map = new HashMap<>();
        WeakReference<Context> weakReference = new WeakReference<>(activity);
        ShareMethod shareMethod = new ShareMethod(iESJsBridge);
        shareMethod.attach(weakReference);
        map.put("share", shareMethod);
        map.put("getCurrentLocation", new BaseCommonJavaMethod(iESJsBridge) { // from class: com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl.2
            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
            public void handle(JSONObject jSONObject, final BaseCommonJavaMethod.IReturn iReturn) {
                ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                contextProviderFactory.registerProvider(Context.class, new IContextProvider<Context>() { // from class: com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl.2.1
                    @Override // com.bytedance.ies.bullet.service.base.IReleasable, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
                    public void release() {
                    }

                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // com.bytedance.ies.bullet.core.model.context.IContextProvider
                    public Context provideInstance() {
                        return activity;
                    }
                });
                new C1570710qrq(contextProviderFactory).handle(jSONObject, new InterfaceC537170KvI() { // from class: com.ss.android.ugc.aweme.services.CrossPlatformLegacyServiceImpl.2.2
                    @Override // X.InterfaceC537170KvI
                    public void onRawSuccess(JSONObject jSONObject2) {
                        iReturn.onRawSuccess(jSONObject2);
                    }

                    @Override // X.InterfaceC537170KvI
                    public void onSuccess(Object obj) {
                        iReturn.onSuccess(obj);
                    }

                    @Override // X.InterfaceC537170KvI
                    public void onFailed(int i, String str) {
                        iReturn.onFailed(i, str);
                    }

                    @Override // X.InterfaceC537170KvI
                    public void onFailed(int i, String str, Object obj) {
                        iReturn.onFailed(i, str);
                    }

                    @Override // X.InterfaceC537170KvI
                    public void onSuccess(Object obj, int i, String str) {
                        iReturn.onSuccess(obj, i, str);
                    }
                });
            }
        });
        return map;
    }
}
