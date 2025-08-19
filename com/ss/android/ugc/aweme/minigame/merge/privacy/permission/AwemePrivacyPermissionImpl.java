package com.ss.android.ugc.aweme.minigame.merge.privacy.permission;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.os.Process;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.OnGlobalPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.callback.TimonMediaCallback;
import com.bytedance.timon.permission.storage.constant.MediaPickType;
import com.bytedance.timon.permission.storage.constant.ResultCode;
import com.ss.android.ugc.aweme.minigame.merge.privacy.permission.AwemePrivacyPermissionImpl;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class AwemePrivacyPermissionImpl implements IPrivacyPermission {
    public static final AwemePrivacyPermissionImpl LIZ = new AwemePrivacyPermissionImpl();
    public static final Set<String> LIZIZ = new HashSet(1);
    public static final Set<String> LIZJ;
    public static final CopyOnWriteArrayList<SoftReference<OnGlobalPermitListener>> LIZLLL;

    public static int LIZIZ(int i, Context context, int i2, String str) {
        if (HeliosOptimize.shouldSkip(102607, context)) {
            return context.checkPermission(str, i, i2);
        }
        Object[] objArr = {str, Integer.valueOf(i), Integer.valueOf(i2)};
        if (HeliosOptimize.shouldSkip(102607, context, objArr)) {
            return context.checkPermission(str, i, i2);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;II)I");
        extraInfo.proxyCallerToken = "auto_cert_".concat(String.valueOf(-1726723200));
        extraInfo.setHashTokenValue(-1726723200);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102607, "android/content/Context", "checkPermission", context, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : context.checkPermission(str, i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        Object obj;
        Iterator it = ArrayIteratorKt.iterator(Manifest.permission.class.getFields());
        while (it.hasNext()) {
            try {
                obj = ((Field) it.next()).get("");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mi.me.pri.per.awe86", "<clinit>", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                obj = null;
            }
            LIZIZ.add(obj);
        }
        LIZLLL = new CopyOnWriteArrayList<>();
        HashSet hashSet = new HashSet();
        Iterator it2 = ArrayIteratorKt.iterator(Manifest.permission.class.getFields());
        while (it2.hasNext()) {
            try {
                Object obj2 = ((Field) it2.next()).get("");
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                hashSet.add(obj2);
            } catch (IllegalAccessException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mi.me.pri.per.awe86", "<clinit>", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            }
        }
        LIZJ = hashSet;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public final synchronized void addPermissionResultListener(OnGlobalPermitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZLLL.add(new SoftReference<>(listener));
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public final synchronized void removePermissionResultListener(OnGlobalPermitListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<SoftReference<OnGlobalPermitListener>> it = LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            SoftReference<OnGlobalPermitListener> next = it.next();
            if (next.get() == null || Intrinsics.areEqual(next.get(), listener)) {
                LIZLLL.remove(next);
            }
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public final boolean hasPermissions(Context context, String[] permissions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        for (String str : permissions) {
            if (!hasPermission(context, str)) {
                return false;
            }
        }
        return true;
    }

    public static void LIZ(String str, PermitResult.Type type) {
        CopyOnWriteArrayList<SoftReference<OnGlobalPermitListener>> copyOnWriteArrayList = LIZLLL;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<SoftReference<OnGlobalPermitListener>> it = copyOnWriteArrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                SoftReference<OnGlobalPermitListener> next = it.next();
                OnGlobalPermitListener onGlobalPermitListener = next.get();
                if (onGlobalPermitListener == null) {
                    LIZLLL.remove(next);
                } else {
                    onGlobalPermitListener.onPermissionResult(str, type);
                }
            }
        }
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public final boolean hasPermission(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (((HashSet) LIZJ).contains(permission) && (!DevicesUtil.isMiui() || context.getPackageManager().checkPermission(permission, context.getPackageName()) == 0)) {
            try {
                if (LIZIZ(Process.myPid(), context, Process.myUid(), permission) == 0) {
                    return true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.pri.per.awe86", "iscthape", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public final void requestPermissions(Activity activity, String str, String[] permissions, AbsPermitListener absPermitListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(activity, str, new LinkedHashSet(CollectionsKt__CollectionsKt.listOf(Arrays.copyOf(permissions, permissions.length))), absPermitListener);
    }

    @Override // com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission
    public final void requestPermissions(Activity activity, String str, Set<String> permissions, final AbsPermitListener absPermitListener) {
        char c;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (permissions.isEmpty()) {
            if (absPermitListener != null) {
                absPermitListener.onGranted();
                return;
            }
            return;
        }
        if (absPermitListener != null) {
            absPermitListener.registerPermissions(permissions);
        }
        final ArrayList arrayList = new ArrayList(permissions.size());
        Iterator<String> it = permissions.iterator();
        while (true) {
            c = 0;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            if (!((HashSet) LIZIZ).contains(next)) {
                PermitResult.Type type = PermitResult.Type.NOT_FOUND;
                LIZ(next, type);
                if (absPermitListener != null) {
                    absPermitListener.onResult(next, type, false);
                }
            } else if (!hasPermission(activity, next)) {
                arrayList.add(next);
            } else {
                PermitResult.Type type2 = PermitResult.Type.GRANTED;
                LIZ(next, type2);
                if (absPermitListener != null) {
                    absPermitListener.onResult(next, type2, false);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        String str4 = "";
        if (arrayList.contains("android.permission.WRITE_EXTERNAL_STORAGE")) {
            arrayList.remove("android.permission.WRITE_EXTERNAL_STORAGE");
            if (str == null) {
                str3 = "";
            } else {
                str3 = str;
            }
            TimonMedia.withWritePermission(activity, new TimonMedia.ExtraInfo(str3, true, false, null, false), new TimonMediaCallback<Unit>() { // from class: X.0wdh
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Unit unit, String str5) {
                    boolean z;
                    PermitResult.Type type3;
                    if (i != ResultCode.RESULT_OK.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        AbsPermitListener absPermitListener2 = absPermitListener;
                        if (absPermitListener2 != null) {
                            absPermitListener2.onResult("android.permission.WRITE_EXTERNAL_STORAGE", PermitResult.Type.DENIED, false);
                        }
                    } else {
                        AbsPermitListener absPermitListener3 = absPermitListener;
                        if (absPermitListener3 != null) {
                            absPermitListener3.onResult("android.permission.WRITE_EXTERNAL_STORAGE", PermitResult.Type.GRANTED, false);
                        }
                    }
                    AwemePrivacyPermissionImpl awemePrivacyPermissionImpl = AwemePrivacyPermissionImpl.LIZ;
                    if (z) {
                        type3 = PermitResult.Type.DENIED;
                    } else {
                        type3 = PermitResult.Type.GRANTED;
                    }
                    AwemePrivacyPermissionImpl.LIZ("android.permission.WRITE_EXTERNAL_STORAGE", type3);
                }
            }, AFLambdaS333S0000000_35.get$arr$(177));
        }
        if (arrayList.contains("android.permission.READ_EXTERNAL_STORAGE")) {
            arrayList.remove("android.permission.READ_EXTERNAL_STORAGE");
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            c = 0;
            TimonMedia.withReadPermission(activity, new TimonMedia.ExtraInfo(str2, true, false, null, false), MediaPickType.TYPE_ALL, new TimonMediaCallback<Unit>() { // from class: X.0wdi
                @Override // com.bytedance.timon.permission.storage.callback.TimonMediaCallback
                public final void LIZ(int i, Unit unit, String str5) {
                    boolean z;
                    PermitResult.Type type3;
                    if (i != ResultCode.RESULT_OK.getValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        AbsPermitListener absPermitListener2 = absPermitListener;
                        if (absPermitListener2 != null) {
                            absPermitListener2.onResult("android.permission.READ_EXTERNAL_STORAGE", PermitResult.Type.DENIED, false);
                        }
                    } else {
                        AbsPermitListener absPermitListener3 = absPermitListener;
                        if (absPermitListener3 != null) {
                            absPermitListener3.onResult("android.permission.READ_EXTERNAL_STORAGE", PermitResult.Type.GRANTED, false);
                        }
                    }
                    AwemePrivacyPermissionImpl awemePrivacyPermissionImpl = AwemePrivacyPermissionImpl.LIZ;
                    if (z) {
                        type3 = PermitResult.Type.DENIED;
                    } else {
                        type3 = PermitResult.Type.GRANTED;
                    }
                    AwemePrivacyPermissionImpl.LIZ("android.permission.READ_EXTERNAL_STORAGE", type3);
                }
            }, AFLambdaS333S0000000_35.get$arr$(178));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        final ArrayList arrayList2 = new ArrayList(arrayList.size());
        final ArrayList arrayList3 = new ArrayList();
        TokenCert.Companion companion = TokenCert.Companion;
        if (str != null) {
            str4 = str;
        }
        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, companion.with(str4));
        List<String>[] listArr = new List[1];
        listArr[c] = arrayList;
        ezPermissionRequestBuilderWith.permissions(listArr);
        ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0Jdl
            @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
            public final void onPermanentDenied(List<String> deniedList, Continuation<? super Boolean> continuation) {
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(continuation, "continuation");
                arrayList3.addAll(deniedList);
                Boolean bool = Boolean.FALSE;
                kotlin.Result.m1866constructorimpl(bool);
                continuation.resumeWith(bool);
            }
        });
        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0wdg
            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> list, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(list, "<unused var>");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    if (deniedList.contains(arrayList.get(i))) {
                        arrayList2.add(-1);
                        AbsPermitListener absPermitListener2 = absPermitListener;
                        if (absPermitListener2 != null) {
                            absPermitListener2.onResult(arrayList.get(i), PermitResult.Type.DENIED, arrayList3.contains(arrayList.get(i)));
                        }
                        AwemePrivacyPermissionImpl awemePrivacyPermissionImpl = AwemePrivacyPermissionImpl.LIZ;
                        AwemePrivacyPermissionImpl.LIZ(arrayList.get(i), PermitResult.Type.DENIED);
                    } else {
                        arrayList2.add(0);
                        AbsPermitListener absPermitListener3 = absPermitListener;
                        if (absPermitListener3 != null) {
                            absPermitListener3.onResult(arrayList.get(i), PermitResult.Type.GRANTED, arrayList3.contains(arrayList.get(i)));
                        }
                        AwemePrivacyPermissionImpl awemePrivacyPermissionImpl2 = AwemePrivacyPermissionImpl.LIZ;
                        AwemePrivacyPermissionImpl.LIZ(arrayList.get(i), PermitResult.Type.GRANTED);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    AwemePrivacyPermissionImpl awemePrivacyPermissionImpl3 = AwemePrivacyPermissionImpl.LIZ;
                    String[] strArr = (String[]) arrayList.toArray(new String[0]);
                    int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList2);
                    String[] strArr2 = (String[]) arrayList3.toArray(new String[0]);
                    CopyOnWriteArrayList<SoftReference<OnGlobalPermitListener>> copyOnWriteArrayList = AwemePrivacyPermissionImpl.LIZLLL;
                    if (!copyOnWriteArrayList.isEmpty()) {
                        Iterator<SoftReference<OnGlobalPermitListener>> it2 = copyOnWriteArrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            SoftReference<OnGlobalPermitListener> next2 = it2.next();
                            OnGlobalPermitListener onGlobalPermitListener = next2.get();
                            if (onGlobalPermitListener == null) {
                                AwemePrivacyPermissionImpl.LIZLLL.remove(next2);
                            } else {
                                onGlobalPermitListener.onPermissionNeverAsk(strArr, intArray, strArr2);
                            }
                        }
                    }
                }
            }
        });
    }
}
