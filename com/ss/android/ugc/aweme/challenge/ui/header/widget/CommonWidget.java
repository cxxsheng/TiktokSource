package com.ss.android.ugc.aweme.challenge.ui.header.widget;

import X.AbstractC1330370kcC;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.challenge.viewmodel.ChallengeDetailViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class CommonWidget extends AbstractC1330370kcC {
    public final String h;
    public final String i;
    public final String j;
    public final Lazy k;

    public CommonWidget() {
        this(0);
    }

    public abstract void LJIJJ(View view);

    @Override // X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1330370kcC
    public final void onCreate() {
        super.onCreate();
    }

    public final ChallengeDetailViewModel LJIJI() {
        return (ChallengeDetailViewModel) this.k.getValue();
    }

    public final int hashCode() {
        return (this.h.hashCode() * 31) + this.i.hashCode();
    }

    @Override // X.AbstractC1330370kcC
    public void LJIJ(View view) {
        if (view == null) {
            return;
        }
        LJIJJ(view);
    }

    public /* synthetic */ CommonWidget(int i) {
        this("");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof CommonWidget)) {
            return false;
        }
        return Intrinsics.areEqual(this.i, ((CommonWidget) obj).i);
    }

    public CommonWidget(String uniqueName) {
        Intrinsics.checkNotNullParameter(uniqueName, "uniqueName");
        this.h = uniqueName;
        String canonicalName = getClass().getCanonicalName();
        if (canonicalName == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(uniqueName);
            canonicalName = StringBuilderCache.release(sb);
        }
        this.i = canonicalName;
        this.j = "AbsCommonHeaderView";
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 153));
    }
}
