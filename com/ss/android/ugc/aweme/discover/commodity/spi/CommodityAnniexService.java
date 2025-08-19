package com.ss.android.ugc.aweme.discover.commodity.spi;

import X.C885570Yhs;
import X.C889710YoY;
import X.C889900Yor;
import X.C892310Ysk;
import X.C893280YuJ;
import X.C893560Yul;
import X.InterfaceC889970Yoy;
import X.InterfaceC890160YpH;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.anniex.ICommodityAnniexService;
import com.ss.android.ugc.aweme.discover.commodity.ai.ECAiDynamicDocumentFactory;
import com.ss.android.ugc.aweme.discover.commodity.holder.anniex.ECCommodityDynamicCard;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.dynamic.ability.ecommerce.LongPressAbility;
import com.ss.android.ugc.aweme.search.dynamic.business.config.TabDynamicDocumentFactory;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class CommodityAnniexService implements ICommodityAnniexService {
    public static volatile CommodityAnniexService LIZIZ;

    public static CommodityAnniexService LIZ() {
        if (LIZIZ == null) {
            synchronized (CommodityAnniexService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new CommodityAnniexService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final C893560Yul LJJII(RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (viewHolder instanceof C893560Yul) {
            return (C893560Yul) viewHolder;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final void LJJIJIIJI(RecyclerView recyclerView, int i) {
        Object objFindViewHolderForAdapterPosition;
        InterfaceC889970Yoy interfaceC889970Yoy;
        DynamicCardContext dynamicCardContextLJIIJJI;
        Object next;
        Object obj = null;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if ((objFindViewHolderForAdapterPosition instanceof InterfaceC889970Yoy) && (interfaceC889970Yoy = (InterfaceC889970Yoy) objFindViewHolderForAdapterPosition) != null && (dynamicCardContextLJIIJJI = interfaceC889970Yoy.LJIIJJI()) != null) {
            Iterator<T> it = dynamicCardContextLJIIJJI.f12103m.LJI().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof LongPressAbility) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof LongPressAbility) {
                obj = next;
            }
            LongPressAbility longPressAbility = (LongPressAbility) obj;
            if (longPressAbility != null) {
                longPressAbility.LJIJJLI();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final ECCommodityDynamicCard LJJIIZ(DynamicDocument dynamicDocument, ECViewHolderParam eCViewHolderParam, boolean z) {
        DynamicCardContext dynamicCardContextLIZLLL;
        InterfaceC890160YpH interfaceC890160YpH;
        ECCommodityDynamicCard eCCommodityDynamicCard = null;
        if (dynamicDocument != null && (interfaceC890160YpH = dynamicDocument.i) != null) {
            dynamicCardContextLIZLLL = interfaceC890160YpH.LIZLLL();
        } else {
            dynamicCardContextLIZLLL = null;
        }
        if (z) {
            if (dynamicCardContextLIZLLL != null) {
                int i = C889900Yor.r;
                eCCommodityDynamicCard = new C889900Yor(dynamicCardContextLIZLLL, eCViewHolderParam);
                DynamicCardContext dynamicCardContext = eCCommodityDynamicCard.h;
                if (dynamicCardContext != null) {
                    dynamicCardContext.LIZIZ(Boolean.TRUE, "extra_layout_full_span");
                }
            }
        } else if (dynamicCardContextLIZLLL != null) {
            int i2 = ECCommodityDynamicCard.q;
            eCCommodityDynamicCard = new ECCommodityDynamicCard(dynamicCardContextLIZLLL, eCViewHolderParam);
            DynamicCardContext dynamicCardContext2 = eCCommodityDynamicCard.h;
            if (dynamicCardContext2 != null) {
                C892310Ysk.LIZJ(dynamicCardContext2, Boolean.FALSE);
                return eCCommodityDynamicCard;
            }
        }
        return eCCommodityDynamicCard;
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final void LJJIIZI(RecyclerView recyclerView, int i, JSONObject jSONObject) throws JSONException {
        Object objFindViewHolderForAdapterPosition;
        InterfaceC889970Yoy interfaceC889970Yoy;
        DynamicCardContext dynamicCardContextLJIIJJI;
        Object next;
        Object obj = null;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if ((objFindViewHolderForAdapterPosition instanceof InterfaceC889970Yoy) && (interfaceC889970Yoy = (InterfaceC889970Yoy) objFindViewHolderForAdapterPosition) != null && (dynamicCardContextLJIIJJI = interfaceC889970Yoy.LJIIJJI()) != null) {
            Iterator<T> it = dynamicCardContextLJIIJJI.f12103m.LJI().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C889710YoY) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C889710YoY) {
                obj = next;
            }
            C889710YoY c889710YoY = (C889710YoY) obj;
            if (c889710YoY != null) {
                c889710YoY.showSimilarProductEntrance(jSONObject);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final void LJJIJ(RecyclerView recyclerView, int i, Long l) {
        Object objFindViewHolderForAdapterPosition;
        InterfaceC889970Yoy interfaceC889970Yoy;
        DynamicCardContext dynamicCardContextLJIIJJI;
        Object next;
        Object obj = null;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if ((objFindViewHolderForAdapterPosition instanceof InterfaceC889970Yoy) && (interfaceC889970Yoy = (InterfaceC889970Yoy) objFindViewHolderForAdapterPosition) != null && (dynamicCardContextLJIIJJI = interfaceC889970Yoy.LJIIJJI()) != null) {
            Iterator<T> it = dynamicCardContextLJIIJJI.f12103m.LJI().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof LongPressAbility) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof LongPressAbility) {
                obj = next;
            }
            LongPressAbility longPressAbility = (LongPressAbility) obj;
            if (longPressAbility != null) {
                longPressAbility.LJIL(l);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final boolean LJJIII(RecyclerView recyclerView, int i, SearchAggregateCommodity searchAggregateCommodity) {
        Object objFindViewHolderForAdapterPosition;
        InterfaceC889970Yoy interfaceC889970Yoy;
        DynamicCardContext dynamicCardContextLJIIJJI;
        Object next;
        Object obj = null;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if ((objFindViewHolderForAdapterPosition instanceof InterfaceC889970Yoy) && (interfaceC889970Yoy = (InterfaceC889970Yoy) objFindViewHolderForAdapterPosition) != null && (dynamicCardContextLJIIJJI = interfaceC889970Yoy.LJIIJJI()) != null) {
            Iterator<T> it = dynamicCardContextLJIIJJI.f12103m.LJI().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof LongPressAbility) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof LongPressAbility) {
                obj = next;
            }
            LongPressAbility longPressAbility = (LongPressAbility) obj;
            if (longPressAbility != null) {
                return longPressAbility.LJIJJ(searchAggregateCommodity);
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final DynamicDocument LJJIIJ(Context context, String labelName, Fragment fragment, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (context != null) {
            return ECAiDynamicDocumentFactory.LIZ(new C893280YuJ(null, labelName, null, fragment, context, new C885570Yhs(recyclerView), false, false, null, 1989));
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.anniex.ICommodityAnniexService
    public final DynamicDocument LJJIIJZLJL(Context context, String labelName, Fragment fragment, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (context != null) {
            return TabDynamicDocumentFactory.LIZ.LIZ(new C893280YuJ(null, labelName, null, fragment, context, new C885570Yhs(recyclerView), false, false, null, 1989));
        }
        return null;
    }
}
