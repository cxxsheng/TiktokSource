package com.bytedance.ies.ezpermission.core;

import X.C1I20;
import X.C1I21;
import X.C1I28;
import X.C2380871I1y;
import X.InterfaceC1804900wxZ;
import X.InterfaceC2273541Ds5;
import X.InterfaceC2380861I1x;
import X.InterfaceC2380881I1z;
import android.app.Activity;
import androidx.fragment.app.Fragment;
import com.bytedance.bpea.basics.Cert;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EzPermissionRequestBuilder {
    public Activity activity;
    public InterfaceC2380881I1z beforeNormalPermissionCallback;
    public C1I20 beforeSpecialPermissionCallback;
    public Cert cert;
    public InterfaceC1804900wxZ checkCertCallback;
    public C1I28 explainAfterListener;
    public C1I21 explainBeforeListener;
    public Fragment fragment;
    public InterfaceC2380861I1x mPermissionErrorCallback;
    public PermissionResultListener mResultListener;
    public InterfaceC2273541Ds5 onRequestListener;
    public PermissionOnPermanentDeniedListener permanentDeniedListener;
    public List<List<String>> permissionList;

    public final EzPermissionRequestBuilder onPermissionError(InterfaceC2380861I1x permissionErrorCallback) {
        Intrinsics.checkNotNullParameter(permissionErrorCallback, "permissionErrorCallback");
        return this;
    }

    private final C2380871I1y build() {
        return new C2380871I1y(this.activity, this.fragment, this.cert, this.permissionList, this.explainBeforeListener, this.explainAfterListener, this.beforeNormalPermissionCallback, this.beforeSpecialPermissionCallback, this.onRequestListener, this.permanentDeniedListener, this.checkCertCallback, this.mResultListener);
    }

    public final EzPermissionRequestBuilder beforeNormalPermission(InterfaceC2380881I1z beforeNormalPermissionCallback) {
        Intrinsics.checkNotNullParameter(beforeNormalPermissionCallback, "beforeNormalPermissionCallback");
        this.beforeNormalPermissionCallback = beforeNormalPermissionCallback;
        return this;
    }

    public final EzPermissionRequestBuilder beforeSpecialPermission(C1I20 beforeSpecialPermissionCallback) {
        Intrinsics.checkNotNullParameter(beforeSpecialPermissionCallback, "beforeSpecialPermissionCallback");
        this.beforeSpecialPermissionCallback = beforeSpecialPermissionCallback;
        return this;
    }

    public final EzPermissionRequestBuilder onCheckCertFail(InterfaceC1804900wxZ checkCertCallback) {
        Intrinsics.checkNotNullParameter(checkCertCallback, "checkCertCallback");
        this.checkCertCallback = checkCertCallback;
        return this;
    }

    public final EzPermissionRequestBuilder onEachRequest(InterfaceC2273541Ds5 onRequestListener) {
        Intrinsics.checkNotNullParameter(onRequestListener, "onRequestListener");
        this.onRequestListener = onRequestListener;
        return this;
    }

    public final EzPermissionRequestBuilder onExplainAfter(C1I28 explainAfterListener) {
        Intrinsics.checkNotNullParameter(explainAfterListener, "explainAfterListener");
        this.explainAfterListener = explainAfterListener;
        return this;
    }

    public final EzPermissionRequestBuilder onExplainBefore(C1I21 explainBeforeListener) {
        Intrinsics.checkNotNullParameter(explainBeforeListener, "explainBeforeListener");
        this.explainBeforeListener = explainBeforeListener;
        return this;
    }

    public final EzPermissionRequestBuilder onPermanentDenied(PermissionOnPermanentDeniedListener permanentDeniedListener) {
        Intrinsics.checkNotNullParameter(permanentDeniedListener, "permanentDeniedListener");
        this.permanentDeniedListener = permanentDeniedListener;
        return this;
    }

    public final EzPermissionRequestBuilder permissions(String... permissions) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        this.permissionList.clear();
        this.permissionList.add(ArraysKt___ArraysKt.toMutableList(permissions));
        return this;
    }

    public final EzPermissionManager request(PermissionResultListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mResultListener = listener;
        EzPermissionManager ezPermissionManager = new EzPermissionManager(build());
        ezPermissionManager.startRequest();
        return ezPermissionManager;
    }

    public final EzPermissionRequestBuilder permissions(List<String>... permissionsGroup) {
        Intrinsics.checkNotNullParameter(permissionsGroup, "permissionsGroup");
        this.permissionList.clear();
        List<List<String>> list = this.permissionList;
        ArrayList arrayList = new ArrayList(permissionsGroup.length);
        for (List<String> list2 : permissionsGroup) {
            arrayList.add(CollectionsKt___CollectionsKt.toMutableList((Collection) list2));
        }
        list.addAll(arrayList);
        return this;
    }

    public EzPermissionRequestBuilder(Fragment fragment, Cert cert) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.permissionList = new ArrayList();
        this.fragment = fragment;
        this.cert = cert;
    }

    public EzPermissionRequestBuilder(Activity activity, Cert cert) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.permissionList = new ArrayList();
        this.activity = activity;
        this.cert = cert;
    }
}
