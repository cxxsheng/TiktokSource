package com.bytedance.android.window.shop.home.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECWindowBaseModule extends QUIModule {
    public View a;

    public abstract View LJIIZILJ(ViewGroup viewGroup);

    public final View LJIJJLI() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    public ECWindowBaseModule(int i) {
        super(i);
    }

    public ECWindowBaseModule(Object obj) {
        super(-1);
    }

    public final View LJIJ(int i, ViewGroup viewGroup) {
        return ShoppingAsyncInflater.Companion.get(PluginResourcesKt.pluginContext(getUiManager().context(), true)).getView(i, viewGroup, false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.a == null) {
            View viewLJIIZILJ = LJIIZILJ(viewGroup);
            Intrinsics.checkNotNullParameter(viewLJIIZILJ, "<set-?>");
            this.a = viewLJIIZILJ;
        }
        return LJIJJLI();
    }
}
