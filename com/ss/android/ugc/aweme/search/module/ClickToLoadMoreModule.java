package com.ss.android.ugc.aweme.search.module;

import X.C0YN2;
import X.C0Z4H;
import X.C0Z98;
import X.C0ZH2;
import X.C0ZHL;
import X.C1EKV;
import X.C777802u5;
import X.C855103Fq;
import X.C891240Yr1;
import X.C897930Z4i;
import X.C898510Z6o;
import X.InterfaceC887880Ylb;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC898080Z4x;
import X.InterfaceC898280Z5r;
import Y.AObjectS159S0100000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.newhubble.model.SearchData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.NodeEditTransaction;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ClickToLoadMoreModule extends BaseModule implements C0ZH2 {
    public InterfaceC887880Ylb<Object, C898510Z6o> d;
    public InterfaceC891850Ys0<?> e;
    public C0Z4H<C898510Z6o> f;
    public InterfaceC898280Z5r g;

    public String J0() {
        return "775615";
    }

    public void M0() {
    }

    @Override // X.C0ZH2
    public final void q(C891240Yr1 savedState) {
        Intrinsics.checkNotNullParameter(savedState, "savedState");
    }

    public final boolean L0() {
        SearchData searchDataLJII;
        NextLiveData<Boolean> nextLiveDataIsHistoricalRecord;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (searchDataLJII = C897930Z4i.LJII(c0zhlB0)) != null && (nextLiveDataIsHistoricalRecord = searchDataLJII.isHistoricalRecord()) != null) {
            return Intrinsics.areEqual(nextLiveDataIsHistoricalRecord.getValue(), Boolean.TRUE);
        }
        return false;
    }

    public final void I0() {
        C898510Z6o c898510Z6oH;
        InterfaceC898280Z5r interfaceC898280Z5r;
        C1EKV c1ekvB0;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.d;
        if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && c898510Z6oH.hasMore()) {
            InterfaceC898280Z5r interfaceC898280Z5r2 = this.g;
            if (interfaceC898280Z5r2 != null) {
                interfaceC898280Z5r2.g(false);
            }
            InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.e;
            InterfaceC896970Z0q interfaceC896970Z0qA0 = null;
            if (interfaceC891850Ys0 != null) {
                interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
            }
            if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null && (c1ekvB0 = interfaceC898280Z5r.b0()) != null) {
                c1ekvB0.LJJJLIIL(true);
            }
        }
    }

    public final void N0() {
        TreeEditApi treeEditApi;
        NodeEditTransaction nodeEditTransactionLJ;
        C898510Z6o c898510Z6oH;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb = this.d;
        InterfaceC898080Z4x flatListHelper = null;
        if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null) {
            flatListHelper = c898510Z6oH.getFlatListHelper();
        }
        if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null && (nodeEditTransactionLJ = treeEditApi.LJ("fake_struct_load_more")) != null) {
            nodeEditTransactionLJ.remove();
        }
    }

    public final void K0() {
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb;
        C898510Z6o c898510Z6oH;
        FeedStructModel feedStructModel;
        InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb2;
        C898510Z6o c898510Z6oH2;
        TreeEditApi treeEditApi;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        C0Z4H<C898510Z6o> c0z4h = this.f;
        if (c0z4h != null && c0z4h.LLJJIJIL()) {
            return;
        }
        C0Z4H<C898510Z6o> c0z4h2 = this.f;
        if ((c0z4h2 == null || !c0z4h2.isRefreshing()) && (interfaceC887880Ylb = this.d) != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && !c898510Z6oH.getFlatList().isEmpty() && (feedStructModel = (FeedStructModel) CollectionsKt___CollectionsKt.lastOrNull((List) c898510Z6oH.getFlatList())) != null && !Intrinsics.areEqual(feedStructModel.getId(), "fake_struct_load_more") && (interfaceC887880Ylb2 = this.d) != null && (c898510Z6oH2 = interfaceC887880Ylb2.h()) != null && c898510Z6oH2.hasMore()) {
            InterfaceC887880Ylb<Object, C898510Z6o> interfaceC887880Ylb3 = this.d;
            C898510Z6o c898510Z6oH3 = null;
            if (interfaceC887880Ylb3 != null) {
                c898510Z6oH3 = interfaceC887880Ylb3.h();
            }
            BusinessDataItem businessDataItem = new BusinessDataItem();
            businessDataItem.setDataId("load_more");
            businessDataItem.setType(223344);
            businessDataItem.setData(new C777802u5("点击查看更多"));
            businessDataItem.setModel(c898510Z6oH3);
            RenderInfoItem renderInfoItem = new RenderInfoItem();
            renderInfoItem.LJFF("fake_render_load_more");
            renderInfoItem.LJI("0");
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("card_type_name", "");
            jsonObject.addProperty("type", Integer.valueOf(Integer.parseInt(J0())));
            renderInfoItem.LJ(jsonObject);
            FeedStructModel feedStructModel2 = new FeedStructModel();
            feedStructModel2.setId("fake_struct_load_more");
            feedStructModel2.setLayoutType(1);
            feedStructModel2.setDataId(businessDataItem.getDataId());
            feedStructModel2.setRenderId(renderInfoItem.LIZIZ());
            feedStructModel2.setBusinessDataItem(businessDataItem);
            feedStructModel2.setRenderInfoItem(renderInfoItem);
            InterfaceC898080Z4x flatListHelper = c898510Z6oH.getFlatListHelper();
            if ((flatListHelper instanceof TreeEditApi) && (treeEditApi = (TreeEditApi) flatListHelper) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApi.LIZ(feedStructModel)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.LIZIZ(feedStructModel2);
            }
            InterfaceC898280Z5r interfaceC898280Z5r = this.g;
            if (interfaceC898280Z5r == null) {
                return;
            }
            interfaceC898280Z5r.LJJJJLI();
        }
    }

    @Override // X.C0ZH2
    public final void LLLZIIL(C891240Yr1 savedState) {
        Fragment fragment;
        View view;
        Intrinsics.checkNotNullParameter(savedState, "savedState");
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null && (view = fragment.getView()) != null) {
            C0YN2.LJIIIIZZ(view, new Runnable() { // from class: X.0Z4q
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.L0()) {
                        this.a.I0();
                        this.a.K0();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC898280Z5r interfaceC898280Z5r;
        Object next;
        Object next2;
        Object next3;
        Object objA0;
        NextLiveData<Boolean> nextLiveDataIsHistoricalRecord;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            interfaceC898280Z5r = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC887880Ylb)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC887880Ylb)) {
            next = null;
        }
        this.d = (InterfaceC887880Ylb) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        this.e = (InterfaceC891850Ys0) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 == null || (next3 instanceof C0Z4H)) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0Z4H)) {
            next3 = null;
        }
        this.f = (C0Z4H) next3;
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.e;
        if (interfaceC891850Ys0 != null) {
            objA0 = interfaceC891850Ys0.a0();
        } else {
            objA0 = null;
        }
        if (objA0 instanceof InterfaceC898280Z5r) {
            interfaceC898280Z5r = (InterfaceC898280Z5r) objA0;
        }
        this.g = interfaceC898280Z5r;
        SearchData searchDataLJII = C897930Z4i.LJII(moduleContext);
        if (searchDataLJII != null && (nextLiveDataIsHistoricalRecord = searchDataLJII.isHistoricalRecord()) != null) {
            nextLiveDataIsHistoricalRecord.observe(moduleContext.LIZIZ, new C855103Fq(new ALambdaS905S0100000_21(this, 195)));
        }
        C0Z4H<C898510Z6o> c0z4h = this.f;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 342));
        }
        InterfaceC898280Z5r interfaceC898280Z5r2 = this.g;
        if (interfaceC898280Z5r2 != null) {
            interfaceC898280Z5r2.d(new C0Z98() { // from class: X.0Z4r
                @Override // X.C0Z98
                public final void E2() {
                }

                @Override // X.C0Z98
                public final void F2() {
                }

                @Override // X.C0Z98
                public final void G2() {
                }

                @Override // X.C0Z98
                public final void H2() {
                }

                @Override // X.C0Z98
                public final void I2() {
                }

                @Override // X.C0Z98
                public final void J2() {
                    if (this.LIZ.L0()) {
                        this.LIZ.I0();
                        this.LIZ.K0();
                    }
                }

                @Override // X.C0Z98
                public final void K2(String labelName) {
                    Intrinsics.checkNotNullParameter(labelName, "labelName");
                }
            });
        }
    }
}
