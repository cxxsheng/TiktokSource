package com.ss.android.ugc.aweme.im.sdk.relations.newpanel;

import X.AbstractC1843740xyD;
import X.C083M;
import X.C1737540vCv;
import X.C1740710vI2;
import X.C1840280xsd;
import X.C1840480xsx;
import X.C1840570xt6;
import X.C1840610xtA;
import X.C1842960xwx;
import X.C1842990xx0;
import X.C397060Fan;
import X.InterfaceC1838970xqW;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.ICellInterceptorPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IPanelEventListener;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Set;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class ContactSelectFragmentAdapter extends AbstractC1843740xyD<ContactSelectBaseViewHolder, IMContact> {
    public final InterfaceC1838970xqW A;
    public final ContactParams B;
    public final Set<IPanelEventListener> C;
    public final List<Triple<IMContact, Integer, Integer>> D;
    public final int E;
    public List<C1840570xt6> F;
    public List<? extends IMContact> G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public RecyclerView f10828J;
    public View K;
    public boolean L;
    public final ContactSelectListViewModel M;
    public final Function4<? super Integer, ? super Integer, ? super View, ? super Function0<Unit>, Unit> N;
    public final Fragment y;
    public BottomSheetDialog z;

    @Override // X.AbstractC1843740xyD
    public final int LLLLZIL() {
        if (this.K == null) {
            return 0;
        }
        return 1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.x.LIZ() + LLLLZIL();
    }

    @Override // X.AbstractC1843740xyD, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.x.LIZ() + LLLLZIL() + (this.mShowFooter ? 1 : 0);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < LLLLZIL()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.f10828J = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.f10828J = null;
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        C083M c083m = this.B.LJIIIZ.LJIILIIL;
        if (c083m == null) {
            return super.LLLLIL(view);
        }
        Integer num = c083m.LIZIZ;
        if (num != null) {
            return num.intValue();
        }
        return super.LLLLIL(view);
    }

    public final void LLLLZLLLI(IMContact iMContact) {
        List<? extends IMContact> list;
        int iIndexOf;
        if (iMContact != null && (list = this.G) != null && (iIndexOf = list.indexOf(iMContact)) >= 0) {
            notifyItemChanged(iIndexOf + LLLLZIL());
            this.M.kl1(iMContact);
        }
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.B.LJIIIZ.LJIILIIL == null) {
            RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
            Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateFooterViewHolder, "onCreateFooterViewHolder(...)");
            return viewHolderOnCreateFooterViewHolder;
        }
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder2 = super.onCreateFooterViewHolder(parent);
        View view = viewHolderOnCreateFooterViewHolder2.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtStatusView");
        DmtStatusView dmtStatusView = (DmtStatusView) view;
        DmtStatusView.Builder builderNewBuilder = dmtStatusView.newBuilder();
        C083M c083m = this.B.LJIIIZ.LJIILIIL;
        Intrinsics.checkNotNull(c083m);
        View view2 = c083m.LIZ;
        if (view2 != null) {
            builderNewBuilder.setEmptyView(view2);
        }
        dmtStatusView.setBuilder(builderNewBuilder);
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder2);
        return viewHolderOnCreateFooterViewHolder2;
    }

    public final void LLLLZLLIL(C1840480xsx contactData) {
        C083M c083m;
        Intrinsics.checkNotNullParameter(contactData, "contactData");
        this.F = contactData.LJ;
        this.I = contactData.LJFF;
        List<IMContact> list = contactData.LIZLLL;
        this.G = list;
        this.H = contactData.LIZJ;
        LLLLZLL(list);
        if (!this.I) {
            if (!this.H && (c083m = this.B.LJIIIZ.LJIILIIL) != null && c083m.LIZ != null) {
                setShowFooter(true);
                LLLLLLLLLL();
                return;
            } else {
                setShowFooter(false);
                LLLLJI();
                return;
            }
        }
        setShowFooter(true);
        resetLoadMoreState();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        DmtStatusView dmtStatusView;
        ContactParams contactParams;
        ListParams listParams;
        ICellInterceptorPanelEventListener iCellInterceptorPanelEventListener;
        ContactSelectBaseViewHolder contactSelectBaseViewHolder;
        ICellInterceptorPanelEventListener iCellInterceptorPanelEventListener2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof ContactSelectBaseViewHolder) && (contactSelectBaseViewHolder = (ContactSelectBaseViewHolder) holder) != null) {
            int adapterPosition = holder.getAdapterPosition() - LLLLZIL();
            if (!CollectionsKt___CollectionsKt.contains((Set) contactSelectBaseViewHolder.b.z.getValue(), contactSelectBaseViewHolder.z) && (iCellInterceptorPanelEventListener2 = contactSelectBaseViewHolder.a.LIZIZ) != null) {
                iCellInterceptorPanelEventListener2.LJ(new PanelEvent(2147483641, contactSelectBaseViewHolder.z, contactSelectBaseViewHolder.e.B.LJIIZILJ, contactSelectBaseViewHolder.b.ul1(), null, contactSelectBaseViewHolder.b.ml1(), contactSelectBaseViewHolder.b.nl1(), Integer.valueOf(adapterPosition), 32));
            }
            IMContact iMContact = contactSelectBaseViewHolder.z;
            if (iMContact != null) {
                ((Set) contactSelectBaseViewHolder.b.z.getValue()).add(iMContact);
            }
        }
        if (isShowFooter() && holder.getAdapterPosition() == getItemCount() - 1) {
            View view = holder.itemView;
            if ((view instanceof DmtStatusView) && (dmtStatusView = (DmtStatusView) view) != null && (contactParams = this.B) != null && (listParams = contactParams.LJIIIZ) != null && (iCellInterceptorPanelEventListener = listParams.LIZIZ) != null) {
                iCellInterceptorPanelEventListener.LIZ(dmtStatusView);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < LLLLZIL()) {
            return;
        }
        ContactSelectBaseViewHolder contactSelectBaseViewHolder = (ContactSelectBaseViewHolder) holder;
        ViewGroup.LayoutParams layoutParams = contactSelectBaseViewHolder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (i == getItemCount() - 1) {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, this.E);
        } else {
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
        }
        IMContact item = getItem(i);
        if (item != null) {
            SharePackage sharePackage = null;
            if (holder instanceof C1842990xx0) {
                ContactSelectBaseViewHolder contactSelectBaseViewHolder2 = (ContactSelectBaseViewHolder) holder;
                FragmentActivity activity = this.y.getActivity();
                ContactParams contactParams = this.B;
                if (contactParams != null) {
                    sharePackage = contactParams.LJIIZILJ;
                }
                contactSelectBaseViewHolder2.B = C1842960xwx.LIZIZ(activity, sharePackage);
            }
            contactSelectBaseViewHolder.h2(item, getItem(i - 1), i);
            contactSelectBaseViewHolder.A = this.N;
            TimonTransmit.android_view_View_post(holder.itemView, new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter$mobFirstFrame$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RecyclerView.LayoutManager layoutManager;
                    ContactSelectFragmentAdapter contactSelectFragmentAdapter = this.a;
                    if (contactSelectFragmentAdapter.L) {
                        return;
                    }
                    int i2 = i;
                    RecyclerView recyclerView = contactSelectFragmentAdapter.f10828J;
                    if (recyclerView != null) {
                        layoutManager = recyclerView.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    C1840280xsd.LIZ(i2, layoutManager, this.a.getBasicItemCount(), new ALambdaS920S0100000_36(this.a, 396));
                }
            });
            View view = holder.itemView;
            if ((view instanceof ViewGroup) && view != null) {
                C1737540vCv.LIZ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        ShowType showType;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == Integer.MAX_VALUE) {
            LinearLayout linearLayout = new LinearLayout(parent.getContext());
            linearLayout.setOrientation(1);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, -2));
            View view = this.K;
            if (view != null) {
                ViewExtensionsKt.LJIIIZ(view);
            }
            View view2 = this.K;
            Intrinsics.checkNotNull(view2);
            linearLayout.addView(view2);
            return new C397060Fan(linearLayout);
        }
        ListParams listParams = this.B.LJIIIZ;
        if (listParams != null && (showType = listParams.LJIIJJI) != null) {
            int i2 = C1840610xtA.LIZ[showType.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        return new C1842990xx0(this, this.M, parent, this.B.LJIIIZ, this.C, this.y);
                    }
                } else {
                    ContactSelectListViewModel contactSelectListViewModel = this.M;
                    ContactParams contactParams = this.B;
                    return new ContactSelectShortViewHolder(this, contactSelectListViewModel, parent, contactParams.LJIIIZ, this.C, contactParams.LIZ.LIZLLL, this.y);
                }
            } else {
                ContactSelectListViewModel contactSelectListViewModel2 = this.M;
                ContactParams contactParams2 = this.B;
                return new ContactSelectHighViewHolder(this, contactSelectListViewModel2, parent, contactParams2.LJIIIZ, this.C, contactParams2.LIZ.LIZLLL, this.y);
            }
        }
        ContactSelectListViewModel contactSelectListViewModel3 = this.M;
        ContactParams contactParams3 = this.B;
        return new ContactSelectShortViewHolder(this, contactSelectListViewModel3, parent, contactParams3.LJIIIZ, this.C, contactParams3.LIZ.LIZLLL, this.y);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (Intrinsics.areEqual(CollectionsKt___CollectionsKt.firstOrNull((List) payloads), "select_payload") && (holder instanceof ContactSelectBaseViewHolder)) {
            IMContact item = getItem(i);
            if (item != null) {
                ContactSelectBaseViewHolder contactSelectBaseViewHolder = (ContactSelectBaseViewHolder) holder;
                contactSelectBaseViewHolder.getClass();
                contactSelectBaseViewHolder.q2(item);
                return;
            }
            return;
        }
        onBindViewHolder(holder, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ContactSelectFragmentAdapter(Fragment owner, BottomSheetDialog bottomSheetDialog, InterfaceC1838970xqW interfaceC1838970xqW, ContactParams enterRelationParams, Set<? extends IPanelEventListener> panelEventListenerSet, List<Triple<IMContact, Integer, Integer>> choiceOperationList) {
        ContactSelectListViewModel contactSelectListViewModel;
        super(null);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(enterRelationParams, "enterRelationParams");
        Intrinsics.checkNotNullParameter(panelEventListenerSet, "panelEventListenerSet");
        Intrinsics.checkNotNullParameter(choiceOperationList, "choiceOperationList");
        this.y = owner;
        this.z = bottomSheetDialog;
        this.A = interfaceC1838970xqW;
        this.B = enterRelationParams;
        this.C = panelEventListenerSet;
        this.D = choiceOperationList;
        this.E = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 40.0f);
        if (enterRelationParams.LJIIIZ.LJJ) {
            contactSelectListViewModel = (ContactSelectListViewModel) ViewModelProviders.of(owner).get(ContactSelectListViewModelWithRecentShare.class);
        } else {
            contactSelectListViewModel = (ContactSelectListViewModel) ViewModelProviders.of(owner).get(ContactSelectListViewModel.class);
        }
        this.M = contactSelectListViewModel;
        this.N = new Function4<Integer, Integer, View, Function0<? extends Unit>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter$mActionListener$1
            {
                super(4);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:140:0x04af  */
            /* JADX WARN: Type inference failed for: r11v2 */
            /* JADX WARN: Type inference failed for: r11v3, types: [com.ss.android.ugc.aweme.sharer.ui.SharePackage] */
            /* JADX WARN: Type inference failed for: r11v5 */
            /* JADX WARN: Type inference failed for: r16v5, types: [com.ss.android.ugc.aweme.sharer.ui.ITipParams] */
            /* JADX WARN: Type inference failed for: r17v5, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r18v5, types: [java.lang.Integer] */
            /* JADX WARN: Type inference failed for: r1v27 */
            /* JADX WARN: Type inference failed for: r1v28, types: [com.ss.android.ugc.aweme.sharer.ui.SharePackage] */
            /* JADX WARN: Type inference failed for: r1v40 */
            /* JADX WARN: Type inference failed for: r2v22, types: [com.im.platform.aweme.ug.IShareAbility] */
            @Override // kotlin.jvm.functions.Function4
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(java.lang.Integer r27, java.lang.Integer r28, android.view.View r29, kotlin.jvm.functions.Function0<? extends kotlin.Unit> r30) {
                /*
                    Method dump skipped, instructions count: 1307
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.ContactSelectFragmentAdapter$mActionListener$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        };
    }
}
