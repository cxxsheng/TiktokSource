package com.bytedance.android.livesdk.livecommerce.iron.category;

import X.C2345731GlE;
import X.C321390Cc2;
import X.InterfaceC2345951Gla;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class CategoryViewHolder extends RecyclerView.ViewHolder {
    public final C2345731GlE a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryViewHolder(C2345731GlE categoryView) {
        super(categoryView);
        Intrinsics.checkNotNullParameter(categoryView, "categoryView");
        this.a = categoryView;
    }

    public final void h2(PromotionCategory category, int i, String str, InterfaceC2345951Gla interfaceC2345951Gla, Function0<Unit> clickListener) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        C2345731GlE c2345731GlE = this.a;
        c2345731GlE.getClass();
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null) {
            eCLocalService.injectUIInfo(c2345731GlE, category);
        }
        c2345731GlE.e = str;
        c2345731GlE.f = interfaceC2345951Gla;
        c2345731GlE.g = category;
        c2345731GlE.a.setText(category.getName());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(category.getName());
        Context context = c2345731GlE.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sb.append(PluginResourcesKt.string(context, R.string.__res_0x7f112746));
        c2345731GlE.setContentDescription(StringBuilderCache.release(sb));
        c2345731GlE.LIZJ(i);
        c2345731GlE.LIZ(category.getSelected());
        if (category.getSelected()) {
            c2345731GlE.LIZIZ(true, true);
        }
        C321390Cc2.LIZIZ(c2345731GlE, null, null, new ALambdaS888S0100000_4(clickListener, (Function0<Unit>) 53));
    }
}
