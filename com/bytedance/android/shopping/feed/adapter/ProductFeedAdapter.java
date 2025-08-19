package com.bytedance.android.shopping.feed.adapter;

import X.AbstractC334310Cws;
import X.C0D66;
import X.C0DCA;
import X.C0DCT;
import X.C0DE1;
import X.C0DE8;
import X.C0DEK;
import X.C0DFI;
import X.C0DGU;
import X.C0DOI;
import X.C1886380z4z;
import X.C337190D3q;
import X.C338660D9h;
import X.C357840Dtj;
import X.InterfaceC339800DDr;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.shopping.feed.fragment.ProductFeedContentFragment;
import com.bytedance.android.shopping.feed.resourcecard.viewholder.ResourceCardVH;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ProductFeedAdapter extends C0D66<C0DCT<?>> {
    public int A;
    public final Set<Integer> B;
    public final C0DE1<C0DEK> C;
    public final C0DE1<ResourceCardVH> D;
    public String E;
    public String F;
    public volatile boolean G;
    public volatile boolean H;

    /* renamed from: t, reason: collision with root package name */
    public final ProductFeedViewModel f7110t;
    public final RecyclerView u;
    public final AbstractC334310Cws v;
    public final Set<String> w;
    public final Set<String> x;
    public final int y;
    public List<? extends Object> z;

    public final String LLLLL() {
        return C0DGU.LIZ(this.A);
    }

    @Override // X.AbstractC342630DOo
    public final void LLLLIL() {
        super.LLLLIL();
        int iLIZIZ = C357840Dtj.LIZIZ(0);
        int iLIZIZ2 = C357840Dtj.LIZIZ(0);
        this.h = 0;
        this.j = iLIZIZ;
        this.i = 0;
        this.g = iLIZIZ2;
        showLoadMoreLoading();
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return this.r.findItemViewType(i);
    }

    public final Object LLLLLIL(int i) {
        C0DCT c0dct = (C0DCT) DiffableAdapter.DefaultImpls.getItem$default(this, i, false, 2, null);
        if (c0dct == null) {
            return null;
        }
        return c0dct.LIZIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (C337190D3q.LIZIZ()) {
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LLLLLILLIL(itemView);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [T, java.lang.Object] */
    public final void LLLLLJIL(List<? extends Object> list) {
        C0DE8 c0de8;
        C0DE8 c0de82;
        Integer numLJIIIZ;
        Intrinsics.checkNotNullParameter(list, "list");
        this.z = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (this.A != 2 || !(obj instanceof C0DE8) || (c0de82 = (C0DE8) obj) == null || (numLJIIIZ = c0de82.LJIIIZ()) == null || numLJIIIZ.intValue() != 23) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ?? next = it.next();
            C0DCT c0dct = new C0DCT();
            if ((next instanceof C0DE8) && (c0de8 = (C0DE8) next) != null) {
                String strLLLLL = LLLLL();
                Intrinsics.checkNotNullParameter(strLLLLL, "<set-?>");
                c0de8.LJJIIJZLJL = strLLLLL;
            }
            c0dct.LIZIZ = next;
            c0dct.LIZ = this.A;
            arrayList2.add(c0dct);
        }
        DiffableAdapter.DefaultImpls.submitList(this, arrayList2);
    }

    public final void LLLLLJLJLL(int i) {
        LLLLLL(i);
        if (i != 0) {
            if (i == 1 || i == 2) {
                UIUtils.displayToast(this.u.getContext(), R.string.__res_0x7f11822f);
            }
        } else {
            UIUtils.displayToast(this.u.getContext(), R.string.__res_0x7f11822e);
        }
        if (this.y == 1) {
            if (i != 0) {
                if (i == 1) {
                    ECSPService.INSTANCE.setInt("list_style_enable_tiny_card", 1);
                }
            } else {
                ECSPService.INSTANCE.setInt("list_style_enable_tiny_card", 0);
            }
        }
        if (this.y == 2) {
            if (i != 0) {
                if (i == 2) {
                    ECSPService.INSTANCE.setInt("list_style_enable_double_list_card", 1);
                    return;
                }
                return;
            }
            ECSPService.INSTANCE.setInt("list_style_enable_double_list_card", 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LLLLLILLIL(View view) {
        ViewGroup viewGroup;
        if (view instanceof InterfaceC339800DDr) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
            HashMap<String, Queue<View>> map = C338660D9h.LIZ;
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                if (view.getParent() == null) {
                    String name = view.getClass().getName();
                    HashMap<String, Queue<View>> map2 = C338660D9h.LIZ;
                    if (!map2.containsKey(name)) {
                        map2.put(name, new LinkedList());
                    }
                    Queue<View> queue = map2.get(name);
                    if (queue != null && !queue.contains(view)) {
                        queue.offer(view);
                    }
                    ((InterfaceC339800DDr) view).onRecycled();
                } else {
                    throw new IllegalStateException("view parent must be null");
                }
            } else {
                throw new IllegalStateException("only main thread can touch");
            }
        }
        if (view instanceof ViewGroup) {
            Iterator<T> it = ViewKt.getChildren(view).iterator();
            while (it.hasNext()) {
                LLLLLILLIL((View) it.next());
            }
        }
    }

    public final void LLLLLL(int i) {
        ProductFeedContentFragment productFeedContentFragment;
        C0DFI c0dfi;
        ProductFeedContentFragment productFeedContentFragment2;
        C0DFI c0dfi2;
        ProductFeedContentFragment productFeedContentFragment3;
        C0DFI c0dfi3;
        C0DE8 c0de8;
        this.A = i;
        this.w.clear();
        this.x.clear();
        List<? extends Object> list = this.z;
        if (list != null) {
            for (Object obj : list) {
                if ((obj instanceof C0DE8) && (c0de8 = (C0DE8) obj) != null) {
                    String strLLLLL = LLLLL();
                    Intrinsics.checkNotNullParameter(strLLLLL, "<set-?>");
                    c0de8.LJJIIJZLJL = strLLLLL;
                }
            }
        }
        List<? extends Object> list2 = this.z;
        if (list2 != null) {
            LLLLLJIL(list2);
        }
        if (i != 1) {
            if (i != 2) {
                AbstractC334310Cws abstractC334310Cws = this.v;
                if ((abstractC334310Cws instanceof ProductFeedContentFragment) && (productFeedContentFragment3 = (ProductFeedContentFragment) abstractC334310Cws) != null && (c0dfi3 = productFeedContentFragment3.z) != null) {
                    c0dfi3.LIZJ = true;
                    return;
                }
                return;
            }
            AbstractC334310Cws abstractC334310Cws2 = this.v;
            if (!(abstractC334310Cws2 instanceof ProductFeedContentFragment) || (productFeedContentFragment2 = (ProductFeedContentFragment) abstractC334310Cws2) == null || (c0dfi2 = productFeedContentFragment2.z) == null) {
                return;
            }
            c0dfi2.LIZJ = false;
            c0dfi2.LIZLLL.attachToRecyclerView(null);
            c0dfi2.LJ = false;
            c0dfi2.LJFF = false;
            return;
        }
        AbstractC334310Cws abstractC334310Cws3 = this.v;
        if (!(abstractC334310Cws3 instanceof ProductFeedContentFragment) || (productFeedContentFragment = (ProductFeedContentFragment) abstractC334310Cws3) == null || (c0dfi = productFeedContentFragment.z) == null) {
            return;
        }
        c0dfi.LIZJ = false;
        c0dfi.LIZLLL.attachToRecyclerView(null);
        c0dfi.LJ = false;
        c0dfi.LJFF = false;
    }

    @Override // X.AbstractC344560DVz
    public final void LLLLJI(ViewHolderFactoryRegistry<JediViewHolder> registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 307), (Function2) null, new ALambdaS891S0100000_7(this, 317), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 318), (Function2) null, new ALambdaS891S0100000_7(this, 319), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 320), (Function2) null, new ALambdaS891S0100000_7(this, 321), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 322), (Function2) null, new ALambdaS891S0100000_7(this, 323), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 324), (Function2) null, new ALambdaS891S0100000_7(this, 299), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 300), (Function2) null, AFLambdaS359S0000000_7.get$arr$(166), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 301), (Function2) null, new ALambdaS891S0100000_7(this, 302), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 303), (Function2) null, new ALambdaS891S0100000_7(this, 304), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 305), (Function2) null, AFLambdaS359S0000000_7.get$arr$(167), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 306), (Function2) null, new ALambdaS891S0100000_7(this, 308), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 309), (Function2) null, new ALambdaS891S0100000_7(this, 310), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 311), (Function2) null, new ALambdaS891S0100000_7(this, 312), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 313), (Function2) null, new ALambdaS891S0100000_7(this, 314), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 315), (Function2) null, AFLambdaS359S0000000_7.get$arr$(168), 2, (Object) null);
        ViewHolderFactoryRegistry.DefaultImpls.register$default(registry, new ALambdaS891S0100000_7(this, 316), (Function2) null, AFLambdaS359S0000000_7.get$arr$(169), 2, (Object) null);
    }

    @Override // com.bytedance.android.ec.core.jedi.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C0DE8 c0de8;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        List<ECUrlModel> images;
        ECUrlModel eCUrlModel;
        String firstUrl;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, i);
        int i2 = 0;
        do {
            int i3 = i + i2;
            if (!this.B.contains(Integer.valueOf(i3))) {
                Object objLLLLLIL = LLLLLIL(i3);
                if ((objLLLLLIL instanceof C0DE8) && (c0de8 = (C0DE8) objLLLLLIL) != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (images = baseInfo.getImages()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) images)) != null && (firstUrl = eCUrlModel.getFirstUrl()) != null) {
                    C1886380z4z c1886380z4z = new C1886380z4z("ec_goods_feed", "ec_goods_feed_banner");
                    List<String> listLJII = C0DCA.LJII();
                    Intrinsics.checkNotNullParameter(listLJII, "<this>");
                    c1886380z4z.recordBizCategory("ec_goods_feed_enable_preconnect", Integer.valueOf(!listLJII.isEmpty() ? 1 : 0));
                    ImageExtensionsKt.LJJIFFI(null, null, c1886380z4z, firstUrl, null, null, null, null, true);
                }
                this.B.add(Integer.valueOf(i3));
            }
            i2++;
        } while (i2 < 2);
        if (holder instanceof C0DEK) {
            ProductFeedViewModel productFeedViewModel = this.f7110t;
            if (!productFeedViewModel.k) {
                productFeedViewModel.k = true;
                C0DOI.LJFF(productFeedViewModel.l).LJII();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c9  */
    @Override // X.AbstractC344560DVz, androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r6, int r7, java.util.List<java.lang.Object> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "payloads"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8.isEmpty()
            r3 = 1
            r0 = r0 ^ 1
            r2 = 0
            if (r0 == 0) goto Lcd
            r4 = 0
            if (r8 == 0) goto Lcd
            com.bytedance.android.ec.sdk.helper.ECAppInfoService r0 = com.bytedance.android.ec.sdk.helper.ECAppInfoService.INSTANCE
            boolean r0 = r0.isDyLite()
            if (r0 == 0) goto Lc9
            java.lang.Object r1 = r8.get(r4)
            boolean r0 = r1 instanceof kotlin.Pair
            if (r0 == 0) goto Lc6
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto Lc6
            java.lang.Object r1 = r1.getFirst()
        L2f:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc9
            boolean r0 = r6 instanceof X.C0DEL
            if (r0 == 0) goto Lc9
            android.view.View r1 = r6.itemView
            boolean r0 = r1 instanceof com.bytedance.android.shopping.feed.widget.BaseCardDetailView
            if (r0 == 0) goto L4e
            com.bytedance.android.shopping.feed.widget.BaseCardDetailView r1 = (com.bytedance.android.shopping.feed.widget.BaseCardDetailView) r1
            if (r1 == 0) goto L4e
            com.bytedance.android.shopping.feed.widget.ExchangeCouponView r1 = r1.z
            r0 = 8
            r1.setVisibility(r0)
        L4e:
            r3 = 1
        L4f:
            java.lang.Object r1 = r8.get(r4)
            boolean r0 = r1 instanceof kotlin.Pair
            if (r0 == 0) goto Lc4
            kotlin.Pair r1 = (kotlin.Pair) r1
            if (r1 == 0) goto Lc4
            java.lang.Object r1 = r1.getFirst()
        L5f:
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lcb
            boolean r0 = r6 instanceof X.C0DEL
            if (r0 == 0) goto Lae
            X.0DEN r6 = (X.C0DEN) r6
            X.0DE8 r1 = r6.e
            if (r1 == 0) goto L86
            java.lang.Object r0 = r6.getItem()
            X.0DCT r0 = (X.C0DCT) r0
            T r0 = r0.LIZIZ
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct) r0
            if (r0 == 0) goto Lac
            java.lang.String r0 = r0.getGoodPriceStripData()
        L84:
            r1.LJJIIZI = r0
        L86:
            X.0DE8 r1 = r6.e
            if (r1 == 0) goto L9c
            java.lang.Object r0 = r6.getItem()
            X.0DCT r0 = (X.C0DCT) r0
            T r0 = r0.LIZIZ
            com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r0 = (com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct) r0
            if (r0 == 0) goto L9a
            java.util.Map r2 = r0.getGoodPriceStripLogExtra()
        L9a:
            r1.LJJIJ = r2
        L9c:
            android.view.View r1 = r6.itemView
            boolean r0 = r1 instanceof com.bytedance.android.shopping.feed.widget.BaseCardDetailView
            if (r0 == 0) goto Lab
            com.bytedance.android.shopping.feed.widget.BaseCardDetailView r1 = (com.bytedance.android.shopping.feed.widget.BaseCardDetailView) r1
            if (r1 == 0) goto Lab
            X.0DE8 r0 = r6.e
            r1.LJII(r0)
        Lab:
            return
        Lac:
            r0 = r2
            goto L84
        Lae:
            boolean r0 = r6 instanceof X.C0DEK
            if (r0 == 0) goto Lcb
            X.0DEN r6 = (X.C0DEN) r6
            android.view.View r1 = r6.itemView
            boolean r0 = r1 instanceof com.bytedance.android.shopping.feed.widget.BaseCardDetailView
            if (r0 == 0) goto Lab
            com.bytedance.android.shopping.feed.widget.BaseCardDetailView r1 = (com.bytedance.android.shopping.feed.widget.BaseCardDetailView) r1
            if (r1 == 0) goto Lab
            X.0DE8 r0 = r6.e
            r1.LJII(r0)
            return
        Lc4:
            r1 = r2
            goto L5f
        Lc6:
            r1 = r2
            goto L2f
        Lc9:
            r3 = 0
            goto L4f
        Lcb:
            if (r3 != 0) goto Lab
        Lcd:
            super.onBindViewHolder(r6, r7, r8)
            r5.onBindViewHolder(r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int, java.util.List):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00d8, code lost:
    
        if (r6 == (-1)) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x011b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ProductFeedAdapter(com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel r11, androidx.recyclerview.widget.RecyclerView r12, X.AbstractC334310Cws r13) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.feed.adapter.ProductFeedAdapter.<init>(com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel, androidx.recyclerview.widget.RecyclerView, X.0Cws):void");
    }
}
