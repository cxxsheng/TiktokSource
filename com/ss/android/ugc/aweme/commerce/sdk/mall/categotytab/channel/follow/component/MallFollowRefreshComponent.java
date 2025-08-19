package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.AnonymousClass0410;
import X.C039G;
import X.C047S;
import X.C0N6L;
import X.C0N6Q;
import X.C0NG0;
import X.C0O4K;
import X.C508760JqZ;
import X.C592710N6k;
import X.C594480NDf;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.scwang.smartrefresh.layout.api.RefreshLayout;
import com.scwang.smartrefresh.layout.listener.OnRefreshListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowRefreshComponent;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallFollowRefreshComponent extends MallBaseViewComponent<C0N6L, MallFollowContext> {
    public static final /* synthetic */ Collection h;
    public SmartRefreshLayout d;
    public AnonymousClass0410 e;
    public ViewGroup f;
    public final C592710N6k g = new LoadMoreHolderCreator() { // from class: X.0N6k
        @Override // com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator
        public final ECLoadMoreViewHolder createLoadMoreHolder(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            MallFollowRefreshComponent mallFollowRefreshComponent = this.a;
            if (mallFollowRefreshComponent.e == null) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                mallFollowRefreshComponent.e = new AnonymousClass0410(context);
            }
            final FrameLayout frameLayout = this.a.e;
            if (frameLayout == null) {
                frameLayout = new FrameLayout(parent.getContext());
            }
            return new ECLoadMoreViewHolder(frameLayout) { // from class: X.0N6o
            };
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        h = arrayList;
        arrayList.add(new C0O4K(201, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(202, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MallFollowRefreshComponent";
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseViewComponent, X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.f = parent;
        this.d = (SmartRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ywd);
        return parent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        View view;
        Context context;
        MutableLiveData<Integer> mutableLiveData;
        if (i == 201) {
            ((MallFollowContext) LIZLLL()).LJIIIIZZ.put(LoadMoreHolderCreator.class, this.g);
            ((C0N6L) getViewModel()).g.observe(LIZJ(), new C508760JqZ(new ALambdaS898S0100000_14(this, 530)));
            ((C0N6L) getViewModel()).h.observe(LIZJ(), new C508760JqZ(new ALambdaS898S0100000_14(this, 531)));
            C0N6Q c0n6q = ((MallFollowContext) LIZLLL()).LJI;
            if (c0n6q != null && (mutableLiveData = c0n6q.LIZIZ) != null) {
                mutableLiveData.observe(LIZJ(), new C508760JqZ(new ALambdaS898S0100000_14(this, 532)));
                return;
            }
            return;
        }
        if (i == 202 && (view = this.c) != null && (context = view.getContext()) != null) {
            int iLIZIZ = C594480NDf.LIZIZ(LIZJ().getActivity());
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), viewGroup.getPaddingRight(), C047S.LIZ(Integer.valueOf(iLIZIZ)));
            }
            SmartRefreshLayout smartRefreshLayout = this.d;
            if (smartRefreshLayout != null) {
                smartRefreshLayout.LIZ(new C0NG0(context));
                smartRefreshLayout.LIZIZ(false);
                smartRefreshLayout.H0 = new OnRefreshListener() { // from class: X.0N6i
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // com.scwang.smartrefresh.layout.listener.OnRefreshListener
                    public final void onRefresh(RefreshLayout it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        MutableLiveData<InterfaceC592800N6t> mutableLiveData2 = ((C0N6L) this.a.getViewModel()).h;
                        C592730N6m c592730N6m = C592730N6m.LIZ;
                        mutableLiveData2.setValue(C592730N6m.LIZ);
                    }
                };
            }
        }
    }
}
