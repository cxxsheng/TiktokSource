package com.bytedance.android.window.shop.home.header.presenter;

import X.C0NL6;
import X.C595960NIx;
import X.C606080Nj9;
import X.C607960NmB;
import X.C609890NpI;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECDefLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.hybrid.list.view.ECHybridRecyclerView;
import com.bytedance.android.ec.vlayout.VirtualLayoutManager;
import com.bytedance.android.ec.window.base.widget.ECWindowRoundedLinearLayout;
import com.bytedance.android.window.shop.home.header.WindowHybridListOperationPlugin;
import com.bytedance.android.window.shop.home.header.presenter.WindowHeaderHybridPresenter;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHeaderHybridPresenter extends QFragmentPresenter {
    public final ECHybridListContainer a;
    public final Fragment b;
    public final C607960NmB c;
    public final Lazy d;
    public final String e;
    public final Lazy f;

    public final ECHybridListEngine LLJJL() {
        return (ECHybridListEngine) this.f.getValue();
    }

    public final ECWindowViewModel LLJL() {
        return (ECWindowViewModel) this.d.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        ?? EmptyList;
        this.c.LIZIZ();
        ECHybridRecyclerView recyclerView = LLJJL().getRecyclerView();
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        VirtualLayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            int iFindFirstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition();
            int iFindLastVisibleItemPosition = layoutManager.findLastVisibleItemPosition();
            if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= iFindFirstVisibleItemPosition) {
                EmptyList = new ArrayList();
                if (iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition) {
                    while (true) {
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                        if ((viewHolderFindViewHolderForAdapterPosition instanceof C0NL6) && viewHolderFindViewHolderForAdapterPosition != null) {
                            EmptyList.add(viewHolderFindViewHolderForAdapterPosition);
                        }
                        if (iFindFirstVisibleItemPosition == iFindLastVisibleItemPosition) {
                            break;
                        } else {
                            iFindFirstVisibleItemPosition++;
                        }
                    }
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        Iterator it = EmptyList.iterator();
        while (it.hasNext()) {
            ((BaseViewHolder) it.next()).onUnbind();
        }
        ECHybridListEngine eCHybridListEngineLLJJL = LLJJL();
        ECHybridListVO eCHybridListVO = new ECHybridListVO();
        eCHybridListVO.setSections(new ArrayList<>());
        eCHybridListEngineLLJJL.setData(eCHybridListVO, true, "default");
        super.onUnBind();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        Set<Integer> set = C595960NIx.LIZ;
        C595960NIx.LIZ(getFragment(), new C606080Nj9(), this.e);
        for (Map.Entry entry : MapsKt__MapsKt.mapOf(TuplesKt.to(LoadMoreHolderCreator.class, new LoadMoreHolderCreator() { // from class: X.0MyX
            @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
            public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                FrameLayout frameLayout = new FrameLayout(parent.getContext());
                TextView textView = new TextView(frameLayout.getContext());
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, 1);
                layoutParams.gravity = 17;
                frameLayout.addView(textView, layoutParams);
                return new ECDefLoadMoreViewHolder(frameLayout);
            }
        }), TuplesKt.to(LynxHolderCreator.class, new LynxHolderCreator() { // from class: X.0NHz
            @Override // com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator
            public final ECLynxCardHolder createLynxHolder(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ECWindowRoundedLinearLayout eCWindowRoundedLinearLayout = new ECWindowRoundedLinearLayout(context, null, 6);
                eCWindowRoundedLinearLayout.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCWindowRoundedLinearLayout, new C619530OBo(-1));
                eCWindowRoundedLinearLayout.setMinimumHeight(10);
                ECLynxCardHolder eCLynxCardHolder = new ECLynxCardHolder(eCWindowRoundedLinearLayout, this.a, this.a.e) { // from class: X.0NGO
                    public final AObjectS152S0100000_14 R;
                    public final /* synthetic */ WindowHeaderHybridPresenter S;

                    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
                    public final void onUnbind() {
                        this.S.LLJL().y.removeObserver(this.R);
                        super.onUnbind();
                    }

                    {
                        this.S = windowHeaderHybridPresenter;
                        ECLynxCardPage.Default r5 = ECLynxCardPage.Default.INSTANCE;
                        Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        this.R = new AObjectS152S0100000_14(windowHeaderHybridPresenter, 287);
                    }

                    @Override // com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder, com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
                    public final void onBind(Object obj, String itemId, ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig) {
                        Intrinsics.checkNotNullParameter(itemId, "itemId");
                        super.onBind(obj, itemId, eCHybridListItemConfig);
                        this.S.LLJL().y.observe(this.S.getFragment(), this.R);
                    }
                };
                eCLynxCardHolder.setGlobalProps(C606130NjE.LIZIZ(this.a.LLJL(), null, null));
                return eCLynxCardHolder;
            }
        }), TuplesKt.to(ItemTypeMappingAbility.class, new ItemTypeMappingAbility() { // from class: X.0NIm
            @Override // com.bytedance.android.ec.hybrid.list.ability.IAbility
            public final void release() {
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
            public final int getHybridOriginVoType(int i) {
                return C0NJ1.LIZIZ(i);
            }

            @Override // com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility
            public final int getHybridRecyclerViewItemType(ECHybridListItemVO vo) {
                Intrinsics.checkNotNullParameter(vo, "vo");
                return C0NJ1.LIZJ(vo);
            }
        })).entrySet()) {
            Class cls = (Class) entry.getKey();
            Object value = entry.getValue();
            ECHybridListEngine eCHybridListEngineLLJJL = LLJJL();
            Intrinsics.checkNotNull(cls, "null cannot be cast to non-null type java.lang.Class<com.bytedance.android.ec.hybrid.list.ability.IAbility>");
            eCHybridListEngineLLJJL.register(cls, value);
        }
        LLJL().k.LIZIZ(getQContext().lifecycleOwner(), new Observer() { // from class: X.0NIl
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:64:0x017f  */
            @Override // androidx.lifecycle.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onChanged(java.lang.Object r13) {
                /*
                    Method dump skipped, instructions count: 715
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C595840NIl.onChanged(java.lang.Object):void");
            }
        }, false);
        this.c.LIZ(new WindowHybridListOperationPlugin(this.b, LLJL(), LLJJL()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHeaderHybridPresenter(ECHybridListContainer container, Fragment tabFragment) {
        super(tabFragment);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(tabFragment, "tabFragment");
        this.a = container;
        this.b = tabFragment;
        this.c = new C607960NmB();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 632));
        this.e = C609890NpI.LIZ();
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 631));
    }
}
