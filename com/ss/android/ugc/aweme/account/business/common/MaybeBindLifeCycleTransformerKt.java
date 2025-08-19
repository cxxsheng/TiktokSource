package com.ss.android.ugc.aweme.account.business.common;

import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.utils.LifecycleHelpersKt;
import io.reactivex.Maybe;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes13.dex */
public final class MaybeBindLifeCycleTransformerKt {
    public static final <T> Maybe<T> LIZIZ(Maybe<T> maybe, Fragment fragment) {
        Intrinsics.checkNotNullParameter(maybe, "<this>");
        if (fragment == null) {
            return maybe;
        }
        MaybeBindLifeCycleTransformer maybeBindLifeCycleTransformer = new MaybeBindLifeCycleTransformer();
        LifecycleHelpersKt.LIZ(fragment, maybeBindLifeCycleTransformer);
        Maybe<T> maybe2 = (Maybe<T>) maybe.LJI(maybeBindLifeCycleTransformer);
        Intrinsics.checkNotNullExpressionValue(maybe2, "compose(...)");
        return maybe2;
    }

    public static final <T> Maybe<T> LIZ(Maybe<T> maybe, AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(maybe, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        MaybeBindLifeCycleTransformer maybeBindLifeCycleTransformer = new MaybeBindLifeCycleTransformer();
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            activity.getLifecycle().addObserver(maybeBindLifeCycleTransformer);
        } else {
            BuildersKt.runBlocking(Dispatchers.getMain(), new MaybeBindLifeCycleTransformerKt$bindLifeCycle$1(activity, maybeBindLifeCycleTransformer, null));
        }
        Maybe<T> maybe2 = (Maybe<T>) maybe.LJI(maybeBindLifeCycleTransformer);
        Intrinsics.checkNotNullExpressionValue(maybe2, "compose(...)");
        return maybe2;
    }
}
