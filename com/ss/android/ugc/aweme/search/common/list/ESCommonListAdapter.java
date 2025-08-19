package com.ss.android.ugc.aweme.search.common.list;

import X.AbstractC1331840keZ;
import X.AbstractC621880OKp;
import X.C08NC;
import X.C0OLX;
import X.C0WJ0;
import X.C0Y11;
import X.C0Z7D;
import X.C1171180gTR;
import X.C1181120gjT;
import X.C1334180kiL;
import X.C879690YWe;
import X.C889920Yot;
import X.C890440Ypj;
import X.C891290Yr6;
import X.C891620Yrd;
import X.C891630Yre;
import X.C891640Yrf;
import X.C891710Yrm;
import X.C891720Yrn;
import X.C891780Yrt;
import X.InterfaceC2295641Emd;
import X.InterfaceC872300Y3t;
import X.InterfaceC877010YLw;
import X.InterfaceC881850Ybs;
import X.InterfaceC881890Ybw;
import X.InterfaceC890150YpG;
import X.InterfaceC891700Yrl;
import X.InterfaceC891790Yru;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityDynamicPatch;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolderFactory;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.bean.ECViewHolderParam;
import com.ss.android.ugc.aweme.search.common.topsection.TopSectionManager;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.common.async.controller.AsyncVhManager;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes15.dex */
public final class ESCommonListAdapter extends AbstractC1331840keZ<SearchAggregateCommodity> implements C08NC, InterfaceC2295641Emd<SearchAggregateCommodity>, InterfaceC881850Ybs {
    public final Fragment B;
    public final ECSearchParam C;
    public final ESCommonList D;
    public TopSectionManager E;
    public final Lazy F;
    public String G;
    public InterfaceC891700Yrl H;
    public C891290Yr6 I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f12053J;
    public C891630Yre K;
    public C891620Yrd L;
    public C891780Yrt M;
    public AsyncVhManager<SearchAggregateCommodity> N;

    /* renamed from: O, reason: collision with root package name */
    public final C889920Yot f12054O;
    public ECViewHolderParam P;
    public boolean Q;
    public final Map<Integer, WeakReference<RecyclerView.ViewHolder>> R;
    public final List<Integer> S;
    public final Map<Integer, Integer> T;
    public final Map<Integer, Boolean> U;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // X.InterfaceC881850Ybs
    public final InterfaceC881890Ybw LLJJJJ() {
        return this.E;
    }

    public final C890440Ypj LLLZIL() {
        return (C890440Ypj) this.F.getValue();
    }

    @Override // X.InterfaceC2295471EmM
    public final int LLJJJ(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<T> list = this.mItems;
        if (list != 0) {
            return list.indexOf(data);
        }
        return -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 45.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC2295471EmM
    /* renamed from: LLLZIIL, reason: merged with bridge method [inline-methods] */
    public final SearchAggregateCommodity LJFF(int i) {
        if (!LJJIJLIJ(i)) {
            return null;
        }
        return (SearchAggregateCommodity) this.mItems.get(i);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        SearchAggregateCommodity searchAggregateCommodity;
        List<T> list = this.mItems;
        if (list != 0) {
            searchAggregateCommodity = (SearchAggregateCommodity) CollectionsKt___CollectionsKt.getOrNull(list, i);
        } else {
            searchAggregateCommodity = null;
        }
        return LLLZI(searchAggregateCommodity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if (holder instanceof InterfaceC891790Yru) {
            ((InterfaceC891790Yru) holder).onViewDetachedFromWindow();
        }
        InterfaceC891700Yrl interfaceC891700Yrl = this.H;
        if (interfaceC891700Yrl != null) {
            interfaceC891700Yrl.LJI(holder);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        if (holder instanceof ICommonSearchViewHolder) {
            ((ICommonSearchViewHolder) holder).onAdapterViewRecycled();
        }
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJJIJLIJ(int i) {
        FragmentActivity activity;
        List<T> list = this.mItems;
        if (list != 0) {
            int size = list.size();
            if (this.B.getActivity() != null && !this.B.isDetached() && (((activity = this.B.getActivity()) == null || !activity.isFinishing()) && i >= 0 && i < size)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        ViewGroup viewGroupLIZIZ;
        AppBarLayout appBarLayout;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        C891630Yre c891630Yre = this.K;
        if (c891630Yre != null) {
            a0 a0Var = c891630Yre.LIZ;
            InterfaceC872300Y3t interfaceC872300Y3t = c891630Yre.LIZIZ;
            C0Y11 c0y11 = c891630Yre.LIZJ;
            if (a0Var != null && interfaceC872300Y3t != null) {
                if (this.E != null) {
                    C891780Yrt c891780Yrt = this.M;
                    if (c891780Yrt == null || (appBarLayout = c891780Yrt.LIZIZ) == null || (viewGroupLIZIZ = C0WJ0.LIZIZ(appBarLayout)) == null) {
                        return;
                    }
                } else {
                    viewGroupLIZIZ = recyclerView;
                }
                recyclerView.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC1220090hkK(viewGroupLIZIZ, interfaceC872300Y3t, c0y11, a0Var));
            }
        }
    }

    @Override // X.C08NC
    public final RecyclerView.ViewHolder LJI(int i) {
        RecyclerView innerView;
        if (Intrinsics.areEqual(((LinkedHashMap) this.U).get(Integer.valueOf(i)), Boolean.TRUE)) {
            Reference reference = (Reference) ((LinkedHashMap) this.R).get(Integer.valueOf(i));
            if (reference != null && reference.get() != null) {
                return null;
            }
        }
        if (((ArrayList) this.S).contains(Integer.valueOf(i))) {
            this.Q = true;
        }
        if (this.f12053J || (innerView = this.D.getInnerView()) == null) {
            return null;
        }
        return createViewHolder(innerView, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        StaggeredGridLayoutManager.LayoutParams layoutParams;
        boolean zLLLLLLZZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
        if ((layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) && (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) != null) {
            holder.getLayoutPosition();
            if (holder instanceof ICommonSearchViewHolder) {
                zLLLLLLZZ = ((ICommonSearchViewHolder) holder).LLLLLLZZ("");
            } else if (holder instanceof C1334180kiL) {
                zLLLLLLZZ = true;
            } else {
                zLLLLLLZZ = false;
            }
            layoutParams.setFullSpan(zLLLLLLZZ);
        }
        if (holder instanceof InterfaceC891790Yru) {
            ((InterfaceC891790Yru) holder).onViewAttachedToWindow();
        }
        InterfaceC891700Yrl interfaceC891700Yrl = this.H;
        if (interfaceC891700Yrl != null) {
            interfaceC891700Yrl.LJFF(holder);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r0 == false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LLLZI(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r9) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter.LLLZI(com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x01dc A[Catch: Exception -> 0x0219, TryCatch #0 {Exception -> 0x0219, blocks: (B:133:0x01d2, B:135:0x01dc, B:136:0x01f2, B:138:0x01f6, B:140:0x01fa, B:142:0x0200), top: B:150:0x01d2 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ae A[PHI: r8
      0x00ae: PHI (r8v1 int) = (r8v0 int), (r8v4 int) binds: [B:47:0x00aa, B:13:0x0025] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0134  */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.util.List<com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity> r12) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.common.list.ESCommonListAdapter.setData(java.util.List):void");
    }

    @Override // X.InterfaceC2295641Emd
    public final boolean LJJJJLI(C0Z7D handler, int i) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        return false;
    }

    @Override // X.InterfaceC2295471EmM
    public final boolean LJLLL(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return false;
        }
        return Intrinsics.areEqual(obj, obj2);
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        String enterFrom;
        String schema;
        String str;
        SearchCommodityDynamicPatch dynamicPatch;
        Unit unit;
        Intrinsics.checkNotNullParameter(holder, "holder");
        try {
            C891290Yr6 c891290Yr6 = this.I;
            if (c891290Yr6 != null) {
                c891290Yr6.LIZ(i, getBasicItemCount());
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.lis.ESCommonListAdapter", "obibas3vhol", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.N;
        if (asyncVhManager != null) {
            asyncVhManager.LIZJ(i, holder);
        } else {
            LJJLIIIJJIZ(holder, i, false);
        }
        if (((ArrayList) this.S).contains(Integer.valueOf(holder.getItemViewType()))) {
            this.T.put(Integer.valueOf(holder.getItemViewType()), Integer.valueOf(i));
        }
        C891640Yrf c891640Yrf = C891720Yrn.LIZ.get("saas_search");
        if (c891640Yrf != null) {
            String strValueOf = String.valueOf(holder.hashCode());
            String format = this.G;
            ECSearchParam eCSearchParam = this.C;
            if (eCSearchParam != null) {
                enterFrom = eCSearchParam.getEnterFrom();
            } else {
                enterFrom = null;
            }
            SearchAggregateCommodity searchAggregateCommodityLJFF = LJFF(i);
            if (searchAggregateCommodityLJFF != null && (dynamicPatch = searchAggregateCommodityLJFF.getDynamicPatch()) != null) {
                schema = dynamicPatch.getSchema();
            } else {
                schema = null;
            }
            Intrinsics.checkNotNullParameter(format, "format");
            if (CollectionsKt___CollectionsKt.contains(c891640Yrf.LIZ, strValueOf)) {
                c891640Yrf.LIZLLL++;
            }
            c891640Yrf.LJI++;
            if (schema != null && schema.length() > 0 && (str = c891640Yrf.LIZJ) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) schema, false, 2, (Object) null)) {
                c891640Yrf.LJII++;
            }
            c891640Yrf.LJ = format;
            if (enterFrom == null) {
                enterFrom = "";
            }
            c891640Yrf.LJFF = enterFrom;
        }
    }

    @Override // X.InterfaceC2295641Emd
    public final RecyclerView.ViewHolder LJLJLLL(int i, boolean z) {
        InterfaceC891700Yrl interfaceC891700Yrl;
        boolean z2;
        int i2;
        int i3;
        RecyclerView innerView = this.D.getInnerView();
        Intrinsics.checkNotNull(innerView);
        try {
            try {
                InterfaceC891700Yrl interfaceC891700Yrl2 = this.H;
                if (interfaceC891700Yrl2 != null) {
                    interfaceC891700Yrl2.LIZ(i);
                }
                this.f12054O.getClass();
                if (!C889920Yot.LIZJ(i) && !C889920Yot.LJ(i)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    this.f12054O.getClass();
                    if (C889920Yot.LJ(i)) {
                        i3 = 1101;
                    } else {
                        i3 = 1102;
                    }
                    ICommonSearchViewHolderFactory iCommonSearchViewHolderFactoryLIZ = C0OLX.LIZ(i3);
                    if (iCommonSearchViewHolderFactoryLIZ != null) {
                        if (!C879690YWe.LIZ()) {
                            iCommonSearchViewHolderFactoryLIZ.setECViewHolderParam(this.P);
                        }
                        Object objLIZ = iCommonSearchViewHolderFactoryLIZ.LIZ(innerView, this.G, this.P);
                        if (objLIZ instanceof RecyclerView.ViewHolder) {
                            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) objLIZ;
                            InterfaceC891700Yrl interfaceC891700Yrl3 = this.H;
                            if (interfaceC891700Yrl3 != null) {
                                interfaceC891700Yrl3.LIZIZ(i);
                            }
                            return viewHolder;
                        }
                    }
                } else {
                    Ref.IntRef intRef = new Ref.IntRef();
                    intRef.element = i;
                    if (!Intrinsics.areEqual(this.G, "double") && -2147483647 < (i2 = intRef.element) && i2 < 0) {
                        intRef.element = -i2;
                    }
                    ICommonSearchViewHolderFactory iCommonSearchViewHolderFactoryLIZ2 = C0OLX.LIZ(intRef.element);
                    if (iCommonSearchViewHolderFactoryLIZ2 != null) {
                        if (!C879690YWe.LIZ()) {
                            iCommonSearchViewHolderFactoryLIZ2.setECViewHolderParam(this.P);
                        }
                        Object objLIZ2 = iCommonSearchViewHolderFactoryLIZ2.LIZ(innerView, this.G, this.P);
                        if (objLIZ2 instanceof RecyclerView.ViewHolder) {
                            RecyclerView.ViewHolder viewHolder2 = (RecyclerView.ViewHolder) objLIZ2;
                            InterfaceC891700Yrl interfaceC891700Yrl4 = this.H;
                            if (interfaceC891700Yrl4 != null) {
                                interfaceC891700Yrl4.LIZIZ(i);
                            }
                            return viewHolder2;
                        }
                    }
                }
                interfaceC891700Yrl = this.H;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.lis.ESCommonListAdapter", "realCreateViewHolder", "java/lang/Exception", ProfileManager.VERSION);
                final String str = "ec_search_card_create_error";
                AbstractC621880OKp<C891710Yrm> abstractC621880OKp = new AbstractC621880OKp<C891710Yrm>(str) { // from class: X.0Yrm
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(str);
                        Intrinsics.checkNotNullParameter(str, "event");
                    }
                };
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null) {
                    abstractC621880OKp.LIZJ("card_type", String.valueOf(numValueOf.intValue()));
                }
                abstractC621880OKp.LIZJ("error", e.getMessage());
                abstractC621880OKp.LIZLLL();
                interfaceC891700Yrl = this.H;
                if (interfaceC891700Yrl != null) {
                }
            }
            if (interfaceC891700Yrl != null) {
                interfaceC891700Yrl.LIZIZ(i);
            }
            final String str2 = "ec_search_card_unknown";
            AbstractC621880OKp<C891710Yrm> abstractC621880OKp2 = new AbstractC621880OKp<C891710Yrm>(str2) { // from class: X.0Yrm
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str2);
                    Intrinsics.checkNotNullParameter(str2, "event");
                }
            };
            Integer numValueOf2 = Integer.valueOf(i);
            if (numValueOf2 != null) {
                abstractC621880OKp2.LIZJ("card_type", String.valueOf(numValueOf2.intValue()));
            }
            abstractC621880OKp2.LIZLLL();
            final View view = new View(innerView.getContext());
            return new RecyclerView.ViewHolder(view) { // from class: X.0Yrs
            };
        } catch (Throwable th) {
            InterfaceC891700Yrl interfaceC891700Yrl5 = this.H;
            if (interfaceC891700Yrl5 != null) {
                interfaceC891700Yrl5.LIZIZ(i);
            }
            throw th;
        }
    }

    @Override // X.AbstractC1331840keZ, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws ExecutionException, InterruptedException, TimeoutException {
        RecyclerView.ViewHolder viewHolderLJLJLLL;
        String keyword;
        String enterFrom;
        String enterFromSecond;
        String searchSource;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.D.getInnerView() == null) {
            final View view = new View(parent.getContext());
            return new RecyclerView.ViewHolder(view) { // from class: X.0Yrp
            };
        }
        AsyncVhManager<SearchAggregateCommodity> asyncVhManager = this.N;
        if (asyncVhManager != null) {
            viewHolderLJLJLLL = asyncVhManager.LIZLLL(i);
            if (viewHolderLJLJLLL == null) {
                final View view2 = new View(parent.getContext());
                viewHolderLJLJLLL = new RecyclerView.ViewHolder(view2) { // from class: X.0Yrr
                };
            }
        } else {
            viewHolderLJLJLLL = LJLJLLL(i, false);
        }
        if (viewHolderLJLJLLL.itemView.getParent() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vh create error: viewHolder = ");
            sb.append(viewHolderLJLJLLL);
            sb.append(", parent = ");
            sb.append(viewHolderLJLJLLL.itemView.getParent());
            C1181120gjT.LIZLLL("ECSearchRequest", StringBuilderCache.release(sb));
            RuntimeException runtimeException = new RuntimeException("ViewHolder_IllegalStateException");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            ECSearchParam eCSearchParam = this.C;
            String string = null;
            if (eCSearchParam != null) {
                keyword = eCSearchParam.getKeyword();
            } else {
                keyword = null;
            }
            linkedHashMap.put("keyword", keyword);
            linkedHashMap.put("search_id", C1171180gTR.LIZIZ(0));
            ECSearchParam eCSearchParam2 = this.C;
            if (eCSearchParam2 != null) {
                enterFrom = eCSearchParam2.getEnterFrom();
            } else {
                enterFrom = null;
            }
            linkedHashMap.put("enter_from", enterFrom);
            ECSearchParam eCSearchParam3 = this.C;
            if (eCSearchParam3 != null) {
                enterFromSecond = eCSearchParam3.getEnterFromSecond();
            } else {
                enterFromSecond = null;
            }
            linkedHashMap.put("enter_from_second", enterFromSecond);
            ECSearchParam eCSearchParam4 = this.C;
            if (eCSearchParam4 != null) {
                searchSource = eCSearchParam4.getSearchSource();
            } else {
                searchSource = null;
            }
            linkedHashMap.put("search_source", searchSource);
            ECSearchParam eCSearchParam5 = this.C;
            if (eCSearchParam5 != null) {
                string = Integer.valueOf(eCSearchParam5.getPageType()).toString();
            }
            linkedHashMap.put("page_type", string);
            linkedHashMap.put("format", this.G);
            linkedHashMap.put("view_type", String.valueOf(i));
            Ensure.ensureNotReachHere(runtimeException, "ViewHolder_IllegalStateException", linkedHashMap);
            final View view3 = new View(parent.getContext());
            return new RecyclerView.ViewHolder(view3) { // from class: X.0Yrq
            };
        }
        if (((ArrayList) this.S).contains(Integer.valueOf(i)) && this.Q) {
            this.Q = false;
            this.R.put(Integer.valueOf(i), new WeakReference<>(viewHolderLJLJLLL));
        }
        return viewHolderLJLJLLL;
    }

    @Override // X.InterfaceC2295641Emd
    public final /* bridge */ /* synthetic */ void LLIIL(RecyclerView.ViewHolder viewHolder, SearchAggregateCommodity searchAggregateCommodity, boolean z) {
    }

    public ESCommonListAdapter(Fragment fragment, ECSearchParam eCSearchParam, ESCommonList esCommonList) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(esCommonList, "esCommonList");
        this.B = fragment;
        this.C = eCSearchParam;
        this.D = esCommonList;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 883));
        this.G = "double";
        this.f12054O = new C889920Yot();
        this.R = new LinkedHashMap();
        this.S = new ArrayList();
        this.T = new LinkedHashMap();
        this.U = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2295641Emd
    public final void LJJLIIIJJIZ(RecyclerView.ViewHolder viewHolder, int i, boolean z) {
        InterfaceC891700Yrl interfaceC891700Yrl;
        ECSearchParam eCSearchParam;
        SearchResultParam searchResultParam;
        Function3<? super C890440Ypj, ? super SearchAggregateCommodity, ? super Integer, ECSearchMobParam> function3;
        ECSearchMobParam eCSearchMobParamInvoke;
        String canonicalName;
        try {
            if (!(viewHolder instanceof ICommonSearchViewHolder)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realBindViewHolder error: ");
                if (viewHolder != 0) {
                    canonicalName = viewHolder.getClass().getCanonicalName();
                } else {
                    canonicalName = null;
                }
                sb.append(canonicalName);
                sb.append(" is not ICommonSearchViewHolder");
                Logger.e("ESCommonList", StringBuilderCache.release(sb));
                return;
            }
            try {
                InterfaceC891700Yrl interfaceC891700Yrl2 = this.H;
                if (interfaceC891700Yrl2 != null) {
                    interfaceC891700Yrl2.LIZJ(i, viewHolder);
                }
                C890440Ypj c890440YpjLLLZIL = LLLZIL();
                if (c890440YpjLLLZIL != null) {
                    c890440YpjLLLZIL.i = Math.max(i + 1, c890440YpjLLLZIL.i);
                }
                SearchAggregateCommodity searchAggregateCommodityLJFF = LJFF(i);
                if (searchAggregateCommodityLJFF != null) {
                    C890440Ypj c890440YpjLLLZIL2 = LLLZIL();
                    if (c890440YpjLLLZIL2 != null && (function3 = c890440YpjLLLZIL2.f2641m) != null && (eCSearchMobParamInvoke = function3.invoke(LLLZIL(), searchAggregateCommodityLJFF, Integer.valueOf(i))) != null) {
                        ((InterfaceC890150YpG) viewHolder).setMobParam(eCSearchMobParamInvoke, this.C);
                    }
                    if ((viewHolder instanceof InterfaceC877010YLw) && (eCSearchParam = this.C) != null && (searchResultParam = eCSearchParam.getSearchResultParam()) != null) {
                        ((InterfaceC877010YLw) viewHolder).LLIILII(searchResultParam);
                    }
                    ((ICommonSearchViewHolder) viewHolder).LJLZ(this.G, i, searchAggregateCommodityLJFF);
                }
                interfaceC891700Yrl = this.H;
                if (interfaceC891700Yrl == null) {
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.lis.ESCommonListAdapter", "realBindViewHolder", "java/lang/Exception", ProfileManager.VERSION);
                interfaceC891700Yrl = this.H;
                if (interfaceC891700Yrl == null) {
                    return;
                }
            }
            interfaceC891700Yrl.LIZLLL(i, viewHolder);
        } catch (Throwable th) {
            InterfaceC891700Yrl interfaceC891700Yrl3 = this.H;
            if (interfaceC891700Yrl3 != null) {
                interfaceC891700Yrl3.LIZLLL(i, viewHolder);
            }
            throw th;
        }
    }
}
