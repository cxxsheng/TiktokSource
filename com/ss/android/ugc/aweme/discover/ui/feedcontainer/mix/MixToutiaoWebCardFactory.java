package com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix;

import X.AbstractC878530YRs;
import Y.ACListenerS34S0200000_21;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.feedback.FeedBackCommonStyle;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class MixToutiaoWebCardFactory extends AbstractC878530YRs<SearchMixFeed> {
    public static volatile MixToutiaoWebCardFactory LIZIZ;

    public static MixToutiaoWebCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (MixToutiaoWebCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MixToutiaoWebCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "37376";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new MixBaseViewHolderCard(parent, cachalotContext) { // from class: X.0YjE
            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final void LJLJJL(SearchMixFeed searchMixFeed) {
                C886420YjF c886420YjF;
                SearchResultParam searchResultParamLJLJL;
                ItemMobParam itemMobParam;
                C887790YlS searchCardInfo;
                C887790YlS searchCardInfo2;
                C886870Yjy c886870YjyLJIILIIL;
                C886430YjG c886430YjGLIZ;
                String asString;
                String asString2;
                JsonArray asJsonArray;
                String asString3;
                Long lValueOf;
                String asString4;
                JsonElement jsonElement;
                JsonElement jsonElement2;
                JsonElement jsonElement3;
                JsonElement jsonElement4;
                JsonElement jsonElement5;
                JsonElement jsonElement6;
                if (searchMixFeed == null) {
                    return;
                }
                RecyclerView.ViewHolder holder = getHolder();
                String strLJFF = null;
                if (!(holder instanceof C886420YjF) || (c886420YjF = (C886420YjF) holder) == null || (searchResultParamLJLJL = LJLJL()) == null || (itemMobParam = this.q) == null) {
                    return;
                }
                c886420YjF.h = searchMixFeed;
                c886420YjF.r = searchResultParamLJLJL;
                c886420YjF.LJJII(itemMobParam);
                SearchMixFeed searchMixFeed2 = c886420YjF.h;
                if (searchMixFeed2 != null && (searchCardInfo2 = searchMixFeed2.getSearchCardInfo()) != null && (c886870YjyLJIILIIL = searchCardInfo2.LJIILIIL()) != null && (c886430YjGLIZ = c886870YjyLJIILIIL.LIZ()) != null) {
                    JsonObject jsonObjectLIZLLL = c886430YjGLIZ.LIZLLL();
                    if (jsonObjectLIZLLL != null && (jsonElement6 = jsonObjectLIZLLL.get("text")) != null) {
                        asString = jsonElement6.getAsString();
                    } else {
                        asString = null;
                    }
                    JsonObject jsonObjectLIZJ = c886430YjGLIZ.LIZJ();
                    if (jsonObjectLIZJ != null && (jsonElement5 = jsonObjectLIZJ.get("text")) != null) {
                        asString2 = jsonElement5.getAsString();
                    } else {
                        asString2 = null;
                    }
                    JsonObject jsonObjectLIZIZ = c886430YjGLIZ.LIZIZ();
                    if (jsonObjectLIZIZ != null && (jsonElement4 = jsonObjectLIZIZ.get("images")) != null) {
                        asJsonArray = jsonElement4.getAsJsonArray();
                    } else {
                        asJsonArray = null;
                    }
                    JsonObject jsonObjectLIZIZ2 = c886430YjGLIZ.LIZIZ();
                    if (jsonObjectLIZIZ2 != null && (jsonElement3 = jsonObjectLIZIZ2.get("site_name")) != null) {
                        asString3 = jsonElement3.getAsString();
                    } else {
                        asString3 = null;
                    }
                    JsonObject jsonObjectLIZIZ3 = c886430YjGLIZ.LIZIZ();
                    if (jsonObjectLIZIZ3 != null && (jsonElement2 = jsonObjectLIZIZ3.get("time_factor")) != null) {
                        lValueOf = Long.valueOf(jsonElement2.getAsLong());
                    } else {
                        lValueOf = null;
                    }
                    ((TextView) c886420YjF.k.getValue()).setText(asString);
                    ((TextView) c886420YjF.n.getValue()).setText(asString2);
                    if (asJsonArray != null && asJsonArray.size() > 0) {
                        if (asJsonArray == null || (jsonElement = (JsonElement) CollectionsKt___CollectionsKt.firstOrNull(asJsonArray)) == null || (asString4 = jsonElement.getAsString()) == null) {
                            asString4 = "";
                        }
                        ArrayList arrayList = new ArrayList();
                        if (asJsonArray != null) {
                            Iterator<JsonElement> it = asJsonArray.iterator();
                            while (it.hasNext()) {
                                String asString5 = it.next().getAsString();
                                Intrinsics.checkNotNullExpressionValue(asString5, "getAsString(...)");
                                arrayList.add(asString5);
                            }
                        }
                        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(asString4, arrayList));
                        lightenImageRequestBuilderLoad.into((SmartImageView) c886420YjF.f2631m.getValue());
                        lightenImageRequestBuilderLoad.display();
                        ((View) c886420YjF.l.getValue()).setVisibility(0);
                        ((ImageView) c886420YjF.f2631m.getValue()).setVisibility(0);
                    } else {
                        ((View) c886420YjF.l.getValue()).setVisibility(8);
                        ((ImageView) c886420YjF.f2631m.getValue()).setVisibility(8);
                    }
                    String strLIZ = c886430YjGLIZ.LIZ();
                    if (strLIZ != null) {
                        ((TextView) c886420YjF.o.getValue()).setText(strLIZ);
                    }
                    ((TextView) c886420YjF.p.getValue()).setText(asString3);
                    if (lValueOf != null && lValueOf.longValue() > 0) {
                        ((TextView) c886420YjF.q.getValue()).setText(C207520162h.LIZLLL(lValueOf.longValue() * 1000, c886420YjF.itemView.getContext()));
                    }
                }
                if (FeedBackCommonStyle.LIZ()) {
                    C1214150hak.LJIIIIZZ((View) c886420YjF.s.getValue(), (int) ((UIUtils.sp2px(ApplicationHolder.getApplication(), 17) - ((View) c886420YjF.s.getValue()).getLayoutParams().height) / 2));
                }
                ItemMobParam itemMobParamLJJJIL = c886420YjF.LJJJIL();
                SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(itemMobParamLJJJIL);
                searchResultShowMobEvent.LJLLI("0");
                searchResultShowMobEvent.LJZ("toutiao_web");
                searchResultShowMobEvent.LJJIJIIJI(itemMobParamLJJJIL.LJII);
                searchResultShowMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
                searchResultShowMobEvent.LJJLIIJ(Integer.valueOf(itemMobParamLJJJIL.LJIIZILJ));
                searchResultShowMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
                SearchMixFeed searchMixFeed3 = c886420YjF.h;
                if (searchMixFeed3 != null && (searchCardInfo = searchMixFeed3.getSearchCardInfo()) != null) {
                    strLJFF = searchCardInfo.LJFF();
                }
                searchResultShowMobEvent.LJLI(strLJFF);
                searchResultShowMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
                searchResultShowMobEvent.post();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c886420YjF.itemView, new ACListenerS34S0200000_21(c886420YjF, itemMobParam, 45));
                c886420YjF.h2(this.j);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext, parent, null);
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixBaseViewHolderCard
            public final RecyclerView.ViewHolder LJLJJLL(InterfaceC872300Y3t interfaceC872300Y3t, a0 a0Var, C1074360dxH c1074360dxH, SearchRecomWordModel searchRecomWordModel, C0ZHL c0zhl, Function0 positionProvider) {
                Intrinsics.checkNotNullParameter(positionProvider, "positionProvider");
                int i = C886420YjF.u;
                ViewGroup parent2 = this.z;
                ViewModelProviders.of(LJJLJ().LIZJ).get(SearchRecomWordModel.class);
                Intrinsics.checkNotNullParameter(parent2, "parent");
                return new C886420YjF(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d30c1, parent2));
            }
        };
    }
}
