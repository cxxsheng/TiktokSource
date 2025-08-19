package com.ttnet.org.chromium.base;

import X.C445490HSe;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.BadParcelableException;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.TransactionTooLargeException;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.compat.ApiHelperForM;
import com.ttnet.org.chromium.base.compat.ApiHelperForS;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class IntentUtils {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static final Object COMPONENT_NAME_LOCK = new Object();
    public static ComponentName sFakeComponentName;
    public static boolean sForceTrustedIntentForTesting;

    /* renamed from: com_ttnet_org_chromium_base_IntentUtils_-1703244821_android_content_ComponentName_getPackageName, reason: not valid java name */
    public static String m1075x7e144316(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-1703244821);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public static PendingIntent getAuthenticationToken() {
        Intent intent = new Intent();
        Context applicationContext = ContextUtils.getApplicationContext();
        intent.setComponent(getFakeComponentName(applicationContext.getPackageName()));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(applicationContext, 0, intent, getPendingIntentMutabilityFlag(false));
    }

    public static void setForceIsTrustedIntentForTesting(boolean z) {
        sForceTrustedIntentForTesting = z;
    }

    public static int getParceledIntentSize(Intent intent) {
        Parcel parcelObtain = Parcel.obtain();
        intent.writeToParcel(parcelObtain, 0);
        return parcelObtain.dataSize();
    }

    public static boolean isIntentForNewTaskOrNewDocument(Intent intent) {
        if ((intent.getFlags() & 268959744) != 0) {
            return true;
        }
        return false;
    }

    public static void addTrustedIntentExtras(Intent intent) {
        if (!intentTargetsSelf(ContextUtils.getApplicationContext(), intent)) {
            return;
        }
        intent.putExtra("trusted_application_code_extra", getAuthenticationToken());
    }

    public static ComponentName getFakeComponentName(String str) {
        synchronized (COMPONENT_NAME_LOCK) {
            if (sFakeComponentName == null) {
                sFakeComponentName = new ComponentName(str, "FakeClass");
            }
        }
        return sFakeComponentName;
    }

    public static int getPendingIntentMutabilityFlag(boolean z) {
        if (!z) {
            return ApiHelperForM.getPendingIntentImmutableFlag();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return ApiHelperForS.getPendingIntentMutableFlag();
        }
        return 0;
    }

    public static boolean isInstantAppResolveInfo(ResolveInfo resolveInfo) {
        if (resolveInfo == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            return resolveInfo.isInstantAppAvailable;
        }
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        if (activityInfo == null) {
            return false;
        }
        return "com.google.android.gms.instantapps.routing.EphemeralInstallerActivity".equals(activityInfo.name);
    }

    public static boolean isTrustedIntentFromSelf(Intent intent) {
        if (intent == null) {
            return false;
        }
        if (sForceTrustedIntentForTesting) {
            return true;
        }
        Parcelable parcelableSafeGetParcelableExtra = safeGetParcelableExtra(intent, "trusted_application_code_extra");
        if (parcelableSafeGetParcelableExtra == null) {
            return false;
        }
        return getAuthenticationToken().equals(parcelableSafeGetParcelableExtra);
    }

    public static Intent sanitizeIntent(Intent intent) {
        if (intent == null) {
            return null;
        }
        try {
            intent.getBooleanExtra("TriggerUnparcel", false);
            return intent;
        } catch (BadParcelableException e) {
            return logInvalidIntent(intent, e);
        } catch (RuntimeException e2) {
            if (e2.getCause() instanceof ClassNotFoundException) {
                return logInvalidIntent(intent, e2);
            }
            throw e2;
        }
    }

    public static boolean isMainIntentFromLauncher(Intent intent) {
        if (intent != null && TextUtils.equals(intent.getAction(), "android.intent.action.MAIN") && intent.hasCategory("android.intent.category.LAUNCHER") && (intent.getFlags() & 1048576) == 0) {
            return true;
        }
        return false;
    }

    public static boolean safeStartActivity(Context context, Intent intent) {
        return safeStartActivity(context, intent, null);
    }

    public static <T extends Parcelable> ArrayList<T> getParcelableArrayListExtra(Intent intent, String str) {
        try {
            return intent.getParcelableArrayListExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getParcelableArrayListExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static Intent logInvalidIntent(Intent intent, Exception exc) {
        Log.e("IntentUtils", "Invalid incoming intent.", exc);
        return intent.replaceExtras((Bundle) null);
    }

    public static IBinder safeGetBinderExtra(Intent intent, String str) {
        if (!intent.hasExtra(str)) {
            return null;
        }
        return safeGetBinder(intent.getExtras(), str);
    }

    public static Bundle safeGetBundle(Bundle bundle, String str) {
        try {
            return bundle.getBundle(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBundle failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static Bundle safeGetBundleExtra(Intent intent, String str) {
        try {
            return GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBundleExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static byte[] safeGetByteArrayExtra(Intent intent, String str) {
        try {
            return intent.getByteArrayExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getByteArrayExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static float[] safeGetFloatArray(Bundle bundle, String str) {
        try {
            return bundle.getFloatArray(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFloatArray failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static int[] safeGetIntArray(Bundle bundle, String str) {
        try {
            return bundle.getIntArray(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIntArray failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static int[] safeGetIntArrayExtra(Intent intent, String str) {
        try {
            return intent.getIntArrayExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIntArrayExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static <T extends Parcelable> T safeGetParcelable(Bundle bundle, String str) {
        try {
            return (T) bundle.getParcelable(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getParcelable failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static Parcelable[] safeGetParcelableArrayExtra(Intent intent, String str) {
        try {
            return intent.getParcelableArrayExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getParcelableArrayExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static <T extends Parcelable> ArrayList<T> safeGetParcelableArrayList(Bundle bundle, String str) {
        try {
            return bundle.getParcelableArrayList(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getParcelableArrayList failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static <T extends Parcelable> T safeGetParcelableExtra(Intent intent, String str) {
        try {
            return (T) intent.getParcelableExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getParcelableExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static String safeGetString(Bundle bundle, String str) {
        try {
            return bundle.getString(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getString failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static ArrayList<String> safeGetStringArrayListExtra(Intent intent, String str) {
        try {
            return intent.getStringArrayListExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStringArrayListExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static String safeGetStringExtra(Intent intent, String str) {
        try {
            return intent.getStringExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStringExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static boolean safeHasExtra(Intent intent, String str) {
        try {
            return intent.hasExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
    }

    public static void safeRemoveExtra(Intent intent, String str) {
        try {
            intent.removeExtra(str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public static void logTransactionTooLargeOrRethrow(RuntimeException runtimeException, Intent intent) {
        if (runtimeException.getCause() instanceof TransactionTooLargeException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Could not resolve Activity for intent ");
            sb.append(intent.toString());
            Log.e("IntentUtils", StringBuilderCache.release(sb), runtimeException);
            return;
        }
        throw runtimeException;
    }

    public static IBinder safeGetBinder(Bundle bundle, String str) {
        if (bundle == null) {
            return null;
        }
        try {
            return C445490HSe.LIZ(bundle, str);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBinder failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return null;
        }
    }

    public static <T extends Serializable> T safeGetSerializableExtra(Intent intent, String str) {
        try {
            return (T) intent.getSerializableExtra(str);
        } catch (ClassCastException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalide class for Serializable: ");
            sb.append(str);
            Log.e("IntentUtils", StringBuilderCache.release(sb), e);
            return null;
        } catch (Throwable unused) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getSerializableExtra failed on intent ");
            sb2.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb2), new Object[0]);
            return null;
        }
    }

    public static boolean intentTargetsSelf(Context context, Intent intent) {
        boolean z;
        boolean z2;
        boolean z3 = !TextUtils.isEmpty(intent.getPackage());
        if (z3 && context.getPackageName().equals(intent.getPackage())) {
            z = true;
        } else {
            z = false;
        }
        if (intent.getComponent() != null) {
            z2 = true;
            if (context.getPackageName().equals(m1075x7e144316(intent.getComponent()))) {
                if (!z3) {
                    return true;
                }
                return z;
            }
        } else {
            z2 = false;
        }
        if (!z) {
            return false;
        }
        return !z2;
    }

    public static boolean safeStartActivity(Context context, Intent intent, Bundle bundle) {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent, bundle);
            return true;
        } catch (ActivityNotFoundException unused) {
            return false;
        }
    }

    public static boolean safeGetBoolean(Bundle bundle, String str, boolean z) {
        try {
            return bundle.getBoolean(str, z);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBoolean failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return z;
        }
    }

    public static boolean safeGetBooleanExtra(Intent intent, String str, boolean z) {
        try {
            return intent.getBooleanExtra(str, z);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBooleanExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return z;
        }
    }

    public static int safeGetInt(Bundle bundle, String str, int i) {
        try {
            return bundle.getInt(str, i);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getInt failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return i;
        }
    }

    public static int safeGetIntExtra(Intent intent, String str, int i) {
        try {
            return intent.getIntExtra(str, i);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getIntExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return i;
        }
    }

    public static long safeGetLongExtra(Intent intent, String str, long j) {
        try {
            return intent.getLongExtra(str, j);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getLongExtra failed on intent ");
            sb.append(intent);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
            return j;
        }
    }

    public static void safePutBinderExtra(Intent intent, String str, IBinder iBinder) {
        if (intent == null) {
            return;
        }
        Bundle bundle = new Bundle();
        try {
            C445490HSe.LIZIZ(bundle, str, iBinder);
        } catch (Throwable unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("putBinder failed on bundle ");
            sb.append(bundle);
            Log.e("IntentUtils", StringBuilderCache.release(sb), new Object[0]);
        }
        intent.putExtras(bundle);
    }
}
