package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C00EI;
import X.C0XNL;
import X.C10HV;
import X.C10RI;
import X.C2264731Dds;
import X.InterfaceC1018160cUd;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.views.FpsRecyclerView;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class FpsRecyclerViewTouchLog extends FpsRecyclerView implements C10HV {
    public final int c;
    public float d;
    public float e;
    public float f;
    public float g;
    public InterfaceC1018160cUd h;
    public int i;
    public boolean j;
    public boolean k;

    public boolean getCanLoadLatest() {
        return this.k;
    }

    public boolean getCanLoadMore() {
        return this.j;
    }

    public int getCannotScrollHeightAtTop() {
        return this.i;
    }

    public int getMaxScrollSizeInY() {
        RecyclerView.LayoutManager layoutManager;
        View childAt;
        RecyclerView.LayoutManager layoutManager2;
        View childAt2;
        int spanCount;
        int itemCount;
        if (getChildCount() <= 0 || (layoutManager = getLayoutManager()) == null || (childAt = layoutManager.getChildAt(0)) == null || (layoutManager2 = getLayoutManager()) == null || (childAt2 = layoutManager2.getChildAt(getChildCount() - 1)) == null) {
            return 0;
        }
        int height = childAt.getHeight();
        RecyclerView.LayoutManager layoutManager3 = getLayoutManager();
        if (layoutManager3 instanceof GridLayoutManager) {
            spanCount = ((GridLayoutManager) layoutManager3).getSpanCount();
        } else {
            spanCount = 1;
        }
        if (layoutManager3 instanceof StaggeredGridLayoutManager) {
            spanCount = ((StaggeredGridLayoutManager) layoutManager3).getSpanCount();
        }
        Integer[] numArr = new Integer[3];
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = 0;
        }
        numArr[0] = Integer.valueOf((itemCount / spanCount) * height);
        numArr[1] = Integer.valueOf(childAt2.getBottom());
        numArr[2] = Integer.valueOf(childAt2.getBottom() - childAt.getTop());
        Integer num = (Integer) CollectionsKt___CollectionsKt.maxOrNull((Iterable) CollectionsKt__CollectionsKt.listOf((Object[]) numArr));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // X.C10HV
    public void setCanLoadLatest(boolean z) {
        this.k = z;
    }

    @Override // X.C10HV
    public void setCanLoadMore(boolean z) {
        this.j = z;
    }

    public void setCannotScrollHeightAtTop(int i) {
        this.i = i;
    }

    public final void setAccessibilityCallback(InterfaceC1018160cUd callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.h = callBack;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FpsRecyclerViewTouchLog(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        InterfaceC1018160cUd interfaceC1018160cUd;
        if (C2264731Dds.LIZ() && C00EI.LIZ && (interfaceC1018160cUd = this.h) != null) {
            interfaceC1018160cUd.J7();
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(motionEvent);
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.f = motionEvent.getX();
                this.g = motionEvent.getY();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FpsRecyclerViewTouchLog onInterceptTouchEvent:");
                sb.append(C10RI.LIZ(motionEvent.getAction()));
                sb.append(" touchSlop:");
                sb.append(this.c);
                sb.append(" result:");
                sb.append(zOnInterceptTouchEvent);
                ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb));
            } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float fAbs = Math.abs(x - this.f);
                float fAbs2 = Math.abs(y - this.g);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FpsRecyclerViewTouchLog onInterceptTouchEvent:");
                sb2.append(C10RI.LIZ(motionEvent.getAction()));
                sb2.append(" touchSlop:");
                sb2.append(this.c);
                sb2.append(" xDiff:");
                sb2.append(fAbs);
                sb2.append(" yDiff :");
                sb2.append(fAbs2);
                sb2.append(" result:");
                sb2.append(zOnInterceptTouchEvent);
                ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb2));
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnInterceptTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.FpsRecyclerViewTouchLog", "com_ss_android_ugc_aweme_profile_ui_widget_FpsRecyclerViewTouchLog_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.views.FpsRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getActionMasked());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                this.d = motionEvent.getX();
                this.e = motionEvent.getY();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FpsRecyclerViewTouchLog onTouchEvent:");
                sb.append(C10RI.LIZ(motionEvent.getAction()));
                sb.append(" touchSlop:");
                sb.append(this.c);
                sb.append(" result:");
                sb.append(zOnTouchEvent);
                ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb));
            } else if (numValueOf.intValue() == 3 || numValueOf.intValue() == 1) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                float fAbs = Math.abs(x - this.d);
                float fAbs2 = Math.abs(y - this.e);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("FpsRecyclerViewTouchLog onTouchEvent:");
                sb2.append(C10RI.LIZ(motionEvent.getAction()));
                sb2.append(" touchSlop:");
                sb2.append(this.c);
                sb2.append(" xDiff:");
                sb2.append(fAbs);
                sb2.append(" yDiff :");
                sb2.append(fAbs2);
                sb2.append(" result:");
                sb2.append(zOnTouchEvent);
                ALog.d("PANDA_AwemeHolderClick", StringBuilderCache.release(sb2));
            }
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.FpsRecyclerViewTouchLog", "com_ss_android_ugc_aweme_profile_ui_widget_FpsRecyclerViewTouchLog_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FpsRecyclerViewTouchLog(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestSendAccessibilityEvent(View child, AccessibilityEvent accessibilityEvent) {
        InterfaceC1018160cUd interfaceC1018160cUd;
        Intrinsics.checkNotNullParameter(child, "child");
        if (accessibilityEvent != null && accessibilityEvent.getEventType() == 32768 && (child.getTag() instanceof String)) {
            Object tag = child.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            if (TextUtils.equals((String) tag, "talk_back_root_flag") && C2264731Dds.LIZ() && C00EI.LIZ && (interfaceC1018160cUd = this.h) != null) {
                interfaceC1018160cUd.J7();
            }
        }
        return super.requestSendAccessibilityEvent(child, accessibilityEvent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FpsRecyclerViewTouchLog(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
        this.j = true;
    }
}
