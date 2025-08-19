package com.bytedance.android.shopping.infeed.ui;

import X.C15W7;
import X.C1886380z4z;
import X.C20616515f6;
import X.C20618315fO;
import X.C20618815fT;
import X.C20620215fh;
import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackData;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductPackDataElements;
import com.bytedance.android.shopping.infeed.data.idl.InFeedProductV2;
import com.bytedance.android.shopping.infeed.data.idl.InFeedUrlModel;
import com.bytedance.android.shopping.infeed.ui.vh.InFeedProductVH;
import com.bytedance.android.shopping.infeed.weights.InFeedCardProductGlobalRecycler;
import com.bytedance.android.shopping.infeed.weights.InFeedProductHeaderView;
import com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.bytedance.jedi.ext.adapter.JediViewHolder;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class InFeedProductAdapter extends JediBaseSingleTypeAdapter<InFeedProductV2> {
    public boolean A;
    public boolean B;
    public Function1<? super InFeedProductVH, Unit> C;
    public Function1<? super InFeedProductVH, Unit> D;
    public final Lazy E;
    public final InFeedCardProductGlobalRecycler F;
    public final LifecycleOwner w;
    public final HashMap<InFeedProductV2, C20620215fh> x;
    public RecyclerView.ViewHolder y;
    public RecyclerView.ViewHolder z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InFeedProductAdapter(LifecycleOwner owner) {
        super(owner, null, 6);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.w = owner;
        this.x = new HashMap<>();
        this.E = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(211));
        this.F = new InFeedCardProductGlobalRecycler();
    }

    @Override // com.bytedance.android.shopping.jedi.JediBaseSingleTypeAdapter
    public final JediViewHolder LLLLLLJ(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LifecycleOwner lifecycleOwner = this.w;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C20616515f6 c20616515f6 = new C20616515f6(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c20616515f6, new ViewGroup.LayoutParams(-1, -1));
        return new InFeedProductVH(lifecycleOwner, c20616515f6, this.x, (C1886380z4z) this.E.getValue(), this.F);
    }

    public final void LLLLLLLLL(RecyclerView.ViewHolder viewHolder) {
        InFeedProductV2 inFeedProductV2;
        C20620215fh c20620215fh;
        if (!Intrinsics.areEqual(viewHolder, this.z) && (viewHolder instanceof InFeedProductVH)) {
            this.z = viewHolder;
            InFeedProductVH inFeedProductVH = (InFeedProductVH) viewHolder;
            if (inFeedProductVH != null && (inFeedProductV2 = inFeedProductVH.g) != null && (c20620215fh = inFeedProductVH.c.get(inFeedProductV2)) != null) {
                if (c20620215fh.LJFF) {
                    c20620215fh.LJ = true;
                }
                InFeedProductHeaderView headerView = inFeedProductVH.b.getHeaderView();
                boolean z = c20620215fh.LJFF;
                boolean z2 = c20620215fh.LJ;
                C15W7 c15w7 = headerView.g;
                if (c15w7 != null) {
                    c15w7.g = z;
                    c15w7.h = z2;
                }
            }
        }
    }

    public final void LLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        InFeedProductVH inFeedProductVH;
        InFeedProductVH inFeedProductVH2;
        if (!Intrinsics.areEqual(this.y, viewHolder) && (viewHolder instanceof InFeedProductVH)) {
            RecyclerView.ViewHolder viewHolder2 = this.y;
            if ((viewHolder2 instanceof InFeedProductVH) && (inFeedProductVH2 = (InFeedProductVH) viewHolder2) != null) {
                inFeedProductVH2.l2(false);
            }
            this.y = viewHolder;
            if ((viewHolder instanceof InFeedProductVH) && (inFeedProductVH = (InFeedProductVH) viewHolder) != null) {
                inFeedProductVH.l2(true);
            }
        }
    }

    @Override // X.C0DW0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        InFeedProductPackData packData;
        InFeedProductPackDataElements elements;
        List<C20618315fO> products;
        C20618315fO c20618315fO;
        C20618815fT c20618815fTLJI;
        List<InFeedUrlModel> listLIZIZ;
        ECUrlModel eCUrlModel;
        InFeedProductV2 inFeedProductV2;
        InFeedProductPackData packData2;
        InFeedProductPackDataElements elements2;
        List<C20618315fO> products2;
        C20618315fO c20618315fO2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.onBindViewHolder(holder, i, payloads);
        if (holder instanceof InFeedProductVH) {
            if (i == 0) {
                if (!this.B && ((inFeedProductV2 = (InFeedProductV2) DiffableAdapter.DefaultImpls.getItem$default(this, 0, false, 2, null)) == null || ((packData2 = inFeedProductV2.getPackData()) != null && (elements2 = packData2.getElements()) != null && (products2 = elements2.getProducts()) != null && (c20618315fO2 = (C20618315fO) CollectionsKt___CollectionsKt.getOrNull(products2, 0)) != null && c20618315fO2.LIZ() != null))) {
                    LLLLLLL(0, holder);
                    Function1<? super InFeedProductVH, Unit> function1 = this.C;
                    if (function1 != null) {
                        function1.invoke(holder);
                    }
                    this.B = true;
                }
            } else if (i == 1 && !this.A) {
                LLLLLLLLL(holder);
                Function1<? super InFeedProductVH, Unit> function12 = this.D;
                if (function12 != null) {
                    function12.invoke(holder);
                }
                this.A = true;
            }
        }
        int i2 = 0;
        do {
            InFeedProductV2 inFeedProductV22 = (InFeedProductV2) DiffableAdapter.DefaultImpls.getItem$default(this, i + i2, false, 2, null);
            if (inFeedProductV22 != null && (packData = inFeedProductV22.getPackData()) != null && (elements = packData.getElements()) != null && (products = elements.getProducts()) != null && (c20618315fO = (C20618315fO) CollectionsKt___CollectionsKt.firstOrNull((List) products)) != null && (c20618815fTLJI = c20618315fO.LJI()) != null && (listLIZIZ = c20618815fTLJI.LIZIZ()) != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                ImageHelper.LJIIIIZZ(eCUrlModel, (C1886380z4z) this.E.getValue());
            }
            i2++;
        } while (i2 < 2);
    }
}
