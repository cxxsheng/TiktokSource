package com.ss.android.ugc.aweme.discover.discuss.card;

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
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.aweme.DcmInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class TopicCommentCardV1 extends SearchCommonCard<C0YQ7> {
    public final C0YCE A;
    public final Lazy B;
    public final C862500Xll C;
    public final ViewGroup z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this.B.getValue();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.InterfaceC869950Xxm
    public final ItemMobParam LJJJIL() {
        ItemMobParam itemMobParam = this.q;
        if (itemMobParam == null) {
            ItemMobParam.LJLIL.getClass();
            return new ItemMobParam();
        }
        return itemMobParam;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        View itemView = ((RecyclerView.ViewHolder) this.B.getValue()).itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onViewRecycled() throws JSONException {
        super.onViewRecycled();
        C0YCH c0ych = (C0YCH) this.B.getValue();
        c0ych.c.unbind(c0ych.d.getClass());
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        DcmInfo dcmInfo;
        super.onAttachedToWindow();
        ItemMobParam itemMobParam = this.A.c;
        if (itemMobParam != null) {
            dcmInfo = itemMobParam.LJJZZIII;
        } else {
            dcmInfo = null;
        }
        SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParam);
        MobUtilsKt.LIZ(searchResultShowMobEvent, itemMobParam);
        searchResultShowMobEvent.LJJIJ(dcmInfo, false);
        searchResultShowMobEvent.post();
        this.C.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard, X.AbstractC887460Ykv, X.InterfaceC869950Xxm
    public final void LJJII(ItemMobParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.q = param;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopicCommentCardV1(ViewGroup parent, CachalotContext context) {
        super(parent, context);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = parent;
        this.A = new C0YCE(context, (C0ZHL) context.LIZLLL(C0ZHL.class), 39);
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 298));
        this.C = new C862500Xll(getView(), new ALambdaS905S0100000_21(this, 45));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        C0YQ7 c0yq7 = (C0YQ7) obj;
        if (c0yq7 != null) {
            int bindPosition = getBindPosition();
            ItemMobParam itemMobParamLIZIZ = MobUtilsKt.LIZIZ(getContext(), bindPosition, jSONObject, getModel().getFeedModel().getLogPb());
            C0YCE c0yce = this.A;
            c0yce.a = c0yq7;
            c0yce.c = itemMobParamLIZIZ;
            c0yce.f = new ALambdaS905S0100000_21(this, 44);
            this.q = itemMobParamLIZIZ;
            ((C0YCI) this.B.getValue()).LJJII(itemMobParamLIZIZ);
            C0YCH c0ych = (C0YCH) this.B.getValue();
            c0ych.getClass();
            C0YCE c0yce2 = c0ych.b;
            c0yce2.a = c0yq7;
            c0yce2.b = bindPosition;
            c0ych.c.bind(c0ych.d.getClass(), c0ych.b);
        }
    }
}
