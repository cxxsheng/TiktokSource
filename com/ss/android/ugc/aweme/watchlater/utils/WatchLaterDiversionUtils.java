package com.ss.android.ugc.aweme.watchlater.utils;

import X.C1177904cQ;
import X.C1499005n7;
import X.C1499105n8;
import X.C167600dr;
import X.C167700ds;
import X.C223100mo;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.keva.Keva;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class WatchLaterDiversionUtils {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(BuildConfig.VERSION_CODE));

    public static Keva LIZIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static void LIZ(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "watch_later");
        bundle.putString("module", "watch_later");
        bundle.putString("module_subtitle", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, bundle, "com.ss.android.ugc.aweme.watchlater.utils.WatchLaterDiversionUtils", "com.ss.android.ugc.aweme.watchlater.utils.WatchLaterDiversionUtils", "emitDiversionInfoEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v7, types: [T, X.05n7, androidx.lifecycle.LifecycleObserver] */
    public static void LIZJ(C1499105n8 activityVM, View diversionInfoView) {
        LifecycleOwner lifecycleOwner;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activityVM, "activityVM");
        Intrinsics.checkNotNullParameter(diversionInfoView, "diversionInfoView");
        if (C223100mo.LIZ) {
            int i = C167700ds.LIZ;
            if (i != -1 && LIZIZ().getInt("watch_later_diversion_show_cnt", 0) >= i) {
                if (LIZIZ().getInt("watch_later_diversion_show_cnt", 0) == i) {
                    LIZIZ().storeLong("watch_later_diversion_show_max_days", System.currentTimeMillis());
                    LIZIZ().storeInt("watch_later_diversion_show_cnt", LIZIZ().getInt("watch_later_diversion_show_cnt", 0) + 1);
                }
                if (((int) ((System.currentTimeMillis() - LIZIZ().getLong("watch_later_diversion_show_max_days", 0L)) / 86400000)) > C167600dr.LIZ) {
                    LIZIZ().storeInt("watch_later_diversion_show_cnt", 0);
                }
            }
            Context context = diversionInfoView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComponentCallbacks2 componentCallbacks2LIZ = ContextExtKt.LIZ(context);
            if ((componentCallbacks2LIZ instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2LIZ) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                if (JXBrandExposeServiceImpl.LJ().isEnable()) {
                    Context context2 = diversionInfoView.getContext();
                    if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
                        ?? r1 = (C1499005n7) ViewModelProviders.of(fragmentActivity).get(C1499005n7.class);
                        lifecycleOwner.getLifecycle().removeObserver(r1);
                        lifecycleOwner.getLifecycle().addObserver(r1);
                        objectRef.element = r1;
                    }
                }
                activityVM.f1190t.observe(lifecycleOwner, new C1177904cQ(new ALambdaS475S0200000_2(diversionInfoView, (View) objectRef, (Ref.ObjectRef<C1499005n7>) 65)));
                return;
            }
            return;
        }
        LIZ = false;
    }
}
