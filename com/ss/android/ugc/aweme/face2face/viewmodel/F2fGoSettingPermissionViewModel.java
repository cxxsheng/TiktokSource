package com.ss.android.ugc.aweme.face2face.viewmodel;

import X.C1388370m7k;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.face2face.setting.F2fPageConfigSettings;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class F2fGoSettingPermissionViewModel extends ViewModel implements ViewTreeObserver.OnWindowFocusChangeListener, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int i = 0;
    public Boolean b;
    public Boolean c;
    public LifecycleOwner e;
    public C1388370m7k f;
    public View g;
    public boolean h;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final Function0<Boolean> d = AFLambdaS305S0000000_9.get$arr$(221);

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_START) {
            onStart();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        View view;
        ViewTreeObserver viewTreeObserver;
        Lifecycle lifecycle;
        C1388370m7k c1388370m7k = this.f;
        if (c1388370m7k != null) {
            c1388370m7k.LIZIZ();
        }
        LifecycleOwner lifecycleOwner = this.e;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        if (!F2fPageConfigSettings.LIZ().LIZJ() && (view = this.g) != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.removeOnWindowFocusChangeListener(this);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
        if (this.b != null) {
            boolean zBooleanValue = this.d.invoke().booleanValue();
            if (!Intrinsics.areEqual(this.b, Boolean.valueOf(zBooleanValue))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("permission real change:");
                sb.append(zBooleanValue);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.a.setValue(Boolean.valueOf(zBooleanValue));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("permission skip change:");
                sb2.append(zBooleanValue);
                String msg2 = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(msg2, "msg");
            }
            this.b = null;
        }
    }

    @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
    public final void onWindowFocusChanged(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWindowFocusChange, focus=");
        sb.append(z);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (z) {
            if (Intrinsics.areEqual(this.c, Boolean.TRUE) && !SimpleLocationHelper.Companion.isLocationServiceEnabled()) {
                this.a.setValue(Boolean.FALSE);
            }
            this.c = null;
            return;
        }
        this.c = Boolean.valueOf(SimpleLocationHelper.Companion.isLocationServiceEnabled());
    }

    public final void Yk1(View view, LifecycleOwner lifecycleOwner) {
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (this.h) {
            return;
        }
        this.e = lifecycleOwner;
        this.h = true;
        lifecycleOwner.getLifecycle().addObserver(this);
        C1388370m7k c1388370m7k = new C1388370m7k(true);
        this.f = c1388370m7k;
        c1388370m7k.LIZ(AFLambdaS327S0000000_29.get$arr$(282), new ALambdaS860S0100000_29(this, 315));
        if (!F2fPageConfigSettings.LIZ().LIZJ()) {
            this.g = view;
            if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
                viewTreeObserver.addOnWindowFocusChangeListener(this);
            }
        }
    }
}
