package com.ixigua.create.publish.video.coverpick.view;

import X.C0LX0;
import X.C0XNL;
import X.C1770200w3b;
import X.C527320KfP;
import X.C548650LWy;
import X.C548660LWz;
import X.InterfaceC548580LWr;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import com.bytedance.android.replay.ReplayContext;
import com.ixigua.create.publish.video.coverpick.other.VideoFrameCache;
import com.ixigua.create.publish.video.coverpick.view.CoverVideoFrameView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CoverFrameTrackLayout extends RelativeLayout implements InterfaceC548580LWr {
    public final List<C548650LWy> a;
    public final RelativeLayout b;
    public final List<C1770200w3b> c;
    public boolean d;
    public final int e;
    public int f;
    public int g;
    public C0LX0 h;
    public VideoFrameCache i;
    public final C548660LWz j;

    @Override // X.InterfaceC548580LWr
    public int getHasScrolledX() {
        return this.f;
    }

    public final int getMyScrollX() {
        return this.f;
    }

    public final int getPreSelectedIndex() {
        return this.e;
    }

    public final void setCache(VideoFrameCache videoFrameCache) {
        this.i = videoFrameCache;
    }

    public final void setVideoTrackListener(C0LX0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    @Override // X.InterfaceC548580LWr
    public final void LIZ(final int i) {
        C527320KfP.LIZ().post(new Runnable() { // from class: X.0LWx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CoverVideoFrameView coverVideoFrameView;
                if (i >= 0) {
                    int size = ((ArrayList) this.a).size();
                    int i2 = i;
                    if (size > i2 && (coverVideoFrameView = ((C548650LWy) ((ArrayList) this.a).get(i2)).e) != null) {
                        coverVideoFrameView.postInvalidate();
                    }
                }
            }
        });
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

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0LWz] */
    public CoverFrameTrackLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.a = new ArrayList();
        this.b = new RelativeLayout(getContext());
        this.c = new ArrayList();
        this.e = -1;
        this.g = 1001;
        this.j = new C0LX0() { // from class: X.0LWz
            @Override // X.C0LX0
            public final void LJJJ(int i, int i2, boolean z, boolean z2, boolean z3) {
                C0LX0 c0lx0 = this.a.h;
                if (c0lx0 != null) {
                    c0lx0.LJJJ(i, i2, z, z2, z3);
                }
            }
        };
    }
}
