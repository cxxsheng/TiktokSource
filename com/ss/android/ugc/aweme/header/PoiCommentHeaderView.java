package com.ss.android.ugc.aweme.header;

import X.InterfaceC1057970dWq;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.widgets.header.TopBarBusinessType;
import com.ss.android.ugc.aweme.poi.model.Address;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiCommentHeaderView extends AbsPoiCommentHeaderView {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10341t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final int LJIIIIZZ() {
        return R.layout.__res_0x7f0d1f1c;
    }

    @Override // com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    public final TopBarBusinessType LJIIJ() {
        return TopBarBusinessType.POI;
    }

    public final View LJJIJIIJIL() {
        return (View) this.B.getValue();
    }

    public final TextView LJJIJIL() {
        return (TextView) this.A.getValue();
    }

    public final TextView LJJIJL() {
        return (TextView) this.C.getValue();
    }

    public final DmtTextView LJJIJLIJ() {
        return (DmtTextView) this.w.getValue();
    }

    public final DmtTextView LJJIL() {
        return (DmtTextView) this.y.getValue();
    }

    public final View LJJIZ() {
        return (View) this.x.getValue();
    }

    public final DmtTextView LJJJ() {
        return (DmtTextView) this.v.getValue();
    }

    public final TextView LJJJI() {
        return (TextView) this.E.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x055c  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0590  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x05a4  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05c6  */
    @Override // com.ss.android.ugc.aweme.header.AbsPoiCommentHeaderView, com.ss.android.ugc.aweme.comment.widgets.header.AbsCommentHeaderView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 1540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.header.PoiCommentHeaderView.LIZIZ():void");
    }

    public static boolean LJJJIL(PoiStruct poiStruct) {
        Address address = poiStruct.address;
        if (address == null) {
            return true;
        }
        Intrinsics.checkNotNull(address);
        String city = address.getCity();
        if (city == null || city.length() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiCommentHeaderView(Context context, ViewGroup view, InterfaceC1057970dWq interfaceC1057970dWq) {
        super(context, view, interfaceC1057970dWq);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 256));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 262));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 263));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 261));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 271));
        this.f10341t = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 259));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 266));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 270));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 267));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 269));
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 268));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 260));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 264));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 257));
        this.C = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 265));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 258));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 272));
    }
}
