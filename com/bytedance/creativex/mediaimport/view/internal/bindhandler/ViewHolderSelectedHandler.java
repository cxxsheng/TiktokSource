package com.bytedance.creativex.mediaimport.view.internal.bindhandler;

import X.C1FV6;
import X.C1FVL;
import X.C1FVM;
import X.InterfaceC547080LQx;
import X.InterfaceC568000M9j;
import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class ViewHolderSelectedHandler<DATA> implements C1FV6<DATA, C1FVM>, InterfaceC547080LQx<DATA> {
    public final View a;
    public final Lazy b;

    /* loaded from: classes44.dex */
    public static class Duplicated extends C1FVL {
        public final Lazy d;

        @Override // com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler
        public final void LJFF() {
            ((View) this.d.getValue()).setVisibility(8);
        }

        @Override // com.bytedance.creativex.mediaimport.view.internal.bindhandler.ViewHolderSelectedHandler
        public final void LJ(int i) {
            ((View) this.d.getValue()).setVisibility(0);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Duplicated(View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS573S0200000_48(this, itemView, 1));
            LIZLLL().setBackgroundResource(R.drawable.__res_0x7f085f2a);
        }
    }

    public final TextView LIZLLL() {
        return (TextView) this.b.getValue();
    }

    public void LJFF() {
        LIZLLL().setBackgroundResource(R.drawable.__res_0x7f085f14);
    }

    public void LJ(int i) {
        LIZLLL().setBackgroundResource(R.drawable.__res_0x7f085f25);
    }

    public ViewHolderSelectedHandler(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = itemView;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50((ViewHolderSelectedHandler) this, 80));
    }

    @Override // X.C1FV6
    public final void LIZ(int i, InterfaceC568000M9j interfaceC568000M9j, Object obj) {
        C1FVM state = (C1FVM) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        TextView target = LIZLLL();
        boolean zIsSelected = state.LIZLLL().isSelected();
        Intrinsics.checkNotNullParameter(target, "target");
        if (zIsSelected) {
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f114db6));
        } else {
            target.setContentDescription(target.getContext().getResources().getString(R.string.__res_0x7f114db7));
        }
        if (state.LIZLLL().isSelected()) {
            LJ(state.LJI());
        } else {
            LJFF();
        }
    }
}
