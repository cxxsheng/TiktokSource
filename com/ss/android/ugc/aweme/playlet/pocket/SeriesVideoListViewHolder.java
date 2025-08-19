package com.ss.android.ugc.aweme.playlet.pocket;

import X.AbstractC1697830uAs;
import X.AbstractC1697850uAu;
import X.C1698990uCk;
import X.C510680Jtf;
import X.InterfaceC1362450lRw;
import X.InterfaceC1696870u9K;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.experiment.SeriesPaymentLogoStyleExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SeriesVideoListViewHolder extends AbstractC1697850uAu {
    public final List<InterfaceC1362450lRw> h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11641m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public Aweme r;

    public final ConstraintLayout l2() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    public final DmtTextView m2() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView o2() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DmtTextView p2() {
        Object value = this.f11641m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final DuxTextView q2() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final void k2() {
        String uid;
        User author;
        C1698990uCk.LIZIZ().LIZJ(q2(), this.r);
        if (SeriesPaymentLogoStyleExperiment.LIZ()) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
            Aweme aweme = this.r;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!iAccountUserServiceUserService.isMe(uid)) {
                ViewExtensionsKt.makeGone(l2());
            }
        }
    }

    @Override // X.AbstractC1697830uAs
    public final void h2() {
        m2().setTextColor(this.f);
        o2().setTextColor(this.g);
        p2().setTextColor(this.g);
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Drawable drawableMutate = ((ImageView) value).getDrawable().mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, this.g);
        Object value2 = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        ((AppCompatImageView) value2).setImageDrawable(drawableMutate);
    }

    public final void r2(boolean z) {
        ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (z) {
            marginLayoutParams.height = -2;
            marginLayoutParams.width = -1;
            this.itemView.setVisibility(0);
        } else {
            this.itemView.setVisibility(8);
            marginLayoutParams.height = 0;
            marginLayoutParams.width = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.itemView, marginLayoutParams);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b6 A[PHI: r4
      0x02b6: PHI (r4v3 com.ss.ugc.aweme.EntertainmentItemLabel) = (r4v2 com.ss.ugc.aweme.EntertainmentItemLabel), (r4v5 com.ss.ugc.aweme.EntertainmentItemLabel) binds: [B:111:0x02b2, B:84:0x0207] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    @Override // X.AbstractC1697830uAs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(com.ss.android.ugc.aweme.feed.model.Aweme r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.pocket.SeriesVideoListViewHolder.j2(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    @Override // X.AbstractC1697830uAs
    public final void i2(View view, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.i2(view, z);
        if (z) {
            str = "已选中, ";
        } else {
            str = "";
        }
        if (ViewExtensionsKt.isVisibile(q2())) {
            View view2 = this.itemView;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append((Object) q2().getText());
            sb.append(", ");
            sb.append((Object) m2().getText());
            sb.append(", ");
            sb.append((Object) p2().getText());
            sb.append(", ");
            sb.append((Object) o2().getText());
            view2.setContentDescription(StringBuilderCache.release(sb));
            return;
        }
        View view3 = this.itemView;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append((Object) m2().getText());
        sb2.append(", ");
        sb2.append((Object) p2().getText());
        sb2.append(", ");
        sb2.append((Object) o2().getText());
        view3.setContentDescription(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SeriesVideoListViewHolder(final View view, List<? extends InterfaceC1362450lRw> onItemClickListeners, final InterfaceC1696870u9K<Aweme, SeriesFlowDataSet, SeriesViewModel> pocketContext) {
        new AbstractC1697830uAs<SeriesFlowDataSet, SeriesViewModel>(view, pocketContext) { // from class: X.0uAu
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view, pocketContext);
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(pocketContext, "pocketContext");
            }
        };
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onItemClickListeners, "onItemClickListeners");
        Intrinsics.checkNotNullParameter(pocketContext, "pocketContext");
        this.h = onItemClickListeners;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 956));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 615));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(view, 544));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 957));
        this.f11641m = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 960));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 959));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 958));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(view, 616));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(view, 961));
        ((SeriesViewModel) pocketContext.getViewModel()).C1.observeForever(new C510680Jtf(new ALambdaS917S0100000_33(this, 569)));
        ((SeriesViewModel) pocketContext.getViewModel()).H1.observeForever(new C510680Jtf(new ALambdaS917S0100000_33(this, 570)));
    }
}
