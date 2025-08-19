package com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter;

import X.AbstractC1306360jzT;
import X.AbstractC1334170kiK;
import X.InterfaceC1304240jw3;
import X.InterfaceC1306300jzN;
import X.InterfaceC1306350jzS;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.discovery.api.IDiscoverService;
import com.ss.android.ugc.aweme.teen.discovery.api.ITeenAlbumViewHolder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes22.dex */
public final class TeenCollectDetailAlbumAdapter extends AbstractC1334170kiK implements InterfaceC1304240jw3 {
    public String A;
    public boolean B;
    public final InterfaceC1306350jzS v;
    public final List<TeenAlbumInfo> w;
    public final ArrayList<AbstractC1306360jzT> x;
    public final List<String> y;
    public RecyclerView.ViewHolder z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return ((ArrayList) this.w).size();
    }

    public final void LLLLLZIL() {
        AbstractC1306360jzT abstractC1306360jzT;
        View view;
        ArrayList arrayList = new ArrayList();
        int size = this.x.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            AbstractC1306360jzT abstractC1306360jzT2 = this.x.get(i2);
            Intrinsics.checkNotNullExpressionValue(abstractC1306360jzT2, "get(...)");
            AbstractC1306360jzT abstractC1306360jzT3 = abstractC1306360jzT2;
            if (abstractC1306360jzT3.getAdapterPosition() >= 0 && (view = abstractC1306360jzT3.itemView) != null) {
                if (view.getGlobalVisibleRect(new Rect()) && r1.height() >= view.getHeight() - UIUtils.dip2Px(view.getContext(), 4.0f) && LLLLLZL(abstractC1306360jzT3)) {
                    arrayList.add(Integer.valueOf(i2));
                }
            }
        }
        if (arrayList.size() > 0) {
            int iIntValue = ((Number) arrayList.get(0)).intValue();
            int size2 = arrayList.size();
            int top = UserPublishActiveness.INVALID_VALUE;
            int left = UserPublishActiveness.INVALID_VALUE;
            while (i < size2) {
                AbstractC1306360jzT abstractC1306360jzT4 = this.x.get(((Number) arrayList.get(i)).intValue());
                Intrinsics.checkNotNullExpressionValue(abstractC1306360jzT4, "get(...)");
                AbstractC1306360jzT abstractC1306360jzT5 = abstractC1306360jzT4;
                if (abstractC1306360jzT5.itemView.getTop() < top) {
                    top = abstractC1306360jzT5.itemView.getTop();
                    left = abstractC1306360jzT5.itemView.getLeft();
                    iIntValue = ((Number) arrayList.get(i)).intValue();
                } else if (abstractC1306360jzT5.itemView.getTop() == top && abstractC1306360jzT5.itemView.getLeft() < left) {
                    left = abstractC1306360jzT5.itemView.getLeft();
                    iIntValue = ((Number) arrayList.get(i)).intValue();
                }
                i++;
            }
            if (iIntValue > -1) {
                AbstractC1306360jzT abstractC1306360jzT6 = this.x.get(iIntValue);
                Intrinsics.checkNotNullExpressionValue(abstractC1306360jzT6, "get(...)");
                LLLLLZ(abstractC1306360jzT6);
                return;
            }
            return;
        }
        ArrayList<AbstractC1306360jzT> arrayList2 = this.x;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<AbstractC1306360jzT> it = arrayList2.iterator();
        int i3 = 0;
        int i4 = -1;
        while (it.hasNext()) {
            AbstractC1306360jzT next = it.next();
            int i5 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC1306360jzT abstractC1306360jzT7 = next;
            if (abstractC1306360jzT7.getAdapterPosition() >= 0 && LLLLLZL(abstractC1306360jzT7)) {
                View itemView = abstractC1306360jzT7.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                Rect rect = new Rect();
                itemView.getGlobalVisibleRect(rect);
                int iWidth = (rect.bottom - rect.top) * rect.width();
                if (iWidth > i3) {
                    i4 = i;
                    i3 = iWidth;
                }
            }
            arrayList3.add(Unit.INSTANCE);
            i = i5;
        }
        if (i4 != -1 && (abstractC1306360jzT = this.x.get(i4)) != null) {
            LLLLLZ(abstractC1306360jzT);
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter.TeenCollectDetailAlbumAdapter$onCreateBasicViewHolder$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Boolean> {
        public AnonymousClass1(Object obj) {
            super(1, obj, TeenCollectDetailAlbumAdapter.class, "isItemHaveRunGif", "isItemHaveRunGif(Ljava/lang/String;)Z", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(String str) {
            return Boolean.valueOf(((ArrayList) ((TeenCollectDetailAlbumAdapter) this.receiver).y).contains(str));
        }
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        if (this.B == z) {
            return;
        }
        this.B = z;
        Iterator<AbstractC1306360jzT> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().LJIILJJIL(z);
        }
    }

    public TeenCollectDetailAlbumAdapter(InterfaceC1306350jzS fragmentContext) {
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.v = fragmentContext;
        this.w = new ArrayList();
        this.x = new ArrayList<>();
        this.y = new ArrayList();
        this.A = "";
        LLLLLJIL(R.string.__res_0x7f11226e);
    }

    public final boolean LLLLLZL(RecyclerView.ViewHolder viewHolder) {
        TeenAlbumInfo teenAlbumInfo;
        UrlModel dynamicCover;
        Object obj = ((ArrayList) this.w).get(viewHolder.getAdapterPosition());
        if ((obj instanceof TeenAlbumInfo) && (teenAlbumInfo = (TeenAlbumInfo) obj) != null && (dynamicCover = teenAlbumInfo.getDynamicCover()) != null && dynamicCover.getUri() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (!CollectionsKt___CollectionsKt.contains(this.x, holder) && (holder instanceof AbstractC1306360jzT)) {
            this.x.add(holder);
        }
        if (holder instanceof InterfaceC1306300jzN) {
            ((InterfaceC1306300jzN) holder).LLJILJIL();
        }
        LLLLLZIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (CollectionsKt___CollectionsKt.contains(this.x, holder) && (holder instanceof AbstractC1306360jzT)) {
            this.x.remove(holder);
        }
        if (holder instanceof InterfaceC1306300jzN) {
            ((InterfaceC1306300jzN) holder).onDetached();
        }
        LLLLLZIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLLLLZ(RecyclerView.ViewHolder viewHolder) {
        ITeenAlbumViewHolder iTeenAlbumViewHolder;
        ITeenAlbumViewHolder iTeenAlbumViewHolder2;
        String albumId = ((TeenAlbumInfo) ((ArrayList) this.w).get(viewHolder.getAdapterPosition())).getAlbumId();
        if (Intrinsics.areEqual(albumId, this.A)) {
            return;
        }
        Object obj = this.z;
        if ((obj instanceof ITeenAlbumViewHolder) && (iTeenAlbumViewHolder2 = (ITeenAlbumViewHolder) obj) != null) {
            iTeenAlbumViewHolder2.stopGif();
        }
        if ((viewHolder instanceof ITeenAlbumViewHolder) && (iTeenAlbumViewHolder = (ITeenAlbumViewHolder) viewHolder) != null) {
            iTeenAlbumViewHolder.showGif();
        }
        ((ArrayList) this.y).add(albumId);
        this.z = viewHolder;
        if (albumId == null) {
            albumId = "";
        }
        this.A = albumId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder vh, int i) {
        ITeenAlbumViewHolder iTeenAlbumViewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        if ((vh instanceof ITeenAlbumViewHolder) && (iTeenAlbumViewHolder = (ITeenAlbumViewHolder) vh) != null) {
            iTeenAlbumViewHolder.bind((TeenAlbumInfo) ((ArrayList) this.w).get(i), i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Object objProvideTeenAlbumViewHolder;
        Intrinsics.checkNotNullParameter(parent, "parent");
        IDiscoverService iDiscoverService = (IDiscoverService) ServiceManagerExt.getOrDowngrade(Reflection.getOrCreateKotlinClass(IDiscoverService.class));
        if (iDiscoverService != null) {
            Context context = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            objProvideTeenAlbumViewHolder = iDiscoverService.provideTeenAlbumViewHolder(context, new AnonymousClass1(this), this.v, true);
        } else {
            objProvideTeenAlbumViewHolder = null;
        }
        Intrinsics.checkNotNull(objProvideTeenAlbumViewHolder, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.ViewHolder");
        return (RecyclerView.ViewHolder) objProvideTeenAlbumViewHolder;
    }
}
