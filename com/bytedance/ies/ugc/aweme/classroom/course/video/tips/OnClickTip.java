package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public abstract class OnClickTip implements View.OnClickListener {
    public final WeakReference<FragmentActivity> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;

    public OnClickTip(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = new WeakReference<>(activity);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 119));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, BuildConfig.VERSION_CODE));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 120));
    }
}
