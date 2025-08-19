package com.ss.android.ugc.aweme.bizmodule.c2feed.multitab;

import X.C03HR;
import X.C1B2O;
import X.C547560LSt;
import X.C976310bP8;
import X.C978060bRx;
import X.C984610bcW;
import X.C988970bjY;
import X.C990460blx;
import X.C997000bwV;
import X.InterfaceC973680bKt;
import X.InterfaceC975880bOR;
import X.InterfaceC980900bWX;
import X.InterfaceC983250baK;
import X.InterfaceC983710bb4;
import X.InterfaceC983730bb6;
import X.InterfaceC983740bb7;
import X.InterfaceC983750bb8;
import X.InterfaceC983760bb9;
import X.InterfaceC983770bbA;
import X.InterfaceC983900bbN;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTab;
import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MultiTabFeedAbilityProxy implements InterfaceC980900bWX {
    public final InterfaceC973680bKt a;
    public final C1B2O b;
    public final C990460blx c;
    public final C984610bcW d;

    @Override // X.InterfaceC983710bb4
    public final List<String> cG() {
        return null;
    }

    @Override // X.InterfaceC983710bb4
    public final boolean lh0(Integer num, String str) {
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final int J6() {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            return interfaceC975880bORLIZIZ.J6();
        }
        return -1;
    }

    @Override // X.InterfaceC980900bWX
    public final Map<String, String> Je() {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            return interfaceC975880bORLIZIZ.Je();
        }
        return null;
    }

    public final InterfaceC975880bOR LIZIZ() {
        return C997000bwV.LIZIZ.LIZ(this.c);
    }

    @Override // X.InterfaceC980900bWX
    public final List<InterfaceC983900bbN> ha() {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            return interfaceC975880bORLIZIZ.ha();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final void showLoading() {
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null) {
            interfaceC983250baKLIZ.showLoading();
        }
    }

    @Override // X.InterfaceC980900bWX
    public final String G7() {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.G7();
        }
        return null;
    }

    public final InterfaceC983250baK LIZ() {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            return interfaceC975880bORLIZIZ.oe0(FeedTab.RECOMMEND.getTabId());
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final Integer LJII() {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.LJII();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean Nf() {
        InterfaceC983750bb8 interfaceC983750bb8BC;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983750bb8BC = interfaceC983250baKLIZ.bC()) != null) {
            return interfaceC983750bb8BC.Nf();
        }
        return false;
    }

    @Override // X.InterfaceC983710bb4
    public final Pair<Integer, Integer> Ri() {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.Ri();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final int SC() {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            return interfaceC975880bORLIZIZ.HC0();
        }
        return FeedTab.RECOMMEND.getTabId();
    }

    @Override // X.InterfaceC980900bWX
    public final RecyclerView gX() {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.Wi();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final int getScrollOffset() {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.getScrollOffset();
        }
        return 0;
    }

    @Override // X.InterfaceC983710bb4
    public final RecyclerView kp() {
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ != null) {
            return interfaceC983710bb4LIZJ.kp();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final List<FeedTabInfo> o7() {
        List<FeedTabInfo> listO7;
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ == null || (listO7 = interfaceC975880bORLIZIZ.o7()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return listO7;
    }

    @Override // X.InterfaceC983710bb4
    public final String qm0() {
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ != null) {
            return interfaceC983710bb4LIZJ.qm0();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final C978060bRx ta() {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.ta();
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final Pair<Integer, Integer> Cy0() {
        RecyclerView recyclerView;
        RecyclerView.LayoutManager layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        C984610bcW c984610bcWLIZ = C976310bP8.LIZ(this.b);
        if (c984610bcWLIZ != null && (recyclerView = c984610bcWLIZ.d) != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
            if (layoutManager instanceof LinearLayoutManager) {
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            } else if (layoutManager instanceof GridLayoutManager) {
                LinearLayoutManager linearLayoutManager2 = (LinearLayoutManager) layoutManager;
                iFindFirstVisibleItemPosition = linearLayoutManager2.findFirstVisibleItemPosition();
                iFindLastVisibleItemPosition = linearLayoutManager2.findLastVisibleItemPosition();
            } else if (layoutManager instanceof StaggeredGridLayoutManager) {
                StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                int spanCount = staggeredGridLayoutManager.getSpanCount();
                int[] iArr = new int[spanCount];
                int spanCount2 = staggeredGridLayoutManager.getSpanCount();
                int[] iArr2 = new int[spanCount2];
                staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                staggeredGridLayoutManager.findLastVisibleItemPositions(iArr2);
                iFindFirstVisibleItemPosition = iArr[0];
                iFindLastVisibleItemPosition = iArr2[0];
                for (int i = 1; i < spanCount; i++) {
                    int i2 = iArr[i];
                    if (iFindFirstVisibleItemPosition > i2) {
                        iFindFirstVisibleItemPosition = i2;
                    }
                }
                for (int i3 = 1; i3 < spanCount2; i3++) {
                    int i4 = iArr2[i3];
                    if (iFindLastVisibleItemPosition < i4) {
                        iFindLastVisibleItemPosition = i4;
                    }
                }
            }
            Pair<Integer, Integer> pair = TuplesKt.to(Integer.valueOf(iFindFirstVisibleItemPosition), Integer.valueOf(iFindLastVisibleItemPosition));
            if (pair != null) {
                return pair;
            }
        }
        return Ri();
    }

    @Override // X.InterfaceC980900bWX
    public final void Fb(int i) {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC983250baK interfaceC983250baKVi1 = vi1(i);
        if (interfaceC983250baKVi1 != null && (interfaceC983740bb7XR = interfaceC983250baKVi1.xR()) != null) {
            interfaceC983740bb7XR.LJFF();
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void LJLZ(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            interfaceC975880bORLIZIZ.LJLZ(listener);
        }
    }

    @Override // X.InterfaceC983710bb4
    public final List<Object> Se1(Function1<Object, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC980900bWX
    public final void j5(boolean z) {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            interfaceC975880bORLIZIZ.Ny(z);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void kb(Integer num) {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983740bb7XR = interfaceC983250baKLIZ.xR()) != null) {
            interfaceC983740bb7XR.kb(num);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void removeScrollListener(RecyclerView.OnScrollListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            interfaceC975880bORLIZIZ.removeScrollListener(listener);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final InterfaceC983250baK vi1(int i) {
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            return interfaceC975880bORLIZIZ.oe0(i);
        }
        return null;
    }

    public MultiTabFeedAbilityProxy(InterfaceC973680bKt nearbyC2Context) {
        Intrinsics.checkNotNullParameter(nearbyC2Context, "nearbyC2Context");
        this.a = nearbyC2Context;
        C1B2O fragment = nearbyC2Context.getFragment();
        this.b = fragment;
        this.c = nearbyC2Context.getLifecycleOwner();
        this.d = C976310bP8.LIZ(fragment);
    }

    @Override // X.InterfaceC980900bWX
    public final View F5(String aid) {
        InterfaceC983730bb6 interfaceC983730bb6O4;
        Intrinsics.checkNotNullParameter(aid, "aid");
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            return interfaceC983730bb6O4.F5(aid);
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final View Re(int i) {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983740bb7XR = interfaceC983250baKLIZ.xR()) != null) {
            return interfaceC983740bb7XR.Re(i);
        }
        return null;
    }

    @Override // X.InterfaceC980900bWX
    public final void WP0(InterfaceC983760bb9 listener) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C984610bcW c984610bcW = this.d;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.a) != null) {
            mutableLiveData.observe(this.c, new C03HR(new ALambdaS907S0100000_23(listener, 228)));
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void aO(InterfaceC983770bbA listener) {
        MutableLiveData<Integer> mutableLiveData;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C984610bcW c984610bcW = this.d;
        if (c984610bcW != null && (mutableLiveData = c984610bcW.b) != null) {
            mutableLiveData.observe(this.c, new C03HR(new ALambdaS907S0100000_23(listener, 229)));
        }
    }

    @Override // X.InterfaceC983710bb4
    public final int kk(int i) {
        InterfaceC983710bb4 interfaceC983710bb4LIZJ = C988970bjY.LIZIZ.LIZJ(this.a);
        if (interfaceC983710bb4LIZJ != null) {
            return interfaceC983710bb4LIZJ.kk(i);
        }
        return -1;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean Jd(String cardId) {
        int tabId;
        InterfaceC983250baK interfaceC983250baKOe0;
        InterfaceC983730bb6 interfaceC983730bb6O4;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            tabId = interfaceC975880bORLIZIZ.HC0();
        } else {
            tabId = FeedTab.RECOMMEND.getTabId();
        }
        InterfaceC975880bOR interfaceC975880bORLIZIZ2 = LIZIZ();
        if (interfaceC975880bORLIZIZ2 != null && (interfaceC983250baKOe0 = interfaceC975880bORLIZIZ2.oe0(tabId)) != null && (interfaceC983730bb6O4 = interfaceC983250baKOe0.o4()) != null) {
            return interfaceC983730bb6O4.Jd(cardId);
        }
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean bj(String cardId) {
        int tabId;
        InterfaceC983250baK interfaceC983250baKOe0;
        InterfaceC983730bb6 interfaceC983730bb6O4;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            tabId = interfaceC975880bORLIZIZ.HC0();
        } else {
            tabId = FeedTab.RECOMMEND.getTabId();
        }
        InterfaceC975880bOR interfaceC975880bORLIZIZ2 = LIZIZ();
        if (interfaceC975880bORLIZIZ2 != null && (interfaceC983250baKOe0 = interfaceC975880bORLIZIZ2.oe0(tabId)) != null && (interfaceC983730bb6O4 = interfaceC983250baKOe0.o4()) != null) {
            return interfaceC983730bb6O4.bj(cardId);
        }
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean eb(String cardId) {
        int tabId;
        InterfaceC983250baK interfaceC983250baKOe0;
        InterfaceC983730bb6 interfaceC983730bb6O4;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null) {
            tabId = interfaceC975880bORLIZIZ.HC0();
        } else {
            tabId = FeedTab.RECOMMEND.getTabId();
        }
        InterfaceC975880bOR interfaceC975880bORLIZIZ2 = LIZIZ();
        if (interfaceC975880bORLIZIZ2 != null && (interfaceC983250baKOe0 = interfaceC975880bORLIZIZ2.oe0(tabId)) != null && (interfaceC983730bb6O4 = interfaceC983250baKOe0.o4()) != null) {
            return interfaceC983730bb6O4.eb(cardId);
        }
        return false;
    }

    @Override // X.InterfaceC980900bWX
    public final boolean i5(String aid) {
        Boolean boolValueOf;
        InterfaceC983730bb6 interfaceC983730bb6O4;
        Intrinsics.checkNotNullParameter(aid, "aid");
        InterfaceC983250baK interfaceC983250baKLIZ = LIZ();
        if (interfaceC983250baKLIZ != null && (interfaceC983730bb6O4 = interfaceC983250baKLIZ.o4()) != null) {
            boolValueOf = Boolean.valueOf(interfaceC983730bb6O4.i5(aid));
        } else {
            boolValueOf = null;
        }
        return C547560LSt.LIZLLL(boolValueOf, false);
    }

    @Override // X.InterfaceC980900bWX
    public final void CE(int i, int i2) {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC983250baK interfaceC983250baKVi1 = vi1(i2);
        if (interfaceC983250baKVi1 != null && (interfaceC983740bb7XR = interfaceC983250baKVi1.xR()) != null) {
            interfaceC983740bb7XR.Fb(i);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void fd1(int i, int i2, CardFrameAttr cardFrameAttr) {
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC983250baK interfaceC983250baKVi1 = vi1(i2);
        if (interfaceC983250baKVi1 != null && (interfaceC983740bb7XR = interfaceC983250baKVi1.xR()) != null) {
            interfaceC983740bb7XR.LJIILL(i, cardFrameAttr);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void TO0(Integer num, boolean z, int i, int i2) {
        InterfaceC983250baK interfaceC983250baKOe0;
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null && (interfaceC983250baKOe0 = interfaceC975880bORLIZIZ.oe0(i2)) != null && (interfaceC983740bb7XR = interfaceC983250baKOe0.xR()) != null) {
            interfaceC983740bb7XR.LJJLIIIJ(i, z, num);
        }
    }

    @Override // X.InterfaceC980900bWX
    public final void AF(Integer num, Integer num2, boolean z, int i, int i2) {
        InterfaceC983250baK interfaceC983250baKOe0;
        InterfaceC983740bb7 interfaceC983740bb7XR;
        InterfaceC975880bOR interfaceC975880bORLIZIZ = LIZIZ();
        if (interfaceC975880bORLIZIZ != null && (interfaceC983250baKOe0 = interfaceC975880bORLIZIZ.oe0(i2)) != null && (interfaceC983740bb7XR = interfaceC983250baKOe0.xR()) != null) {
            interfaceC983740bb7XR.LJJIJIIJI(z, num, i, num2);
        }
    }
}
