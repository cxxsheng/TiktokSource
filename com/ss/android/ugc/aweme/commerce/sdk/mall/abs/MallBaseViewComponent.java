package com.ss.android.ugc.aweme.commerce.sdk.mall.abs;

import X.C582920Mmt;
import X.InterfaceC202376140l;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class MallBaseViewComponent<VM extends ViewModel, M extends C582920Mmt> extends MallBaseComponent<VM, M> implements InterfaceC202376140l {
    public View b;
    public View c;

    @Override // X.InterfaceC202376140l
    public View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return null;
    }

    @Override // X.InterfaceC202376140l
    public final void LJLI(View holder) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.b = holder;
        if ((holder instanceof ViewGroup) && (viewGroup = (ViewGroup) holder) != null) {
            this.c = LJJJIL(viewGroup);
        }
    }
}
