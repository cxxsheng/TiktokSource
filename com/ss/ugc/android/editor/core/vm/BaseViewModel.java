package com.ss.ugc.android.editor.core.vm;

import X.C1566770qlU;
import android.app.Application;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class BaseViewModel extends C1566770qlU {
    public final FragmentActivity activity;

    @Override // X.C1566770qlU, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final FragmentActivity getActivity() {
        return this.activity;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public BaseViewModel(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Application application = activity.getApplication();
        Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
        super(application);
        this.activity = activity;
    }
}
