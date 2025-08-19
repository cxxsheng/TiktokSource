package com.ss.android.ugc.aweme.teen.search.general.card.single_video.actionview;

import X.AbstractC1309890k5A;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.search.general.SearchGeneralUtils;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class SingleViewActionViewHelper extends AbstractC1309890k5A<Aweme> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13013m = 0;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    public final View LJIIIIZZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), R.layout.__res_0x7f0d36df, null, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        Iterator it = ((List) this.k.getValue()).iterator();
        while (it.hasNext()) {
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.yfn)).addView((View) it.next(), (ViewGroup.LayoutParams) this.d.getValue());
        }
        LJI((List) this.l.getValue());
        super.LIZLLL();
    }

    @Override // X.AbstractC1309890k5A
    public final Aweme LJII(Object parentInput) {
        Intrinsics.checkNotNullParameter(parentInput, "parentInput");
        return SearchGeneralUtils.LIZ(parentInput);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleViewActionViewHelper(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.d = UiExtKt.LJJI(AFLambdaS326S0000000_28.get$arr$(642));
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 940));
        this.f = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 941));
        this.g = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 942));
        this.h = UiExtKt.LJJI(new ALambdaS553S0200000_28(itemView, this, 95));
        this.i = UiExtKt.LJJI(new ALambdaS553S0200000_28(itemView, this, 94));
        this.j = UiExtKt.LJJI(new ALambdaS553S0200000_28(itemView, this, 96));
        this.k = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 944));
        this.l = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 943));
    }

    @Override // X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZIZ(int i, Object obj) {
        super.LIZIZ(i, obj);
    }
}
