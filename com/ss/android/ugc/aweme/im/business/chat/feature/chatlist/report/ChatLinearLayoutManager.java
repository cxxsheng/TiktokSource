package com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report;

import X.C1728100uxh;
import X.C1737730vDE;
import X.C2248191CsI;
import X.C579690Mhg;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.im.abtest.ImMessageListUpdateSizeOptSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ChatLinearLayoutManager extends WrapLinearLayoutManager {
    public final Context b;
    public final String c;
    public final boolean d;
    public boolean e;
    public boolean f;
    public RecyclerView g;
    public boolean h;
    public boolean i;
    public long j;
    public int k;
    public int l;

    public final int LJIJJ() {
        if (getReverseLayout()) {
            return findFirstCompletelyVisibleItemPosition();
        }
        return findLastCompletelyVisibleItemPosition();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final boolean canScrollVertically() {
        if (this.d && super.canScrollVertically()) {
            return true;
        }
        return false;
    }

    public final int findFirstVisibleItemPositionInScreen() {
        if (getReverseLayout()) {
            return findLastVisibleItemPosition();
        }
        return findFirstVisibleItemPosition();
    }

    public final int findLastVisibleItemPositionInScreen() {
        if (getReverseLayout()) {
            return findFirstVisibleItemPosition();
        }
        return findLastVisibleItemPosition();
    }

    public final int LJIJI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reverseLayout:");
        sb.append(getReverseLayout());
        IMLog.e("GhostChatList", StringBuilderCache.release(sb));
        if (getReverseLayout()) {
            return findLastCompletelyVisibleItemPosition();
        }
        return findFirstCompletelyVisibleItemPosition();
    }

    public final Object LJIJJLI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LinearLayoutManager.class.getName());
        sb.append("$AnchorInfo");
        try {
            return Reflect.on(this).get("mAnchorInfo", GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.chatlist.rep1.cha75", "ganci", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e(e);
            return null;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        this.g = recyclerView;
    }

    public final void LJJ(boolean z) {
        RecyclerView recyclerView = this.g;
        if (recyclerView != null && recyclerView.isComputingLayout()) {
            return;
        }
        setStackFromEnd(z);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void scrollToPosition(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToPosition position:");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        super.scrollToPosition(i);
    }

    public final void LJIL(boolean z) {
        if (this.i != z) {
            if (z) {
                this.j = System.currentTimeMillis();
                View childAt = getChildAt(getChildCount() - 1);
                if (childAt != null) {
                    this.i = true;
                    this.l = OrientationHelper.createVerticalHelper(this).getDecoratedStart(childAt) - 1920;
                    this.k = getPosition(childAt);
                    return;
                }
                this.i = false;
                return;
            }
            this.i = false;
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutCompleted(RecyclerView.State state) {
        super.onLayoutCompleted(state);
        if (!this.e && state != null && !state.isPreLayout() && state.getItemCount() > 0) {
            this.e = true;
            C2248191CsI c2248191CsILJJII = PlatformAbility.LIZIZ.getPerfOpt().LJJII("open_chat_room");
            if (c2248191CsILJJII != null) {
                c2248191CsILJJII.LJIILLIIL();
            }
        }
    }

    public final void loadMoreNow(int i) {
        if (i == 0) {
            return;
        }
        View childAt = getChildAt(0);
        if (((Boolean) ImMessageListUpdateSizeOptSetting.LIZ.getValue()).booleanValue() && this.f && getChildCount() > 1) {
            childAt = getChildAt(1);
        }
        if (childAt != null) {
            int position = getPosition(childAt);
            this.l = OrientationHelper.createVerticalHelper(this).getDecoratedStart(childAt);
            this.k = i + position;
            IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChatLinearLayoutManager loadMoreNow pos:");
            sb.append(position);
            sb.append(", coordinate:");
            sb.append(this.l);
            sb.append(", pendingPos:");
            sb.append(this.k);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            this.h = true;
        }
    }

    public final void scrollToBottom(String from) {
        int itemCount;
        int screenHeight;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from=");
        sb.append(from);
        sb.append(", itemCount = ");
        sb.append(getItemCount());
        IMLog.i(StringBuilderCache.release(sb));
        if (getReverseLayout()) {
            scrollToPositionWithOffset(0, 0);
            return;
        }
        if (getItemCount() == 0) {
            if (getStackFromEnd()) {
                LJJ(false);
                return;
            }
            return;
        }
        if (getItemCount() - 1 >= 0) {
            itemCount = getItemCount() - 1;
        } else {
            itemCount = 0;
        }
        View viewFindViewByPosition = findViewByPosition(itemCount);
        if (viewFindViewByPosition != null) {
            screenHeight = viewFindViewByPosition.getMeasuredHeight();
        } else {
            screenHeight = ScreenUtils.getScreenHeight(this.b);
        }
        scrollToPositionWithOffset(itemCount, -screenHeight);
        if (!getStackFromEnd()) {
            return;
        }
        LJJ(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void detachAndScrapAttachedViews(RecyclerView.Recycler recycler) throws IllegalAccessException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(recycler, "recycler");
        if (this.h) {
            Object objLJIJJLI = LJIJJLI();
            if (objLJIJJLI != null) {
                Reflect.on(objLJIJJLI).set("mPosition", Integer.valueOf(this.k));
                Reflect.on(objLJIJJLI).set("mCoordinate", Integer.valueOf(this.l));
                Reflect.on(objLJIJJLI).set("mLayoutFromEnd", Boolean.FALSE);
            }
            this.h = false;
        } else if (this.i && System.currentTimeMillis() - this.j < 2000) {
            Object objLJIJJLI2 = LJIJJLI();
            if (objLJIJJLI2 != null) {
                Reflect.on(objLJIJJLI2).set("mPosition", Integer.valueOf(this.k));
                Reflect.on(objLJIJJLI2).set("mCoordinate", Integer.valueOf(this.l));
                Reflect.on(objLJIJJLI2).set("mLayoutFromEnd", Boolean.FALSE);
            }
        } else {
            Context context = this.b;
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                Intrinsics.checkNotNull(fragmentActivity);
                C579690Mhg.LIZ(fragmentActivity).getClass();
                FragmentActivity fragmentActivity2 = (FragmentActivity) this.b;
                Intrinsics.checkNotNull(fragmentActivity2);
                C579690Mhg.LIZ(fragmentActivity2).getClass();
            }
        }
        super.detachAndScrapAttachedViews(recycler);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatLinearLayoutManager(Context context, String str) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = context;
        this.c = str;
        this.d = true;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    public final void scrollToPositionWithOffset(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToPositionWithOffset position:");
        sb.append(i);
        sb.append(", offset: ");
        sb.append(i2);
        IMLog.i(StringBuilderCache.release(sb));
        super.scrollToPositionWithOffset(i, i2);
    }

    public final void scrollToBottomSmooth(RecyclerView recyclerView, String from) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from=");
        sb.append(from);
        IMLog.i(StringBuilderCache.release(sb));
        int itemCount = 0;
        if (getReverseLayout()) {
            smoothScrollToPosition(recyclerView, null, 0);
            return;
        }
        if (getItemCount() - 1 >= 0) {
            itemCount = getItemCount() - 1;
        }
        smoothScrollToPosition(recyclerView, null, itemCount);
    }

    @Override // com.ss.android.ugc.aweme.views.WrapLinearLayoutManager, androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void onLayoutChildren(RecyclerView.Recycler recycler, RecyclerView.State state) {
        String str = this.c;
        if (str != null) {
            ImPerfMonitor.ImPerfData imPerfDataLJIJ = ImPerfMonitor.LJIJ(str);
            C1737730vDE c1737730vDE = imPerfDataLJIJ.LIZIZ;
            if (c1737730vDE.LIZJ > 0) {
                C1728100uxh c1728100uxh = c1737730vDE.LJIIZILJ;
                if (c1728100uxh.LJIIL > 0 && c1728100uxh.LJIILIIL == 0) {
                    c1728100uxh.LJIILIIL = System.currentTimeMillis();
                    C1728100uxh c1728100uxh2 = imPerfDataLJIJ.LIZIZ.LJIIZILJ;
                    long j = c1728100uxh2.LJIILIIL;
                    long j2 = c1728100uxh2.LJIIJJI;
                    if (j >= j2) {
                        imPerfDataLJIJ.LIZ.put("notify_changed_2_layout_children_duration", String.valueOf(j - j2));
                    }
                }
            }
        }
        super.onLayoutChildren(recycler, state);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final Context context = recyclerView.getContext();
        LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: X.0v35
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int getVerticalSnapPreference() {
                return 1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            public final int calculateTimeForScrolling(int i2) {
                return super.calculateTimeForScrolling(i2);
            }
        };
        linearSmoothScroller.setTargetPosition(i);
        startSmoothScroll(linearSmoothScroller);
        recyclerView.smoothScrollBy(0, 1000);
    }
}
