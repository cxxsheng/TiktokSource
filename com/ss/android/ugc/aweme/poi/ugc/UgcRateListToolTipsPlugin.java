package com.ss.android.ugc.aweme.poi.ugc;

import X.AbstractC1910230zhS;
import X.C0MF7;
import X.C1488660ojV;
import X.C1906430zbK;
import X.C510900Ju1;
import X.CountDownTimerC1907390zcs;
import android.os.CountDownTimer;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.util.Pair;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import com.ss.android.ugc.aweme.poi.model.RateDiggHint;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class UgcRateListToolTipsPlugin extends AbsDitoLifeCyclePlugin {
    public DuxPopover d;
    public View e;
    public View f;
    public View g;
    public CountDownTimerC1907390zcs h = new CountDownTimer() { // from class: X.0zcs
        public AsyncContext _async_context;

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                LIZ();
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZ() {
            /*
                r6 = this;
                com.ss.android.ugc.aweme.poi.ugc.UgcRateListToolTipsPlugin r3 = r6.LIZ
                r3.getClass()
                android.graphics.Rect r5 = new android.graphics.Rect
                r5.<init>()
                android.graphics.Rect r4 = new android.graphics.Rect
                r4.<init>()
                android.graphics.Rect r2 = new android.graphics.Rect
                r2.<init>()
                android.view.View r0 = r3.e
                if (r0 == 0) goto L1b
                r0.getGlobalVisibleRect(r5)
            L1b:
                android.view.View r0 = r3.f
                if (r0 == 0) goto L22
                r0.getGlobalVisibleRect(r4)
            L22:
                android.view.View r0 = r3.g
                if (r0 == 0) goto L29
                r0.getGlobalVisibleRect(r2)
            L29:
                com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r3.LJ()
                java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r1 = r0.z
                java.lang.String r0 = "float_tag_show"
                java.lang.Object r1 = r1.get(r0)
                java.lang.Boolean r0 = java.lang.Boolean.TRUE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L87
                int r2 = r5.bottom
                r0 = 10
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZ(r0)
            L49:
                int r2 = r2 - r0
            L4a:
                android.view.View r0 = r3.f
                if (r0 == 0) goto L5a
                int r1 = r4.top
            L50:
                kotlin.jvm.internal.ALambdaS35S0102000_37 r4 = new kotlin.jvm.internal.ALambdaS35S0102000_37
                r0 = 0
                r4.<init>(r3, r2, r1, r0)
                r3.LJIILL(r4)
                return
            L5a:
                com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r3.LJ()
                com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r0.a
                androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                int r0 = X.C14HE.LJIIZILJ(r0)
                if (r0 <= 0) goto L80
                com.bytedance.commerce.base.util.ScreenUtil r0 = com.bytedance.commerce.base.util.ScreenUtil.INSTANCE
                int r1 = r0.getScreenHeight()
                com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r0 = r3.LJ()
                com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r0.a
                androidx.fragment.app.FragmentActivity r0 = r0.getActivity()
                int r0 = X.C14HE.LJIIZILJ(r0)
                int r1 = r1 - r0
                goto L50
            L80:
                com.bytedance.commerce.base.util.ScreenUtil r0 = com.bytedance.commerce.base.util.ScreenUtil.INSTANCE
                int r1 = r0.getScreenHeight()
                goto L50
            L87:
                int r2 = r2.bottom
                if (r2 <= 0) goto L95
                r0 = 5
                java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                int r0 = com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt.LIZ(r0)
                goto L49
            L95:
                r2 = 0
                goto L4a
            */
            throw new UnsupportedOperationException("Method not decompiled: X.CountDownTimerC1907390zcs.LIZ():void");
        }

        {
            super(PageSessionHandleDelay.DEFAULT, 1000L);
        }
    };

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin, com.bytedance.ies.ugc.aweme.dito.core.AbsDitoPlugin
    public final void LJFF() {
        super.LJFF();
        LIZ().LJJ().observe(LJ().a, new C510900Ju1(new ALambdaS921S0100000_37(this, 435)));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        this.h = null;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIL(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        CountDownTimerC1907390zcs countDownTimerC1907390zcs = this.h;
        if (countDownTimerC1907390zcs != null) {
            countDownTimerC1907390zcs.cancel();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIILIIL(C1906430zbK lifeData) {
        Window window;
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        RecyclerView recyclerView = LJ().a.l;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.ss.android.ugc.aweme.poi.ugc.UgcRateListToolTipsPlugin$addScrollListener$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView2, int i) {
                    PoiDetail poiDetail;
                    RateDiggHint rateDiggHint;
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrollStateChanged(recyclerView2, i);
                    if (i == 0) {
                        Object obj = this.a.LJ().z.get("poi_detail");
                        if ((obj instanceof PoiDetail) && (poiDetail = (PoiDetail) obj) != null && (rateDiggHint = poiDetail.getRateDiggHint()) != null && Intrinsics.areEqual(rateDiggHint.getShowDiggHint(), Boolean.TRUE) && !C1488660ojV.LIZIZ()) {
                            CountDownTimerC1907390zcs countDownTimerC1907390zcs = this.a.h;
                            if (countDownTimerC1907390zcs != null) {
                                countDownTimerC1907390zcs.cancel();
                            }
                            CountDownTimerC1907390zcs countDownTimerC1907390zcs2 = this.a.h;
                            if (countDownTimerC1907390zcs2 != null) {
                                CallbackContextCarrier.captureAndSet(countDownTimerC1907390zcs2);
                                countDownTimerC1907390zcs2.start();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    CountDownTimerC1907390zcs countDownTimerC1907390zcs3 = this.a.h;
                    if (countDownTimerC1907390zcs3 == null) {
                        return;
                    }
                    countDownTimerC1907390zcs3.cancel();
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView2, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                    super.onScrolled(recyclerView2, i, i2);
                    DuxPopover duxPopover = this.a.d;
                    if (duxPopover != null && duxPopover.isShowing() && i2 != 0) {
                        UgcRateListToolTipsPlugin ugcRateListToolTipsPlugin = this.a;
                        ugcRateListToolTipsPlugin.LJIILL(new ALambdaS921S0100000_37(ugcRateListToolTipsPlugin, 434));
                    }
                }
            });
        }
        DitoFragment ditoFragmentLIZIZ = LIZIZ();
        if (ditoFragmentLIZIZ != null && (window = ditoFragmentLIZIZ.getWindow()) != null) {
            final Window.Callback callback = window.getCallback();
            window.setCallback(new Window.Callback() { // from class: X.0zcp
                @Override // android.view.Window.Callback
                public final void onAttachedToWindow() {
                    callback.onAttachedToWindow();
                }

                @Override // android.view.Window.Callback
                public final void onContentChanged() {
                    callback.onContentChanged();
                }

                @Override // android.view.Window.Callback
                public final void onDetachedFromWindow() {
                    callback.onDetachedFromWindow();
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested() {
                    return callback.onSearchRequested();
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
                    return callback.dispatchGenericMotionEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    return callback.dispatchKeyEvent(keyEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
                    return callback.dispatchKeyShortcutEvent(keyEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
                    return callback.dispatchPopulateAccessibilityEvent(accessibilityEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
                    return callback.dispatchTrackballEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final void onActionModeFinished(ActionMode actionMode) {
                    callback.onActionModeFinished(actionMode);
                }

                @Override // android.view.Window.Callback
                public final void onActionModeStarted(ActionMode actionMode) {
                    callback.onActionModeStarted(actionMode);
                }

                @Override // android.view.Window.Callback
                public final View onCreatePanelView(int i) {
                    return callback.onCreatePanelView(i);
                }

                @Override // android.view.Window.Callback
                public final boolean onSearchRequested(SearchEvent searchEvent) {
                    return callback.onSearchRequested(searchEvent);
                }

                @Override // android.view.Window.Callback
                public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
                    callback.onWindowAttributesChanged(layoutParams);
                }

                @Override // android.view.Window.Callback
                public final void onWindowFocusChanged(boolean z) {
                    callback.onWindowFocusChanged(z);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2) {
                    return callback.onWindowStartingActionMode(callback2);
                }

                @Override // android.view.Window.Callback
                public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
                    CountDownTimerC1907390zcs countDownTimerC1907390zcs;
                    if (motionEvent != null && motionEvent.getActionMasked() == 0 && (countDownTimerC1907390zcs = this.h) != null) {
                        countDownTimerC1907390zcs.cancel();
                    }
                    return callback.dispatchTouchEvent(motionEvent);
                }

                @Override // android.view.Window.Callback
                public final boolean onCreatePanelMenu(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return callback.onCreatePanelMenu(i, menu);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuItemSelected(int i, MenuItem item) {
                    Intrinsics.checkNotNullParameter(item, "item");
                    return callback.onMenuItemSelected(i, item);
                }

                @Override // android.view.Window.Callback
                public final boolean onMenuOpened(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return callback.onMenuOpened(i, menu);
                }

                @Override // android.view.Window.Callback
                public final void onPanelClosed(int i, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    callback.onPanelClosed(i, menu);
                }

                @Override // android.view.Window.Callback
                public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback2, int i) {
                    return callback.onWindowStartingActionMode(callback2, i);
                }

                @Override // android.view.Window.Callback
                public final boolean onPreparePanel(int i, View view, Menu menu) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    return callback.onPreparePanel(i, view, menu);
                }
            });
        }
    }

    public final void LJIILL(Function1<? super View, Boolean> function1) {
        RecyclerView.LayoutManager layoutManager;
        RecyclerView recyclerView;
        RecyclerView.Adapter adapter;
        int iIntValue;
        RecyclerView.ViewHolder childViewHolder;
        RecyclerView recyclerView2 = LJ().a.l;
        if (recyclerView2 != null && (layoutManager = recyclerView2.getLayoutManager()) != null && (recyclerView = LJ().a.l) != null && (adapter = recyclerView.getAdapter()) != null) {
            Pair<Integer, Integer> pairLIZ = C0MF7.LIZ(LJ().a.l);
            Integer num = pairLIZ.first;
            int iIntValue2 = -1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            Integer num2 = pairLIZ.second;
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            if (iIntValue >= 0 && iIntValue2 > 0 && iIntValue2 < adapter.getItemCount() && iIntValue <= iIntValue2) {
                int i = iIntValue;
                while (true) {
                    View childAt = layoutManager.getChildAt(i - iIntValue);
                    if (childAt != null) {
                        RecyclerView recyclerView3 = LJ().a.l;
                        if (recyclerView3 != null) {
                            childViewHolder = recyclerView3.getChildViewHolder(childAt);
                        } else {
                            childViewHolder = null;
                        }
                        if ((childViewHolder instanceof AbstractC1910230zhS) && function1.invoke(((AbstractC1910230zhS) childViewHolder).b).booleanValue()) {
                            return;
                        }
                    }
                    if (i == iIntValue2) {
                        return;
                    } else {
                        i++;
                    }
                }
            }
        }
    }
}
