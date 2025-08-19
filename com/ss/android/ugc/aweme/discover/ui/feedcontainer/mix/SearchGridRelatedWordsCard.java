package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC887460Ykv;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchGridRelatedWordsCard extends AbstractC887460Ykv<SearchAwemeFeed> {
    public static ItemMobParam g;
    public final Lazy e;
    public final Lazy f;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this.e.getValue();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = g;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        View itemView = ((RecyclerView.ViewHolder) this.e.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchGridRelatedWordsCard(ViewGroup parent, CachalotContext cachalotContext) {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(parent, 597));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 159));
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0196  */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r20, org.json.JSONObject r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchGridRelatedWordsCard.onBindData(java.lang.Object, org.json.JSONObject):void");
    }
}
