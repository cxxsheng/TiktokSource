package com.ss.android.ugc.aweme.xsearch.cityhorizontal;

import X.C0B3T;
import X.C0Y11;
import X.C0Y7B;
import X.C0Y7Z;
import X.C0Y8U;
import X.C0YSS;
import X.C1220080hkJ;
import X.InterfaceC872300Y3t;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoSubHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS55S0500000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchHorizontalViewV2 extends SearchMultiVideoViewHolder {
    public static final /* synthetic */ int p = 0;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f13720m;
    public Integer n;
    public String o;

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        u2(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoViewHolder, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        int i = C1220080hkJ.LIZ;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        u2(C1220080hkJ.LIZ(itemView));
    }

    public final void t2(Map<?, ?> logMap) {
        String string;
        String strValueOf;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        HashMap map = new HashMap();
        for (Map.Entry<?, ?> entry : logMap.entrySet()) {
            Object key = entry.getKey();
            if (key != null && (string = key.toString()) != null) {
                if (entry.getValue() instanceof Map) {
                    strValueOf = GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue());
                } else {
                    strValueOf = String.valueOf(entry.getValue());
                }
                map.put(string, strValueOf);
            }
        }
        LJJJIL().LJJIIJZLJL = map;
    }

    public final void u2(C0YSS c0yss) {
        a0 a0Var;
        InterfaceC872300Y3t interfaceC872300Y3t;
        C0Y11 c0y11;
        InterfaceC872300Y3t interfaceC872300Y3t2;
        C0Y11 c0y112;
        C0Y11 c0y113;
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
        C0Y7Z c0y7z = (C0Y7Z) this.f13720m.getValue();
        if (c0yss != null) {
            c0y7z.getClass();
            c0y11 = c0yss.LIZJ;
        } else {
            c0y11 = null;
        }
        c0y7z.e = c0y11;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ = c0y7z.LJIJ();
        if (c0yss != null) {
            interfaceC872300Y3t2 = c0yss.LIZIZ;
        } else {
            interfaceC872300Y3t2 = null;
        }
        searchMultiVideoSubHolderLJIJ.d = interfaceC872300Y3t2;
        SearchMultiVideoSubHolder searchMultiVideoSubHolderLJIJ2 = c0y7z.LJIJ();
        if (c0yss != null) {
            c0y112 = c0yss.LIZJ;
        } else {
            c0y112 = null;
        }
        searchMultiVideoSubHolderLJIJ2.c = c0y112;
        C0Y7B c0y7b = c0y7z.r;
        if (c0yss != null) {
            c0y113 = c0yss.LIZJ;
        } else {
            c0y113 = null;
        }
        c0y7b.b = c0y113;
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalViewV2(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C0Y11 c0y11, C0B3T lynxCallback) {
        super(itemView, interfaceC872300Y3t, a0Var, true);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w37);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.l = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f13720m = LazyKt__LazyJVMKt.lazy(new ALambdaS55S0500000_21(this, itemView, interfaceC872300Y3t, c0y11, lynxCallback, 2));
    }
}
