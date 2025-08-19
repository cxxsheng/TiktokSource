package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C0ME3;
import X.C0O9V;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1240930iHw;
import X.C1B8J;
import X.C2206451BHc;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import dmt.viewpager.DmtViewPager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class SlideOptComponent extends C1B8J {
    public final String b;
    public final Lazy c;
    public float d;
    public float e;
    public final C2206451BHc f;
    public boolean g;

    public final DmtViewPager LJJIIJZLJL() {
        return (DmtViewPager) this.c.getValue();
    }

    @Override // X.C1B8J
    public final void onDestroy() {
        if (this.g) {
            DmtViewPager dmtViewPagerLJJIIJZLJL = LJJIIJZLJL();
            if (dmtViewPagerLJJIIJZLJL != null) {
                float f = this.d;
                float f2 = this.e;
                dmtViewPagerLJJIIJZLJL.d = f;
                dmtViewPagerLJJIIJZLJL.e = f2;
            }
            C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(LJIILIIL().getArguments().LJ.getValue());
            sb.append(" onDestroy 注意，这里改滑动角度了，可能会导致无法切换 tab 了。setOptPagerDegreeFractionForDirection left =  ");
            sb.append(this.d);
            sb.append(", right = ");
            sb.append(this.e);
            c1240930iHw.i("SlideOptComponent", StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1BHc] */
    public SlideOptComponent(String currentTopTabId) {
        Intrinsics.checkNotNullParameter(currentTopTabId, "currentTopTabId");
        this.b = currentTopTabId;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 266));
        this.d = 0.5f;
        this.e = 0.5f;
        this.f = new C0O9V() { // from class: X.1BHc
            @Override // X.C0O9V
            public final void onEvent(MotionEvent motionEvent) {
                Integer numValueOf;
                Float fValueOf = null;
                if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null && numValueOf.intValue() == 0) {
                    DmtViewPager dmtViewPagerLJJIIJZLJL = this.LIZ.LJJIIJZLJL();
                    if (dmtViewPagerLJJIIJZLJL != null) {
                        fValueOf = Float.valueOf(dmtViewPagerLJJIIJZLJL.getOptPagerDegreeFractionForRight());
                    }
                    if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                        DmtViewPager dmtViewPagerLJJIIJZLJL2 = this.LIZ.LJJIIJZLJL();
                        if (dmtViewPagerLJJIIJZLJL2 != null) {
                            dmtViewPagerLJJIIJZLJL2.d = this.LIZ.d;
                            dmtViewPagerLJJIIJZLJL2.e = 0.0f;
                        }
                        C1240930iHw c1240930iHw = C1240930iHw.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("down 注意，这里改滑动角度了，可能会导致无法切换 tab 了。setOptPagerDegreeFractionForDirection left =  ");
                        sb.append(this.LIZ.d);
                        sb.append(", right = ");
                        sb.append(this.LIZ.e);
                        c1240930iHw.i("SlideOptComponent", StringBuilderCache.release(sb));
                    }
                }
            }
        };
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String str = "homepage_hot";
        if (topTabAbility != null) {
            String tabId = topTabAbility.getTabId(topTabAbility.getTabCount() - 1);
            if (!Intrinsics.areEqual(tabId, "homepage_hot") && tabId != null && (!StringsKt__StringsKt.isBlank(tabId))) {
                str = tabId;
            }
        }
        if (!Intrinsics.areEqual(str, this.b)) {
            this.g = false;
            return;
        }
        this.g = true;
        C0ME3 c0me3LJIILIIL = LJIILIIL();
        c0me3LJIILIIL.WE0(Reflection.getOrCreateKotlinClass(C1229730hzs.class), c0me3LJIILIIL.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 110));
        C0ME3 c0me3LJIILIIL2 = LJIILIIL();
        c0me3LJIILIIL2.WE0(Reflection.getOrCreateKotlinClass(C1229680hzn.class), c0me3LJIILIIL2.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 111));
    }
}
