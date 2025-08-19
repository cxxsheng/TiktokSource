package com.ss.ugc.android.editor.track.keyframe;

import X.C0SZH;
import X.C0SZI;
import X.C0SZJ;
import X.C726000STb;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FrameView extends View implements C0SZH {
    public final KeyframeDrawer a;
    public NLETrackSlot b;
    public C0SZJ c;
    public C0SZI d;

    public final C0SZI getCallback() {
        return this.d;
    }

    public final C0SZJ getFrameSelectChangeChangeListener() {
        return this.c;
    }

    @Override // X.C0SZH
    public final void LIZ() {
        C0SZJ c0szj = this.c;
        if (c0szj != null) {
            c0szj.LIZIZ();
        }
    }

    @Override // X.C0SZH
    public int getItemHeight() {
        return getMeasuredHeight();
    }

    @Override // X.C0SZH
    public int getItemWidth() {
        return getMeasuredWidth();
    }

    @Override // X.C0SZH
    public final boolean LJJIFFI() {
        C0SZI c0szi = this.d;
        if (c0szi != null) {
            return c0szi.LJJIFFI();
        }
        return false;
    }

    @Override // X.C0SZH
    public final boolean LJJIIZI() {
        C0SZI c0szi = this.d;
        if (c0szi != null) {
            return c0szi.LJJIIZI();
        }
        return false;
    }

    public final void setCallback(C0SZI c0szi) {
        this.d = c0szi;
    }

    public final void setFrameSelectChangeChangeListener(C0SZJ c0szj) {
        this.c = c0szj;
    }

    @Override // X.C0SZH
    public final void LIZJ(long j) {
        C0SZJ c0szj = this.c;
        if (c0szj != null) {
            c0szj.LIZ(j);
        }
    }

    public final void setSlot(NLETrackSlot slot) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.b = slot;
    }

    @Override // X.C0SZH
    public final void LIZIZ(String keyframeId) {
        Intrinsics.checkNotNullParameter(keyframeId, "keyframeId");
        C0SZJ c0szj = this.c;
        if (c0szj != null) {
            c0szj.LIZJ(keyframeId);
        }
    }

    public final void setFrameViewCallback(C0SZI frameViewCallback) {
        Intrinsics.checkNotNullParameter(frameViewCallback, "frameViewCallback");
        this.d = frameViewCallback;
        KeyframeDrawer keyframeDrawer = this.a;
        ALambdaS848S0100000_17 aLambdaS848S0100000_17 = new ALambdaS848S0100000_17(this, 1399);
        keyframeDrawer.getClass();
        keyframeDrawer.LJIIIIZZ = aLambdaS848S0100000_17;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.b != null && getVisibility() == 0) {
            KeyframeDrawer keyframeDrawer = this.a;
            NLETrackSlot slot = this.b;
            Intrinsics.checkNotNull(slot);
            keyframeDrawer.getClass();
            Intrinsics.checkNotNullParameter(slot, "slot");
            keyframeDrawer.LJI += keyframeDrawer.LJFF;
            ArrayList<NLETrackSlot> arrayListLJJL = slot.LJJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJL, "getKeyframes(...)");
            Iterator<NLETrackSlot> it = arrayListLJJL.iterator();
            NLETrackSlot nLETrackSlot = null;
            boolean z = false;
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                Intrinsics.checkNotNull(next);
                int itemWidth = keyframeDrawer.LIZ.getItemWidth();
                boolean z2 = KeyframeDrawer.LJIIIZ;
                if (itemWidth > 0 && Math.abs((C726000STb.LIZIZ() * KeyframeDrawer.LIZIZ(next, slot)) - keyframeDrawer.LJIIIIZZ.invoke().floatValue()) < KeyframeDrawer.LJIIJ.getValue().getWidth() / 2.0f && !z) {
                    z = true;
                    nLETrackSlot = next;
                } else if (keyframeDrawer.LIZ.LJJIFFI()) {
                    Bitmap value = KeyframeDrawer.LJIIJ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "access$getFrameIcon(...)");
                    keyframeDrawer.LIZ(value, canvas, slot, next, 1.0f);
                }
            }
            if (nLETrackSlot != null) {
                String uuid = nLETrackSlot.getUUID();
                if (keyframeDrawer.LIZ.LJJIFFI()) {
                    Bitmap value2 = KeyframeDrawer.LJIIJJI.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "access$getFrameSelectedIcon(...)");
                    keyframeDrawer.LIZ(value2, canvas, slot, nLETrackSlot, 1.2f);
                }
                if (z && !KeyframeDrawer.LJIIIZ) {
                    C0SZH c0szh = keyframeDrawer.LIZ;
                    Intrinsics.checkNotNull(uuid);
                    c0szh.LIZIZ(uuid);
                } else if (!Intrinsics.areEqual(keyframeDrawer.LJ, uuid)) {
                    C0SZH c0szh2 = keyframeDrawer.LIZ;
                    Intrinsics.checkNotNull(uuid);
                    c0szh2.LIZIZ(uuid);
                }
                Intrinsics.checkNotNull(uuid);
                keyframeDrawer.LJ = uuid;
            }
            if (!z && KeyframeDrawer.LJIIIZ) {
                keyframeDrawer.LIZ.LIZ();
            }
            KeyframeDrawer.LJIIIZ = z;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.keyframe.FrameView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new KeyframeDrawer(this);
    }
}
