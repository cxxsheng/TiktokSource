package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card;

import X.AbstractC878530YRs;
import X.C777702u4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class SearchAiOriginalFastCommentCardFactory extends AbstractC878530YRs<C777702u4> {
    public static volatile SearchAiOriginalFastCommentCardFactory LIZJ;
    public final String LIZIZ = "848298";

    public static SearchAiOriginalFastCommentCardFactory LIZ() {
        if (LIZJ == null) {
            synchronized (SearchAiOriginalFastCommentCardFactory.class) {
                if (LIZJ == null) {
                    LIZJ = new SearchAiOriginalFastCommentCardFactory();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final String getCardType() {
        return this.LIZIZ;
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard.IFactory
    public final CachalotCard<?> createRenderableCard(final CachalotContext cachalotContext, final ViewGroup parent, String str) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new AbstractCachalotCard<C777702u4>(cachalotContext, parent) { // from class: X.0YVq
            public final ViewGroup e;
            public ConstraintLayout f;

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final View getView() throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext().LIZJ), R.layout.__res_0x7f0d2ee3, this.e, false);
                if (this.f == null) {
                    this.f = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iac);
                }
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(cachalotContext);
                Intrinsics.checkNotNullParameter(cachalotContext, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                this.e = parent;
            }

            @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
            public final void onBindData(Object obj, JSONObject jSONObject) {
                Object obj2;
                Object next;
                C0ZHL c0zhl = (C0ZHL) getContext().LIZLLL(C0ZHL.class);
                if (c0zhl != null && this.f != null) {
                    boolean zLIZLLL = C1190750gz0.LIZLLL();
                    C1200500hEj.LIZIZ("SearchAiContentFastCommentCard", "初始化评论区顶部的快速评论区");
                    ConstraintLayout constraintLayout = this.f;
                    if (constraintLayout != null) {
                        if (zLIZLLL) {
                            constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext().LIZJ, R.color.__res_0x7f060004));
                        } else {
                            constraintLayout.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext().LIZJ, R.color.__res_0x7f060114));
                            ConstraintLayout constraintLayout2 = this.f;
                            Intrinsics.checkNotNull(constraintLayout2);
                            ViewExtensionFunctionsKt.setMargin(constraintLayout2, UnitExtKt.LIZIZ(8), UnitExtKt.LIZIZ(0), UnitExtKt.LIZIZ(8), 0);
                        }
                    }
                    Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                    while (true) {
                        obj2 = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof InterfaceC879560YVr) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (next instanceof InterfaceC879560YVr) {
                        obj2 = next;
                    }
                    InterfaceC879560YVr interfaceC879560YVr = (InterfaceC879560YVr) obj2;
                    if (interfaceC879560YVr != null) {
                        ConstraintLayout constraintLayout3 = this.f;
                        Intrinsics.checkNotNull(constraintLayout3);
                        interfaceC879560YVr.LJJLJ(constraintLayout3);
                    }
                }
            }
        };
    }
}
