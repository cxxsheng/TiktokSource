package com.ss.android.ugc.aweme.sticker.generic.view.page.fragment;

import X.AbstractC1825440xUh;
import X.C1365130lWG;
import X.C2314321Fbf;
import X.C512440JwV;
import X.InterfaceC1825220xUL;
import X.InterfaceC21119517e2;
import Y.AObjectS173S0100000_36;
import Y.ASListenerS4S0101000_36;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.GenericEffectListViewModel;
import com.ss.android.ugc.aweme.sticker.generic.view.page.adapter.CategoryGenericEffectAdapter;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.utils.StickerIconLoadListener;
import com.ss.android.ugc.aweme.sticker.view.api.StickerViewState;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes31.dex */
public class GenericEffectCategoryFragment extends AbstractC1825440xUh<CategoryGenericEffectAdapter> {
    public static final /* synthetic */ int y = 0;
    public boolean p;
    public String q;
    public String r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f12771t = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 860));
    public final Lazy u = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 858));
    public final Lazy<InterfaceC1825220xUL<GenericEffectPanelModel>> v = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 859));
    public int w = -1;
    public boolean x;

    @Override // X.AbstractC1825440xUh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/generic/view/page/fragment/GenericEffectCategoryFragment";
    }

    @Override // X.AbstractC1825440xUh, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GenericEffectCategoryFragment";
    }

    public InterfaceC1825220xUL<GenericEffectPanelModel> KV() {
        return new GenericEffectListViewModel(this, wV(), vV().LIZIZ);
    }

    public final InterfaceC1825220xUL<GenericEffectPanelModel> getListViewModel() {
        return this.v.getValue();
    }

    @Override // X.AbstractC1825440xUh
    public final void AV() {
        String str = this.r;
        if (str != null && str.length() > 0) {
            getListViewModel().loadData(str);
        }
    }

    public void FV() {
        getListViewModel().getListData().observe(this, new AObjectS173S0100000_36(this, 84));
    }

    public final void showLoading() {
        if (!this.f3778m) {
            return;
        }
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = this.e;
        if (interfaceC21119517e2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            interfaceC21119517e2 = null;
        }
        interfaceC21119517e2.setState(CommonUiState.LOADING);
    }

    @Override // X.AbstractC1825440xUh
    public final void zV() {
        if (getActivity() == null || !xV()) {
            return;
        }
        IV();
    }

    public CategoryGenericEffectAdapter MV() {
        return new CategoryGenericEffectAdapter(wV(), getListViewModel(), vV().LIZLLL, uV().LIZJ, vV().LIZIZ, uV(), (GenericEffectCategoryModel) this.u.getValue(), this.g);
    }

    public final void GV() {
        CategoryGenericEffectAdapter categoryGenericEffectAdapter;
        String str = this.q;
        if (str != null && (categoryGenericEffectAdapter = (CategoryGenericEffectAdapter) this.f) != null) {
            Bundle bundle = new Bundle();
            Collection collection = categoryGenericEffectAdapter.d;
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
                    IGenericEffectViewMob iGenericEffectViewMob = uV().LIZ;
                    if (iGenericEffectViewMob != null) {
                        iGenericEffectViewMob.LJII(iCoerceAtLeast2, bundle, str, new ALambdaS920S0100000_36(categoryGenericEffectAdapter, 487));
                    }
                }
            }
        }
    }

    public final void IV() {
        if (!this.f3778m || this.s) {
            return;
        }
        this.s = true;
        wV().stickerChanges().LIZ().observe(this, new AObjectS173S0100000_36(this, 89));
        if (getListViewModel().LJIILIIL().getValue() == CommonUiState.LOADING) {
            showLoading();
        }
        LiveData<CommonUiState> liveDataLJIILIIL = getListViewModel().LJIILIIL();
        C1365130lWG.LIZ(liveDataLJIILIIL, GlobalScope.INSTANCE, AFLambdaS387S0000000_29.get$arr$(197), AFLambdaS387S0000000_29.get$arr$(198));
        liveDataLJIILIIL.observe(this, new AObjectS173S0100000_36(this, 88));
        FV();
        MutableLiveData mutableLiveDataLJIIJ = wV().stickerChanges().LJIIJ();
        if (mutableLiveDataLJIIJ != null) {
            mutableLiveDataLJIIJ.observe(this, new AObjectS173S0100000_36(this, 90));
        }
        getListViewModel().ax().observe(this, new AObjectS173S0100000_36(this, 87));
        wV().stickerChanges().LJFF().observe(this, new C512440JwV(new ALambdaS920S0100000_36(this, 486)));
    }

    public String JV(GenericEffectCategoryModel genericEffectCategoryModel) {
        Long id;
        if (genericEffectCategoryModel != null && (id = genericEffectCategoryModel.getId()) != null) {
            return id.toString();
        }
        return null;
    }

    public final void HV(int i) {
        Object value;
        IGenericEffectViewMob iGenericEffectViewMob;
        LiveData liveData = (LiveData) this.f12771t.getValue();
        if (liveData != null) {
            value = liveData.getValue();
        } else {
            value = null;
        }
        if (value == StickerViewState.SHOWN && getUserVisibleHint() && (iGenericEffectViewMob = uV().LIZ) != null) {
            iGenericEffectViewMob.LJIIL();
        }
    }

    @Override // X.AbstractC1825440xUh, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            GV();
            if (this.v.isInitialized()) {
                if (getListViewModel().LJIILIIL().getValue() != CommonUiState.LOADING) {
                    C2314321Fbf.LIZIZ.LJ().LIZ();
                } else {
                    showLoading();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        GenericEffectCategoryModel genericEffectCategoryModel;
        super.onActivityCreated(bundle);
        if (getActivity() == null || !xV() || (genericEffectCategoryModel = (GenericEffectCategoryModel) this.u.getValue()) == null) {
            return;
        }
        this.q = genericEffectCategoryModel.getName();
        String strJV = JV((GenericEffectCategoryModel) this.u.getValue());
        ADAPTER adapter = 0;
        LinearLayoutManager linearLayoutManager = null;
        if (strJV == null) {
            Long id = genericEffectCategoryModel.getId();
            if (id != null) {
                strJV = id.toString();
            } else {
                strJV = null;
            }
        }
        this.r = strJV;
        if (getRecyclerView().getAdapter() == null) {
            getRecyclerView().setItemAnimator(null);
            RecyclerView recyclerView = getRecyclerView();
            CategoryGenericEffectAdapter categoryGenericEffectAdapterMV = MV();
            this.f = categoryGenericEffectAdapterMV;
            recyclerView.setAdapter(categoryGenericEffectAdapterMV);
            CategoryGenericEffectAdapter categoryGenericEffectAdapter = (CategoryGenericEffectAdapter) this.f;
            if (categoryGenericEffectAdapter != null) {
                StickerIconLoadListener stickerIconLoadListener = StickerIconLoadListener.LIZ;
                LinearLayoutManager linearLayoutManager2 = this.d;
                if (linearLayoutManager2 != null) {
                    linearLayoutManager = linearLayoutManager2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("layoutManager");
                }
                String str = this.q;
                String str2 = this.r;
                IStickerMob iStickerMob = vV().LIZJ;
                IGenericEffectDataManager iGenericEffectDataManagerWV = wV();
                stickerIconLoadListener.getClass();
                categoryGenericEffectAdapter.n = StickerIconLoadListener.LIZ(linearLayoutManager, str, str2, iStickerMob, iGenericEffectDataManagerWV);
            }
        } else {
            RecyclerView.Adapter adapter2 = getRecyclerView().getAdapter();
            if (adapter2 instanceof CategoryGenericEffectAdapter) {
                adapter = (ADAPTER) adapter2;
            }
            this.f = adapter;
        }
        String str3 = this.r;
        if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
            AV();
            if (this.f12771t.getValue() != null) {
                LiveData liveData = (LiveData) this.f12771t.getValue();
                if (liveData != null) {
                    liveData.observe(this, new AObjectS173S0100000_36(this, 85));
                }
            } else {
                IV();
            }
            LiveData liveData2 = (LiveData) this.f12771t.getValue();
            if (liveData2 != null) {
                liveData2.observe(this, new AObjectS173S0100000_36(this, 86));
            }
        } else {
            showLoading();
        }
        getRecyclerView().addOnScrollListener(new ASListenerS4S0101000_36(this, 1));
        getRecyclerView().addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0xUr
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (this.a.getUserVisibleHint()) {
                    this.a.GV();
                }
            }
        });
    }

    @Override // X.AbstractC1825440xUh, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getActivity() == null || !xV()) {
            return;
        }
        showLoading();
    }
}
