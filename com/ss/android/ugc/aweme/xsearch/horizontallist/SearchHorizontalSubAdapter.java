package com.ss.android.ugc.aweme.xsearch.horizontallist;

import X.AbstractC1023460cdB;
import X.AbstractC873230Y7i;
import X.C010W;
import X.C0Y11;
import X.C0YD0;
import X.C0YSS;
import X.C1220080hkJ;
import X.C146700aU;
import X.C876030YIc;
import X.C885120Yh9;
import X.C885200YhH;
import X.C885570Yhs;
import X.C888920YnH;
import X.C889060YnV;
import X.C892310Ysk;
import X.InterfaceC872300Y3t;
import X.InterfaceC885490Yhk;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.dynamic.business.vh.SearchHorizontalCard;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ui.GenericViewHierarchy;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS36S0001000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchHorizontalSubAdapter extends AbstractC873230Y7i implements InterfaceC885490Yhk {
    public final Context d;
    public final a0 e;
    public C885120Yh9 f;
    public final Lazy g;
    public int h;
    public final Map<String, Integer> i;
    public ItemMobParam j;
    public List<C885200YhH> k;

    @Override // X.AbstractC873230Y7i, X.C0Y11
    public final void jb() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.k.size();
    }

    @Override // X.AbstractC873230Y7i, X.InterfaceC873490Y8i
    public final void LJIIIIZZ() {
        if (!LLLLLIL()) {
            return;
        }
        LLLLJI(AFLambdaS379S0000000_21.get$arr$(113));
    }

    @Override // X.AbstractC873230Y7i, X.InterfaceC873490Y8i
    public final void LJJLI() {
        if (!LLLLLIL()) {
            return;
        }
        LLLLJI(AFLambdaS379S0000000_21.get$arr$(114));
    }

    public final boolean LLLLL() {
        LynxContext lynxContext;
        HashMap contextData;
        Context context = this.d;
        Object obj = null;
        if ((context instanceof LynxContext) && (lynxContext = (LynxContext) context) != null && (contextData = lynxContext.getContextData()) != null) {
            obj = contextData.get("__search_card_context__");
        }
        return obj instanceof DynamicCardContext;
    }

    public final boolean LLLLLIL() {
        if (this.a.getLayoutManager() == null || this.a.getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC873230Y7i, X.InterfaceC873490Y8i
    public final void pauseAll() {
        if (!LLLLLIL()) {
            return;
        }
        LLLLJI(AFLambdaS379S0000000_21.get$arr$(115));
    }

    @Override // X.InterfaceC885490Yhk
    public final void LJJIJIL(int i) {
        LLLLJI(new ALambdaS36S0001000_21(i, 2));
    }

    @Override // X.AbstractC873230Y7i, X.C0Y11
    public final void IU(Aweme aweme) {
        View view;
        C0YSS c0yssLIZ;
        Object parent = this.a.getParent();
        if ((parent instanceof View) && (view = (View) parent) != null && (c0yssLIZ = C1220080hkJ.LIZ(view)) != null) {
            C0Y11 c0y11 = c0yssLIZ.LIZJ;
            if (c0y11 != null) {
                c0y11.IU(aweme);
                return;
            }
            return;
        }
        SearchMediaCenter.LIZ.LJIIL();
    }

    @Override // X.AbstractC873230Y7i
    public final Aweme LLLLIL(int i) {
        Integer awemeIndex;
        LynxSearchHorizontalCardData lynxSearchHorizontalCardData = this.k.get(i).LIZ;
        if (lynxSearchHorizontalCardData == null || (awemeIndex = lynxSearchHorizontalCardData.getAwemeIndex()) == null || awemeIndex.intValue() == -1) {
            return null;
        }
        return this.k.get(i).LIZJ.get(Math.min(r2.size() - 1, awemeIndex.intValue()));
    }

    public final void LLLLJI(Function1<? super C0YD0, ? extends Object> function1) {
        C0YD0 c0yd0;
        List<Integer> list;
        C885120Yh9 c885120Yh9 = this.f;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null && (list = c0yd0.LJIIIIZZ) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((Number) next).intValue());
                if (c0yd0LIZIZ != null) {
                    function1.invoke(c0yd0LIZIZ);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        String cardName;
        Integer num;
        LynxSearchHorizontalCardData lynxSearchHorizontalCardData = this.k.get(i).LIZ;
        if (lynxSearchHorizontalCardData != null && (cardName = lynxSearchHorizontalCardData.getCardName()) != null) {
            if (((HashMap) this.i).containsKey(cardName) && (num = (Integer) ((HashMap) this.i).get(cardName)) != null) {
                return num.intValue();
            }
            int i2 = this.h + 1;
            this.h = i2;
            ((HashMap) this.i).put(cardName, Integer.valueOf(i2));
            return i2;
        }
        return -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.content.Context, java.lang.Object] */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        AbstractC1023460cdB<?, ?> abstractC1023460cdB;
        C0YD0 c0yd0;
        Object obj;
        DynamicCardContext dynamicCardContext;
        LynxContext lynxContext;
        HashMap contextData;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C885570Yhs c885570Yhs = null;
        if (LLLLL()) {
            int i2 = SearchHorizontalCard.q;
            ?? context = this.d;
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z = context instanceof LynxContext;
            if (z && (lynxContext = (LynxContext) context) != null && (contextData = lynxContext.getContextData()) != null) {
                obj = contextData.get("__search_card_context__");
            } else {
                obj = null;
            }
            if ((obj instanceof DynamicCardContext) && (dynamicCardContext = (DynamicCardContext) obj) != null) {
                System.currentTimeMillis();
                DynamicCardContext dynamicCardContextLIZLLL = dynamicCardContext.f.LIZLLL();
                C892310Ysk.LIZJ(dynamicCardContextLIZLLL, Boolean.FALSE);
                dynamicCardContextLIZLLL.o = new GenericViewHierarchy(dynamicCardContextLIZLLL);
                dynamicCardContextLIZLLL.j.LJIIIIZZ = false;
                SearchHorizontalCard searchHorizontalCard = new SearchHorizontalCard(dynamicCardContextLIZLLL);
                System.currentTimeMillis();
                return searchHorizontalCard;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("current Context not be null!! context: ");
            if (z) {
                c885570Yhs = context;
            }
            sb.append(c885570Yhs);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        int i3 = C889060YnV.o;
        RecyclerView recyclerView = this.a;
        C885120Yh9 c885120Yh9 = this.f;
        if (c885120Yh9 != null && (c0yd0 = c885120Yh9.LIZ) != null) {
            abstractC1023460cdB = c0yd0.LJIIJ;
        } else {
            abstractC1023460cdB = null;
        }
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (C010W.LIZ) {
            c885570Yhs = new C885570Yhs(recyclerView);
        }
        Lazy lazy = SearchTools.LIZ;
        Context contextLJIIIIZZ = SearchTools.LJIIIIZZ(parent.getContext());
        if (contextLJIIIIZZ == null) {
            contextLJIIIIZZ = parent.getContext();
        }
        Intrinsics.checkNotNull(contextLJIIIIZZ);
        return new C889060YnV(recyclerView, c885570Yhs, C888920YnH.LIZ(contextLJIIIIZZ, 2), abstractC1023460cdB);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03dd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x03ff  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r26, int r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchHorizontalSubAdapter(Context context, SearchHorizontalSubHolder listener, InterfaceC872300Y3t mContainerStatusProvider, a0 mScrollStateManager, RecyclerView mRecyclerView, C885120Yh9 c885120Yh9) {
        super(mRecyclerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mContainerStatusProvider, "mContainerStatusProvider");
        Intrinsics.checkNotNullParameter(mScrollStateManager, "mScrollStateManager");
        Intrinsics.checkNotNullParameter(mRecyclerView, "mRecyclerView");
        this.d = context;
        this.e = mScrollStateManager;
        this.f = c885120Yh9;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 1066));
        this.h = -1;
        this.i = new HashMap();
        this.k = new ArrayList();
        mRecyclerView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK(mRecyclerView, mContainerStatusProvider, this, mScrollStateManager));
        RecyclerView.LayoutManager layoutManager = mRecyclerView.getLayoutManager();
        if (layoutManager != null) {
            layoutManager.setItemPrefetchEnabled(C146700aU.LIZ);
        }
    }
}
