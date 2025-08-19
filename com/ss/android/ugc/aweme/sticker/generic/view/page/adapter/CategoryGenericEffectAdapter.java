package com.ss.android.ugc.aweme.sticker.generic.view.page.adapter;

import X.C1825290xUS;
import X.C1827240xXb;
import X.InterfaceC1825220xUL;
import X.InterfaceC1826760xWp;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.generic.mob.IGenericEffectViewMob;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.util.AutoUseGenericEffectMatcherController;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.aweme.sticker.generic.view.page.holder.GenericEffectViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class CategoryGenericEffectAdapter extends StickerAdapter<GenericEffectPanelModel> {
    public final IGenericEffectDataManager g;
    public final C1825290xUS h;
    public final AutoUseGenericEffectMatcherController i;
    public final GenericEffectPanelActions j;
    public final GenericEffectDependency$Optional k;
    public final GenericEffectCategoryModel l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12770m;
    public InterfaceC1826760xWp n;

    public final AutoUseGenericEffectMatcherController getAutoUseStickerMatcherController() {
        return this.i;
    }

    public final InterfaceC1826760xWp getIconLoadSuccessCallback() {
        return this.n;
    }

    public final IGenericEffectDataManager getStickerDataManager() {
        return this.g;
    }

    public final GenericEffectPanelActions getUiAction() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
        LLLLLLLLL(registry);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLIL(BaseStickerViewHolder<GenericEffectPanelModel> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1827240xXb c1827240xXb = this.h.LJII;
        holder.enableItemTouchScale(c1827240xXb.LJIILL, c1827240xXb.LJIILJJIL);
    }

    public final void LLLLLLL(BaseStickerViewHolder<GenericEffectPanelModel> baseStickerViewHolder) {
        if (baseStickerViewHolder instanceof GenericEffectViewHolder) {
            GenericEffectViewHolder genericEffectViewHolder = (GenericEffectViewHolder) baseStickerViewHolder;
            if (genericEffectViewHolder.d != getListViewModel()) {
                InterfaceC1825220xUL<GenericEffectPanelModel> listViewModel = getListViewModel();
                genericEffectViewHolder.getClass();
                Intrinsics.checkNotNullParameter(listViewModel, "<set-?>");
                genericEffectViewHolder.d = listViewModel;
            }
        }
    }

    public void LLLLLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, 481));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void setData(List<? extends GenericEffectPanelModel> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.d.isEmpty()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS561S0200000_36((List) data, (List<? extends GenericEffectPanelModel>) this, (CategoryGenericEffectAdapter) 168));
        } else {
            ThreadExtensionKt.LIZIZ(new ALambdaS561S0200000_36(this, (CategoryGenericEffectAdapter) data, (List<? extends GenericEffectPanelModel>) 169));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        IGenericEffectViewMob iGenericEffectViewMob;
        String name;
        String str;
        String name2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition != 0) {
            GenericEffectPanelModel item = getItem(adapterPosition);
            String name3 = null;
            if (item != null && (str = item.LIZ) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) MiPushMessage.KEY_TITLE, false, 2, (Object) null)) {
                Map<String, List<Integer>> subTitleIndexList = this.g.getSubTitleIndexList();
                GenericEffectCategoryModel genericEffectCategoryModel = this.l;
                if (genericEffectCategoryModel != null) {
                    name2 = genericEffectCategoryModel.getName();
                } else {
                    name2 = null;
                }
                List<Integer> arrayList = subTitleIndexList.get(name2);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (arrayList.isEmpty() || adapterPosition > ((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).intValue()) {
                    arrayList.add(Integer.valueOf(adapterPosition));
                }
                Map<String, List<Integer>> subTitleIndexList2 = this.g.getSubTitleIndexList();
                GenericEffectCategoryModel genericEffectCategoryModel2 = this.l;
                if (genericEffectCategoryModel2 != null) {
                    name3 = genericEffectCategoryModel2.getName();
                }
                subTitleIndexList2.put(name3, arrayList);
                return;
            }
            Integer num = this.k.LJ;
            int i = this.f12770m;
            if (((num == null || num.intValue() != i) && (this.k.LJ != null || this.f12770m != 0)) || (iGenericEffectViewMob = this.k.LIZ) == null) {
                return;
            }
            int adapterPosition2 = holder.getAdapterPosition();
            GenericEffectCategoryModel genericEffectCategoryModel3 = this.l;
            if (genericEffectCategoryModel3 != null) {
                name = genericEffectCategoryModel3.getName();
            } else {
                name = null;
            }
            iGenericEffectViewMob.LJII(adapterPosition2, null, name, new ALambdaS920S0100000_36(this, 480));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((BaseStickerViewHolder) viewHolder, i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    /* renamed from: LLLLLIL */
    public final void onBindViewHolder(BaseStickerViewHolder<GenericEffectPanelModel> holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LLLLLLL(holder);
        super.onBindViewHolder(holder, i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((BaseStickerViewHolder) viewHolder, i, list);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    /* renamed from: LLLLLILLIL */
    public final void onBindViewHolder(BaseStickerViewHolder<GenericEffectPanelModel> holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LLLLLLL(holder);
        super.onBindViewHolder(holder, i, payloads);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryGenericEffectAdapter(IGenericEffectDataManager stickerDataManager, InterfaceC1825220xUL<GenericEffectPanelModel> listViewModel, C1825290xUS listViewConfigure, AutoUseGenericEffectMatcherController autoUseGenericEffectMatcherController, GenericEffectPanelActions genericEffectPanelActions, GenericEffectDependency$Optional optionalDependency, GenericEffectCategoryModel genericEffectCategoryModel, int i) {
        super(listViewModel, listViewConfigure);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        this.g = stickerDataManager;
        this.h = listViewConfigure;
        this.i = autoUseGenericEffectMatcherController;
        this.j = genericEffectPanelActions;
        this.k = optionalDependency;
        this.l = genericEffectCategoryModel;
        this.f12770m = i;
    }
}
