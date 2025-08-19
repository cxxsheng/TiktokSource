package com.ss.android.ugc.aweme.storytab.logic;

import X.C1D0C;
import X.C1D0F;
import X.C1D0I;
import X.C1D0J;
import X.C1D0T;
import X.C1D0Z;
import X.C2253121D0p;
import X.InterfaceC2252991D0c;
import X.InterfaceC2253001D0d;
import Y.AObserverS274S0100000_48;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.storytab.ui.StoryListFloatSectionTitleView;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS984S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class SocialStoryTabComponent extends C1D0Z implements InterfaceC2253001D0d {
    public final C2253121D0p a;
    public StoryListFloatSectionTitleView b;
    public final Lazy c;

    @Override // X.InterfaceC2253001D0d
    public final LiveData<C1D0I> getData() {
        InterfaceC2252991D0c interfaceC2252991D0cLLJI;
        Object objInvoke = this.a.LJI.invoke(C1D0T.class);
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (c1d0t == null || (interfaceC2252991D0cLLJI = c1d0t.LLJI()) == null) {
            return null;
        }
        return interfaceC2252991D0cLLJI.bi();
    }

    @Override // X.InterfaceC2253001D0d
    public final boolean LJJLIIIJ() {
        C1D0I value;
        List<C1D0J> list;
        Object next;
        int size;
        C1D0F c1d0f;
        List<C1D0C> list2;
        C1D0F c1d0f2;
        LiveData<C1D0I> data = getData();
        if (data != null && (value = data.getValue()) != null && (list = value.LIZ) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                next = null;
                if (!it.hasNext()) {
                    break;
                }
                next = it.next();
                C1D0J c1d0j = (C1D0J) next;
                if ((c1d0j instanceof C1D0F) && (c1d0f2 = (C1D0F) c1d0j) != null && c1d0f2.LIZLLL()) {
                    break;
                }
            }
            C1D0J c1d0j2 = (C1D0J) next;
            if (c1d0j2 != null) {
                if ((c1d0j2 instanceof C1D0F) && (c1d0f = (C1D0F) c1d0j2) != null && (list2 = c1d0f.LIZ) != null) {
                    size = list2.size();
                    if (size <= 1) {
                    }
                } else {
                    size = 0;
                }
                Iterator<T> it2 = list.iterator();
                int i = 0;
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        if (i > 1) {
                            break;
                        }
                        if (next2 instanceof C1D0F) {
                            i++;
                        }
                    } else {
                        if (size != 1 || i != 1) {
                            break;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public SocialStoryTabComponent(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = socialTabContext;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 562));
    }

    @Override // X.InterfaceC2253001D0d
    public final Pair<C1D0J, Integer> getSectionForPosition(int i) {
        int iLLJ;
        List<Object> listEmptyList;
        InterfaceC2252991D0c interfaceC2252991D0cLLJI;
        LiveData<List<Object>> dataList;
        Object objInvoke = this.a.LJI.invoke(C1D0T.class);
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (c1d0t != null) {
            iLLJ = c1d0t.LLJ();
        } else {
            iLLJ = 0;
        }
        if (iLLJ != 0 && i < iLLJ) {
            return TuplesKt.to(null, -1);
        }
        int i2 = i - iLLJ;
        Object objInvoke2 = this.a.LJI.invoke(C1D0T.class);
        if (!(objInvoke2 instanceof C1D0T)) {
            objInvoke2 = null;
        }
        C1D0T c1d0t2 = (C1D0T) objInvoke2;
        if (c1d0t2 != null && (interfaceC2252991D0cLLJI = c1d0t2.LLJI()) != null && (dataList = interfaceC2252991D0cLLJI.getDataList()) != null) {
            listEmptyList = dataList.getValue();
        } else {
            listEmptyList = null;
        }
        if (!(listEmptyList instanceof List) || listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<Object> it = listEmptyList.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            C1D0J c1d0j = (C1D0J) it.next();
            int iLIZ = c1d0j.LIZ();
            if (i3 <= i2 && i2 < i3 + iLIZ) {
                return TuplesKt.to(c1d0j, Integer.valueOf(i2 - i3));
            }
            i3 += iLIZ;
        }
        return TuplesKt.to(null, -1);
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public void onViewCreated(View view, Bundle bundle) {
        RecyclerView recyclerViewLLJJIII;
        View view2;
        super.onViewCreated(view, bundle);
        Object objInvoke = this.a.LJI.invoke(C1D0T.class);
        StoryListFloatSectionTitleView storyListFloatSectionTitleView = null;
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        Object objInvoke2 = this.a.LJI.invoke(InterfaceC2253001D0d.class);
        if (!(objInvoke2 instanceof InterfaceC2253001D0d)) {
            objInvoke2 = null;
        }
        final InterfaceC2253001D0d interfaceC2253001D0d = (InterfaceC2253001D0d) objInvoke2;
        Object objInvoke3 = this.a.LJI.invoke(C1D0T.class);
        if (!(objInvoke3 instanceof C1D0T)) {
            objInvoke3 = null;
        }
        C1D0T c1d0t2 = (C1D0T) objInvoke3;
        Fragment fragment = getFragment();
        if (fragment != null && (view2 = fragment.getView()) != null) {
            storyListFloatSectionTitleView = (StoryListFloatSectionTitleView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._3_n_res_0x7f0ac422);
        }
        this.b = storyListFloatSectionTitleView;
        if (storyListFloatSectionTitleView != null) {
            storyListFloatSectionTitleView.setVisibility(8);
        }
        final ALambdaS984S0100000_48 aLambdaS984S0100000_48 = new ALambdaS984S0100000_48(this, 73);
        RecyclerView.OnScrollListener onScrollListener = new RecyclerView.OnScrollListener(interfaceC2253001D0d, aLambdaS984S0100000_48) { // from class: X.1D0U
            public final InterfaceC2253001D0d a;
            public final Function2<String, Integer, Unit> b;
            public int c;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i);
                if (i == 0) {
                    this.c = Integer.MIN_VALUE;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS984S0100000_48, "onFirstItemChange");
                this.a = interfaceC2253001D0d;
                this.b = aLambdaS984S0100000_48;
                this.c = Integer.MIN_VALUE;
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x0093 A[PHI: r0
              0x0093: PHI (r0v13 java.lang.String) = (r0v11 java.lang.String), (r0v20 java.lang.String) binds: [B:27:0x0090, B:19:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onScrolled(androidx.recyclerview.widget.RecyclerView r7, int r8, int r9) {
                /*
                    r6 = this;
                    java.lang.String r0 = "recyclerView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    super.onScrolled(r7, r8, r9)
                    X.1D0d r0 = r6.a
                    if (r0 != 0) goto Ld
                    return
                Ld:
                    androidx.recyclerview.widget.RecyclerView$LayoutManager r1 = r7.getLayoutManager()
                    boolean r0 = r1 instanceof androidx.recyclerview.widget.GridLayoutManager
                    if (r0 == 0) goto L95
                    androidx.recyclerview.widget.LinearLayoutManager r1 = (androidx.recyclerview.widget.LinearLayoutManager) r1
                    if (r1 == 0) goto L95
                    int r4 = r1.findFirstVisibleItemPosition()
                    int r0 = r6.c
                    if (r0 != r4) goto L22
                    return
                L22:
                    r6.c = r4
                    X.1D0d r0 = r6.a
                    kotlin.Pair r0 = r0.getSectionForPosition(r4)
                    java.lang.Object r2 = r0.getFirst()
                    X.1D0J r2 = (X.C1D0J) r2
                    boolean r0 = r2 instanceof X.C1D0K
                    r5 = 47
                    java.lang.String r3 = ""
                    if (r0 == 0) goto L71
                    X.1D0d r1 = r6.a
                    int r0 = r4 + 1
                    kotlin.Pair r0 = r1.getSectionForPosition(r0)
                    java.lang.Object r2 = r0.getFirst()
                    X.1D0J r2 = (X.C1D0J) r2
                    boolean r0 = r2 instanceof X.C1D0F
                    if (r0 == 0) goto L67
                    X.1D0F r2 = (X.C1D0F) r2
                    if (r2 == 0) goto L67
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    int r0 = r2.LIZLLL
                    r1.append(r0)
                    r1.append(r5)
                    int r0 = r2.LJ
                    int r0 = r0 + 1
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    if (r0 != 0) goto L93
                L67:
                    kotlin.jvm.functions.Function2<java.lang.String, java.lang.Integer, kotlin.Unit> r1 = r6.b
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                    r1.invoke(r3, r0)
                    return
                L71:
                    boolean r0 = r2 instanceof X.C1D0F
                    if (r0 == 0) goto L67
                    X.1D0F r2 = (X.C1D0F) r2
                    if (r2 == 0) goto L67
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    int r0 = r2.LIZLLL
                    r1.append(r0)
                    r1.append(r5)
                    int r0 = r2.LJ
                    int r0 = r0 + 1
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    if (r0 != 0) goto L93
                    goto L67
                L93:
                    r3 = r0
                    goto L67
                L95:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1D0U.onScrolled(androidx.recyclerview.widget.RecyclerView, int, int):void");
            }
        };
        if (c1d0t2 != null && (recyclerViewLLJJIII = c1d0t2.LLJJIII()) != null) {
            recyclerViewLLJJIII.addOnScrollListener(onScrollListener);
        }
        if (c1d0t != null) {
            c1d0t.LLJILLL(this.a.LJ, new AObserverS274S0100000_48(this, 30));
        }
    }
}
