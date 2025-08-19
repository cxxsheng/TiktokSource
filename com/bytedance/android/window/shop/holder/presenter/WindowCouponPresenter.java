package com.bytedance.android.window.shop.holder.presenter;

import X.C605410Ni4;
import X.C606080Nj9;
import X.C606590Njy;
import X.C607070Nkk;
import X.C611120NrH;
import X.C611130NrI;
import X.C611140NrJ;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes7.dex */
public final class WindowCouponPresenter extends ECWindowHolderBaseFragmentPresenter {
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f7323m;
    public final Lazy n;
    public C611120NrH o;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        EventBusWrapper.unregister(this);
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        List<C611120NrH> list;
        C606080Nj9 c606080Nj9 = LLJJL().f7343J;
        C605410Ni4<C607070Nkk> c605410Ni4 = C607070Nkk.k;
        C607070Nkk c607070Nkk = (C607070Nkk) c606080Nj9.LIZ(C607070Nkk.k);
        C611120NrH c611120NrH = null;
        if ((c607070Nkk != null || ((qModel instanceof C607070Nkk) && (c607070Nkk = (C607070Nkk) qModel) != null)) && (list = c607070Nkk.j) != null) {
            c611120NrH = (C611120NrH) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        this.o = c611120NrH;
        LLJLILLLLZIIL(c611120NrH);
        this.n.getValue();
        this.f7323m.getValue();
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCouponVOUpdated(C606590Njy event) {
        C611120NrH c611120NrH;
        List<C611120NrH> list;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ, LLJJL().i.getSecAuthorId())) {
            return;
        }
        C606080Nj9 c606080Nj9 = LLJJL().f7343J;
        C605410Ni4<C607070Nkk> c605410Ni4 = C607070Nkk.k;
        C607070Nkk c607070Nkk = (C607070Nkk) c606080Nj9.LIZ(C607070Nkk.k);
        if (c607070Nkk != null && (list = c607070Nkk.j) != null) {
            c611120NrH = (C611120NrH) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        } else {
            c611120NrH = null;
        }
        this.o = c611120NrH;
        LLJLILLLLZIIL(c611120NrH);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowCouponPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 602));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 599));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 600));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 597));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 601));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 598));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 595));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 594));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 596));
        this.f7323m = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 592));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 593));
    }

    public final void LLJLILLLLZIIL(C611120NrH c611120NrH) {
        String strLIZ;
        String strLIZJ;
        String strLIZ2;
        String strLIZLLL;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZ3;
        String strLIZJ2;
        C611140NrJ c611140NrJLIZIZ;
        C611140NrJ c611140NrJLIZIZ2;
        C611140NrJ c611140NrJLIZIZ3;
        C611130NrI c611130NrILIZJ;
        C611130NrI c611130NrILIZJ2;
        C611130NrI c611130NrILIZJ3;
        C611130NrI c611130NrILIZJ4;
        TextView textView = (TextView) this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(textView, "<get-tvNotice>(...)");
        if (c611120NrH != null) {
            strLIZ = c611120NrH.LIZ();
        } else {
            strLIZ = null;
        }
        LLJLLL(null, textView, strLIZ);
        TextView textView2 = (TextView) this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(textView2, "<get-tvDiscountPrefix>(...)");
        if (c611120NrH != null && (c611130NrILIZJ4 = c611120NrH.LIZJ()) != null) {
            strLIZJ = c611130NrILIZJ4.LIZJ();
        } else {
            strLIZJ = null;
        }
        LLJLLL((ViewGroup) this.f.getValue(), textView2, strLIZJ);
        TextView textView3 = (TextView) this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(textView3, "<get-tvDiscountDesc>(...)");
        if (c611120NrH != null && (c611130NrILIZJ3 = c611120NrH.LIZJ()) != null) {
            strLIZ2 = c611130NrILIZJ3.LIZ();
        } else {
            strLIZ2 = null;
        }
        LLJLLL(null, textView3, strLIZ2);
        TextView textView4 = (TextView) this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(textView4, "<get-tvDiscountSuffix>(...)");
        if (c611120NrH != null && (c611130NrILIZJ2 = c611120NrH.LIZJ()) != null) {
            strLIZLLL = c611130NrILIZJ2.LIZLLL();
        } else {
            strLIZLLL = null;
        }
        LLJLLL(null, textView4, strLIZLLL);
        TextView textView5 = (TextView) this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(textView5, "<get-tvDiscountExtraDesc>(...)");
        if (c611120NrH != null && (c611130NrILIZJ = c611120NrH.LIZJ()) != null) {
            strLIZIZ = c611130NrILIZJ.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        LLJLLL(null, textView5, strLIZIZ);
        TextView textView6 = (TextView) this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(textView6, "<get-tvCouponDiscountNoticePrefix>(...)");
        if (c611120NrH != null && (c611140NrJLIZIZ3 = c611120NrH.LIZIZ()) != null) {
            strLIZIZ2 = c611140NrJLIZIZ3.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        LLJLLL(null, textView6, strLIZIZ2);
        TextView textView7 = (TextView) this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(textView7, "<get-tvCouponDiscountNoticeDesc>(...)");
        if (c611120NrH != null && (c611140NrJLIZIZ2 = c611120NrH.LIZIZ()) != null) {
            strLIZ3 = c611140NrJLIZIZ2.LIZ();
        } else {
            strLIZ3 = null;
        }
        LLJLLL(null, textView7, strLIZ3);
        TextView textView8 = (TextView) this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(textView8, "<get-tvCouponDiscountNoticeSuffix>(...)");
        if (c611120NrH != null && (c611140NrJLIZIZ = c611120NrH.LIZIZ()) != null) {
            strLIZJ2 = c611140NrJLIZIZ.LIZJ();
        } else {
            strLIZJ2 = null;
        }
        LLJLLL(null, textView8, strLIZJ2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLJLLL(ViewGroup viewGroup, TextView textView, String str) {
        if (viewGroup == null) {
            viewGroup = textView;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            viewGroup.setVisibility(0);
            textView.setText(str);
        } else {
            viewGroup.setVisibility(8);
        }
    }
}
