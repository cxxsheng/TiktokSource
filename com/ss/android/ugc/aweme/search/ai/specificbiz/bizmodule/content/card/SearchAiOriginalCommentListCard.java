package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.card;

import X.C0ZHL;
import X.C1190750gz0;
import X.C1200500hEj;
import X.C777702u4;
import X.InterfaceC879560YVr;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes15.dex */
public final class SearchAiOriginalCommentListCard extends AbstractCachalotCard<C777702u4> {
    public final ViewGroup e;
    public final Lazy f;

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final View getView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // com.ss.ugc.android.cachalot.common.renderpipeline.AbstractCachalotCard, X.AbstractC893690Yuy, com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onAttachedToWindow() {
        final C0ZHL c0zhl = (C0ZHL) getContext().LIZLLL(C0ZHL.class);
        if (c0zhl == null) {
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eag);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0YVs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    Object next;
                    FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getView(), R.id.eag);
                    if (frameLayout != null) {
                        Iterator<T> it = c0zhl.LIZLLL.LIZIZ().iterator();
                        while (true) {
                            obj = null;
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
                            obj = next;
                        }
                        InterfaceC879560YVr interfaceC879560YVr = (InterfaceC879560YVr) obj;
                        if (interfaceC879560YVr != null) {
                            interfaceC879560YVr.LLLZL(frameLayout);
                        }
                    }
                }
            }, 50L);
        }
        super.onAttachedToWindow();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchAiOriginalCommentListCard(CachalotContext context, ViewGroup parent) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.e = parent;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS526S0200000_1(context, this, 46));
    }

    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    public final void onBindData(Object obj, JSONObject jSONObject) {
        FrameLayout frameLayout;
        Object obj2;
        Object next;
        C0ZHL c0zhl = (C0ZHL) getContext().LIZLLL(C0ZHL.class);
        if (c0zhl != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eag)) != null) {
            boolean zLIZLLL = C1190750gz0.LIZLLL();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.eae);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                if (zLIZLLL) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext().LIZJ, R.color.__res_0x7f060004));
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f085385);
                    ViewUtilsKt.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitExtKt.LIZIZ(8), 0, UnitExtKt.LIZIZ(8), UnitExtKt.LIZIZ(12));
                }
            }
            C1200500hEj.LIZIZ("SearchAiContentCommentListCard", "初始化评论列表卡片");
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
                interfaceC879560YVr.LLLZL(frameLayout);
            }
            C1200500hEj.LIZIZ("SearchAiContentCommentListCard", "评论列表卡片初始化完成");
        }
    }
}
