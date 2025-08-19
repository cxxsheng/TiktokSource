package com.ss.android.ugc.aweme.search.performance;

import X.C0QLV;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.INitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchMixVideoCardLayoutExternalPreloadCount;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SearchPerformanceHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(541));

    public static void LIZLLL() {
        int iIntValue = ((Number) SearchMixVideoCardLayoutExternalPreloadCount.LIZ.getValue()).intValue();
        if (iIntValue <= 0) {
            return;
        }
        Nita nita = Nita.INSTANCE;
        if (nita.hasNitaView("search_video_card_layout") || TiktokSkinHelper.systemNightMode()) {
            return;
        }
        nita.addNitaView(new AbsGlobalNitaView() { // from class: X.0cWo
            @Override // com.bytedance.nita.api.INitaView
            public final int theme() {
                return 0;
            }

            @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
            public final String viewTag() {
                return "search_video_card_layout";
            }

            @Override // com.bytedance.nita.api.INitaView
            public final NitaSchdulerType schdulerType() {
                return NitaSchdulerType.AT_ONCE;
            }

            @Override // com.bytedance.nita.api.INitaView
            public final int[] layoutResIds() {
                if (C862290XlQ.LIZ) {
                    return CollectionsKt___CollectionsKt.toIntArray(SearchInternal.LIZIZ());
                }
                return CollectionsKt___CollectionsKt.toIntArray(SearchInternal.LIZ(true));
            }
        });
        nita.preCreateView("search_video_card_layout", iIntValue, null);
    }

    public static int LIZ(View view) {
        ViewGroup viewGroup;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int screenWidth;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        } else {
            marginLayoutParams = null;
        }
        int paddingLeft = 0;
        if (marginLayoutParams != null) {
            paddingLeft = 0 - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        while (true) {
            if (viewGroup != null && !(viewGroup instanceof RecyclerView)) {
                ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                } else {
                    marginLayoutParams2 = null;
                }
                if (viewGroup.getLayoutParams().width <= 0) {
                    if (marginLayoutParams2 != null) {
                        paddingLeft = (paddingLeft - marginLayoutParams2.leftMargin) - marginLayoutParams2.rightMargin;
                    }
                    paddingLeft -= viewGroup.getPaddingLeft() + viewGroup.getPaddingRight();
                    ViewParent parent2 = viewGroup.getParent();
                    if (parent2 instanceof ViewGroup) {
                        viewGroup = (ViewGroup) parent2;
                    } else {
                        viewGroup = null;
                        break;
                    }
                } else {
                    break;
                }
            } else {
                break;
            }
        }
        if (viewGroup instanceof RecyclerView) {
            screenWidth = viewGroup.getWidth();
        } else if (viewGroup != null && viewGroup.getLayoutParams().width > 0) {
            screenWidth = viewGroup.getLayoutParams().width;
        } else {
            screenWidth = UIUtils.getScreenWidth(view.getContext());
        }
        return paddingLeft + screenWidth;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static View LIZIZ(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJ = LJ(i, context);
        if (viewLJ != null) {
            return viewLJ;
        }
        if (context instanceof C0QLV) {
            return ((C0QLV) context).getInflater().LIZ(i);
        }
        return null;
    }

    public static View LJ(int i, Context context) {
        if (((Number) SearchMixVideoCardLayoutExternalPreloadCount.LIZ.getValue()).intValue() > 0 && (context instanceof Activity)) {
            Nita nita = Nita.INSTANCE;
            if (nita.hasNitaView("search_video_card_layout")) {
                INitaView nitaView = nita.getNitaView("search_video_card_layout");
                Intrinsics.checkNotNull(nitaView, "null cannot be cast to non-null type com.bytedance.nita.api.AbsGlobalNitaView");
                return ((AbsGlobalNitaView) nitaView).getReuseViewWithActvity(i, (Activity) context, true);
            }
        }
        return null;
    }

    public static View LIZJ(int i, ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewLJ = LJ(i, context);
        if (viewLJ == null) {
            if (container.getContext() instanceof C0QLV) {
                Object context2 = container.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ainflate.AsyncInflaterOwner");
                return ((C0QLV) context2).getInflater().LIZ(i);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(container.getContext()), i, container, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        }
        return viewLJ;
    }
}
