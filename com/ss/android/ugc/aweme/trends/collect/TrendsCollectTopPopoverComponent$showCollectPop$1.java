package com.ss.android.ugc.aweme.trends.collect;

import X.C10OL;
import X.C1336250klg;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.BaseIconCollectView;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TrendsCollectTopPopoverComponent$showCollectPop$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public TrendsCollectTopPopoverComponent$showCollectPop$1(Object obj) {
        super(0, obj, C1336250klg.class, "onClickCollectPop", "onClickCollectPop()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        View viewRootView;
        Context context;
        C1336250klg c1336250klg = (C1336250klg) this.receiver;
        c1336250klg.getClass();
        Lazy lazy = TrendsDetailMobUtils.LIZ;
        TrendsDetailMobUtils.LJIIIZ("favorite_notice_click", "trends_page", "flash", c1336250klg.LJ());
        BaseIconCollectView baseIconCollectView = c1336250klg.a;
        if (baseIconCollectView != null && (viewRootView = baseIconCollectView.rootView()) != null && (context = viewRootView.getContext()) != null) {
            C10OL.LIZ(context, 21, "trends_page", "favourite_flash_mob_toast_landing");
        }
    }
}
