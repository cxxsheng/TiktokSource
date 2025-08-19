package com.ss.android.ugc.aweme.mix.view;

import X.C2287631EZi;
import X.C2287831Ea2;
import X.InterfaceC2287771EZw;
import android.content.Context;
import android.view.View;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class CompilationRefreshView implements InterfaceC2287771EZw {
    public final Context a;
    public final Lazy b;

    @Override // X.InterfaceC2287771EZw
    public final void LIZ(float f, int i, int i2, boolean z, int i3) {
    }

    @Override // X.InterfaceC2287771EZw
    public final boolean LJ() {
        return false;
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIIIZZ(float f, int i, int i2) {
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIIJ(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILIIL(RefreshLayout refreshLayout, int i, int i2) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
    }

    @Override // X.InterfaceC2287771EZw
    public final void LJIILJJIL(C2287631EZi kernel, int i, int i2) {
        Intrinsics.checkNotNullParameter(kernel, "kernel");
    }

    @Override // X.InterfaceC2287771EZw
    public final int LJIILL(SmartRefreshLayout refreshLayout, boolean z) {
        Intrinsics.checkNotNullParameter(refreshLayout, "refreshLayout");
        return LivePhotoEditExperiments.DEFAULT;
    }

    @Override // X.InterfaceC2287771EZw
    public final void setPrimaryColors(int... colors) {
        Intrinsics.checkNotNullParameter(colors, "colors");
    }

    @Override // X.InterfaceC2287771EZw
    public final C2287831Ea2 getSpinnerStyle() {
        C2287831Ea2 Translate = C2287831Ea2.LIZJ;
        Intrinsics.checkNotNullExpressionValue(Translate, "Translate");
        return Translate;
    }

    @Override // X.InterfaceC2287771EZw
    public final View getView() {
        return (View) this.b.getValue();
    }

    public CompilationRefreshView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 578));
    }
}
