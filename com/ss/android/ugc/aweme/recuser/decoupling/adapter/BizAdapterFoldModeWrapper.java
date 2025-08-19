package com.ss.android.ugc.aweme.recuser.decoupling.adapter;

import X.C1212670hYM;
import X.C192315105m;
import X.InterfaceC19334910ds;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.recuser.core.item.cell.VisitAllHolder;
import com.ss.android.ugc.aweme.recuser.core.utils.RecUserUtilsKt;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S0101000_36;
import kotlin.jvm.internal.ALambdaS312S0300000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS84S0201000_36;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes33.dex */
public final class BizAdapterFoldModeWrapper<T> extends AbsBizAdapterWrapper<T> {
    public final InterfaceC19334910ds<T> e;
    public final Function1<String, Unit> f;
    public boolean g;
    public List<T> h;
    public WeakReference<RecyclerView> i;
    public int j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f11956m;
    public final BizAdapterFoldModeWrapper$mInnerObserver$1 n;

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper
    public final void LLLLL() {
        if (this.g) {
            return;
        }
        super.LLLLL();
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper
    public final void LLLLLIL() {
        if (this.g) {
            return;
        }
        super.LLLLLIL();
    }

    public final RecyclerView LLLLLJIL() {
        WeakReference<RecyclerView> weakReference = this.i;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int size;
        Integer numValueOf;
        List<T> list = this.h;
        if (this.g && list != null) {
            size = list.size() + 1;
        } else {
            size = this.c;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getItemCount: count=");
        sb.append(size);
        sb.append(", isFoldState=");
        sb.append(this.g);
        sb.append(", unFoldItems.size=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        return size;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LLLLLJLJLL() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            handleDataChangedAndCheckNeedLoadAllBizData:\n                isFoldState=");
        sb.append(this.g);
        sb.append(",\n                mUnFoldItems.size=");
        List<T> list = this.h;
        Integer numValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",\n                data.size=");
        List<T> listLIZJ = this.e.LIZJ();
        if (listLIZJ != null) {
            numValueOf2 = Integer.valueOf(listLIZJ.size());
        }
        sb.append(numValueOf2);
        sb.append("\n        ");
        C192315105m.LIZJ(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
        if (!this.g) {
            return false;
        }
        List<T> listLIZJ2 = this.e.LIZJ();
        List<T> list2 = this.h;
        if (list2 != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList2.add(this.e.LJIIIZ(it.next()));
            }
            Set set = CollectionsKt___CollectionsKt.toSet(arrayList2);
            if (listLIZJ2 != null) {
                ListIterator<T> listIterator = listLIZJ2.listIterator(listLIZJ2.size());
                while (true) {
                    if (!listIterator.hasPrevious()) {
                        break;
                    }
                    if (set.contains(this.e.LJIIIZ(listIterator.previous()))) {
                        int iNextIndex = listIterator.nextIndex();
                        if (iNextIndex != -1) {
                            arrayList.addAll(listLIZJ2.subList(0, iNextIndex + 1));
                        }
                    }
                }
            }
            this.h = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (this.e.LJIIIIZZ(it2.next())) {
                        if (listLIZJ2 == null || arrayList.size() != listLIZJ2.size() || this.l) {
                            return false;
                        }
                    }
                }
            }
            return true;
        }
        if (listLIZJ2 == null) {
            C1212670hYM.LIZIZ("foldState: adapter.data is null, mUnFoldItems is null");
            return false;
        }
        ArrayList arrayList3 = new ArrayList();
        int size = listLIZJ2.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            arrayList3.add(listLIZJ2.get(i));
            if (this.e.LJIIIIZZ(listLIZJ2.get(i)) && (i2 = i2 + 1) >= this.j) {
                this.h = arrayList3;
                break;
            }
            i++;
        }
        return false;
    }

    public final boolean LLLLLL(int i) {
        List<T> list = this.h;
        if (!this.g || list == null || i < list.size()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        boolean zLLLLLL = LLLLLL(i);
        RelationLog.i("BizAdapterFoldModeWrapper", "getItemViewType: position=" + i + ", isRawType=" + zLLLLLL);
        if (zLLLLLL) {
            try {
                return this.b.getItemViewType(i);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rec7.dec15.ada.biz13", "gitvty", "java/lang/Throwable", ProfileManager.VERSION);
                return 0;
            }
        }
        return -1234321;
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToRecyclerView: bizAdapter=");
        sb.append(this.b.getClass().getName());
        RelationLog.i("BizAdapterFoldModeWrapper", StringBuilderCache.release(sb));
        super.onAttachedToRecyclerView(recyclerView);
        this.i = new WeakReference<>(recyclerView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [androidx.recyclerview.widget.RecyclerView$AdapterDataObserver, com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper$mInnerObserver$1] */
    public BizAdapterFoldModeWrapper(InterfaceC19334910ds<T> mBizHost, Function1<? super String, Unit> expandListener) {
        super(mBizHost);
        Intrinsics.checkNotNullParameter(mBizHost, "mBizHost");
        Intrinsics.checkNotNullParameter(expandListener, "expandListener");
        this.e = mBizHost;
        this.f = expandListener;
        this.j = UserPublishActiveness.INVALID_VALUE;
        this.l = true;
        ?? r1 = new RecyclerView.AdapterDataObserver(this) { // from class: com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper$mInnerObserver$1
            public final /* synthetic */ BizAdapterFoldModeWrapper<T> LIZ;

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                C192315105m.LIZJ("onChanged");
                BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper = this.LIZ;
                bizAdapterFoldModeWrapper.f11956m = Boolean.TRUE;
                if (bizAdapterFoldModeWrapper.LLLLLJLJLL()) {
                    BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper2 = this.LIZ;
                    bizAdapterFoldModeWrapper2.g = false;
                    bizAdapterFoldModeWrapper2.h = null;
                }
                BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper3 = this.LIZ;
                if (!bizAdapterFoldModeWrapper3.g) {
                    bizAdapterFoldModeWrapper3.c = bizAdapterFoldModeWrapper3.LLLLIL();
                }
                LIZJ(new ALambdaS869S0100000_38(this.LIZ, 690));
            }

            {
                this.LIZ = this;
            }

            public final void LIZJ(Function0<Unit> function0) {
                Parcelable parcelableOnSaveInstanceState;
                RecyclerView recyclerViewLLLLLJIL;
                RecyclerView.LayoutManager layoutManager;
                RecyclerView.LayoutManager layoutManager2;
                if (SettingsManager.getInstance().getBooleanValue("rec_user_onSaveInstanceState_switch", true)) {
                    RecyclerView recyclerViewLLLLLJIL2 = this.LIZ.LLLLLJIL();
                    if (recyclerViewLLLLLJIL2 != null && (layoutManager2 = recyclerViewLLLLLJIL2.getLayoutManager()) != null) {
                        parcelableOnSaveInstanceState = layoutManager2.onSaveInstanceState();
                    } else {
                        parcelableOnSaveInstanceState = null;
                    }
                    function0.invoke();
                    if (parcelableOnSaveInstanceState != null && (recyclerViewLLLLLJIL = this.LIZ.LLLLLJIL()) != null && (layoutManager = recyclerViewLLLLLJIL.getLayoutManager()) != null) {
                        layoutManager.onRestoreInstanceState(parcelableOnSaveInstanceState);
                        return;
                    }
                    return;
                }
                function0.invoke();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2) {
                if (!Intrinsics.areEqual(this.LIZ.f11956m, Boolean.TRUE)) {
                    this.LIZ.f11956m = Boolean.FALSE;
                    return;
                }
                Pair<Integer, Integer> pairLLLLLILLIL = this.LIZ.LLLLLILLIL(i, i2);
                LIZIZ("onItemRangeChanged", i, i2, pairLLLLLILLIL);
                if (pairLLLLLILLIL != null) {
                    LIZJ(new ALambdaS563S0200000_38(this.LIZ, pairLLLLLILLIL, (Pair<Integer, Integer>) 103));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                Pair<Integer, Integer> pair;
                List listLIZJ;
                int i3;
                if (!Intrinsics.areEqual(this.LIZ.f11956m, Boolean.TRUE)) {
                    this.LIZ.f11956m = Boolean.FALSE;
                    return;
                }
                BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper = this.LIZ;
                List<T> list = bizAdapterFoldModeWrapper.h;
                if (bizAdapterFoldModeWrapper.g && list != 0 && !list.isEmpty() && (listLIZJ = bizAdapterFoldModeWrapper.e.LIZJ()) != null && i >= 0 && i <= list.size()) {
                    int i4 = i2 + i;
                    for (int i5 = i; i5 < i4; i5++) {
                        Object orNull = CollectionsKt___CollectionsKt.getOrNull(listLIZJ, i);
                        if (orNull == null) {
                            break;
                        }
                        if (!bizAdapterFoldModeWrapper.e.LJIIIIZZ(orNull)) {
                            list.add(i, orNull);
                        } else {
                            if ((list instanceof Collection) && list.isEmpty()) {
                                i3 = 0;
                            } else {
                                Iterator it = list.iterator();
                                i3 = 0;
                                while (it.hasNext()) {
                                    if (bizAdapterFoldModeWrapper.e.LJIIIIZZ(it.next()) && (i3 = i3 + 1) < 0) {
                                        CollectionsKt__CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                            if (i3 + 1 > bizAdapterFoldModeWrapper.j) {
                                break;
                            } else {
                                list.add(i, orNull);
                            }
                        }
                    }
                }
                BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper2 = this.LIZ;
                if (bizAdapterFoldModeWrapper2.g) {
                    pair = bizAdapterFoldModeWrapper2.LLLLLILLIL(i, i2);
                } else if (i <= bizAdapterFoldModeWrapper2.c) {
                    pair = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
                } else {
                    pair = null;
                }
                LIZIZ("onItemRangeInserted", i, i2, pair);
                this.LIZ.LLLLLJLJLL();
                if (pair != null) {
                    BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper3 = this.LIZ;
                    if (!bizAdapterFoldModeWrapper3.g) {
                        bizAdapterFoldModeWrapper3.c += pair.getSecond().intValue();
                    }
                    LIZJ(new ALambdaS563S0200000_38(bizAdapterFoldModeWrapper3, pair, (Pair<Integer, Integer>) 104));
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:26:0x0082 A[PHI: r3
              0x0082: PHI (r3v3 int) = (r3v2 int), (r3v2 int), (r3v4 int) binds: [B:12:0x0040, B:14:0x0046, B:16:0x004d] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onItemRangeRemoved(int r7, int r8) {
                /*
                    r6 = this;
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r0 = r6.LIZ
                    java.lang.Boolean r1 = r0.f11956m
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L13
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r1 = r6.LIZ
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r1.f11956m = r0
                    return
                L13:
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r0 = r6.LIZ
                    kotlin.Pair r4 = r0.LLLLLILLIL(r7, r8)
                    java.lang.String r0 = "onItemRangeRemoved"
                    r6.LIZIZ(r0, r7, r8, r4)
                    if (r4 == 0) goto L4f
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r1 = r6.LIZ
                    java.lang.Object r0 = r4.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r5 = r0.intValue()
                    java.lang.Object r0 = r4.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r3 = r0.intValue()
                    java.util.List<T> r2 = r1.h
                    if (r2 == 0) goto L4f
                    int r1 = r5 + r3
                    r0 = 1
                    int r1 = r1 - r0
                    if (r5 > r1) goto L4f
                L40:
                    if (r1 < 0) goto L82
                    int r0 = r2.size()
                    if (r1 >= r0) goto L82
                    r2.remove(r1)
                    int r3 = r3 + (-1)
                    if (r3 > 0) goto L82
                L4f:
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r0 = r6.LIZ
                    boolean r3 = r0.LLLLLJLJLL()
                    if (r4 == 0) goto L76
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r2 = r6.LIZ
                    boolean r0 = r2.g
                    if (r0 != 0) goto L6c
                    int r1 = r2.c
                    java.lang.Object r0 = r4.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    int r1 = r1 - r0
                    r2.c = r1
                L6c:
                    kotlin.jvm.internal.ALambdaS563S0200000_38 r1 = new kotlin.jvm.internal.ALambdaS563S0200000_38
                    r0 = 105(0x69, float:1.47E-43)
                    r1.<init>(r2, r4, r0)
                    r6.LIZJ(r1)
                L76:
                    if (r3 == 0) goto L81
                    com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper<T> r0 = r6.LIZ
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r1 = r0.f
                    java.lang.String r0 = "data_changed"
                    r1.invoke(r0)
                L81:
                    return
                L82:
                    if (r1 == r5) goto L4f
                    int r1 = r1 + (-1)
                    goto L40
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuser.decoupling.adapter.BizAdapterFoldModeWrapper$mInnerObserver$1.onItemRangeRemoved(int, int):void");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeChanged(int i, int i2, Object obj) {
                if (!Intrinsics.areEqual(this.LIZ.f11956m, Boolean.TRUE)) {
                    this.LIZ.f11956m = Boolean.FALSE;
                    return;
                }
                Pair<Integer, Integer> pairLLLLLILLIL = this.LIZ.LLLLLILLIL(i, i2);
                LIZIZ("onItemRangeChanged", i, i2, pairLLLLLILLIL);
                if (pairLLLLLILLIL != null) {
                    LIZJ(new ALambdaS312S0300000_38((BizAdapterFoldModeWrapper) this.LIZ, (Pair) pairLLLLLILLIL, (Pair<Integer, Integer>) obj, (Object) 19));
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeMoved(int i, int i2, int i3) {
                int size;
                if (!Intrinsics.areEqual(this.LIZ.f11956m, Boolean.TRUE)) {
                    this.LIZ.f11956m = Boolean.FALSE;
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onItemRangeMoved: fromPosition=");
                sb.append(i);
                sb.append(", toPosition=");
                sb.append(i2);
                sb.append(", itemCount=");
                sb.append(i3);
                C192315105m.LIZJ(StringBuilderCache.release(sb));
                BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper = this.LIZ;
                if (bizAdapterFoldModeWrapper.g) {
                    List<T> list = bizAdapterFoldModeWrapper.h;
                    if (list != 0 && !list.isEmpty()) {
                        size = list.size();
                    } else {
                        C1212670hYM.LIZIZ("");
                        return;
                    }
                } else {
                    size = bizAdapterFoldModeWrapper.c;
                }
                BizAdapterFoldModeWrapper<T> bizAdapterFoldModeWrapper2 = this.LIZ;
                if (i >= size) {
                    if (i2 < size) {
                        bizAdapterFoldModeWrapper2.b.notifyItemInserted(i2);
                        return;
                    } else {
                        bizAdapterFoldModeWrapper2.getClass();
                        return;
                    }
                }
                if (i2 >= size) {
                    bizAdapterFoldModeWrapper2.b.notifyItemRemoved(i);
                } else {
                    bizAdapterFoldModeWrapper2.LLLLLJLJLL();
                    bizAdapterFoldModeWrapper2.notifyItemMoved(i, i2);
                }
            }

            public final void LIZIZ(String str, int i, int i2, Pair<Integer, Integer> pair) {
                Integer first;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(": positionStart=");
                sb.append(i);
                sb.append(", itemCount=");
                sb.append(i2);
                sb.append(", unFoldStateItemCount=");
                sb.append(this.LIZ.c);
                sb.append(", realPositionStart=");
                Integer second = null;
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                sb.append(first);
                sb.append(", realItemCount=");
                if (pair != null) {
                    second = pair.getSecond();
                }
                sb.append(second);
                C192315105m.LIZJ(StringBuilderCache.release(sb));
            }
        };
        this.n = r1;
        this.b.registerAdapterDataObserver(r1);
    }

    public final Pair<Integer, Integer> LLLLLILLIL(int i, int i2) {
        int size;
        if (this.g) {
            List<T> list = this.h;
            if (list != null && !list.isEmpty()) {
                size = list.size();
            } else {
                C192315105m.LIZJ("getRealPositionStartAndItemCount: unFoldItems is empty!");
                return null;
            }
        } else {
            size = this.c;
        }
        return AbsBizAdapterWrapper.LLLLJI(size, i, i2);
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        boolean zLLLLLL = LLLLLL(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder: position=");
        sb.append(i);
        sb.append(", isRawType=");
        sb.append(zLLLLLL);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        if (zLLLLLL) {
            RecUserUtilsKt.LIZIZ(this.b, new ALambdaS135S0101000_36(holder, i, 6));
        }
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper, androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == -1234321) {
            return new VisitAllHolder(parent, new ALambdaS869S0100000_38(this, 691));
        }
        RecyclerView.ViewHolder viewHolderOnCreateViewHolder = this.b.onCreateViewHolder(parent, i);
        Intrinsics.checkNotNullExpressionValue(viewHolderOnCreateViewHolder, "onCreateViewHolder(...)");
        return viewHolderOnCreateViewHolder;
    }

    @Override // com.ss.android.ugc.aweme.recuser.decoupling.adapter.AbsBizAdapterWrapper, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        boolean zLLLLLL = LLLLLL(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindViewHolder: position=");
        sb.append(i);
        sb.append(", isRawType=");
        sb.append(zLLLLLL);
        C192315105m.LIZJ(StringBuilderCache.release(sb));
        if (zLLLLLL) {
            RecUserUtilsKt.LIZIZ(this.b, new ALambdaS84S0201000_36(holder, (RecyclerView.ViewHolder) i, (int) payloads, (List<Object>) 4));
        }
    }
}
