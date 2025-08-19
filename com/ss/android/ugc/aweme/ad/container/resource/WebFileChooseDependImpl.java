package com.ss.android.ugc.aweme.ad.container.resource;

import X.C1781530wLs;
import X.InterfaceC1544760qBz;
import android.content.Context;
import android.net.Uri;
import android.webkit.ValueCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.ALambdaS30S2000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class WebFileChooseDependImpl implements InterfaceC1544760qBz {
    public static C1781530wLs LIZJ(AppCompatActivity appCompatActivity, Function1 function1) {
        Fragment fragmentFindFragmentByTag;
        FragmentTransaction fragmentTransactionBeginTransaction;
        FragmentManager supportFragmentManager = appCompatActivity.getSupportFragmentManager();
        if (supportFragmentManager != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("web_view_upload_file");
        } else {
            fragmentFindFragmentByTag = null;
        }
        if (!(fragmentFindFragmentByTag instanceof C1781530wLs)) {
            C1781530wLs c1781530wLs = new C1781530wLs();
            c1781530wLs.g = function1;
            FragmentManager supportFragmentManager2 = appCompatActivity.getSupportFragmentManager();
            if (supportFragmentManager2 != null && (fragmentTransactionBeginTransaction = supportFragmentManager2.beginTransaction()) != null) {
                fragmentTransactionBeginTransaction.add(c1781530wLs, "web_view_upload_file");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
            return c1781530wLs;
        }
        C1781530wLs c1781530wLs2 = (C1781530wLs) fragmentFindFragmentByTag;
        if (c1781530wLs2.isAdded()) {
            if (function1 != null) {
                function1.invoke(fragmentFindFragmentByTag);
            }
            return c1781530wLs2;
        }
        c1781530wLs2.g = function1;
        return c1781530wLs2;
    }

    @Override // X.InterfaceC1544760qBz
    public final boolean LIZIZ(AppCompatActivity context, ValueCallback<Uri[]> valueCallback, String[] strArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ(context, new ALambdaS254S0300000_31(context, (AppCompatActivity) valueCallback, (ValueCallback<Uri[]>) strArr, (String[]) 25));
        return true;
    }

    @Override // X.InterfaceC1544760qBz
    public final void LIZ(Context context, ValueCallback<Uri> uploadMsg, String acceptType, String capture) {
        AppCompatActivity appCompatActivity;
        Intrinsics.checkNotNullParameter(uploadMsg, "uploadMsg");
        Intrinsics.checkNotNullParameter(acceptType, "acceptType");
        Intrinsics.checkNotNullParameter(capture, "capture");
        if ((context instanceof AppCompatActivity) && (appCompatActivity = (AppCompatActivity) context) != null) {
            LIZJ(appCompatActivity, AFLambdaS389S0000000_31.get$arr$(52)).c = uploadMsg;
            LIZJ(appCompatActivity, new ALambdaS30S2000000_31(acceptType, capture, 2));
        }
    }
}
