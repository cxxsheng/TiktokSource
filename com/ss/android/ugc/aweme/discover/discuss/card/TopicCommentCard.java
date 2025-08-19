package com.ss.android.ugc.aweme.discover.discuss.card;

import X.AbstractC887460Ykv;
import X.C0YCE;
import X.C0YCH;
import X.C0YCI;
import X.C0YQ7;
import X.C0ZHL;
import X.C862500Xll;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.mob.MobUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.aweme.DcmInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class TopicCommentCard extends AbstractC887460Ykv<C0YQ7> {
    public final ViewGroup e;
    public ItemMobParam f;
    public final C0YCE g;
    public final Lazy h;
    public final View i;
    public final C862500Xll j;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        return this.i;
    }

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this.h.getValue();
    }

    @Override // X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.f;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.j.LIZIZ();
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        DcmInfo dcmInfo;
        super.onAttachedToWindow();
        ItemMobParam itemMobParam = this.g.c;
        if (itemMobParam != null) {
            dcmInfo = itemMobParam.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParam);
        MobUtilsKt.LIZ(searchResultShowMobEvent, itemMobParam);
        searchResultShowMobEvent.LJJIJ(dcmInfo, false);
        searchResultShowMobEvent.post();
        this.j.LIZJ();
    }

    @Override // X.AbstractC887460Ykv, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.f = param;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicCommentCard(ViewGroup parent, CachalotContext context) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = parent;
        this.g = new C0YCE(context, (C0ZHL) context.LIZLLL(C0ZHL.class), 39);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 297));
        this.h = lazy;
        View itemView = ((RecyclerView.ViewHolder) lazy.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        this.i = itemView;
        this.j = new C862500Xll(this.i, new ALambdaS905S0100000_21(this, 43));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        C0YQ7 c0yq7 = (C0YQ7) obj;
        if (c0yq7 != null) {
            int bindPosition = getBindPosition();
            ItemMobParam itemMobParamLIZIZ = MobUtilsKt.LIZIZ(getContext(), bindPosition, jSONObject, getModel().getFeedModel().getLogPb());
            C0YCE c0yce = this.g;
            c0yce.a = c0yq7;
            c0yce.c = itemMobParamLIZIZ;
            c0yce.f = new ALambdaS905S0100000_21(this, 42);
            this.f = itemMobParamLIZIZ;
            ((C0YCI) this.h.getValue()).LJJII(itemMobParamLIZIZ);
            C0YCH c0ych = (C0YCH) this.h.getValue();
            c0ych.getClass();
            C0YCE c0yce2 = c0ych.b;
            c0yce2.a = c0yq7;
            c0yce2.b = bindPosition;
            c0ych.c.bind(c0ych.d.getClass(), c0ych.b);
        }
    }
}
