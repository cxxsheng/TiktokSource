package com.ss.android.ugc.aweme.innerpush.preload;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class InnerPushViewPreloader {
    public static final InnerPushViewPreloader INSTANCE = new InnerPushViewPreloader();
    public static final Lazy nitaViewFactory$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(360));

    private final InnerPushViewPreloader$nitaViewFactory$2$1 getNitaViewFactory() {
        return (InnerPushViewPreloader$nitaViewFactory$2$1) nitaViewFactory$delegate.getValue();
    }

    public final void preloadViews(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!InnerPushOptExp.INSTANCE.optNitaPreload()) {
            return;
        }
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("inner_push_content_view")) {
            nita.addNitaView(new InnerPushContentNitaView(getNitaViewFactory()));
            nita.preCreateView("inner_push_content_view", 1, context);
        }
        if (!nita.hasNitaView("inner_push_big_font_element_view")) {
            nita.addNitaView(new InnerPushElementBigFontNitaView(getNitaViewFactory()));
            nita.preCreateView("inner_push_big_font_element_view", 1, context);
        }
    }

    public final View getContentPreloadView(Activity activity, Function0<? extends View> defaultInflate) {
        Intrinsics.checkNotNullParameter(defaultInflate, "defaultInflate");
        if (!InnerPushOptExp.INSTANCE.optNitaPreload()) {
            return defaultInflate.invoke();
        }
        if (activity == null) {
            return defaultInflate.invoke();
        }
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("inner_push_content_view")) {
            return defaultInflate.invoke();
        }
        View reuseViewWithActvity = ((AbsGlobalNitaView) nita.getNitaView("inner_push_content_view")).getReuseViewWithActvity(R.layout.__res_0x7f0d1d4c, activity, true);
        reuseViewWithActvity.setTag("inner_push_create_from_nita");
        return reuseViewWithActvity;
    }

    public final View getElementPreloadView(Activity activity, int i, Function0<? extends View> defaultInflate) {
        Intrinsics.checkNotNullParameter(defaultInflate, "defaultInflate");
        if (!InnerPushOptExp.INSTANCE.optNitaPreload()) {
            return defaultInflate.invoke();
        }
        if (activity == null) {
            return defaultInflate.invoke();
        }
        Nita nita = Nita.INSTANCE;
        if (!nita.hasNitaView("inner_push_big_font_element_view")) {
            return defaultInflate.invoke();
        }
        View reuseViewWithActvity = ((AbsGlobalNitaView) nita.getNitaView("inner_push_big_font_element_view")).getReuseViewWithActvity(i, activity, true);
        reuseViewWithActvity.setTag("inner_push_create_from_nita");
        return reuseViewWithActvity;
    }
}
