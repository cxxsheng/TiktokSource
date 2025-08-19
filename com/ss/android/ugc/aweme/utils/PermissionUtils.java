package com.ss.android.ugc.aweme.utils;

import X.C1DRD;
import X.C2260271DSc;
import X.C683240QkJ;
import X.DialogInterfaceOnDismissListenerC683610Qku;
import X.InterfaceC428000Gjb;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.permission.CreativePermissionManager;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.utils.PermissionUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PermissionUtils {
    public static InterfaceC428000Gjb LIZ;

    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @JvmStatic
    public static final C683240QkJ LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        boolean z = true;
        ?? LJ = CreativePermissionManager.LJ(1, context);
        renamedArrayMap.put("android.permission.CAMERA", Boolean.valueOf((boolean) LJ));
        boolean zLIZLLL = CreativePermissionManager.LIZLLL(1, context);
        int i = LJ;
        if (zLIZLLL) {
            i = LJ + 1;
        }
        renamedArrayMap.put("android.permission.RECORD_AUDIO", Boolean.valueOf(zLIZLLL));
        if (i != 2) {
            z = false;
        }
        return new C683240QkJ(renamedArrayMap, z);
    }

    @JvmStatic
    public static final C683240QkJ LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
        boolean zLJ = CreativePermissionManager.LJ(39, context);
        renamedArrayMap.put("android.permission.CAMERA", Boolean.valueOf(zLJ));
        boolean z = true;
        if (!zLJ) {
            z = false;
        }
        return new C683240QkJ(renamedArrayMap, z);
    }

    @JvmStatic
    public static final String LIZJ(String permissionString) {
        Intrinsics.checkNotNullParameter(permissionString, "permissionString");
        if (Intrinsics.areEqual(permissionString, "android.permission.RECORD_AUDIO")) {
            return "mic";
        }
        if (Intrinsics.areEqual(permissionString, "android.permission.CAMERA")) {
            return "camera";
        }
        if (CreativePermissionManager.LJIILLIIL(SetsKt__SetsJVMKt.setOf(permissionString))) {
            return "storage";
        }
        return "";
    }

    public static void LJ(Context context, String message, DialogInterface.OnCancelListener onCancel, DialogInterface.OnClickListener onNegative, DialogInterface.OnClickListener onPositive) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onCancel, "onCancel");
        Intrinsics.checkNotNullParameter(onNegative, "onNegative");
        Intrinsics.checkNotNullParameter(onPositive, "onPositive");
        if (LIZ == null) {
            C1DRD c1drd = new C1DRD();
            DialogInterfaceOnDismissListenerC683610Qku dialogInterfaceOnDismissListenerC683610Qku = new DialogInterface.OnDismissListener() { // from class: X.0Qku
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    PermissionUtils.LIZ = null;
                }
            };
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LJIJJ = dialogInterfaceOnDismissListenerC683610Qku;
            c2260271DSc.LIZ = message;
            c2260271DSc.LJIJJLI = onCancel;
            c1drd.LIZ(context.getString(R.string.__res_0x7f11745a), onNegative);
            c1drd.LIZIZ(context.getString(R.string.__res_0x7f11745c), onPositive);
            InterfaceC428000Gjb interfaceC428000GjbLIZ = CreativeStyleDialogFactory.LIZ(context, 1509, c1drd);
            interfaceC428000GjbLIZ.show();
            LIZ = interfaceC428000GjbLIZ;
        }
    }

    @JvmStatic
    public static final void LIZLLL(final FragmentActivity activity, String[] permissionsType, final int i, final Function0<Unit> onGranted, final Function1<? super Bundle, Unit> onDenied, final Function2<? super Bundle, ? super List<String>, Unit> onForbidden) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissionsType, "permissionsType");
        Intrinsics.checkNotNullParameter(onGranted, "onGranted");
        Intrinsics.checkNotNullParameter(onDenied, "onDenied");
        Intrinsics.checkNotNullParameter(onForbidden, "onForbidden");
        CreativePermissionManager.LJJI(activity, permissionsType, i, new PermissionResultListener(onDenied, activity, i, onGranted, onForbidden) { // from class: com.ss.android.ugc.aweme.utils.PermissionUtils$requestPermissions$1
            public final /* synthetic */ Function1<Bundle, Unit> a;
            public final /* synthetic */ FragmentActivity b;
            public final /* synthetic */ Function0<Unit> c;
            public final /* synthetic */ Function2<Bundle, List<String>, Unit> d;

            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
            public final void onResult(boolean z, List<String> grantedList, List<String> deniedList) {
                Intrinsics.checkNotNullParameter(grantedList, "grantedList");
                Intrinsics.checkNotNullParameter(deniedList, "deniedList");
                if (grantedList.isEmpty() && deniedList.isEmpty()) {
                    this.a.invoke(null);
                    return;
                }
                Bundle bundle = new Bundle();
                ArrayList arrayList = new ArrayList();
                for (String str : grantedList) {
                    bundle.putInt(str, 0);
                    CreativeMonitorExperiment.LJII("permission_toast_result", new ALambdaS67S1000000_16(str, 41));
                }
                for (String str2 : deniedList) {
                    bundle.putInt(str2, -1);
                    if (!CreativePermissionManager.LJJIII(this.b, str2)) {
                        arrayList.add(str2);
                    }
                    CreativeMonitorExperiment.LJII("permission_toast_result", new ALambdaS67S1000000_16(str2, 42));
                }
                if (z) {
                    this.c.invoke();
                } else if (arrayList.isEmpty()) {
                    this.a.invoke(bundle);
                } else {
                    this.d.invoke(bundle, arrayList);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.c = onGranted;
                this.d = onForbidden;
            }
        });
    }
}
