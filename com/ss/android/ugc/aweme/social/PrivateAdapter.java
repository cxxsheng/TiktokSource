package com.ss.android.ugc.aweme.social;

import X.AbstractC1328450kZ6;
import X.AbstractC874340YBp;
import X.C0GFZ;
import X.C0JZ8;
import X.C1334180kiL;
import X.C1388180m7R;
import X.C1388230m7W;
import X.C143Q;
import X.C14F6;
import X.C1748690vUu;
import X.C1DXG;
import X.C1DXP;
import X.C1DYU;
import X.C21629519e6;
import X.InterfaceC1389380m9N;
import X.InterfaceC1477705jg;
import X.InterfaceC20123613hn;
import X.InterfaceC869940Xxl;
import Y.AObjectS525S0100000_48;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.memories.FlashbackEntranceCategory;
import com.ss.android.ugc.aweme.memories.MemoriesEntranceType;
import com.ss.android.ugc.aweme.memories.flashback.FlashbackEntranceViewHolder;
import com.ss.android.ugc.aweme.profile.adapter.LiveViewHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes44.dex */
public final class PrivateAdapter extends AbstractC1328450kZ6 {
    public final FragmentActivity B;
    public final InterfaceC1477705jg C;
    public final InterfaceC869940Xxl<AbstractC874340YBp> D;
    public boolean E;
    public final boolean F;
    public boolean G;
    public boolean H;
    public C1334180kiL I;

    /* renamed from: J, reason: collision with root package name */
    public String f12697J;
    public C143Q K;
    public final SparseIntArray L;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final String f12698O;
    public RecyclerView P;
    public final List<InterfaceC1389380m9N> Q;
    public final C1DYU R;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final List<Aweme> getData() {
        return this.mItems;
    }

    /* renamed from: com.ss.android.ugc.aweme.social.PrivateAdapter$onBindBasicViewHolder$1, reason: invalid class name */
    /* loaded from: classes24.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Unit> {
        public AnonymousClass1(Object obj) {
            super(0, obj, PrivateAdapter.class, "hideFlashbackEntrance", "hideFlashbackEntrance()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateAdapter privateAdapter = (PrivateAdapter) this.receiver;
            privateAdapter.getClass();
            int iLLLZLZ = privateAdapter.LLLZLZ(MemoriesEntranceType.FLASHBACK);
            if (iLLLZLZ != -1) {
                privateAdapter.Q.remove(iLLLZLZ);
                privateAdapter.notifyItemRemoved(iLLLZLZ);
            }
        }
    }

    public final int LLLZLL() {
        return super.getBasicItemCount();
    }

    public final void LLLZZ() {
        this.L.clear();
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.Q.size() + super.getBasicItemCount();
    }

    public static void LLZIL() {
        HashMap map = new HashMap(1);
        map.put("enter_from", "personal_homepage");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ec_local_show", map, "com.ss.android.ugc.aweme.social.PrivateAdapter", "com.ss.android.ugc.aweme.social.PrivateAdapter", "mobLocalAlbumShow", "()V", "0");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void clearData() {
        int iLLLZLZ = LLLZLZ(MemoriesEntranceType.HEADER);
        if (iLLLZLZ >= 0) {
            this.Q.remove(iLLLZLZ);
        }
        super.clearData();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int basicItemCount = getBasicItemCount();
        if (basicItemCount != 0) {
            if (basicItemCount == 1 && LLLZIL(MemoriesEntranceType.HEADER)) {
                return 0;
            }
            if (this.mShowFooter) {
                return basicItemCount + 1;
            }
            return basicItemCount;
        }
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("profileListType: TYPE_PRIVATE_AWEME, itemCount: ");
        sb.append(getItemCount());
        sb.append(", baseCount: ");
        sb.append(getBasicItemCount());
        sb.append(", mShowDraftBox: false, mShowFooter: ");
        sb.append(this.mShowFooter);
        sb.append(", isMyProfile: true");
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void setShowFooter(boolean z) {
        super.setShowFooter(z);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void LLLLZI(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.LLLLZI(list);
    }

    @Override // X.AbstractC1328450kZ6
    public final boolean LLLZI(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder.getItemViewType() == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(List<? extends Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        super.setData(list);
    }

    public final Aweme LLLZL(int i) {
        int size = i - this.Q.size();
        List<T> list = this.mItems;
        if (list == 0 || size < 0 || size >= list.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(size);
    }

    public final int LLLZLZ(MemoriesEntranceType memoriesEntranceType) {
        Iterator<InterfaceC1389380m9N> it = this.Q.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (it.next().getType() != memoriesEntranceType) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        int i2 = this.L.get(i, -1);
        if (-1 == i2) {
            int itemViewType = super.getItemViewType(i);
            this.L.put(i, itemViewType);
            return itemViewType;
        }
        return i2;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(parent);
        this.I = (C1334180kiL) viewHolderOnCreateFooterViewHolder;
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        LLLZZ();
        unregisterAdapterDataObserver(this.R);
    }

    public final boolean LLLZIL(MemoriesEntranceType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        List<InterfaceC1389380m9N> list = this.Q;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((InterfaceC1389380m9N) it.next()).getType() == type) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int LLZLL(MemoriesEntranceType memoriesEntranceType) {
        List<InterfaceC1389380m9N> list = this.Q;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((InterfaceC1389380m9N) obj).getType() == memoriesEntranceType) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.P = recyclerView;
        LLLZZ();
        try {
            registerAdapterDataObserver(this.R);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.so.pri36", "oatt1trec8v", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LLZILL(AObjectS525S0100000_48 onDone) {
        Intrinsics.checkNotNullParameter(onDone, "onDone");
        if (this.B == null) {
            return;
        }
        if (!C0JZ8.LIZ().isMemoriesEntranceOpen()) {
            int iLLLZLZ = LLLZLZ(MemoriesEntranceType.FLASHBACK);
            if (iLLLZLZ != -1) {
                this.Q.remove(iLLLZLZ);
                notifyItemRemoved(iLLLZLZ);
                return;
            }
            return;
        }
        int iLLLZLZ2 = LLLZLZ(MemoriesEntranceType.FLASHBACK);
        if (iLLLZLZ2 != -1) {
            InterfaceC1389380m9N interfaceC1389380m9N = this.Q.get(iLLLZLZ2);
            Intrinsics.checkNotNull(interfaceC1389380m9N, "null cannot be cast to non-null type com.ss.android.ugc.aweme.memories.FlashbackEntranceData");
            if (((C1388180m7R) interfaceC1389380m9N).LIZJ == FlashbackEntranceCategory.DEFAULT && (C0JZ8.LIZIZ().needHidePromotePrivateFlashbackEntrance() || C0JZ8.LIZ().checkLocalMemoryPermission(this.B))) {
                this.Q.remove(iLLLZLZ2);
                notifyItemRemoved(iLLLZLZ2);
                LLZILL(onDone);
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PrivateAdapter$prepareFlashbackEntrance$1(this, onDone, null), 2, null);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < this.Q.size()) {
            int i2 = C1388230m7W.LIZ[this.Q.get(i).getType().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 == 5) {
                                return 18;
                            }
                            throw new NoWhenBranchMatchedException();
                        }
                        return 15;
                    }
                    return 14;
                }
                return 16;
            }
            return 10;
        }
        Aweme awemeLLLZL = LLLZL(i);
        if (this.M && !C21629519e6.LJJJZ(awemeLLLZL) && C21629519e6.LJJIII(awemeLLLZL)) {
            return 17;
        }
        if (awemeLLLZL != null && awemeLLLZL.getAwemeType() == 2) {
            return 8;
        }
        return 9;
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        RecyclerView.ViewHolder viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (this.G && LLLZI(holder)) {
            InterfaceC869940Xxl<AbstractC874340YBp> interfaceC869940Xxl = this.D;
            if (holder instanceof AbstractC874340YBp) {
                viewHolder = holder;
            } else {
                viewHolder = null;
            }
            interfaceC869940Xxl.LJFF(viewHolder);
        }
        if (holder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) holder;
            liveViewHolder.h.a.observe(liveViewHolder.a, liveViewHolder);
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(10, true);
        interfaceC20123613hnLIZJ.LJIILLIIL();
        if (interfaceC20123613hnLIZJ.LJI() && !(holder instanceof C1DXP)) {
            interfaceC20123613hnLIZJ.LJIIJJI(holder.getLayoutPosition());
        }
    }

    @Override // X.AbstractC1328450kZ6, X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof LiveViewHolder) {
            LiveViewHolder liveViewHolder = (LiveViewHolder) holder;
            liveViewHolder.h.a.removeObserver(liveViewHolder);
        } else if (holder instanceof C1334180kiL) {
            C1DXG.LIZ.getClass();
        } else if (holder instanceof FlashbackEntranceViewHolder) {
            holder.getClass();
        }
        InterfaceC20123613hn interfaceC20123613hnLIZJ = C14F6.LIZJ(10, true);
        if (interfaceC20123613hnLIZJ.LJI() && (holder instanceof C1DXP)) {
            interfaceC20123613hnLIZJ.LJIIJJI(holder.getLayoutPosition());
        }
    }

    public final void LLZLI(int i, List list) {
        Aweme aweme = null;
        if (this.E) {
            MemoriesEntranceType memoriesEntranceType = MemoriesEntranceType.RECENT_DELETE;
            int iLLLZLZ = LLLZLZ(memoriesEntranceType);
            if (list != null && !list.isEmpty()) {
                List<InterfaceC1389380m9N> list2 = this.Q;
                if (list != null) {
                    aweme = (Aweme) list.get(0);
                }
                list2.set(iLLLZLZ, new C0GFZ(memoriesEntranceType, "", aweme, i));
                notifyItemChanged(iLLLZLZ);
                return;
            }
            this.E = false;
            this.Q.remove(iLLLZLZ);
            notifyItemRemoved(iLLLZLZ);
            return;
        }
        if (!C1748690vUu.LIZIZ(list)) {
            return;
        }
        this.E = true;
        int iLLLZLZ2 = LLLZLZ(MemoriesEntranceType.HEADER);
        List<InterfaceC1389380m9N> list3 = this.Q;
        int i2 = iLLLZLZ2 + 1;
        MemoriesEntranceType memoriesEntranceType2 = MemoriesEntranceType.RECENT_DELETE;
        if (list != null) {
            aweme = (Aweme) list.get(0);
        }
        list3.add(i2, new C0GFZ(memoriesEntranceType2, "", aweme, i));
        notifyItemInserted(i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x017a  */
    /* JADX WARN: Type inference failed for: r0v47, types: [X.0jrt] */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateBasicViewHolder(final android.view.ViewGroup r8, int r9) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 466
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.PrivateAdapter.onCreateBasicViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0207  */
    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r16, int r17) {
        /*
            Method dump skipped, instructions count: 624
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.PrivateAdapter.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLZ(C1DXP c1dxp, Aweme aweme, int i) {
        int i2;
        this.Q.size();
        c1dxp.getClass();
        c1dxp.p2(aweme, i, this.G, this.f12698O, true, 10);
        c1dxp.d = this.F;
        if (TextUtils.equals("", ((Aweme) c1dxp.a).getAid())) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        c1dxp.z.setVisibility(i2);
        c1dxp.D2(this.f12697J);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1DYU] */
    public PrivateAdapter(FragmentActivity fragmentActivity, InterfaceC1477705jg mOnAwemeClickListener, InterfaceC869940Xxl<AbstractC874340YBp> mOnViewAttachedToWindowListener, boolean z) {
        Intrinsics.checkNotNullParameter(mOnAwemeClickListener, "mOnAwemeClickListener");
        Intrinsics.checkNotNullParameter(mOnViewAttachedToWindowListener, "mOnViewAttachedToWindowListener");
        this.B = fragmentActivity;
        this.C = mOnAwemeClickListener;
        this.D = mOnViewAttachedToWindowListener;
        this.E = z;
        this.F = true;
        this.H = true;
        this.L = new SparseIntArray(18);
        this.f12698O = "personal_homepage";
        List<InterfaceC1389380m9N> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        if (this.E) {
            listSynchronizedList.add(new C0GFZ(MemoriesEntranceType.RECENT_DELETE));
        }
        Intrinsics.checkNotNullExpressionValue(listSynchronizedList, "apply(...)");
        this.Q = listSynchronizedList;
        this.R = new RecyclerView.AdapterDataObserver() { // from class: X.1DYU
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                this.LIZ.LLLZZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                this.LIZ.LLLZZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                this.LIZ.LLLZZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                this.LIZ.LLLZZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                this.LIZ.LLLZZ();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                this.LIZ.LLLZZ();
            }
        };
    }
}
