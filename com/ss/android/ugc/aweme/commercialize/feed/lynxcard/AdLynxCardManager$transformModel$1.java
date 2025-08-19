package com.ss.android.ugc.aweme.commercialize.feed.lynxcard;

import X.AbstractC21647719h2;
import X.C0M4G;
import X.C565630M0g;
import Y.AObserverS211S0300000_1;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes22.dex */
public /* synthetic */ class AdLynxCardManager$transformModel$1 extends FunctionReferenceImpl implements Function2<Context, Function0<? extends Unit>, Unit> {
    public AdLynxCardManager$transformModel$1(Object obj) {
        super(2, obj, AdLynxCardManager.class, "goToProfile", "goToProfile(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Context context, Function0<? extends Unit> function0) {
        invoke2(context, (Function0<Unit>) function0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Context p0, Function0<Unit> p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        this.receiver.getClass();
        if (p0 instanceof FragmentActivity) {
            Ref.BooleanRef booleanRef = new Ref.BooleanRef();
            booleanRef.element = true;
            FragmentActivity fragmentActivity = (FragmentActivity) p0;
            C0M4G.LIZ(fragmentActivity).j = true;
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.Hl1(new TabRouteConfig("ad_lynx_card", "click_button", "AdLynxCardManager_goToProfile", 0), "page_profile", false);
            abstractC21647719h2LIZ.ul1((LifecycleOwner) p0, new AObserverS211S0300000_1(booleanRef, abstractC21647719h2LIZ, p1, 0));
        }
    }
}
