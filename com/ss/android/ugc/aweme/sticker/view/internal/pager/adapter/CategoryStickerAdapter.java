package com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter;

import X.C0RRQ;
import X.C0RWV;
import X.C1825260xUP;
import X.C1825290xUS;
import X.C1827240xXb;
import X.C1827250xXc;
import X.InterfaceC1825220xUL;
import X.InterfaceC1826760xWp;
import X.InterfaceC700110RRm;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.panel.defaultpanel.viewholder.EffectLockStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.widget.NewEffectResourceStickerViewV2ExtKt;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class CategoryStickerAdapter extends StickerAdapter<Effect> {
    public final InterfaceC700130RRo g;
    public final InterfaceC708930Rke h;
    public final C1825290xUS i;
    public final InterfaceC700110RRm j;
    public final C1825260xUP k;
    public final EffectCategoryModel l;

    /* renamed from: m, reason: collision with root package name */
    public final int f12858m;
    public InterfaceC1826760xWp n;

    public C1827240xXb LLLLLLLLL() {
        return this.i.LJII;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public void LLLLIL(BaseStickerViewHolder<Effect> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.enableItemTouchScale(LLLLLLLLL().LJIILL, LLLLLLLLL().LJIILJJIL);
    }

    public void LLLLLLLZIL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, 492));
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registerHeaderAndFooter(registry);
        registry.LIZ(new ALambdaS920S0100000_36(this, 493), new ALambdaS920S0100000_36(this, 494));
        registry.LIZ(new ALambdaS920S0100000_36(this, 495), new ALambdaS920S0100000_36(this, 496));
        registry.LIZ(new ALambdaS920S0100000_36(this, 497), new ALambdaS920S0100000_36(this, 498));
        LLLLLLLZIL(registry);
    }

    public final void LLLLLLL(BaseStickerViewHolder<Effect> baseStickerViewHolder) {
        if (baseStickerViewHolder instanceof EffectLockStickerViewHolder) {
            EffectLockStickerViewHolder effectLockStickerViewHolder = (EffectLockStickerViewHolder) baseStickerViewHolder;
            if (effectLockStickerViewHolder.c != getListViewModel()) {
                InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
                effectLockStickerViewHolder.getClass();
                Intrinsics.checkNotNullParameter(listViewModel, "<set-?>");
                effectLockStickerViewHolder.c = listViewModel;
            }
        }
        if (baseStickerViewHolder instanceof C0RWV) {
            C0RWV c0rwv = (C0RWV) baseStickerViewHolder;
            if (c0rwv.c != getListViewModel()) {
                InterfaceC1825220xUL<Effect> listViewModel2 = getListViewModel();
                c0rwv.getClass();
                Intrinsics.checkNotNullParameter(listViewModel2, "<set-?>");
                c0rwv.c = listViewModel2;
            }
        }
    }

    public final Pair<FrameLayout, EffectResourceStickerView> LLLLLLLLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LLLLLLLLL().LJJIZ) {
            return NewEffectResourceStickerViewV2ExtKt.LIZIZ(LLLLLLLLL(), context, LLLLLLLLL().LJJIJLIJ);
        }
        return C1827250xXc.LIZLLL(LLLLLLLLL(), context, LLLLLLLLL().LJJIJLIJ);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void setData(List<? extends Effect> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.d.isEmpty()) {
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS561S0200000_36((List) data, (List<? extends Effect>) this, (CategoryStickerAdapter) 171));
        } else {
            ThreadExtensionKt.LIZIZ(new ALambdaS561S0200000_36(this, (CategoryStickerAdapter) data, (List<? extends Effect>) 172));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String name;
        C0RRQ c0rrq;
        String name2;
        String id;
        String name3;
        String name4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        int adapterPosition = holder.getAdapterPosition();
        if (adapterPosition != 0) {
            Effect item = getItem(adapterPosition);
            String name5 = null;
            if (item != null && (id = item.getId()) != null && StringsKt__StringsKt.contains$default((CharSequence) id, (CharSequence) MiPushMessage.KEY_TITLE, false, 2, (Object) null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CategoryStickerAdapter onViewAttachedToWindow ");
                EffectCategoryModel effectCategoryModel = this.l;
                if (effectCategoryModel != null) {
                    name3 = effectCategoryModel.getName();
                } else {
                    name3 = null;
                }
                sb.append(name3);
                sb.append(" contains title, pos = ");
                sb.append(adapterPosition);
                StringBuilderCache.release(sb);
                Map<String, List<Integer>> subTitleIndexList = this.g.getSubTitleIndexList();
                EffectCategoryModel effectCategoryModel2 = this.l;
                if (effectCategoryModel2 != null) {
                    name4 = effectCategoryModel2.getName();
                } else {
                    name4 = null;
                }
                List<Integer> arrayList = subTitleIndexList.get(name4);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (arrayList.isEmpty() || adapterPosition > ((Number) CollectionsKt___CollectionsKt.last((List) arrayList)).intValue()) {
                    arrayList.add(Integer.valueOf(adapterPosition));
                }
                Map<String, List<Integer>> subTitleIndexList2 = this.g.getSubTitleIndexList();
                EffectCategoryModel effectCategoryModel3 = this.l;
                if (effectCategoryModel3 != null) {
                    name5 = effectCategoryModel3.getName();
                }
                subTitleIndexList2.put(name5, arrayList);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CategoryStickerAdapter onViewAttachedToWindow curSelectTab = ");
            sb2.append(this.k.LJ);
            sb2.append(' ');
            EffectCategoryModel effectCategoryModel4 = this.l;
            if (effectCategoryModel4 != null) {
                name = effectCategoryModel4.getName();
            } else {
                name = null;
            }
            sb2.append(name);
            sb2.append(", curTab = ");
            sb2.append(this.f12858m);
            StringBuilderCache.release(sb2);
            Integer num = this.k.LJ;
            int i = this.f12858m;
            if (num == null || num.intValue() != i || (c0rrq = this.k.LIZ) == null) {
                return;
            }
            int adapterPosition2 = holder.getAdapterPosition();
            EffectCategoryModel effectCategoryModel5 = this.l;
            if (effectCategoryModel5 != null) {
                name2 = effectCategoryModel5.getName();
            } else {
                name2 = null;
            }
            c0rrq.LJII(adapterPosition2, null, name2, new ALambdaS920S0100000_36(this, 491));
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((BaseStickerViewHolder) viewHolder, i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    /* renamed from: LLLLLIL */
    public final void onBindViewHolder(BaseStickerViewHolder<Effect> holder, int i) {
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
    public final void onBindViewHolder(BaseStickerViewHolder<Effect> holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        LLLLLLL(holder);
        super.onBindViewHolder(holder, i, payloads);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CategoryStickerAdapter(InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL listViewModel, C1825290xUS listViewConfigure, InterfaceC700110RRm interfaceC700110RRm, C1825260xUP optionalDependency, EffectCategoryModel effectCategoryModel, int i) {
        super(listViewModel, listViewConfigure);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(listViewConfigure, "listViewConfigure");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        this.g = stickerDataManager;
        this.h = tagHandler;
        this.i = listViewConfigure;
        this.j = interfaceC700110RRm;
        this.k = optionalDependency;
        this.l = effectCategoryModel;
        this.f12858m = i;
    }
}
