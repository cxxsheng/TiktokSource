package com.ss.android.ugc.aweme.openplatform.share;

import X.C0HUE;
import X.C1139350fe6;
import X.C2320431FlW;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.aweme.routemonitorapi.IRouteMonitorApi;
import com.ss.android.ugc.aweme.routemonitorapi.RouteMonitorDefault;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.SingleOnSubscribe;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes5.dex */
public final class Utils {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.kuaishou.nebula.fileprovider", "com.kwai.videoeditor.kyfileprovider", "com.lemon.lvoverseas.provider", "com.lwcx.lw121.fileprovider", "com.zivn.cloudbrush3.utilcode.provider", "com.tencent.mtt.fileprovider", "com.campmobile.snowcamera.fileprovider", "com.android.fileexplorer.myprovider", "com.ifeimo.videoeditor.provider", "com.mi.android.globalFileexplorer.myprovider", "com.jk.cutout.application", "com.zone2345.fileprovider", "com.mobile.kadian.fileprovider"});

    public static int LJFF(int i) {
        if (i == 20000) {
            return 0;
        }
        if (i == 20015) {
            return -2;
        }
        if (i == 20025 || i == 22001 || i == 20007 || i == 20008) {
            return -5;
        }
        switch (i) {
            case 20003:
                return -4;
            case 20004:
            case 20005:
                return -2;
            default:
                switch (i) {
                    case 20011:
                    case 20012:
                        return -5;
                    case 20013:
                        return -2;
                    default:
                        return -1;
                }
        }
    }

    public static boolean LJIIIIZZ(Uri uri) {
        String scheme;
        if (uri != null) {
            scheme = uri.getScheme();
        } else {
            scheme = null;
        }
        if (StringsKt__StringsJVMKt.equals(MiPushMessage.KEY_CONTENT, scheme, true)) {
            return true;
        }
        return false;
    }

    public static String LJI(IExternalService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(service.configService().cacheConfig().shareDir());
        sb.append("openPlatform/");
        return StringBuilderCache.release(sb);
    }

    public static boolean LJIIIZ(Activity activity) {
        int i;
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 33) {
            PackageInfo packageInfoLIZ = C0HUE.LIZ(activity, activity.getPackageName());
            if (packageInfoLIZ != null && (applicationInfo = packageInfoLIZ.applicationInfo) != null) {
                i = applicationInfo.targetSdkVersion;
            } else {
                i = activity.getApplicationInfo().targetSdkVersion;
            }
            if (i >= 33) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIIJ(Activity activity) {
        int i;
        ApplicationInfo applicationInfo;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 34) {
            PackageInfo packageInfoLIZ = C0HUE.LIZ(activity, activity.getPackageName());
            if (packageInfoLIZ != null && (applicationInfo = packageInfoLIZ.applicationInfo) != null) {
                i = applicationInfo.targetSdkVersion;
            } else {
                i = activity.getApplicationInfo().targetSdkVersion;
            }
            if (i >= 34) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJII(final Function1 onSuccess, final Function0 onFail) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IExternalService.class).LIZIZ(true);
        c2320431FlWLIZIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0Gez
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                Function1<IExternalService, Unit> function1 = onSuccess;
                Intrinsics.checkNotNull(obj);
                function1.invoke(obj);
            }
        });
        c2320431FlWLIZIZ.addOnFail(new PluginLoadFailCallback() { // from class: X.0LGU
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final /* synthetic */ void onInternalFail(String str, Integer num, Throwable th) {
                PluginLoadFailCallback.CC.$default$onInternalFail(this, str, num, th);
            }

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
            public final void onFail(String str, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("load service fail typeCode=");
                sb.append(i);
                sb.append(",track=");
                sb.append(str);
                C535900KtF.LIZJ("Utils", StringBuilderCache.release(sb), null);
                onFail.invoke();
            }
        });
        c2320431FlWLIZIZ.ui();
        c2320431FlWLIZIZ.requireByUser("open_platform");
    }

    public static void LIZIZ(Intent intent, Map extra) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(extra, "extra");
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        if (iRouteMonitorApiLJJJJLL == null) {
            iRouteMonitorApiLJJJJLL = new RouteMonitorDefault();
        }
        String strLJIIJ = iRouteMonitorApiLJJJJLL.LJIIJ(intent);
        if (!TextUtils.isEmpty(strLJIIJ)) {
            iRouteMonitorApiLJJJJLL.LJIILL(strLJIIJ, "is_open_platform", ProfileManager.VERSION);
            for (Map.Entry entry : extra.entrySet()) {
                iRouteMonitorApiLJJJJLL.LJIILL(strLJIIJ, (String) entry.getKey(), (String) entry.getValue());
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x004d, code lost:
    
        if (android.text.TextUtils.equals("com.android.externalstorage.documents", r1) != false) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(androidx.fragment.app.FragmentActivity r5, android.net.Uri r6) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4 = 0
            if (r6 == 0) goto L1d
            java.lang.String r1 = r6.getScheme()
        Lc:
            java.lang.String r0 = "content"
            r3 = 1
            boolean r0 = kotlin.text.StringsKt.equals(r0, r1, r3)
            java.lang.String r2 = "Utils"
            if (r0 != 0) goto L1f
            java.lang.String r0 = "checkContentUriNeedPermission=true, uri not content uri;"
            X.C535900KtF.LJ(r2, r0)
            return r3
        L1d:
            r1 = r4
            goto Lc
        L1f:
            boolean r0 = android.provider.DocumentsContract.isDocumentUri(r5, r6)
            if (r0 == 0) goto L56
            if (r6 == 0) goto L54
            java.lang.String r1 = r6.getAuthority()
        L2b:
            java.lang.String r0 = "com.android.providers.media.documents"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L4f
            if (r6 == 0) goto L52
            java.lang.String r1 = r6.getAuthority()
        L39:
            java.lang.String r0 = "com.android.providers.downloads.documents"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 != 0) goto L4f
            if (r6 == 0) goto L50
            java.lang.String r1 = r6.getAuthority()
        L47:
            java.lang.String r0 = "com.android.externalstorage.documents"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L56
        L4f:
            return r3
        L50:
            r1 = r4
            goto L47
        L52:
            r1 = r4
            goto L39
        L54:
            r1 = r4
            goto L2b
        L56:
            java.util.List<java.lang.String> r1 = com.ss.android.ugc.aweme.openplatform.share.Utils.LIZ
            if (r6 == 0) goto L6a
            java.lang.String r0 = r6.getAuthority()
        L5e:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r1, r0)
            if (r0 == 0) goto L6c
            java.lang.String r0 = "checkContentUriNeedPermission=true, uri authority in THIRD_PROVIDER"
            X.C535900KtF.LJ(r2, r0)
            return r3
        L6a:
            r0 = r4
            goto L5e
        L6c:
            com.ss.android.ugc.aweme.openplatform.settings.NewShareConfig r0 = X.C0LEE.LJI()
            java.util.List r0 = r0.getFileProviderCheckPermissionList()
            r1 = 0
            if (r0 == 0) goto L89
            if (r6 == 0) goto L7d
            java.lang.String r4 = r6.getAuthority()
        L7d:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r0, r4)
            if (r0 != r3) goto L89
            java.lang.String r0 = "checkContentUriNeedPermission=true, uri authority in fileProviderCheckPermissionList"
            X.C535900KtF.LJ(r2, r0)
            return r3
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.openplatform.share.Utils.LIZJ(androidx.fragment.app.FragmentActivity, android.net.Uri):boolean");
    }

    public static Single LJ(final int i, final Activity activity, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0LDo
            /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
            
                if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.READ_MEDIA_IMAGES") == 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
            
                r1 = X.C0LF4.LIZIZ(r10);
             */
            /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
            
                if (r1 == null) goto L75;
             */
            /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
            
                r1.onSuccess(java.lang.Boolean.TRUE);
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0048, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:26:0x006b, code lost:
            
                if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.READ_MEDIA_VIDEO") == 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
            
                if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.READ_MEDIA_VIDEO") == 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:60:0x00ed, code lost:
            
                if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:63:0x00f7, code lost:
            
                if (androidx.core.content.ContextCompat.checkSelfPermission(r2, "android.permission.READ_EXTERNAL_STORAGE") == 0) goto L13;
             */
            /* JADX WARN: Code restructure failed: missing block: B:75:?, code lost:
            
                return;
             */
            /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x008b  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x0094  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0172  */
            /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
            @Override // io.reactivex.SingleOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(final io.reactivex.SingleEmitter<java.lang.Boolean> r10) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
                /*
                    Method dump skipped, instructions count: 404
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C543610LDo.subscribe(io.reactivex.SingleEmitter):void");
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    public static void LIZLLL(Context context, Object obj, Function1 block) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(block, "block");
        if (obj != null) {
            LJII(new ALambdaS485S0200000_12(block, (Function1<? super ShareContext, Unit>) obj, (Object) 215), new ALambdaS843S0100000_12(block, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 255));
        } else {
            block.invoke(null);
        }
    }

    public static void LIZ(Intent intent, String openSdkType, String clientKey) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(openSdkType, "openSdkType");
        Intrinsics.checkNotNullParameter(clientKey, "clientKey");
        IRouteMonitorApi iRouteMonitorApiLJJJJLL = RouteMonitor.LJJJJLL();
        if (iRouteMonitorApiLJJJJLL == null) {
            iRouteMonitorApiLJJJJLL = new RouteMonitorDefault();
        }
        String strLJIIJ = iRouteMonitorApiLJJJJLL.LJIIJ(intent);
        if (!TextUtils.isEmpty(strLJIIJ)) {
            iRouteMonitorApiLJJJJLL.LJIILL(strLJIIJ, "opensdk_type", openSdkType);
            iRouteMonitorApiLJJJJLL.LJIILL(strLJIIJ, "client_key", clientKey);
            String stringExtra = intent.getStringExtra("_aweme_params_caller_open_sdk_common_version");
            if (stringExtra == null) {
                stringExtra = "";
            }
            iRouteMonitorApiLJJJJLL.LJIILL(strLJIIJ, "opensdk_version", stringExtra);
            iRouteMonitorApiLJJJJLL.LJIILL(strLJIIJ, "is_open_platform", ProfileManager.VERSION);
        }
    }

    public static void LJIIJJI(Context context, String str, String schema, String launchMethod) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchMethod, "launchMethod");
        if (str == null) {
            return;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse(schema).buildUpon().appendQueryParameter("needlaunchlog", "true").appendQueryParameter("launch_method", launchMethod).appendQueryParameter("launch_from", str);
        if (Intrinsics.areEqual(str, "awzk8dl9mrt19gmo") || Intrinsics.areEqual(str, "aw97po56x32ynbr3")) {
            builderAppendQueryParameter.appendQueryParameter("gd_label", "click_schema_lhft_49377309a");
        }
        C1139350fe6.LIZIZ(context).LIZLLL(builderAppendQueryParameter.build());
    }
}
