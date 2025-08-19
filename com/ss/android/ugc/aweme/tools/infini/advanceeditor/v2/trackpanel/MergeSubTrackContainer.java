package com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.trackpanel;

import X.C0SSS;
import X.C0SUP;
import X.C0XNL;
import X.C726000STb;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.editor.track.fuctiontrack.TrackGroup;
import com.ss.ugc.android.editor.track.widget.EditScroller;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class MergeSubTrackContainer extends EditScroller {
    public final Map<NLETrackSlot, C0SSS> i;
    public C0SUP j;
    public final OverScroller k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f13151m;

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public final void LIZ(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
    }

    public final int getItemHeight$tools_creative_infini_edit_release() {
        return this.l;
    }

    public final int getItemMargin$tools_creative_infini_edit_release() {
        return this.f13151m;
    }

    @Override // android.view.View
    public final void computeScroll() {
        if (this.k.computeScrollOffset()) {
            LIZJ(getScrollX(), this.k.getCurrY(), false, false, false);
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.dispatchDraw(canvas);
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.adv.v2.tra47.MergeSubTrackContainer", "com_ss_android_ugc_aweme_tools_infini_advanceeditor_v2_trackpanel_MergeSubTrackContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAdapter(C0SUP adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        if (Intrinsics.areEqual(this.j, adapter)) {
            return;
        }
        this.j = adapter;
        ((LinkedHashMap) this.i).clear();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setScrollY(0);
        this.l = adapter.LIZ();
        this.f13151m = adapter.LIZJ();
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller
    public void setTimelineScale(float f) {
        if (getTimelineScale() != f) {
            super.setTimelineScale(f);
            Iterator it = ((LinkedHashMap) this.i).values().iterator();
            while (it.hasNext()) {
                ((C0SSS) it.next()).LIZIZ.setTimelineScale(f);
            }
            requestLayout();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MergeSubTrackContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = new LinkedHashMap();
        this.k = new OverScroller(context);
    }

    @Override // com.ss.ugc.android.editor.track.widget.EditScroller, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size;
        if (this.i.isEmpty()) {
            size = 0;
        } else {
            C0SUP c0sup = this.j;
            if (c0sup != null) {
                size = c0sup.LIZIZ();
            } else {
                size = this.i.size() * (this.l + this.f13151m);
            }
        }
        setMeasuredDimension(FrameLayout.getDefaultSize(getSuggestedMinimumWidth(), i), size);
        for (Map.Entry entry : ((LinkedHashMap) this.i).entrySet()) {
            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) entry.getKey();
            ((C0SSS) entry.getValue()).LIZIZ.getView().measure(View.MeasureSpec.makeMeasureSpec(Math.round(((nLETimeSpaceNode.LIZLLL() - nLETimeSpaceNode.LJ()) / 1000) * C726000STb.LIZIZ()), 1073741824), View.MeasureSpec.makeMeasureSpec(this.l, 1073741824));
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = TrackGroup.P;
        int i6 = TrackGroup.R;
        for (Map.Entry entry : ((LinkedHashMap) this.i).entrySet()) {
            NLETimeSpaceNode nLETimeSpaceNode = (NLETimeSpaceNode) entry.getKey();
            C0SSS c0sss = (C0SSS) entry.getValue();
            int paddingTop = getPaddingTop();
            int i7 = c0sss.LIZ;
            int i8 = this.l;
            int i9 = paddingTop + (i7 * (this.f13151m + i8));
            View view = c0sss.LIZIZ.getView();
            int iRound = Math.round((nLETimeSpaceNode.LJ() / 1000) * C726000STb.LIZIZ()) + i6;
            view.layout(iRound, i9, view.getMeasuredWidth() + iRound, i8 + i9);
        }
    }
}
