package com.ss.android.ugc.aweme.shortvideo.permission;

import X.C0WZI;
import X.C1339120kqJ;
import X.C1G59;
import X.C2268221DjV;
import X.C530450KkS;
import X.InterfaceC501700JfB;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.property.CreativeFixAlbumPartialPermission;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import com.ss.android.ugc.aweme.utils.StartRecordProcessCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS192S1100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes9.dex */
public final class CreativePermissionManager {
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("camera", "1018846210"), TuplesKt.to("mic", "35959554"), TuplesKt.to("storage", "1018845954"));

    @JvmStatic
    public static final boolean LJJIIJ() {
        C2268221DjV.LIZ().LIZIZ().LIZIZ();
        return true;
    }

    @JvmStatic
    public static final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ContextCompat.checkSelfPermission(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
            return true;
        }
        return false;
    }

    public static boolean LJIIZILJ(List list) {
        if (!((Boolean) CreativeFixAlbumPartialPermission.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return ((ArrayList) list).isEmpty();
    }

    @JvmStatic
    public static final boolean LJIJ(Context context) {
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            if ((!LJIIJ(2, context) || !LJIIL(2, context)) && LJIILL(2, context)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIILLIIL(Set<String> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return !CollectionsKt___CollectionsKt.intersect(permissions, SetsKt__SetsKt.setOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})).isEmpty();
    }

    @JvmStatic
    public static final boolean LJIL(Set<String> permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        return CollectionsKt___CollectionsKt.subtract(permissions, SetsKt__SetsKt.setOf((Object[]) new String[]{"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VIDEO", "android.permission.READ_MEDIA_AUDIO", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"})).isEmpty();
    }

    @JvmStatic
    public static final boolean LIZLLL(int i, Context context) {
        if (context == null) {
            return false;
        }
        return LJIILJJIL(context, "android.permission.RECORD_AUDIO");
    }

    @JvmStatic
    public static final boolean LJ(int i, Context context) {
        if (context == null) {
            return false;
        }
        return LJIILJJIL(context, "android.permission.CAMERA");
    }

    @JvmStatic
    public static final boolean LJIIJ(int i, Context context) {
        if (context == null) {
            return false;
        }
        return LJIILJJIL(context, "android.permission.READ_MEDIA_IMAGES");
    }

    @JvmStatic
    public static final boolean LJIIL(int i, Context context) {
        if (context == null) {
            return false;
        }
        return LJIILJJIL(context, "android.permission.READ_MEDIA_VIDEO");
    }

    @JvmStatic
    public static final boolean LJIILIIL(int i, Context context) {
        if (LJ(i, context) && LIZLLL(i, context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(int i, Context context) {
        if (LJ(i, context) && LIZLLL(i, context) && LJIIIIZZ(i, context)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(int i, Context context) {
        List listLJI = LJI(context, i, true);
        if (Build.VERSION.SDK_INT >= 34) {
            if (!((ArrayList) listLJI).contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                return true;
            }
            return false;
        }
        return ((ArrayList) listLJI).isEmpty();
    }

    @JvmStatic
    public static final boolean LJIIJJI(int i, Context context) {
        List listLJII = LJII(context, i);
        if (Build.VERSION.SDK_INT >= 34) {
            if (!((ArrayList) listLJII).contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
                return true;
            }
            return false;
        }
        return ((ArrayList) listLJII).isEmpty();
    }

    @JvmStatic
    public static final boolean LJIILL(int i, Context context) {
        if (context == null || Build.VERSION.SDK_INT < 34) {
            return false;
        }
        return LJIILJJIL(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
    }

    @JvmStatic
    public static final boolean LJJIII(Activity activity, String permission) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permission, "permission");
        return C2268221DjV.LIZ().LIZIZ().LIZ(activity, permission);
    }

    @JvmStatic
    public static final boolean LJFF(int i, Context context) {
        if (context == null) {
            return false;
        }
        boolean zLJIILJJIL = LJIILJJIL(context, "android.permission.WRITE_EXTERNAL_STORAGE");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkExternalStoragePermission() returned: ");
        sb.append(zLJIILJJIL);
        C1G59.LJIILJJIL(c530450KkS, "CreativePermission", StringBuilderCache.release(sb));
        return zLJIILJJIL;
    }

    @JvmStatic
    public static final boolean LJIJI(Context context, String[] permissionsType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionsType, "permissionsType");
        for (String str : permissionsType) {
            if (!LJIILJJIL(context, str) && !LJJIII((Activity) context, str)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LJJ(Context context, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (StringExtKt.isNotNullOrEmpty(str) && (str2 = LIZ.get(str)) != null && !Intrinsics.areEqual(str2, "")) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce(str2, null, null);
        }
        C2268221DjV.LIZ().LIZIZ().LJ(context);
    }

    @JvmStatic
    public static final List LJII(Context context, int i) {
        ArrayList arrayList = new ArrayList();
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (!LJIIJ(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (!LJIIL(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (Build.VERSION.SDK_INT >= 34 && !LJIIZILJ(arrayList) && !LJIILL(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
        } else if (!LJIIIZ(i, context)) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
            return arrayList;
        }
        return arrayList;
    }

    @JvmStatic
    public static final boolean LJIIIZ(int i, Context context) {
        boolean z;
        boolean z2;
        if (context == null) {
            return false;
        }
        boolean z3 = true;
        if (Build.VERSION.SDK_INT == 33) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String str = Build.MANUFACTURER;
            if (StringsKt__StringsJVMKt.equals(str, "honor", true) || StringsKt__StringsJVMKt.equals(str, "oppo", true) || StringsKt__StringsJVMKt.equals(str, "vivo", true)) {
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO") == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
                    z3 = false;
                }
                if (!z2 && z3) {
                    C1G59.LJIILJJIL(C530450KkS.LIZIZ, "CreativePermission", "checkReadExternalStoragePermission() patched returned: false");
                    return false;
                }
            }
        }
        boolean zLJIILJJIL = LJIILJJIL(context, "android.permission.READ_EXTERNAL_STORAGE");
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkReadExternalStoragePermission() returned: ");
        sb.append(zLJIILJJIL);
        C1G59.LJIILJJIL(c530450KkS, "CreativePermission", StringBuilderCache.release(sb));
        return zLJIILJJIL;
    }

    public static boolean LJIILJJIL(Context context, String key) {
        if (context == null) {
            return false;
        }
        boolean zBooleanValue = true;
        if (Intrinsics.areEqual(StartRecordProcessCache.LIZJ, "scene_edit_first_frame")) {
            zBooleanValue = ((Boolean) StartRecordProcessCache.LIZIZ(key, new ALambdaS192S1100000_16(context, key, 2), true)).booleanValue();
        } else {
            ALambdaS192S1100000_16 aLambdaS192S1100000_16 = new ALambdaS192S1100000_16(context, key, 3);
            Intrinsics.checkNotNullParameter(key, "key");
            if (StartRecordProcessCache.LIZ != 0 && System.currentTimeMillis() - StartRecordProcessCache.LIZ < PageSessionHandleDelay.DEFAULT) {
                Object obj = StartRecordProcessCache.LIZ().get(key);
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(obj, bool) && (zBooleanValue = ((Boolean) aLambdaS192S1100000_16.invoke()).booleanValue())) {
                    StartRecordProcessCache.LIZ().put(key, bool);
                }
            } else {
                Boolean bool2 = (Boolean) aLambdaS192S1100000_16.invoke();
                bool2.booleanValue();
                zBooleanValue = bool2.booleanValue();
            }
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<opti> enablePermissionCache:checkSelfPermission permission=");
        sb.append(key);
        sb.append(", isGranted=");
        sb.append(zBooleanValue);
        C1G59.LJIILJJIL(c1339120kqJ, "ToolRecordPreLoadConfig", StringBuilderCache.release(sb));
        return zBooleanValue;
    }

    @JvmStatic
    public static final List LJI(Context context, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            if (!LJIIJ(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (z && !LJIIL(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (Build.VERSION.SDK_INT >= 34 && !LJIIZILJ(arrayList) && !LJIILL(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
        } else if (!LJIILJJIL(context, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
            return arrayList;
        }
        return arrayList;
    }

    @JvmStatic
    public static final List LJIJJ(Context context, boolean z, boolean z2) {
        boolean zNeedAdaptToTarget33 = TargetSdkAdaptKt.needAdaptToTarget33();
        if (!zNeedAdaptToTarget33 && LJFF(3, context)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (zNeedAdaptToTarget33) {
            if (z && !LJIIJ(3, context)) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (z2 && !LJIIL(3, context)) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (Build.VERSION.SDK_INT >= 34 && !LJIIZILJ(arrayList) && !LJIILL(3, context)) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
        } else if (!LJIIIZ(3, context)) {
            arrayList.add("android.permission.WRITE_EXTERNAL_STORAGE");
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notGrantedAlbumPermission:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(216), 31, null));
        C1G59.LJIILJJIL(c530450KkS, "CreativePermission", StringBuilderCache.release(sb));
        return arrayList;
    }

    @JvmStatic
    public static final void LJJIFFI(final FragmentActivity activity, String[] permissions, final int i, final InterfaceC501700JfB requestListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        LJJI(activity, permissions, i, new PermissionResultListener(activity, i) { // from class: X.0JfA
            public final /* synthetic */ FragmentActivity b;

            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (grantedList.isEmpty() && deniedList.isEmpty()) {
                    this.a.LIZ(new ArrayList(), new ArrayList(), new ArrayList(), false);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                for (String str : deniedList) {
                    if (!CreativePermissionManager.LJJIII(this.b, str)) {
                        arrayList.add(str);
                    } else {
                        arrayList2.add(str);
                    }
                }
                if (z) {
                    this.a.LIZ(grantedList, new ArrayList(), new ArrayList(), true);
                } else if (arrayList.isEmpty()) {
                    this.a.LIZ(grantedList, arrayList2, new ArrayList(), false);
                } else {
                    this.a.LIZ(grantedList, arrayList2, arrayList, false);
                }
            }
        });
    }

    @JvmStatic
    public static final void LIZIZ(Context context, int i, Function0<Unit> onGranted, Function1<? super List<String>, Unit> needRequest) {
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        Intrinsics.checkNotNullParameter(needRequest, "needRequest");
        List<String> listLJIJJLI = LJIJJLI(context, i, true, true);
        if (Build.VERSION.SDK_INT >= 34 && !listLJIJJLI.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            onGranted.invoke();
        } else if (listLJIJJLI.isEmpty()) {
            onGranted.invoke();
        } else {
            needRequest.invoke(listLJIJJLI);
        }
    }

    @JvmStatic
    public static final List<String> LJIJJLI(Context context, int i, boolean z, boolean z2) {
        boolean zNeedAdaptToTarget33 = TargetSdkAdaptKt.needAdaptToTarget33();
        if (!zNeedAdaptToTarget33 && LJFF(i, context)) {
            if (!LJIIIZ(i, context)) {
                return CollectionsKt__CollectionsJVMKt.listOf("android.permission.READ_EXTERNAL_STORAGE");
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        if (zNeedAdaptToTarget33) {
            if (z && !LJIIJ(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_IMAGES");
            }
            if (z2 && !LJIIL(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_VIDEO");
            }
            if (Build.VERSION.SDK_INT >= 34 && !LJIIZILJ(arrayList) && !LJIILL(i, context)) {
                arrayList.add("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
            }
        } else if (!LJIIIZ(i, context)) {
            arrayList.add("android.permission.READ_EXTERNAL_STORAGE");
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notGrantedAlbumReadPermission:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(217), 31, null));
        C1G59.LJIILJJIL(c530450KkS, "CreativePermission", StringBuilderCache.release(sb));
        return arrayList;
    }

    @JvmStatic
    public static final void LJJI(FragmentActivity activity, String[] permissions, int i, final PermissionResultListener requestListener) {
        PermissionResultListener permissionResultListener;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(requestListener, "requestListener");
        if (permissions.length == 0) {
            return;
        }
        for (String str : permissions) {
            CreativeSecurityMonitorUtils.LIZJ(i, "request_permission", str);
        }
        ArrayList arrayList = new ArrayList();
        boolean zNeedAdaptToTarget33 = TargetSdkAdaptKt.needAdaptToTarget33();
        boolean z = false;
        for (String str2 : permissions) {
            if (!Intrinsics.areEqual(str2, "android.permission.WRITE_EXTERNAL_STORAGE") && !Intrinsics.areEqual(str2, "android.permission.READ_EXTERNAL_STORAGE")) {
                arrayList.add(str2);
            } else {
                if (!zNeedAdaptToTarget33) {
                    arrayList.add(str2);
                }
                z = true;
            }
        }
        if (z && zNeedAdaptToTarget33) {
            permissionResultListener = new PermissionResultListener() { // from class: X.08J1
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z2, List<String> grantedList, List<String> deniedList) {
                    Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                    Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                    PermissionResultListener permissionResultListener2 = requestListener;
                    List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("android.permission.WRITE_EXTERNAL_STORAGE");
                    listMutableListOf.addAll(grantedList);
                    permissionResultListener2.onResult(z2, listMutableListOf, deniedList);
                }
            };
        } else {
            permissionResultListener = requestListener;
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestPermissions:");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS371S0000000_16.get$arr$(218), 31, null));
        C1G59.LJIILJJIL(c530450KkS, "CreativePermission", StringBuilderCache.release(sb));
        C2268221DjV.LIZ().LIZIZ().LIZJ(activity, permissionResultListener, (String[]) arrayList.toArray(new String[0]), C0WZI.LIZ(C0WZI.LIZ.get(Integer.valueOf(i))));
    }

    @JvmStatic
    public static final void LJJII(FragmentActivity activity, String[] permissions, int i, final Function1<? super List<String>, Unit> onGranted, final Function1<? super List<String>, Unit> onDenied, final Function1<? super List<String>, Unit> onForbidden) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        Intrinsics.checkNotNullParameter(onDenied, "onDenied");
        Intrinsics.checkNotNullParameter(onForbidden, "onForbidden");
        LJJIFFI(activity, permissions, i, new InterfaceC501700JfB() { // from class: X.0JfC
            @Override // X.InterfaceC501700JfB
            public final void LIZ(List grantedList, List deniedList, List forbiddenList, boolean z) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                Intrinsics.checkNotNullParameter(forbiddenList, "forbiddenList");
                if (z) {
                    onGranted.invoke(grantedList);
                } else if (((ArrayList) forbiddenList).isEmpty()) {
                    onDenied.invoke(deniedList);
                } else {
                    onForbidden.invoke(forbiddenList);
                }
            }
        });
    }
}
