package com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DraggableRecyclerView extends RecyclerView {
    public b a;
    public boolean b;
    public RecyclerView.ViewHolder c;

    public static final class a {
    }

    public interface b {
        void LJLJI(RecyclerView.ViewHolder viewHolder);

        void LJLL(RecyclerView.ViewHolder viewHolder);

        void LLLLILI(RecyclerView.ViewHolder viewHolder);

        boolean LLZILL(RecyclerView.ViewHolder viewHolder);

        void s(RecyclerView.ViewHolder viewHolder);
    }

    public static final class c extends ItemTouchHelper.Callback {
        public c() {
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            BdpLogger.d("MiniApp_DraggableRecyclerView", "onSwiped");
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            b bVar;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            super.clearView(recyclerView, viewHolder);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearView , position = ");
            sb.append(viewHolder.getLayoutPosition());
            BdpLogger.i("MiniApp_DraggableRecyclerView", StringBuilderCache.release(sb));
            DraggableRecyclerView draggableRecyclerView = DraggableRecyclerView.this;
            if (draggableRecyclerView.b && (bVar = draggableRecyclerView.a) != null) {
                bVar.s(viewHolder);
            }
            DraggableRecyclerView draggableRecyclerView2 = DraggableRecyclerView.this;
            draggableRecyclerView2.b = false;
            draggableRecyclerView2.c = null;
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMovementFlag, position = ");
            sb.append(viewHolder.getLayoutPosition());
            BdpLogger.i("MiniApp_DraggableRecyclerView", StringBuilderCache.release(sb));
            b bVar = DraggableRecyclerView.this.a;
            if (bVar != null && bVar.LLZILL(viewHolder)) {
                DraggableRecyclerView draggableRecyclerView = DraggableRecyclerView.this;
                if (!draggableRecyclerView.b) {
                    draggableRecyclerView.b = true;
                    draggableRecyclerView.c = viewHolder;
                    viewHolder.getLayoutPosition();
                    draggableRecyclerView.getClass();
                    b bVar2 = DraggableRecyclerView.this.a;
                    if (bVar2 != null) {
                        bVar2.LLLLILI(viewHolder);
                    }
                }
                return ItemTouchHelper.Callback.makeMovementFlags(51, 0);
            }
            return ItemTouchHelper.Callback.makeMovementFlags(0, 0);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean canDropOver(RecyclerView recyclerView, RecyclerView.ViewHolder current, RecyclerView.ViewHolder target) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(current, "current");
            Intrinsics.checkNotNullParameter(target, "target");
            if (DraggableRecyclerView.this.b) {
                return false;
            }
            return super.canDropOver(recyclerView, current, target);
        }

        @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
        public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Intrinsics.checkNotNullParameter(target, "target");
            BdpLogger.d("MiniApp_DraggableRecyclerView", "onMove");
            return true;
        }
    }

    public final void setOnDragDropListener(b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
    }

    @Override // android.view.View
    public final boolean canScrollVertically(int i) {
        if (this.b) {
            return false;
        }
        return super.canScrollVertically(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.sec7.v.DraggableRecyclerView", "com_ss_android_ugc_aweme_miniapp_impl_landingpage_second_page_view_DraggableRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean dispatchTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            boolean r0 = r8.b
            if (r0 == 0) goto L1b
            int r2 = r9.getActionMasked()
            java.lang.String r6 = ",y = "
            r7 = 0
            java.lang.String r5 = "MiniApp_DraggableRecyclerView"
            r1 = 1
            if (r2 == r1) goto L54
            r0 = 2
            if (r2 == r0) goto L20
            r0 = 3
            if (r2 == r0) goto L54
        L1b:
            boolean r0 = super.dispatchTouchEvent(r9)
            return r0
        L20:
            float r0 = r9.getRawX()
            int r4 = (int) r0
            float r0 = r9.getRawY()
            int r3 = (int) r0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "motion event move ,x = "
            r1.append(r0)
            r1.append(r4)
            r1.append(r6)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r2)
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView$b r1 = r8.a
            if (r1 == 0) goto L1b
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r8.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.LJLL(r0)
            goto L1b
        L54:
            float r0 = r9.getRawX()
            int r4 = (int) r0
            float r0 = r9.getRawY()
            int r3 = (int) r0
            java.lang.Object[] r2 = new java.lang.Object[r1]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "motion event up or cancel, ,x = "
            r1.append(r0)
            r1.append(r4)
            r1.append(r6)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r5, r2)
            com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView$b r1 = r8.a
            if (r1 == 0) goto L1b
            androidx.recyclerview.widget.RecyclerView$ViewHolder r0 = r8.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r1.LJLJI(r0)
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.DraggableRecyclerView.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DraggableRecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        if (this.b) {
            return false;
        }
        return super.fling(i, i2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableRecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        new ItemTouchHelper(new c()).attachToRecyclerView(this);
    }
}
