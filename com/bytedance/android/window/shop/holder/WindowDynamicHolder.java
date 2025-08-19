package com.bytedance.android.window.shop.holder;

import X.AbstractC616920O1n;
import X.C0NOU;
import X.C0O06;
import X.C0O07;
import X.C0O0D;
import X.C605410Ni4;
import X.C611580Ns1;
import X.C614920NxP;
import X.C616450Nzs;
import X.C616500Nzx;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowDynamicHolder extends C0NOU<C611580Ns1> {

    public static final class DynamicPresenter extends ECWindowHolderBasePresenter {
        public View c;
        public C611580Ns1 d;
        public final C0O07 e;
        public final Lazy f;
        public C616450Nzs g;

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onUnBind() {
            C614920NxP c614920NxP;
            super.onUnBind();
            Object value = this.f.getValue();
            C616450Nzs c616450Nzs = this.g;
            C611580Ns1 c611580Ns1 = this.d;
            C0O0D c0o0d = null;
            if (c611580Ns1 != null) {
                c614920NxP = c611580Ns1.l;
            } else {
                c614920NxP = null;
            }
            value.getClass();
            C616500Nzx.LIZIZ(c616450Nzs, c614920NxP);
            C616450Nzs c616450Nzs2 = this.g;
            C611580Ns1 c611580Ns12 = this.d;
            if (c611580Ns12 != null) {
                c0o0d = c611580Ns12.k;
            }
            if (c616450Nzs2 != null && c0o0d != null) {
                this.e.LIZJ(c616450Nzs2, c0o0d);
            }
        }

        public DynamicPresenter(Fragment fragment) {
            C0O06 c0o06LIZ;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            ArrayList arrayList = new ArrayList();
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            if (WindowConstDef.LJIJ) {
                c0o06LIZ = C0O06.c.LIZ(fragment);
            } else {
                c0o06LIZ = null;
            }
            this.e = new C0O07(arrayList, c0o06LIZ);
            this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 551));
        }

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onBind(QModel qModel) {
            C611580Ns1 c611580Ns1;
            ViewGroup viewGroup;
            C611580Ns1 c611580Ns12;
            if (qModel instanceof C611580Ns1) {
                c611580Ns1 = (C611580Ns1) qModel;
            } else {
                c611580Ns1 = null;
            }
            this.d = c611580Ns1;
            View view = getView();
            if (!(view instanceof ViewGroup) || (viewGroup = (ViewGroup) view) == null || (c611580Ns12 = this.d) == null) {
                return;
            }
            if (viewGroup.getChildCount() == 0) {
                AbstractC616920O1n<? extends View, ?> abstractC616920O1n = c611580Ns12.j;
                Context context = getView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                View viewLIZLLL = abstractC616920O1n.LIZLLL(context, false);
                viewGroup.addView(viewLIZLLL);
                this.c = viewLIZLLL;
                this.g = new C616450Nzs(viewLIZLLL);
            }
            C616450Nzs c616450Nzs = this.g;
            C0O0D c0o0d = c611580Ns12.k;
            if (c616450Nzs != null && c0o0d != null) {
                this.e.LIZIZ(c616450Nzs, c0o0d);
            }
            C616450Nzs c616450Nzs2 = this.g;
            C614920NxP c614920NxP = c611580Ns12.l;
            if (c616450Nzs2 != null && c614920NxP != null) {
                ((C616500Nzx) this.f.getValue()).LIZ(c616450Nzs2, c614920NxP);
            }
        }
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new DynamicPresenter(fragment);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowDynamicHolder(Fragment fragment) {
        super(fragment, new FrameLayout(fragment.requireContext()));
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
