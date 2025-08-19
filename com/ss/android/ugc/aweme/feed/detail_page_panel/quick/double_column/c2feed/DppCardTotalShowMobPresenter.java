package com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1229610hzg;
import X.C1BDE;
import X.C1BGL;
import X.C20296114My;
import X.C2204121B8d;
import X.InterfaceC2206221BGf;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206281BGl;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.c2feed.DppCardTotalShowMobPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class DppCardTotalShowMobPresenter extends AbstractC2204171B8i {
    public final DetailPagePanelParams a;
    public int b;
    public boolean c;
    public boolean d;
    public C1BGL e;
    public final Lazy f;
    public final Lazy g;

    public final void LIZ() {
        if (this.c && this.d) {
            getPageContext().M70(new C1229610hzg("feed_client_total_show", this, MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_type", "new_load"))), IDispatcher.EventType.NONE);
            int i = getPageContext().getArguments().LIZJ.e;
            Set<Integer> linkedHashSet = (Set) ((LinkedHashMap) this.a.u).get(Integer.valueOf(i));
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            linkedHashSet.add(Integer.valueOf(this.b));
            this.a.u.put(Integer.valueOf(i), linkedHashSet);
        }
    }

    public DppCardTotalShowMobPresenter(DetailPagePanelParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = params;
        this.b = -1;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 443));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 442));
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.b = getCardContext().LIZ();
        this.d = false;
        this.c = false;
        ((C1BDE) this.g.getValue()).LIZJ = this.b;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        C1BGL c1bglBuild;
        SightBuilder sightBuilderInvoke;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Function0<SightBuilder> function0 = ((C2204121B8d) this.f.getValue()).LIZ;
        if (function0 != null && (sightBuilderInvoke = function0.invoke()) != null) {
            sightBuilderInvoke.repeatId(new InterfaceC2206281BGl() { // from class: X.1BDX
                @Override // X.InterfaceC2206281BGl
                public final Object provide() {
                    return C1091600eP5.LIZJ(this.LIZ.getAweme(), "DppCardTotalShow");
                }
            });
            sightBuilderInvoke.minVisiblePercent(0.999f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DppCardTotalShow");
            sb.append(getPageContext().hashCode());
            sightBuilderInvoke.groupId(StringBuilderCache.release(sb));
            sightBuilderInvoke.sightAppState(0L, true, false);
            FragmentActivity fragmentActivityRequireActivity = getPageContext().getFragment().requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            sightBuilderInvoke.sightActivityState(fragmentActivityRequireActivity, false, 0L);
            sightBuilderInvoke.sightLog(new InterfaceC2206251BGi() { // from class: X.1BDq
                @Override // X.InterfaceC2206251BGi
                public final void log(String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }
            });
            c1bglBuild = sightBuilderInvoke.build(itemView);
        } else {
            c1bglBuild = null;
        }
        this.e = c1bglBuild;
        if (c1bglBuild != null) {
            c1bglBuild.LIZJ((C1BDE) this.g.getValue());
        }
        C1BGL c1bgl = this.e;
        if (c1bgl != null) {
            c1bgl.LIZLLL(new InterfaceC2206221BGf() { // from class: X.1BDd
                @Override // X.InterfaceC2206221BGf
                public final void LIZ(boolean z, AbstractC1298010jm0 reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    if (z) {
                        DppCardTotalShowMobPresenter dppCardTotalShowMobPresenter = this.LIZ;
                        dppCardTotalShowMobPresenter.c = true;
                        dppCardTotalShowMobPresenter.LIZ();
                        return;
                    }
                    this.LIZ.c = false;
                }
            });
        }
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C20296114My.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS930S0100000_46(this, 412));
    }
}
