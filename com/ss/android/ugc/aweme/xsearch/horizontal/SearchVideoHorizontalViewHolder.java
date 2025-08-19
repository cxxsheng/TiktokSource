package com.ss.android.ugc.aweme.xsearch.horizontal;

import X.C0Y11;
import X.C0Y83;
import X.C0Y8U;
import X.C0YSS;
import X.C1220080hkJ;
import X.C1972707hK;
import X.C873210Y7g;
import X.InterfaceC872300Y3t;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S0400000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideoHorizontalViewHolder extends SearchMultiVideoViewHolder {
    public static final /* synthetic */ int p = 0;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13721m;
    public boolean n;
    public int o;

    public final C873210Y7g u2() {
        return (C873210Y7g) this.f13721m.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        v2(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        int i = C1220080hkJ.LIZ;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        v2(C1220080hkJ.LIZ(itemView));
    }

    public final void v2(C0YSS c0yss) {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        C0Y11 c0y11;
        InterfaceC872300Y3t interfaceC872300Y3t2;
        C0Y11 c0y112;
        LJIIIZ();
        a0 a0Var2 = null;
        if (c0yss != null) {
            a0Var = c0yss.LIZ;
        } else {
            a0Var = null;
        }
        this.i = a0Var;
        if (c0yss != null) {
            interfaceC872300Y3t = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t = null;
        }
        this.h = interfaceC872300Y3t;
        C873210Y7g c873210Y7gU2 = u2();
        if (c0yss != null) {
            c0y11 = c0yss.LIZJ;
        } else {
            c0y11 = null;
        }
        c873210Y7gU2.e = c0y11;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = u2().LJIJ();
        if (c0yss != null) {
            interfaceC872300Y3t2 = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t2 = null;
        }
        searchMultiVideoSubHolderLJIJ.d = interfaceC872300Y3t2;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ2 = u2().LJIJ();
        if (c0yss != null) {
            c0y112 = c0yss.LIZJ;
        } else {
            c0y112 = null;
        }
        searchMultiVideoSubHolderLJIJ2.c = c0y112;
        C0Y8U c0y8uS2 = s2();
        Intrinsics.checkNotNull(c0y8uS2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder");
        SearchMultiVideoHolder searchMultiVideoHolder = (SearchMultiVideoHolder) c0y8uS2;
        if (c0yss != null) {
            a0Var2 = c0yss.LIZ;
        }
        if (searchMultiVideoHolder.i && a0Var2 != null) {
            a0Var2.LJIJI(searchMultiVideoHolder.LIZ());
        }
        searchMultiVideoHolder.c = a0Var2;
    }

    public final void t2(final List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        itemMobParamLJJJIL.LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.xsearch.horizontal.SearchVideoHorizontalViewHolder$bind$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                if (!list.isEmpty()) {
                    String authorUid = list.get(0).getAuthorUid();
                    Intrinsics.checkNotNull(authorUid);
                    return authorUid;
                }
                return "";
            }
        };
        itemMobParamLJJJIL.LJII = "general_search";
        String str = itemMobParamLJJJIL.LJJIIJZLJL.get("search_id");
        if (str != null) {
            itemMobParamLJJJIL.LJIILJJIL = str;
            String strLJFF = C1972707hK.LIZ.LJFF(str);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getLogPbString(...)");
            itemMobParamLJJJIL.LJIILL(strLJFF);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((Aweme) it.next()).setRequestId(itemMobParamLJJJIL.LJJIIJZLJL.get("search_id"));
                arrayList.add(Unit.INSTANCE);
            }
        }
        String str2 = itemMobParamLJJJIL.LJJIIJZLJL.get("impr_id");
        if (str2 != null) {
            itemMobParamLJJJIL.LJIILJJIL = str2;
            String strLJFF2 = C1972707hK.LIZ.LJFF(str2);
            Intrinsics.checkNotNullExpressionValue(strLJFF2, "getLogPbString(...)");
            itemMobParamLJJJIL.LJIILL(strLJFF2);
        }
        C873210Y7g c873210Y7gU2 = u2();
        ItemMobParam itemMobParam = LJJJIL();
        c873210Y7gU2.getClass();
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        c873210Y7gU2.LJIJI(list);
        c873210Y7gU2.LJIIJ(list, c873210Y7gU2.n, itemMobParam);
        C0Y83 c0y83 = c873210Y7gU2.n;
        String strInvoke = c873210Y7gU2.c.LJIL.invoke(null);
        c0y83.getClass();
        Intrinsics.checkNotNullParameter(strInvoke, "<set-?>");
        c0y83.k = strInvoke;
        C0Y83 c0y832 = c873210Y7gU2.n;
        c0y832.j = itemMobParam;
        List<? extends Aweme> value = c873210Y7gU2.f;
        Intrinsics.checkNotNull(value);
        Intrinsics.checkNotNullParameter(value, "value");
        c0y832.c = value;
        c0y832.notifyDataSetChanged();
        c873210Y7gU2.n.l = c873210Y7gU2.f2536m;
        C873210Y7g c873210Y7gU22 = u2();
        int i = this.o;
        c873210Y7gU22.f2536m = i;
        c873210Y7gU22.n.l = i;
        ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.0Y8G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                a0 a0Var = this.a.i;
                if (a0Var != null) {
                    a0Var.LJIILL();
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoHorizontalViewHolder(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var) {
        super(itemView, interfaceC872300Y3t, a0Var, true);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w37);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f13721m = LazyKt__LazyJVMKt.lazy(new ALambdaS140S0400000_21(this, itemView, interfaceC872300Y3t, c0y11, 6));
        this.o = -1;
    }
}
