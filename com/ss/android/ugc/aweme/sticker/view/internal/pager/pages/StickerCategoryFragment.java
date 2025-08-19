package com.ss.android.ugc.aweme.sticker.view.internal.pager.pages;

import X.C0GZM;
import X.C0R63;
import X.C0RRQ;
import X.C0RWK;
import X.C1365130lWG;
import X.C1825290xUS;
import X.C2314321Fbf;
import X.C699650RPs;
import X.C702950Rb0;
import X.InterfaceC1825220xUL;
import X.InterfaceC691960QyN;
import X.InterfaceC700110RRm;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import Y.AObjectS154S0100000_16;
import Y.AObjectS173S0100000_36;
import Y.ASListenerS4S0101000_36;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.SharedPoolStickerListViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public class StickerCategoryFragment extends AbstractStickerFragment<CategoryStickerAdapter> {
    public static final /* synthetic */ int y = 0;
    public boolean p;
    public String q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12860t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 877));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 875));
    public final Lazy<InterfaceC1825220xUL<Effect>> v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 876));
    public int w = -1;
    public boolean x;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/view/internal/pager/pages/StickerCategoryFragment";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "StickerCategoryFragment";
    }

    public final String getMCategoryName() {
        return this.q;
    }

    public EffectCategoryModel getCurEffectCategory() {
        return (EffectCategoryModel) this.u.getValue();
    }

    public final InterfaceC1825220xUL<Effect> getListViewModel() {
        return this.v.getValue();
    }

    public final void showLoading() {
        if (!this.f12859m) {
            return;
        }
        uV().setState(CommonUiState.LOADING);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final void xV() {
        String str = this.r;
        if (str == null) {
            return;
        }
        getListViewModel().loadData(str);
    }

    public void CV() {
        getListViewModel().getListData().observe(this, new AObjectS173S0100000_36(this, 93));
    }

    public CategoryStickerAdapter IV() {
        InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        InterfaceC708930Rke tagHandler = getTagHandler();
        InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
        C1825290xUS c1825290xUS = getRequiredDependency().LJFF;
        InterfaceC700110RRm interfaceC700110RRm = getOptionalDependency().LIZJ;
        getOptionalDependency().getClass();
        return new CategoryStickerAdapter(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, getOptionalDependency(), getCurEffectCategory(), getPosition());
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment
    public final void wV() {
        if (getActivity() == null || !vV()) {
            return;
        }
        if (getOptionalDependency().LJI && this.f12859m) {
            EffectCategoryModel curEffectCategory = getCurEffectCategory();
            if (curEffectCategory == null) {
                return;
            }
            String key = curEffectCategory.getKey();
            this.r = key;
            if (key != null && !StringsKt__StringsKt.isBlank(key)) {
                xV();
            } else {
                showLoading();
            }
        }
        GV();
    }

    public final void EV() {
        CategoryStickerAdapter categoryStickerAdapter;
        String str = this.q;
        if (str != null && (categoryStickerAdapter = (CategoryStickerAdapter) this.f) != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("category_model", getCurEffectCategory());
            Collection collection = categoryStickerAdapter.d;
            if (collection != null && !collection.isEmpty()) {
                LinearLayoutManager linearLayoutManager = this.d;
                LinearLayoutManager linearLayoutManager2 = null;
                if (linearLayoutManager == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                    linearLayoutManager = null;
                }
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(linearLayoutManager.findFirstVisibleItemPosition(), 1);
                LinearLayoutManager linearLayoutManager3 = this.d;
                if (linearLayoutManager3 != null) {
                    linearLayoutManager2 = linearLayoutManager3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                }
                int iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
                int i = iFindLastVisibleItemPosition + 1;
                for (int iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, 1); iCoerceAtLeast2 < i; iCoerceAtLeast2++) {
                    C0RRQ c0rrq = getOptionalDependency().LIZ;
                    if (c0rrq != null) {
                        c0rrq.LJII(iCoerceAtLeast2, bundle, str, new ALambdaS920S0100000_36(categoryStickerAdapter, 507));
                    }
                }
            }
        }
    }

    public InterfaceC1825220xUL<Effect> HV() {
        String key;
        InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        InterfaceC691960QyN clickController = getClickController();
        InterfaceC708930Rke tagHandler = getTagHandler();
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        C699650RPs c699650RPs = (C699650RPs) C0R63.LIZIZ(this, fragmentActivityRequireActivity, null).get(C699650RPs.class);
        C0RWK c0rwkLJIIJ = getStickerDataManager().LJJIJIIJIL().LJIIJ();
        EffectCategoryModel curEffectCategory = getCurEffectCategory();
        if (curEffectCategory == null || (key = curEffectCategory.getKey()) == null) {
            key = "";
        }
        return new SharedPoolStickerListViewModel(this, stickerDataManager, clickController, tagHandler, c699650RPs.Yk1(c0rwkLJIIJ, key, null));
    }

    public final void GV() {
        if (!this.f12859m || this.s) {
            return;
        }
        this.s = true;
        getStickerDataManager().stickerChanges().LIZ().observe(this, new AObjectS173S0100000_36(this, 97));
        if (getListViewModel().LJIILIIL().getValue() == CommonUiState.LOADING) {
            showLoading();
        }
        LiveData<CommonUiState> liveDataLJIILIIL = getListViewModel().LJIILIIL();
        C1365130lWG.LIZ(liveDataLJIILIIL, GlobalScope.INSTANCE, AFLambdaS387S0000000_29.get$arr$(205), AFLambdaS387S0000000_29.get$arr$(206));
        liveDataLJIILIIL.observe(this, new AObjectS173S0100000_36(this, 96));
        CV();
        LiveData<C702950Rb0<Effect>> liveDataFK = getListViewModel().fK();
        if (liveDataFK != null) {
            liveDataFK.observe(this, new AObjectS173S0100000_36(this, 98));
        }
        getListViewModel().ax().observe(this, new AObjectS154S0100000_16(this, 20));
        getStickerDataManager().stickerChanges().LJFF().observe(this, new C0GZM(new ALambdaS920S0100000_36(this, 506)));
    }

    public final void FV(int i) {
        Object value;
        C0RRQ c0rrq;
        LiveData liveData = (LiveData) this.f12860t.getValue();
        if (liveData != null) {
            value = liveData.getValue();
        } else {
            value = null;
        }
        if (value == StickerViewState.SHOWN && getUserVisibleHint() && (c0rrq = getOptionalDependency().LIZ) != null) {
            c0rrq.LIZ(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            EV();
            if (this.v.isInitialized()) {
                if (getListViewModel().LJIILIIL().getValue() != CommonUiState.LOADING) {
                    C2314321Fbf.LIZIZ.LJ().LIZ();
                } else {
                    showLoading();
                }
            }
        }
    }

    public void JV(List<? extends Effect> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ADAPTER adapter = this.f;
        if (adapter == 0 || getActivity() == null || list.isEmpty()) {
            return;
        }
        adapter.e = getPosition();
        adapter.setData(list);
        StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Effect) it.next()).getId());
        }
        stickerIconLoadListener.setEffectIconLoadCount(arrayList, getStickerDataManager());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        EffectCategoryModel curEffectCategory;
        super.onActivityCreated(bundle);
        if (getActivity() == null || !vV() || (curEffectCategory = getCurEffectCategory()) == null) {
            return;
        }
        this.q = curEffectCategory.getName();
        this.r = curEffectCategory.getKey();
        ADAPTER adapter = 0;
        LinearLayoutManager linearLayoutManager = null;
        if (getRecyclerView().getAdapter() == null) {
            getRecyclerView().setItemAnimator(null);
            RecyclerView recyclerView = getRecyclerView();
            CategoryStickerAdapter categoryStickerAdapterIV = IV();
            this.f = categoryStickerAdapterIV;
            recyclerView.setAdapter(categoryStickerAdapterIV);
            CategoryStickerAdapter categoryStickerAdapter = (CategoryStickerAdapter) this.f;
            if (categoryStickerAdapter != null) {
                StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                LinearLayoutManager linearLayoutManager2 = this.d;
                if (linearLayoutManager2 != null) {
                    linearLayoutManager = linearLayoutManager2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                }
                String str = this.q;
                String str2 = this.r;
                IStickerMob iStickerMob = getRequiredDependency().LIZJ;
                InterfaceC700130RRo stickerDataManager = getStickerDataManager();
                EffectCategoryModel curEffectCategory2 = getCurEffectCategory();
                if (curEffectCategory2 != null) {
                    curEffectCategory2.getId();
                }
                stickerIconLoadListener.getClass();
                categoryStickerAdapter.n = StickerIconLoadListener.LIZ(linearLayoutManager, str, str2, iStickerMob, stickerDataManager);
            }
        } else {
            RecyclerView.Adapter adapter2 = getRecyclerView().getAdapter();
            if (adapter2 instanceof CategoryStickerAdapter) {
                adapter = (ADAPTER) adapter2;
            }
            this.f = adapter;
        }
        String str3 = this.r;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            if (!getOptionalDependency().LJI) {
                xV();
            }
            if (this.f12860t.getValue() != null) {
                LiveData liveData = (LiveData) this.f12860t.getValue();
                if (liveData != null) {
                    liveData.observe(this, new AObjectS173S0100000_36(this, 94));
                }
            } else {
                GV();
            }
            LiveData liveData2 = (LiveData) this.f12860t.getValue();
            if (liveData2 != null) {
                liveData2.observe(this, new AObjectS173S0100000_36(this, 95));
            }
        } else {
            showLoading();
        }
        getRecyclerView().addOnScrollListener(new ASListenerS4S0101000_36(this, 2));
        getRecyclerView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0xUN
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.a.getUserVisibleHint()) {
                    this.a.EV();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() == null || !vV()) {
            return;
        }
        showLoading();
    }
}
