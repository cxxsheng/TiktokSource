package com.bytedance.creativex.mediaimport.view.internal.main;

import X.C568590MBq;
import X.InterfaceC568570MBo;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public abstract class BaseMediaSelectSelectAllView<DATA, FOLDER> implements CoroutineScope, ByteXGenericLifecycleObserver {
    public final /* synthetic */ CoroutineScope a;
    public final LifecycleOwner b;
    public final ViewGroup c;
    public final InterfaceC568570MBo d;
    public final C568590MBq e;
    public boolean f;
    public TextView g;
    public View h;
    public Job i;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.a.getCoroutineContext();
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        CoroutineScopeKt.cancel$default(this, null, 1, null);
    }

    public final void LIZ(boolean z) {
        int i;
        int i2;
        int i3;
        C568590MBq c568590MBq = this.e;
        TextView textView = this.g;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAllTextView");
            textView = null;
        }
        if (z) {
            i = c568590MBq.LJ;
        } else {
            i = c568590MBq.LJFF;
        }
        textView.setBackgroundResource(i);
        TextView textView3 = this.g;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("selectAllTextView");
            textView3 = null;
        }
        Context context = this.c.getContext();
        if (z) {
            i2 = c568590MBq.LIZ;
        } else {
            i2 = c568590MBq.LIZIZ;
        }
        textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        TextView textView4 = this.g;
        if (textView4 != null) {
            textView2 = textView4;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("selectAllTextView");
        }
        if (z) {
            i3 = c568590MBq.LIZJ;
        } else {
            i3 = c568590MBq.LIZLLL;
        }
        textView2.setText(i3);
    }

    public BaseMediaSelectSelectAllView(LifecycleOwner lifecycleOwner, ViewGroup root, InterfaceC568570MBo interfaceC568570MBo, Function1<? super C568590MBq, Unit> function1) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(root, "root");
        this.a = CoroutineScopeKt.MainScope();
        this.b = lifecycleOwner;
        this.c = root;
        this.d = interfaceC568570MBo;
        C568590MBq c568590MBq = new C568590MBq(new ALambdaS844S0100000_13(this, 29));
        this.e = c568590MBq;
        this.f = true;
        if (function1 != null) {
            function1.invoke(c568590MBq);
        }
    }
}
