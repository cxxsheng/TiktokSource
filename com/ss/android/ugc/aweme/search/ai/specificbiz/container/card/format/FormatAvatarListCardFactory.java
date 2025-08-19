package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.format;

import X.AbstractC878530YRs;
import X.C1207200hPX;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.format.service.IFormatSDKService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class FormatAvatarListCardFactory extends AbstractC878530YRs<C1207200hPX> {
    public static volatile FormatAvatarListCardFactory LIZIZ;

    public static FormatAvatarListCardFactory LIZ() {
        if (LIZIZ == null) {
            synchronized (FormatAvatarListCardFactory.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FormatAvatarListCardFactory();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return "999669";
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new BaseAiWrapContentCard<C1207200hPX>(cachalotContext) { // from class: X.0hPc
            public final View i;
            public final InterfaceC1207370hPo j;

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard
            public final View LJJLIIIJJIZ() {
                return this.i;
            }

            @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
                IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                if (formatSDKService != null) {
                    formatSDKService.onSearchAvatarListCardViewAttach(this.i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2 */
            /* JADX WARN: Type inference failed for: r1v3 */
            /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
            {
                ?? next;
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
                IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                View view = (formatSDKService == null || (view = formatSDKService.getSearchAvatarListCardView(cachalotContext.LIZJ)) == null) ? new View(cachalotContext.LIZJ) : view;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -2));
                this.i = view;
                C874120YAt c874120YAt = (C874120YAt) cachalotContext.LIZLLL(C874120YAt.class);
                if (c874120YAt != null) {
                    Iterator it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC1207370hPo) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    interfaceC1207370hPo = next instanceof InterfaceC1207370hPo ? next : null;
                }
                this.j = interfaceC1207370hPo;
            }

            @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.base.BaseAiWrapContentCard, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                String strOptString;
                String copyContent;
                C1207200hPX c1207200hPX = (C1207200hPX) obj;
                if (c1207200hPX != null) {
                    IFormatSDKService formatSDKService = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                    String str2 = "";
                    if (formatSDKService != null) {
                        View view = this.i;
                        String strLIZIZ = c1207200hPX.LIZIZ();
                        if (strLIZIZ == null) {
                            strLIZIZ = "";
                        }
                        formatSDKService.bindSearchAvatarListCardView(view, strLIZIZ, c1207200hPX.c, jSONObject);
                    }
                    if (jSONObject != null) {
                        String strOptString2 = jSONObject.optString("search_id");
                        if (strOptString2 == null || (strOptString = C897660Z3h.LIZ(strOptString2)) == null) {
                            strOptString = jSONObject.optString("impr_id");
                        }
                    } else {
                        strOptString = null;
                    }
                    InterfaceC1207370hPo interfaceC1207370hPo = this.j;
                    if (interfaceC1207370hPo != null && interfaceC1207370hPo.LLLILZLLLI(strOptString)) {
                        IFormatSDKService formatSDKService2 = LiveOuterService.LLLLLLIL().getLive().getFormatSDKService();
                        if (formatSDKService2 != null && (copyContent = formatSDKService2.getCopyContent(this.i)) != null) {
                            str2 = copyContent;
                        }
                        this.j.LLLLLZIL(strOptString, getModel().getId(), str2);
                    }
                }
            }
        };
    }
}
