package com.oplus.pantanal.seedling.util;

import X.C0H58;
import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.oplus.channel.client.IClientUserContext;
import com.oplus.pantanal.seedling.constants.Constants;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class BaseTool {
    public static final a Companion = new a();
    public static ConcurrentHashMap<String, Long> keyCacheTimeMap = new ConcurrentHashMap<>();
    public boolean isInitializing;
    public volatile IClientUserContext userContext;

    /* renamed from: com_oplus_pantanal_seedling_util_BaseTool_-126639345_android_content_ContentResolver_acquireUnstableContentProviderClient, reason: not valid java name */
    public static ContentProviderClient m747xb807dbab(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        Object[] objArr = {uri};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(uri);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-126639345);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
    }

    /* renamed from: com_oplus_pantanal_seedling_util_BaseTool_-1394644371_android_content_ContentResolver_acquireUnstableContentProviderClient, reason: not valid java name */
    public static ContentProviderClient m748xba3754d4(ContentResolver contentResolver, String str) {
        if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
            return contentResolver.acquireUnstableContentProviderClient(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
            return contentResolver.acquireUnstableContentProviderClient(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)Landroid/content/ContentProviderClient;");
        extraInfo.setHashTokenValue(-1394644371);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
        return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(str);
    }

    @JvmStatic
    public static final boolean isSupport$seedling_support_liteRelease(Context context, String str, String str2) {
        Companion.getClass();
        return a.LIZIZ(context, str, str2);
    }

    @JvmStatic
    public static final boolean isUserUnlocked$seedling_support_liteRelease(Context context, Bundle bundle) {
        Companion.getClass();
        return a.LIZ(context, bundle);
    }

    public final String genServiceInstanceId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.nanoTime());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getId());
        return StringBuilderCache.release(sb);
    }

    public final IClientUserContext getUserContext$seedling_support_liteRelease() {
        return this.userContext;
    }

    public final void setUserContext$seedling_support_liteRelease(IClientUserContext iClientUserContext) {
        this.userContext = iClientUserContext;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean startInit(android.content.Context r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "providerAuthority"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r7.isInitializing
            java.lang.String r5 = "SEEDLING_SUPPORT_SDK(3000004)"
            r4 = 0
            if (r0 == 0) goto L19
            com.oplus.pantanal.seedling.util.Logger r1 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r0 = "SeedlingSupportSDK is initializing,please wait!"
            r1.e(r5, r0)
            return r4
        L19:
            r3 = 1
            r7.isInitializing = r3
            r6 = 0
            com.oplus.pantanal.seedling.util.Logger r1 = com.oplus.pantanal.seedling.util.Logger.INSTANCE     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = "startInit start authority="
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r9)     // Catch: java.lang.Throwable -> L4c
            r1.i(r5, r0)     // Catch: java.lang.Throwable -> L4c
            java.lang.String r0 = "content://"
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r9)     // Catch: java.lang.Throwable -> L4c
            android.net.Uri r2 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L4c
            android.content.ContentResolver r0 = r8.getContentResolver()     // Catch: java.lang.Throwable -> L4c
            android.content.ContentProviderClient r1 = m748xba3754d4(r0, r9)     // Catch: java.lang.Throwable -> L4c
            if (r1 == 0) goto L48
            r1.update(r2, r6, r6, r6)     // Catch: java.lang.Throwable -> L40
            goto L43
        L40:
            r0 = move-exception
            r6 = r1
            goto L4d
        L43:
            r1.close()     // Catch: java.lang.Throwable -> L4f
            kotlin.Unit r6 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4f
        L48:
            kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L4f
            goto L5a
        L4c:
            r0 = move-exception
        L4d:
            r3 = 0
            goto L51
        L4f:
            r0 = move-exception
            r6 = r1
        L51:
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
            kotlin.Result.m1866constructorimpl(r0)
            r1 = r6
            goto L5b
        L5a:
            r0 = r6
        L5b:
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L75
            if (r1 == 0) goto L66
            r1.close()
        L66:
            com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
            java.lang.String r1 = r0.getMessage()
            java.lang.String r0 = "startInit: error = "
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r0, r1)
            r2.i(r5, r0)
        L75:
            r7.isInitializing = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.BaseTool.startInit(android.content.Context, java.lang.String):boolean");
    }

    public final void setUserContext(IClientUserContext iClientUserContext) {
        this.userContext = iClientUserContext;
        CountDownLatch countDownLatch = com.oplus.channel.client.a.LIZ;
        com.oplus.channel.client.a.LJ = iClientUserContext;
        C0H58.LIZLLL(Intrinsics.stringPlus("setUserContext.userContext=", iClientUserContext));
    }

    public final boolean isSupportMultiInstance(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Companion.getClass();
        if (!a.LIZ(context, null)) {
            Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", "isSupportFluidCloud error, because isUserUnlocked is false");
            return false;
        }
        boolean zLIZIZ = a.LIZIZ(context, "isUmsSupportMultiInstance", "isUmsSupportMultiInstance");
        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isSupportFluidCloud, isSupportFluidCloud = ", Boolean.valueOf(zLIZIZ)));
        return zLIZIZ;
    }

    public static final class a {
        public static ContentProviderClient LIZJ(ContentResolver contentResolver, Uri uri) {
            if (HeliosOptimize.shouldSkip(240008, contentResolver)) {
                return contentResolver.acquireUnstableContentProviderClient(uri);
            }
            Object[] objArr = {uri};
            if (HeliosOptimize.shouldSkip(240008, contentResolver, objArr)) {
                return contentResolver.acquireUnstableContentProviderClient(uri);
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;)Landroid/content/ContentProviderClient;");
            extraInfo.setHashTokenValue(-1082734333);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(240008, "android/content/ContentResolver", "acquireUnstableContentProviderClient", contentResolver, objArr, "android.content.ContentProviderClient", extraInfo);
            return resultPreInvoke.isIntercept() ? (ContentProviderClient) resultPreInvoke.getReturnValue() : contentResolver.acquireUnstableContentProviderClient(uri);
        }

        @JvmStatic
        public static boolean LIZ(Context context, Bundle bundle) {
            UserManager userManager;
            Boolean boolValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            if (bundle != null) {
            }
            try {
                Long l = BaseTool.keyCacheTimeMap.get("isUserUnlocked");
                long jCurrentTimeMillis = System.currentTimeMillis();
                boolean zBooleanValue = true;
                if (l != null) {
                    l.longValue();
                    if (Math.abs(jCurrentTimeMillis - l.longValue()) < PageSessionHandleDelay.DEFAULT) {
                        Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isUserUnlocked true, lastCacheTime=", l));
                        return true;
                    }
                }
                Object systemService = context.getSystemService("user");
                if ((systemService instanceof UserManager) && (userManager = (UserManager) systemService) != null && (boolValueOf = Boolean.valueOf(userManager.isUserUnlocked())) != null) {
                    zBooleanValue = boolValueOf.booleanValue();
                    if (zBooleanValue) {
                    }
                    Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isUserUnlocked = ", Boolean.valueOf(zBooleanValue)));
                    return zBooleanValue;
                }
                Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", "isUserUnlocked = null, default = true");
                BaseTool.keyCacheTimeMap.put("isUserUnlocked", Long.valueOf(jCurrentTimeMillis));
                Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isUserUnlocked = ", Boolean.valueOf(zBooleanValue)));
                return zBooleanValue;
            } catch (Throwable th) {
                Object objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    String errorMsg = Intrinsics.stringPlus("isUserUnlocked error.msg=", thM1869exceptionOrNullimpl.getMessage());
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                    Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", errorMsg);
                    return false;
                }
                return false;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0083  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
        @kotlin.jvm.JvmStatic
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZIZ(android.content.Context r10, java.lang.String r11, java.lang.String r12) {
            /*
                java.lang.String r0 = "context"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                java.lang.String r0 = "method"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                java.lang.String r0 = "key"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r0 = com.oplus.pantanal.seedling.util.BaseTool.keyCacheTimeMap
                java.lang.Object r3 = r0.get(r12)
                java.lang.Long r3 = (java.lang.Long) r3
                long r8 = java.lang.System.currentTimeMillis()
                java.lang.String r4 = "SEEDLING_SUPPORT_SDK(3000004)"
                java.lang.String r5 = "isSupport, "
                if (r3 == 0) goto L51
                r3.longValue()
                long r6 = r3.longValue()
                long r0 = r8 - r6
                long r6 = java.lang.Math.abs(r0)
                r1 = 3000(0xbb8, double:1.482E-320)
                int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
                if (r0 >= 0) goto L51
                com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r5)
                r1.append(r11)
                java.lang.String r0 = " = true,lastCacheTime="
                r1.append(r0)
                r1.append(r3)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.i(r4, r0)
                r0 = 1
                return r0
            L51:
                r3 = 0
                r2 = 0
                android.content.ContentResolver r1 = r10.getContentResolver()     // Catch: java.lang.Throwable -> L74
                android.net.Uri r0 = com.oplus.pantanal.seedling.constants.Constants.LIZ     // Catch: java.lang.Throwable -> L74
                android.content.ContentProviderClient r1 = LIZJ(r1, r0)     // Catch: java.lang.Throwable -> L74
                if (r1 == 0) goto L6c
                android.os.Bundle r0 = r1.call(r11, r2, r2)     // Catch: java.lang.Throwable -> L72
                r1.close()     // Catch: java.lang.Throwable -> L72
                if (r0 == 0) goto L6c
                boolean r3 = r0.getBoolean(r12)     // Catch: java.lang.Throwable -> L72
            L6c:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L72
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L72
                goto L7d
            L72:
                r0 = move-exception
                goto L76
            L74:
                r0 = move-exception
                r1 = r2
            L76:
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r0)
                kotlin.Result.m1866constructorimpl(r0)
            L7d:
                java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
                if (r0 == 0) goto La0
                if (r1 == 0) goto L88
                r1.close()
            L88:
                com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r5)
                r1.append(r11)
                java.lang.String r0 = ", exception"
                r1.append(r0)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.e(r4, r0)
            La0:
                if (r3 == 0) goto Lab
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Long> r1 = com.oplus.pantanal.seedling.util.BaseTool.keyCacheTimeMap
                java.lang.Long r0 = java.lang.Long.valueOf(r8)
                r1.put(r12, r0)
            Lab:
                com.oplus.pantanal.seedling.util.Logger r2 = com.oplus.pantanal.seedling.util.Logger.INSTANCE
                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                r1.append(r5)
                r1.append(r11)
                java.lang.String r0 = " = "
                r1.append(r0)
                r1.append(r3)
                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                r2.i(r4, r0)
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.pantanal.seedling.util.BaseTool.a.LIZIZ(android.content.Context, java.lang.String, java.lang.String):boolean");
        }
    }

    public final Object isServicesEnabled(Context context, List<String> list, Continuation<? super Map<String, Boolean>> continuation) {
        Object objCreateFailure;
        Bundle bundleCall;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uri = Constants.LIZ;
        ContentProviderClient contentProviderClientM747xb807dbab = m747xb807dbab(contentResolver, Constants.LIZJ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Bundle bundle = new Bundle();
            bundle.putInt("queryType", 1004);
            bundle.putSerializable("serviceIds", new ArrayList(list));
            bundleCall = null;
            if (contentProviderClientM747xb807dbab != null) {
                bundleCall = contentProviderClientM747xb807dbab.call("queryFluidCloud", null, bundle);
            }
            if (contentProviderClientM747xb807dbab != null) {
                contentProviderClientM747xb807dbab.close();
            }
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            kotlin.Result.m1866constructorimpl(objCreateFailure);
        }
        if (bundleCall != null && bundleCall.containsKey("fluidCloudResult")) {
            String string = bundleCall.getString("fluidCloudResult");
            Logger.INSTANCE.i("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isServicesEnabled fluidCloudResult = ", string));
            JSONArray jSONArray = new JSONArray(string);
            int length = jSONArray.length();
            if (length > 0) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String serviceId = jSONObject.getString("serviceId");
                    int i3 = jSONObject.getInt("serviceSwitch");
                    Intrinsics.checkNotNullExpressionValue(serviceId, "serviceId");
                    boolean z = true;
                    if (i3 != 1) {
                        z = false;
                    }
                    linkedHashMap.put(serviceId, Boxing.boxBoolean(z));
                    if (i2 >= length) {
                        break;
                    }
                    i = i2;
                }
            }
            objCreateFailure = Unit.INSTANCE;
            kotlin.Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = kotlin.Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isServicesEnabled occur error:", thM1869exceptionOrNullimpl.getMessage()));
            }
            return linkedHashMap;
        }
        Logger.INSTANCE.e("SEEDLING_SUPPORT_SDK(3000004)", Intrinsics.stringPlus("isServicesEnabled error, resultBundle:", bundleCall));
        return linkedHashMap;
    }
}
