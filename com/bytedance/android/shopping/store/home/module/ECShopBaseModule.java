package com.bytedance.android.shopping.store.home.module;

import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.shopping.store.home.preload.resource.ECStoreResourcePreloadManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class ECShopBaseModule extends QUIModule {
    public final Fragment a;
    public View b;

    public abstract View LJIIZILJ(ViewGroup viewGroup);

    public ECShopBaseModule(int i, Fragment fragment) {
        super(i);
        this.a = fragment;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b == null) {
            View viewLJIIZILJ = LJIIZILJ(viewGroup);
            Intrinsics.checkNotNullParameter(viewLJIIZILJ, "<set-?>");
            this.b = viewLJIIZILJ;
        }
        View view = this.b;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view;
    }

    public final View LJIJ(int i, ViewGroup viewGroup) {
        Context context = PluginResourcesKt.pluginContext(getUiManager().context(), true);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = ECStoreResourcePreloadManager.LIZJ.getValue().LIZ(i, context);
        if (viewLIZ == null) {
            return ShoppingAsyncInflater.Companion.get(new ContextThemeWrapper(PluginResourcesKt.pluginContext(context, true), R.style.__res_0x7f12046b)).getView(i, viewGroup, false);
        }
        return viewLIZ;
    }
}
