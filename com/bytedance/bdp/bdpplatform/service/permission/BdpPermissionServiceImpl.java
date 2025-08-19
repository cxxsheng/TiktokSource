package com.bytedance.bdp.bdpplatform.service.permission;

import X.C1792610wdk;
import X.C441880HEh;
import X.InterfaceC1792600wdj;
import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpplatform.service.permission.BdpPermissionServiceImpl;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import com.bytedance.bdp.serviceapi.hostimpl.bpea.BdpBpeaPermissionService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes30.dex */
public final class BdpPermissionServiceImpl implements BdpPermissionService {
    public final String a = "BdpPermissionServiceImpl";
    public final Set<String> b = new HashSet(1);
    public final Set<String> c = new HashSet(1);
    public final CopyOnWriteArrayList<SoftReference<PermissionRequestAction>> d = new CopyOnWriteArrayList<>();
    public final CopyOnWriteArrayList<SoftReference<OnPermissionResultListener>> e = new CopyOnWriteArrayList<>();
    public final BdpBpeaPermissionService f = (BdpBpeaPermissionService) BdpManager.getInst().getService(BdpBpeaPermissionService.class);

    public BdpPermissionServiceImpl() {
        String str;
        synchronized (this) {
            Field[] fields = Manifest.permission.class.getFields();
            Intrinsics.checkNotNullExpressionValue(fields, "fields");
            for (Field field : fields) {
                try {
                    Object obj = field.get("");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    str = (String) obj;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.per.bdp20", "iniper4ma", "java/lang/Exception", ProfileManager.VERSION);
                    str = null;
                }
                this.c.add(str);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void cleanAllPendingList() {
        if (!this.d.isEmpty()) {
            this.d.clear();
        }
        if (!this.b.isEmpty()) {
            ((HashSet) this.b).clear();
        }
        CopyOnWriteArrayList<InterfaceC1792600wdj> copyOnWriteArrayList = C1792610wdk.LIZ;
        CopyOnWriteArrayList<InterfaceC1792600wdj> copyOnWriteArrayList2 = C1792610wdk.LIZ;
        if (!copyOnWriteArrayList2.isEmpty()) {
            Iterator<InterfaceC1792600wdj> it = copyOnWriteArrayList2.iterator();
            while (it.hasNext()) {
                it.next().removePermissionProxy();
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void addPermissionResultListener(OnPermissionResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e.add(new SoftReference<>(listener));
    }

    public final synchronized void LJ(PermissionRequestAction permissionRequestAction) {
        Iterator<SoftReference<PermissionRequestAction>> it = this.d.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "mPendingActions.iterator()");
        while (it.hasNext()) {
            SoftReference<PermissionRequestAction> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            SoftReference<PermissionRequestAction> softReference = next;
            if (softReference.get() == permissionRequestAction || softReference.get() == null) {
                this.d.remove(softReference);
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void removePermissionResultListener(OnPermissionResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<SoftReference<OnPermissionResultListener>> it = this.e.iterator();
        while (it.hasNext()) {
            SoftReference<OnPermissionResultListener> next = it.next();
            if (next.get() == null || Intrinsics.areEqual(next.get(), listener)) {
                this.e.remove(next);
            }
        }
    }

    public final synchronized void LIZ(Set<String> set, PermissionRequestAction permissionRequestAction) {
        if (permissionRequestAction == null) {
            return;
        }
        permissionRequestAction.registerPermissions(set);
        this.d.add(new SoftReference<>(permissionRequestAction));
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized boolean hasAllPermissions(Context context, String[] permissions) {
        boolean zHasPermission;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        zHasPermission = true;
        for (String str : permissions) {
            zHasPermission &= hasPermission(context, str);
        }
        return zHasPermission;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final boolean isPermissionNeverAskAgain(Activity activity, String permission) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (!hasPermission(activity, permission) && !ActivityCompat.shouldShowRequestPermissionRationale(activity, permission)) {
            return true;
        }
        return false;
    }

    public final void LIZIZ(String str, BdpPermissionResult.ResultType resultType) {
        if (!this.e.isEmpty()) {
            Iterator<SoftReference<OnPermissionResultListener>> it = this.e.iterator();
            while (it.hasNext()) {
                SoftReference<OnPermissionResultListener> next = it.next();
                OnPermissionResultListener onPermissionResultListener = next.get();
                if (onPermissionResultListener == null) {
                    this.e.remove(next);
                } else {
                    onPermissionResultListener.onPermissionResult(str, resultType);
                }
            }
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized boolean hasPermission(Context context, String permission) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if ((Build.VERSION.SDK_INT < 33 || !Intrinsics.areEqual(permission, "android.permission.WRITE_EXTERNAL_STORAGE")) && (!DevicesUtil.isMiui() || DevicesUtil.isHyperOs() ? !(C441880HEh.LIZIZ(context, permission) == 0 || !((HashSet) this.c).contains(permission)) : !(C441880HEh.LIZ(context, permission) && (C441880HEh.LIZIZ(context, permission) == 0 || !((HashSet) this.c).contains(permission))))) {
            z = false;
        } else {
            z = true;
        }
        BdpLogService bdpLogService = (BdpLogService) BdpManager.getInst().getService(BdpLogService.class);
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check has {");
        sb.append(permission);
        sb.append("} permission: ");
        sb.append(z);
        bdpLogService.i(str, StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final void requestPermissions(Activity activity, String[] permissions, PermissionRequestAction permissionRequestAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(activity, permissions, permissionRequestAction, (String) null);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void requestPermissions(Fragment fragment, LinkedHashSet<String> permissions, PermissionRequestAction permissionRequestAction) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(fragment, permissions, permissionRequestAction, (String) null);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void requestPermissions(Activity activity, LinkedHashSet<String> permissions, PermissionRequestAction permissionRequestAction) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(activity, permissions, permissionRequestAction, (String) null);
    }

    public final List<String> LIZJ(Activity activity, Set<String> set, PermissionRequestAction permissionRequestAction) {
        ArrayList arrayList = new ArrayList(set.size());
        boolean z = false;
        for (String str : set) {
            if (!((HashSet) this.c).contains(str)) {
                BdpPermissionResult.ResultType resultType = BdpPermissionResult.ResultType.NOT_FOUND;
                LIZIZ(str, resultType);
                if (permissionRequestAction != null) {
                    permissionRequestAction.onResult(str, resultType, false);
                }
            } else if (!hasPermission(activity, str)) {
                if (!((HashSet) this.b).contains(str)) {
                    arrayList.add(str);
                } else {
                    z = true;
                }
            } else {
                BdpPermissionResult.ResultType resultType2 = BdpPermissionResult.ResultType.GRANTED;
                LIZIZ(str, resultType2);
                if (permissionRequestAction != null) {
                    permissionRequestAction.onResult(str, resultType2, false);
                }
            }
        }
        if (arrayList.isEmpty() && !z) {
            LJ(permissionRequestAction);
        }
        return arrayList;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final void requestPermissions(Fragment fragment, String[] permissions, PermissionRequestAction permissionRequestAction) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(fragment, permissions, permissionRequestAction, (String) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v27, types: [T, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r0v32, types: [T, java.lang.Object[]] */
    public final void LJFF(final Activity activity, String[] strArr, final String str) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = strArr;
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 33 && ArraysKt___ArraysKt.contains(strArr, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            ArrayList arrayList = new ArrayList();
            for (Object[] objArr : strArr) {
                if (!Intrinsics.areEqual(objArr, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    arrayList.add(objArr);
                }
            }
            objectRef.element = arrayList.toArray(new String[0]);
        }
        if (Build.VERSION.SDK_INT >= 34 && activity.getApplicationInfo().targetSdkVersion >= 34 && !ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") && (ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_IMAGES") || ArraysKt___ArraysKt.contains(strArr, "android.permission.READ_MEDIA_VIDEO"))) {
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).d(this.a, "Add read media user selected permission on 34+");
            objectRef.element = ArraysKt___ArraysJvmKt.plus((String[]) objectRef.element, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        if (ArraysKt___ArraysKt.contains(strArr, "android.permission.WRITE_EXTERNAL_STORAGE") && this.f.supportBpea()) {
            ArrayList arrayList2 = new ArrayList();
            for (Object[] objArr2 : strArr) {
                if (!Intrinsics.areEqual(objArr2, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    arrayList2.add(objArr2);
                }
            }
            ?? array = arrayList2.toArray(new String[0]);
            objectRef.element = array;
            if (array.length == 0) {
                z = true;
            }
            booleanRef.element = !z;
            this.f.withWritePermission(activity, str, new ALambdaS309S0300000_35(this, activity, intRef, 6), new ALambdaS560S0200000_35(this, activity, 16));
            if (!booleanRef.element) {
                return;
            }
        }
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).runOnUIThread(new Runnable() { // from class: X.0wdn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArrayList<InterfaceC1792600wdj> copyOnWriteArrayList = C1792610wdk.LIZ;
                final Activity activity2 = activity;
                String[] permissions = objectRef.element;
                final Ref.BooleanRef booleanRef2 = booleanRef;
                final BdpPermissionServiceImpl bdpPermissionServiceImpl = this;
                final Ref.IntRef intRef2 = intRef;
                AbstractC1792630wdm abstractC1792630wdm = new AbstractC1792630wdm() { // from class: X.0wdl
                    @Override // X.AbstractC1792630wdm
                    public final void LIZ(String[] permissions2, int[] grantResults) {
                        Intrinsics.checkNotNullParameter(permissions2, "permissions");
                        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                        if (booleanRef2.element) {
                            BdpPermissionServiceImpl bdpPermissionServiceImpl2 = bdpPermissionServiceImpl;
                            Activity activity3 = activity2;
                            List mutableList = ArraysKt___ArraysKt.toMutableList(permissions2);
                            mutableList.add("android.permission.WRITE_EXTERNAL_STORAGE");
                            String[] strArr2 = (String[]) mutableList.toArray(new String[0]);
                            List mutableList2 = ArraysKt___ArraysKt.toMutableList(grantResults);
                            mutableList2.add(Integer.valueOf(intRef2.element));
                            bdpPermissionServiceImpl2.LIZLLL(activity3, strArr2, CollectionsKt___CollectionsKt.toIntArray(mutableList2));
                            return;
                        }
                        bdpPermissionServiceImpl.LIZLLL(activity2, permissions2, grantResults);
                    }
                };
                String str2 = str;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                FragmentC1792650wdo fragmentC1792650wdo = new FragmentC1792650wdo();
                C1792610wdk.LIZ.add(fragmentC1792650wdo);
                if (!activity2.isFinishing()) {
                    fragmentC1792650wdo.a = abstractC1792630wdm;
                    fragmentC1792650wdo.b = permissions;
                    fragmentC1792650wdo.c = 32765;
                    fragmentC1792650wdo.d = str2;
                    try {
                        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity2.getFragmentManager().beginTransaction(), 0, fragmentC1792650wdo).commitAllowingStateLoss();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.bdp1.se.per.req1.bdp58", "biac", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZLLL(android.app.Activity r11, java.lang.String[] r12, int[] r13) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpplatform.service.permission.BdpPermissionServiceImpl.LIZLLL(android.app.Activity, java.lang.String[], int[]):void");
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void requestPermissions(Fragment fragment, LinkedHashSet<String> permissions, PermissionRequestAction permissionRequestAction, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        FragmentActivity activity = fragment.getActivity();
        if (activity == null) {
            return;
        }
        try {
            LIZ(permissions, permissionRequestAction);
            requestPermissions(activity, permissions, permissionRequestAction, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp1.se.per.bdp20", "reper4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final synchronized void requestPermissions(Activity activity, LinkedHashSet<String> permissions, PermissionRequestAction permissionRequestAction, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        if (permissions.isEmpty()) {
            if (permissionRequestAction != null) {
                permissionRequestAction.onGranted();
            }
            return;
        }
        try {
            LIZ(permissions, permissionRequestAction);
            List<String> listLIZJ = LIZJ(activity, permissions, permissionRequestAction);
            if (!listLIZJ.isEmpty()) {
                String[] strArr = (String[]) listLIZJ.toArray(new String[0]);
                this.b.addAll(listLIZJ);
                LJFF(activity, strArr, str);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp1.se.per.bdp20", "reper4", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final void requestPermissions(Activity activity, String[] permissions, PermissionRequestAction permissionRequestAction, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(activity, new LinkedHashSet<>(ArraysKt___ArraysKt.toHashSet(permissions)), permissionRequestAction, str);
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService
    public final void requestPermissions(Fragment fragment, String[] permissions, PermissionRequestAction permissionRequestAction, String str) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        requestPermissions(fragment, new LinkedHashSet<>(ArraysKt___ArraysKt.toHashSet(permissions)), permissionRequestAction, str);
    }
}
