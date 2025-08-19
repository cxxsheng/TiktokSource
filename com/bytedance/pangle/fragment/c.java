package com.bytedance.pangle.fragment;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Bundle;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.pangle.util.FieldUtils;
import java.lang.reflect.Array;

/* loaded from: classes3.dex */
public final class c implements Application.ActivityLifecycleCallbacks {
    public Fragment a;

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    public c(Fragment fragment) {
        this.a = fragment;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
        Object[] objArr;
        if (this.a.getActivity() != activity) {
            return;
        }
        try {
            Parcelable parcelable = bundle.getParcelable("android:fragments");
            if (parcelable == null || (objArr = (Object[]) FieldUtils.readField(parcelable, "mActive")) == null) {
                return;
            }
            for (Object obj : objArr) {
                Object field = FieldUtils.readField(obj, "mTag");
                if (!"androidx.lifecycle.LifecycleDispatcher.report_fragment_tag_plugin".equals(field) && (!(field instanceof String) || (!((String) field).contains("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag_pangle") && !((String) field).contains("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag_pangle")))) {
                }
                if (obj != null) {
                    Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.FragmentState"), objArr.length - 1);
                    int[] iArr = new int[objArr.length - 1];
                    int i = 0;
                    for (int i2 = 0; i2 < objArr.length; i2++) {
                        Object obj2 = objArr[i2];
                        if (obj2 != obj) {
                            objArr2[i] = obj2;
                            iArr[i] = i2;
                            i++;
                        }
                    }
                    FieldUtils.writeField(parcelable, "mActive", objArr2);
                    FieldUtils.writeField(parcelable, "mAdded", iArr);
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        Object[] objArr;
        if (this.a.getActivity() != activity) {
            return;
        }
        try {
            Parcelable parcelable = bundle.getParcelable("android:fragments");
            if (parcelable == null || (objArr = (Object[]) FieldUtils.readField(parcelable, "mActive")) == null) {
                return;
            }
            for (Object obj : objArr) {
                Object field = FieldUtils.readField(obj, "mTag");
                if (!"androidx.lifecycle.LifecycleDispatcher.report_fragment_tag_plugin".equals(field) && (!(field instanceof String) || (!((String) field).contains("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag_pangle") && !((String) field).contains("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag_pangle")))) {
                }
                if (obj != null) {
                    Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.FragmentState"), objArr.length - 1);
                    int[] iArr = new int[objArr.length - 1];
                    int i = 0;
                    for (int i2 = 0; i2 < objArr.length; i2++) {
                        Object obj2 = objArr[i2];
                        if (obj2 != obj) {
                            objArr2[i] = obj2;
                            iArr[i] = i2;
                            i++;
                        }
                    }
                    FieldUtils.writeField(parcelable, "mActive", objArr2);
                    FieldUtils.writeField(parcelable, "mAdded", iArr);
                    return;
                }
                return;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
