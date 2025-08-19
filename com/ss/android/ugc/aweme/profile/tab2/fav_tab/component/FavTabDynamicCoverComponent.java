package com.ss.android.ugc.aweme.profile.tab2.fav_tab.component;

import X.AbstractC1040360d4R;
import X.C039G;
import X.C098S;
import X.C0G2M;
import X.C0O4K;
import X.C10T4;
import X.C1332540kfh;
import X.C19275810Mn;
import X.C19451010wb;
import X.C1DXR;
import X.C1DZF;
import X.C1DZN;
import X.C1DZV;
import X.C1DZZ;
import X.C21629519e6;
import X.C2261671DXm;
import X.C2261691DXo;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2263211DbQ;
import X.InterfaceC2263371Dbg;
import Y.AContinuationS0S0220000_48;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.metrics.ShowVideoMetricsEvent;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.vh.holders.ProfileAwemeHolder;
import com.ss.android.ugc.aweme.setting.DynamicCoverSettings;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class FavTabDynamicCoverComponent extends AbsTabComponent implements C1DZV {
    public static final /* synthetic */ Collection g;
    public final Set<String> e = new LinkedHashSet();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(509));

    static {
        ArrayList arrayList = new ArrayList(9);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(106, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(107, 0, TabPageState.PAGE_CHANGED, false, "onPageChanged"));
        arrayList.add(new C0O4K(108, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
        arrayList.add(new C0O4K(109, 0, TabPageState.ON_VIEW_ATTACHED_TO_WINDOW, false, "onViewAttachedToWindowEvent"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FavTabDynamicCoverComponent";
    }

    public final C1332540kfh LJJJJ() {
        InterfaceC2262541DaL interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class);
        if (interfaceC2262541DaL != null) {
            return interfaceC2262541DaL.LJJJJ();
        }
        return null;
    }

    public final void LJIIL() {
        C1DZN c1dznJq;
        C1332540kfh c1332540kfhLJJJJ;
        if (C1DZZ.LIZ(this)) {
            c1332540kfhLJJJJ = LJJJJ();
        } else {
            InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
            if (interfaceC2263211DbQ == null || (c1dznJq = interfaceC2263211DbQ.jq()) == null) {
                return;
            } else {
                c1332540kfhLJJJJ = c1dznJq.LJJJJ();
            }
        }
        if (c1332540kfhLJJJJ != null) {
            c1332540kfhLJJJJ.LIZIZ();
        }
    }

    @Subscribe
    public final void onDynamicEvent(C10T4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 0) {
            S11(true, false);
        } else {
            LJIIL();
        }
    }

    @Subscribe
    public final void onUpdatePostTabEvent(C19451010wb event) {
        C1DZN c1dznJq;
        C2261671DXm awemeAdapter;
        Collection<Aweme> collection;
        Video video;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3) {
            InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
            if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null && (awemeAdapter = c1dznJq.getAwemeAdapter()) != null && (collection = awemeAdapter.mItems) != null) {
                for (Aweme aweme : collection) {
                    if (C21629519e6.LJJJJLL(aweme) && (video = aweme.getVideo()) != null) {
                        video.setUseStaticCover(!event.LIZIZ);
                    }
                }
            }
            if (event.LIZIZ) {
                ((C1DZF) this.f.getValue()).clearData();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x013f A[PHI: r2 r3 r4 r7
      0x013f: PHI (r2v4 boolean) = (r2v2 boolean), (r2v5 boolean) binds: [B:96:0x017f, B:75:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r3v6 X.0kfh) = (r3v3 X.0kfh), (r3v7 X.0kfh) binds: [B:96:0x017f, B:75:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r4v3 boolean) = (r4v1 boolean), (r4v4 boolean) binds: [B:96:0x017f, B:75:0x013b] A[DONT_GENERATE, DONT_INLINE]
      0x013f: PHI (r7v3 X.0jk8) = (r7v1 X.0jk8), (r7v4 X.0jk8) binds: [B:96:0x017f, B:75:0x013b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017a A[PHI: r3
      0x017a: PHI (r3v2 X.0kfh) = (r3v0 X.0kfh), (r3v8 X.0kfh), (r3v9 X.0kfh) binds: [B:91:0x0179, B:71:0x012b, B:69:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017e A[PHI: r3 r4 r7
      0x017e: PHI (r3v3 X.0kfh) = (r3v2 X.0kfh), (r3v7 X.0kfh) binds: [B:94:0x017d, B:74:0x0139] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r4v1 boolean) = (r4v0 boolean), (r4v4 boolean) binds: [B:94:0x017d, B:74:0x0139] A[DONT_GENERATE, DONT_INLINE]
      0x017e: PHI (r7v1 X.0jk8) = (r7v0 X.0jk8), (r7v4 X.0jk8) binds: [B:94:0x017d, B:74:0x0139] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final androidx.recyclerview.widget.RecyclerView.ViewHolder r18) {
        /*
            Method dump skipped, instructions count: 407
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.fav_tab.component.FavTabDynamicCoverComponent.LJFF(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public final void onViewAttachedToWindowEvent(Bundle bundle, C039G c039g) {
        C0G2M c0g2m;
        if (C1DZZ.LIZ(this)) {
            return;
        }
        RecyclerView.ViewHolder viewHolder = null;
        if ((c039g instanceof C0G2M) && (c0g2m = (C0G2M) c039g) != null) {
            viewHolder = c0g2m.LIZ;
        }
        LJFF(viewHolder);
    }

    public final void S11(boolean z, boolean z2) {
        C1332540kfh c1332540kfhLJJJJ;
        C1DZN c1dznJq;
        if (C1DZZ.LIZ(this)) {
            c1332540kfhLJJJJ = LJJJJ();
        } else {
            InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
            if (interfaceC2263211DbQ != null && (c1dznJq = interfaceC2263211DbQ.jq()) != null) {
                c1332540kfhLJJJJ = c1dznJq.LJJJJ();
            } else {
                c1332540kfhLJJJJ = null;
            }
        }
        Task.delay(100L).continueWith(new AContinuationS0S0220000_48(this, c1332540kfhLJJJJ, z, z2, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        InterfaceC2262541DaL interfaceC2262541DaL;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        if (C1DZZ.LIZ(this) && (interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class)) != null) {
            interfaceC2262541DaL.sE0(new InterfaceC2263371Dbg() { // from class: X.1DZP
                @Override // X.InterfaceC2263371Dbg
                public final void LLJILJILJ() {
                }

                @Override // X.InterfaceC2263371Dbg
                public final void LJFF(RecyclerView.ViewHolder viewHolder) {
                    this.LIZ.LJFF(viewHolder);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [T, java.lang.Boolean] */
    public static void LJIIJ(ShowVideoMetricsEvent showVideoMetricsEvent, RecyclerView.ViewHolder viewHolder, C1DZN c1dzn) {
        int itemCount;
        RecyclerView recyclerViewLJIJI;
        RecyclerView.Adapter adapter;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        Map<String, String> map = showVideoMetricsEvent.LJIILIIL;
        int layoutPosition = viewHolder.getLayoutPosition() + 1;
        if (c1dzn != null && (recyclerViewLJIJI = c1dzn.LJIJI()) != null && (adapter = recyclerViewLJIJI.getAdapter()) != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        Intrinsics.checkNotNull(map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(itemCount);
        sb.append('_');
        sb.append(layoutPosition);
        HashMap map2 = (HashMap) map;
        map2.put("order", StringBuilderCache.release(sb));
        map2.put("type", "sub_page");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    public final void LJIIIZ(ShowVideoMetricsEvent showVideoMetricsEvent, RecyclerView.ViewHolder viewHolder, C1DZN c1dzn) {
        String string;
        int itemCount;
        RecyclerView recyclerViewLJIJI;
        RecyclerView.Adapter adapter;
        Intent intent;
        Bundle extras;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
            return;
        }
        Map<String, String> map = showVideoMetricsEvent.LJIILIIL;
        Intrinsics.checkNotNull(map);
        FragmentActivity fragmentActivityLIZLLL = LIZLLL();
        if (fragmentActivityLIZLLL != null && (intent = fragmentActivityLIZLLL.getIntent()) != null && (extras = intent.getExtras()) != null) {
            string = extras.getString("pre_tab_name");
        } else {
            string = null;
        }
        HashMap map2 = (HashMap) map;
        map2.put("pre_tab_name", string);
        int layoutPosition = viewHolder.getLayoutPosition() + 1;
        if (c1dzn != null && (recyclerViewLJIJI = c1dzn.LJIJI()) != null && (adapter = recyclerViewLJIJI.getAdapter()) != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(itemCount);
        sb.append('_');
        sb.append(layoutPosition);
        map2.put("order", StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZN c1dznJq;
        Boolean boolIsViewValid;
        boolean userVisibleHint;
        Context context;
        C1DZN c1dznJq2;
        C19275810Mn c19275810Mn;
        C1DZN c1dznJq3;
        if (i == 101) {
            EventBus.getDefault().register(this);
            return;
        }
        if (i == 102) {
            Fragment fragment = this.b;
            if (fragment != null && fragment.getUserVisibleHint()) {
                S11(false, true);
                return;
            }
            return;
        }
        if (i == 103) {
            Fragment fragment2 = this.b;
            if (fragment2 != null && fragment2.getUserVisibleHint()) {
                LJIIL();
                return;
            }
            return;
        }
        if (i == 104) {
            Fragment fragment3 = this.b;
            if (fragment3 != null && fragment3.getUserVisibleHint()) {
                LJIIL();
                return;
            }
            return;
        }
        if (i == 105) {
            EventBus.getDefault().unregister(this);
            this.e.clear();
            ((C1DZF) this.f.getValue()).clearData();
            return;
        }
        RecyclerView recyclerViewLJIJI = null;
        if (i == 106) {
            if ((c039g instanceof C19275810Mn) && (c19275810Mn = (C19275810Mn) c039g) != null) {
                if (Intrinsics.areEqual(c19275810Mn.LIZ, Boolean.TRUE)) {
                    InterfaceC2263211DbQ interfaceC2263211DbQ = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
                    if (interfaceC2263211DbQ != null && (c1dznJq3 = interfaceC2263211DbQ.jq()) != null) {
                        RecyclerView recyclerViewLJIJI2 = c1dznJq3.LJIJI();
                        C2261671DXm awemeAdapter = c1dznJq3.getAwemeAdapter();
                        Boolean boolIsViewValid2 = c1dznJq3.isViewValid();
                        if (boolIsViewValid2 != null && boolIsViewValid2.booleanValue() && recyclerViewLJIJI2 != null && awemeAdapter != null && !C098S.LIZIZ(Boolean.valueOf(awemeAdapter.f4722J))) {
                            awemeAdapter.f4722J = true;
                            int childCount = recyclerViewLJIJI2.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerViewLJIJI2.findViewHolderForAdapterPosition(i2);
                                if (viewHolderFindViewHolderForAdapterPosition instanceof ProfileAwemeHolder) {
                                    C1DXR c1dxr = (C1DXR) ((AbstractC1040360d4R) viewHolderFindViewHolderForAdapterPosition).h2(C1DXR.class);
                                    if (c1dxr != null) {
                                        c1dxr.LJJ();
                                    }
                                    LJFF(viewHolderFindViewHolderForAdapterPosition);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                LJIIL();
                return;
            }
            return;
        }
        if (i == 107) {
            InterfaceC2263211DbQ interfaceC2263211DbQ2 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
            if (interfaceC2263211DbQ2 != null && (c1dznJq = interfaceC2263211DbQ2.jq()) != null && (boolIsViewValid = c1dznJq.isViewValid()) != null && boolIsViewValid.booleanValue()) {
                Fragment fragment4 = this.b;
                if (fragment4 != null) {
                    userVisibleHint = fragment4.getUserVisibleHint();
                } else {
                    userVisibleHint = false;
                }
                Fragment fragment5 = this.b;
                if (fragment5 != null) {
                    context = fragment5.getContext();
                } else {
                    context = null;
                }
                InterfaceC2263211DbQ interfaceC2263211DbQ3 = (InterfaceC2263211DbQ) LIZJ(InterfaceC2263211DbQ.class);
                if (interfaceC2263211DbQ3 != null && (c1dznJq2 = interfaceC2263211DbQ3.jq()) != null) {
                    recyclerViewLJIJI = c1dznJq2.LJIJI();
                }
                if (userVisibleHint && DynamicCoverSettings.shouldUseDynamicCover(context) && NetworkStateManager.getInstance().LIZ()) {
                    S11(false, false);
                } else {
                    LJIIL();
                    if (!userVisibleHint) {
                        return;
                    }
                }
                C2261691DXo.LIZ.getClass();
                C2261691DXo.LJIILL(recyclerViewLJIJI);
                return;
            }
            return;
        }
        if (i == 108) {
            this.e.clear();
            ((C1DZF) this.f.getValue()).clearData();
        } else if (i == 109) {
            onViewAttachedToWindowEvent(bundle, c039g);
        }
    }
}
