package com.ss.android.ugc.aweme.memories.ui.gallery;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes46.dex */
public final class GalleryThumbnailView extends RecyclerView {
    public GalleryThumbnailView() {
        throw null;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ui.gal.GalleryThumbnailView", "com_ss_android_ugc_aweme_memories_ui_gallery_GalleryThumbnailView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GalleryThumbnailView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final boolean fling(int i, int i2) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        if (i > 0) {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtMost(i, 8000);
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i, -8000);
        }
        if (i2 > 0) {
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtMost(i2, 8000);
        } else {
            iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(i2, -8000);
        }
        return super.fling(iCoerceAtLeast, iCoerceAtLeast2);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0186  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void scrollTo(int r15, int r16) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.memories.ui.gallery.GalleryThumbnailView.scrollTo(int, int):void");
    }
}
