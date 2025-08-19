package com.ss.android.ugc.aweme.profile.tab2.collect_tab.component;

import X.AbstractC1040360d4R;
import X.C039G;
import X.C098S;
import X.C0O4K;
import X.C10RM;
import X.C10T4;
import X.C1296580jjh;
import X.C1296850jk8;
import X.C1332540kfh;
import X.C19275810Mn;
import X.C19451010wb;
import X.C1DXR;
import X.C1DZF;
import X.C1DZJ;
import X.C1DZQ;
import X.C1DZW;
import X.C21629519e6;
import X.C2261681DXn;
import X.InterfaceC2262671DaY;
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
public final class CollectTabDynamicCoverComponent extends AbsTabComponent implements C1DZQ {
    public static final /* synthetic */ Collection h;
    public C1296850jk8 e;
    public final Set<String> f = new LinkedHashSet();
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(508));

    static {
        ArrayList arrayList = new ArrayList(9);
        h = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreated"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(106, 0, TabPageState.PAGE_CHANGED, false, "onPageChanged"));
        arrayList.add(new C0O4K(107, 0, TabPageState.HIDDEN_CHANGED, false, "onHiddenChanged"));
        arrayList.add(new C0O4K(108, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(109, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return h;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "CollectTabDynamicCoverComponent";
    }

    public final void LJIIL() {
        C1DZJ c1dzjXn;
        C1332540kfh c1332540kfhLJJJJ;
        C10RM c10rm = (C10RM) LIZJ(C10RM.class);
        if (c10rm != null && (c1dzjXn = c10rm.xn()) != null && (c1332540kfhLJJJJ = c1dzjXn.LJJJJ()) != null) {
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
        C1DZJ c1dzjXn;
        C2261681DXn awemeAdapter;
        Collection<Aweme> collection;
        Video video;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 3) {
            C10RM c10rm = (C10RM) LIZJ(C10RM.class);
            if (c10rm != null && (c1dzjXn = c10rm.xn()) != null && (awemeAdapter = c1dzjXn.getAwemeAdapter()) != null && (collection = awemeAdapter.mItems) != null) {
                for (Aweme aweme : collection) {
                    if (C21629519e6.LJJJJLL(aweme) && (video = aweme.getVideo()) != null) {
                        video.setUseStaticCover(!event.LIZIZ);
                    }
                }
            }
            if (event.LIZIZ) {
                ((C1DZF) this.g.getValue()).clearData();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0120 A[PHI: r2 r4 r5
      0x0120: PHI (r2v4 boolean) = (r2v2 boolean), (r2v5 boolean) binds: [B:90:0x015a, B:68:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r4v4 X.1DZJ) = (r4v2 X.1DZJ), (r4v5 X.1DZJ) binds: [B:90:0x015a, B:68:0x011e] A[DONT_GENERATE, DONT_INLINE]
      0x0120: PHI (r5v3 boolean) = (r5v1 boolean), (r5v4 boolean) binds: [B:90:0x015a, B:68:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0159 A[PHI: r4 r5
      0x0159: PHI (r4v2 X.1DZJ) = (r4v1 X.1DZJ), (r4v6 X.1DZJ) binds: [B:87:0x0156, B:65:0x0114] A[DONT_GENERATE, DONT_INLINE]
      0x0159: PHI (r5v1 boolean) = (r5v0 boolean), (r5v5 boolean) binds: [B:87:0x0156, B:65:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1DZQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final androidx.recyclerview.widget.RecyclerView.ViewHolder r17) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectTabDynamicCoverComponent.LJFF(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public final void S11(boolean z, boolean z2) {
        C1DZJ c1dzjXn;
        C10RM c10rm = (C10RM) LIZJ(C10RM.class);
        C1332540kfh c1332540kfhLJJJJ = null;
        if (c10rm != null && (c1dzjXn = c10rm.xn()) != null) {
            c1332540kfhLJJJJ = c1dzjXn.LJJJJ();
        }
        Task.delay(100L).continueWith(new AContinuationS0S0220000_48(this, c1332540kfhLJJJJ, z, z2, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.e = C1296580jjh.LIZ(fragmentActivityRequireActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.Boolean] */
    public static void LJIIJ(ShowVideoMetricsEvent showVideoMetricsEvent, RecyclerView.ViewHolder viewHolder, C2261681DXn c2261681DXn) {
        int itemCount;
        Boolean boolValueOf;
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
        if (c2261681DXn != null) {
            itemCount = c2261681DXn.getItemCount();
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
        if (c2261681DXn != null) {
            boolValueOf = Boolean.valueOf(c2261681DXn.f4726J);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            showVideoMetricsEvent.LJJIIJ = "dual";
        } else {
            showVideoMetricsEvent.LJJIIJ = "triplex";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    public final void LJIIIZ(ShowVideoMetricsEvent showVideoMetricsEvent, RecyclerView.ViewHolder viewHolder, C2261681DXn c2261681DXn) {
        String string;
        int itemCount;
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
        if (c2261681DXn != null) {
            itemCount = c2261681DXn.getItemCount();
        } else {
            itemCount = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(itemCount);
        sb.append('_');
        sb.append(layoutPosition);
        map2.put("order", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C1DZJ c1dzjXn;
        boolean zBooleanValue;
        C1DZW c1dzw;
        Boolean bool;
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
            this.f.clear();
            ((C1DZF) this.g.getValue()).clearData();
            return;
        }
        Context context = null;
        if (i == 106) {
            Fragment fragment4 = this.b;
            if (fragment4 != null && fragment4.getUserVisibleHint()) {
                Fragment fragment5 = this.b;
                if (fragment5 != null) {
                    context = fragment5.getContext();
                }
                if (DynamicCoverSettings.shouldUseDynamicCover(context) && NetworkStateManager.getInstance().LIZ()) {
                    S11(false, false);
                    return;
                }
            }
            LJIIL();
            return;
        }
        if (i == 107) {
            if (!(bundle instanceof C1DZW) || (c1dzw = (C1DZW) bundle) == null || (bool = c1dzw.LIZ) == null || !bool.booleanValue()) {
                Fragment fragment6 = this.b;
                if (fragment6 != null) {
                    context = fragment6.getContext();
                }
                if (DynamicCoverSettings.shouldUseDynamicCover(context) && NetworkStateManager.getInstance().LIZ()) {
                    S11(false, false);
                    return;
                }
            }
            LJIIL();
            return;
        }
        if (i == 108) {
            if ((c039g instanceof C19275810Mn) && c039g != null) {
                if (Intrinsics.areEqual(((C19275810Mn) c039g).LIZ, Boolean.TRUE)) {
                    C10RM c10rm = (C10RM) LIZJ(C10RM.class);
                    if (c10rm != null && (c1dzjXn = c10rm.xn()) != null) {
                        RecyclerView recyclerViewLJIJI = c1dzjXn.LJIJI();
                        C2261681DXn awemeAdapter = c1dzjXn.getAwemeAdapter();
                        Boolean boolIsViewValid = c1dzjXn.isViewValid();
                        if (boolIsViewValid != null) {
                            zBooleanValue = boolIsViewValid.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        if (awemeAdapter != null && recyclerViewLJIJI != null && zBooleanValue && !awemeAdapter.M) {
                            awemeAdapter.M = true;
                            int childCount = recyclerViewLJIJI.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerViewLJIJI.findViewHolderForAdapterPosition(i2);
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
        if (i == 109) {
            this.f.clear();
            ((C1DZF) this.g.getValue()).clearData();
        }
    }
}
