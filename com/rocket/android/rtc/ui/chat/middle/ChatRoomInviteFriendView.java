package com.rocket.android.rtc.ui.chat.middle;

import X.C0XNL;
import X.C1816180xFl;
import X.C1816190xFm;
import X.C1824750xTa;
import X.C1828420xZV;
import X.RunnableC1821320xO3;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.rocket.android.rtc.ui.chat.middle.ChatRoomInviteFriendView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ChatRoomInviteFriendView extends FrameLayout implements LifecycleObserver {
    public final String a;
    public final View b;
    public final RecyclerView c;
    public final C1816180xFl d;
    public boolean e;
    public boolean f;
    public final List<C1816190xFm> g;
    public final Handler h;
    public final long i;
    public final RunnableC1821320xO3 j;

    static {
        new Object() { // from class: X.0xL4
        };
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void release() {
        XrRtcLogger.LIZ.LJI(this.a, "LifecycleEvent, onDestroy, stopLoop");
        QmiHandler.removeCallbacks2(this.h, this.j);
        this.f = true;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final boolean startLoop() {
        XrRtcLogger.LIZ.LJI(this.a, "LifecycleEvent, onStart, startLoop");
        this.h.postDelayed(this.j, this.i);
        return !((ArrayList) this.g).isEmpty();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void stopLoop() {
        XrRtcLogger.LIZ.LJI(this.a, "LifecycleEvent, onStop, stopLoop");
        QmiHandler.removeCallbacks2(this.h, this.j);
    }

    public static final class AdvanceLinearLayoutManager extends LinearLayoutManager {
        public final Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AdvanceLinearLayoutManager(Context context) {
            super(context, 0, false);
            Intrinsics.checkNotNullParameter(context, "context");
            this.a = context;
        }

        @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
        public final void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
            C1828420xZV c1828420xZV = new C1828420xZV(this.a);
            c1828420xZV.setTargetPosition(i);
            startSmoothScroll(c1828420xZV);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<C1816190xFm> originUidList) {
        List imUids;
        Intrinsics.checkNotNullParameter(originUidList, "originUidList");
        List listReversed = CollectionsKt___CollectionsKt.reversed(originUidList);
        if (!this.e) {
            AdvanceLinearLayoutManager advanceLinearLayoutManager = new AdvanceLinearLayoutManager(XQContext.INSTANCE.getContextSecurity());
            advanceLinearLayoutManager.setReverseLayout(true);
            this.c.setLayoutManager(advanceLinearLayoutManager);
            this.c.setAdapter(this.d);
            this.c.setItemAnimator(new C1824750xTa());
            if (this.c.getItemDecorationCount() == 0) {
                this.c.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0xS4
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        Intrinsics.checkNotNullParameter(outRect, "outRect");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        Intrinsics.checkNotNullParameter(state, "state");
                        super.getItemOffsets(outRect, view, parent, state);
                        outRect.right = -C1814120xCR.LIZ(8).intValue();
                    }
                });
            }
            this.e = true;
        }
        QmiHandler.removeCallbacks2(this.h, this.j);
        if (this.f) {
            return;
        }
        ((ArrayList) this.g).clear();
        ((ArrayList) this.g).addAll(originUidList);
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastSubmitData update, lastSubmitData=");
        sb.append(this.g);
        xrRtcLogger.LJI(str, StringBuilderCache.release(sb));
        if (listReversed.size() >= 3) {
            imUids = listReversed.subList(listReversed.size() - 3, listReversed.size());
        } else {
            imUids = listReversed;
        }
        if (listReversed.size() > 3) {
            this.h.postDelayed(this.j, this.i);
        }
        C1816180xFl c1816180xFl = this.d;
        c1816180xFl.getClass();
        Intrinsics.checkNotNullParameter(imUids, "imUids");
        final ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1816180xFl.a);
        c1816180xFl.a.clear();
        c1816180xFl.a.addAll(imUids);
        final ArrayList<C1816190xFm> arrayList2 = c1816180xFl.a;
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new DiffUtil.Callback(arrayList, arrayList2) { // from class: X.0xFq
            public final ArrayList<C1816190xFm> a;
            public final ArrayList<C1816190xFm> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "oldDatas");
                Intrinsics.checkNotNullParameter(arrayList2, "newDatas");
                this.a = arrayList;
                this.b = arrayList2;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                C1816190xFm c1816190xFm = this.a.get(i);
                Intrinsics.checkNotNullExpressionValue(c1816190xFm, "get(...)");
                C1816190xFm c1816190xFm2 = this.b.get(i2);
                Intrinsics.checkNotNullExpressionValue(c1816190xFm2, "get(...)");
                return Intrinsics.areEqual(c1816190xFm, c1816190xFm2);
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                C1816190xFm c1816190xFm = this.a.get(i);
                Intrinsics.checkNotNullExpressionValue(c1816190xFm, "get(...)");
                C1816190xFm c1816190xFm2 = c1816190xFm;
                C1816190xFm c1816190xFm3 = this.b.get(i2);
                Intrinsics.checkNotNullExpressionValue(c1816190xFm3, "get(...)");
                C1816190xFm c1816190xFm4 = c1816190xFm3;
                if (Intrinsics.areEqual(c1816190xFm2.LIZ, c1816190xFm4.LIZ) && Intrinsics.areEqual(c1816190xFm2.LIZJ, c1816190xFm4.LIZJ)) {
                    return true;
                }
                return false;
            }
        }, true);
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(c1816180xFl);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0xO3] */
    public ChatRoomInviteFriendView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "ChatRoomInviteFriendView";
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4520, this);
        this.b = viewInflate;
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wlw);
        this.d = new C1816180xFl(context);
        this.g = new ArrayList();
        this.h = XQContext.INSTANCE.getMainHandler();
        this.i = 2000L;
        this.j = new Runnable() { // from class: X.0xO3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ChatRoomInviteFriendView chatRoomInviteFriendView = this.a;
                if (!chatRoomInviteFriendView.f) {
                    ArrayList arrayList = (ArrayList) chatRoomInviteFriendView.g;
                    if (arrayList.size() > 3) {
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.addAll(((ArrayList) this.a.g).subList(1, arrayList.size()));
                        arrayList2.add(((ArrayList) this.a.g).get(0));
                        this.a.LIZ(arrayList2);
                    }
                }
            }
        };
    }
}
