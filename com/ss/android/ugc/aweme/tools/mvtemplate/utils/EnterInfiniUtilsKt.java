package com.ss.android.ugc.aweme.tools.mvtemplate.utils;

import X.C0R9I;
import X.C0RX1;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes9.dex */
public final class EnterInfiniUtilsKt {
    public static final void LIZ(FragmentActivity activity, long j, C0RX1 param, ShortVideoContext shortVideoContext, Intent postIntent, LifecycleOwner lifecycleOwner) {
        LifecycleCoroutineScope coroutineScope;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(postIntent, "postIntent");
        C0R9I.LIZIZ("enter infini edit page from: old mv logic");
        if (lifecycleOwner == null || (coroutineScope = LifecycleOwnerKt.getLifecycleScope(lifecycleOwner)) == null) {
            Lifecycle lifecycle = activity.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            coroutineScope = LifecycleKt.getCoroutineScope(lifecycle);
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new EnterInfiniUtilsKt$goInfiniEditActivity$1(j, activity, lifecycleOwner, param, postIntent, shortVideoContext, null), 2, null);
    }
}
