package com.ss.ugc.android.editor.track.holder;

import X.C0LYR;
import X.C0ST4;
import X.C0STD;
import X.C0STI;
import X.C721270SAw;
import X.C726000STb;
import android.graphics.Bitmap;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.track.TrackItemDisplayStyle;
import com.ss.ugc.android.editor.track.TrackPanel;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.holder.VideoTrackHolder;
import com.ss.ugc.android.editor.track.widget.ItemTrackLayout;
import com.ss.ugc.android.editor.track.widget.MultiTrackLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes10.dex */
public final class VideoTrackHolder implements CoroutineScope {
    public static final int i = C726000STb.LIZIZ * 5;
    public final TrackPanel a;
    public final MultiTrackLayout b;
    public final CoroutineContext c;
    public final C0LYR d;
    public final Lazy e;
    public C0ST4 f;
    public int g;
    public Integer h;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.c;
    }

    public final boolean LIZ(int i2) {
        NLETrackSlot nLETrackSlot;
        NLESegmentTransition nLESegmentTransitionLJJJLL;
        MultiTrackLayout multiTrackLayout = this.b;
        if (!multiTrackLayout.LIZIZ(i2) || (nLETrackSlot = ((ItemTrackLayout) ((ArrayList) multiTrackLayout.a).get(i2)).f14168m) == null || (nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL()) == null) {
            return false;
        }
        return nLESegmentTransitionLJJJLL.LIZJ();
    }

    public final void LIZJ(boolean z) {
        MultiTrackLayout multiTrackLayout = this.b;
        if (multiTrackLayout.LIZIZ(multiTrackLayout.l)) {
            if (z) {
                multiTrackLayout.setLineType(multiTrackLayout.l);
            } else {
                multiTrackLayout.setNormalType(Integer.valueOf(multiTrackLayout.l));
                multiTrackLayout.l = -1;
            }
            C0STD c0std = multiTrackLayout.e;
            if (c0std != null) {
                c0std.LLIIZ(multiTrackLayout.getSelectedSegment(), multiTrackLayout.f14172m, false);
            }
        }
    }

    public VideoTrackHolder(TrackPanel trackPanel, MultiTrackLayout multiTrack) {
        Intrinsics.checkNotNullParameter(trackPanel, "trackPanel");
        Intrinsics.checkNotNullParameter(multiTrack, "multiTrack");
        this.a = trackPanel;
        this.b = multiTrack;
        this.c = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
        C0LYR c0lyr = new C0LYR(multiTrack);
        this.d = c0lyr;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1398));
        trackPanel.LJII(c0lyr);
        C0ST4 c0st4 = new C0ST4() { // from class: X.0ST2
            @Override // X.C0ST4
            public final void LIZIZ(NLETrackSlot segment) {
                Intrinsics.checkNotNullParameter(segment, "segment");
                VideoTrackHolder videoTrackHolder = this.LIZ;
                C0LYR c0lyr2 = videoTrackHolder.d;
                c0lyr2.f = -1;
                c0lyr2.d = 0.0f;
                c0lyr2.e = -1;
                TrackPanel.LJIJJ(videoTrackHolder.a, false, null, 3);
                C0ST4 c0st42 = this.LIZ.f;
                if (c0st42 != null) {
                    c0st42.LIZIZ(segment);
                }
            }

            @Override // X.C0ST4
            public final void LIZ(NLETrackSlot segment, int i2) {
                Intrinsics.checkNotNullParameter(segment, "segment");
                VideoTrackHolder videoTrackHolder = this.LIZ;
                videoTrackHolder.d.f = i2;
                TrackPanel.LJIJJ(videoTrackHolder.a, false, null, 3);
                C0ST4 c0st42 = this.LIZ.f;
                if (c0st42 != null) {
                    c0st42.LIZ(segment, i2);
                }
            }

            @Override // X.C0ST4
            public final void LIZJ(NLETrackSlot slot, int i2, int i3, int i4, int i5, float f) {
                Intrinsics.checkNotNullParameter(slot, "slot");
                VideoTrackHolder videoTrackHolder = this.LIZ;
                C0LYR c0lyr2 = videoTrackHolder.d;
                c0lyr2.f = i5;
                c0lyr2.d = f;
                c0lyr2.e = i2;
                C0ST4 c0st42 = videoTrackHolder.f;
                if (c0st42 != null) {
                    c0st42.LIZJ(slot, i2, i3, i4, i5, f);
                }
            }
        };
        C0STI c0sti = new C0STI() { // from class: X.0ST3
            @Override // X.C0STI
            public final List<Long> LIZIZ() {
                return CollectionsKt__CollectionsKt.emptyList();
            }

            @Override // X.C0STI
            public final Bitmap LIZ(int i2, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                return this.LIZ.a.LJIILL(i2, path);
            }
        };
        multiTrack.f14173t = c0st4;
        multiTrack.u = c0sti;
        this.h = -1;
    }

    public final void LIZIZ(NLETrack track, boolean z, RefreshFrom from) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("track.stage = ");
        sb.append(track.getStage());
        sb.append(", trackStage = ");
        sb.append(this.h);
        C721270SAw.LIZIZ("VideoTrackHolder", StringBuilderCache.release(sb));
        NLENode stage = track.getStage();
        Integer numValueOf2 = null;
        if (stage != null) {
            numValueOf = Integer.valueOf((int) stage.getId());
        } else {
            numValueOf = null;
        }
        if (Intrinsics.areEqual(numValueOf, this.h) && !z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("same stage no need to refresh ");
            sb2.append(this.h);
            sb2.append(' ');
            C721270SAw.LIZIZ("VideoTrackHolder", StringBuilderCache.release(sb2));
            return;
        }
        NLENode stage2 = track.getStage();
        if (stage2 != null) {
            numValueOf2 = Integer.valueOf((int) stage2.getId());
        }
        this.h = numValueOf2;
        ArrayList<NLETrackSlot> arrayListLJJLIIJ = track.LJJLIIJ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
        C721270SAw.LJ("VideoTrackHolder", "start reload video track");
        MultiTrackLayout multiTrackLayout = this.b;
        multiTrackLayout.getClass();
        if (!multiTrackLayout.i) {
            multiTrackLayout.setClipChildren(false);
            multiTrackLayout.i = true;
            multiTrackLayout.j = TrackItemDisplayStyle.DURATION_DEPENDENT_WIDTH;
        }
        multiTrackLayout.LJ(track, arrayListLJJLIIJ);
        C0LYR c0lyr = this.d;
        c0lyr.getClass();
        c0lyr.c = arrayListLJJLIIJ;
        TrackPanel.LJIJJ(this.a, false, from, 1);
        C721270SAw.LJ("VideoTrackHolder", "end reload video track");
    }

    public static void LIZLLL(VideoTrackHolder videoTrackHolder, int i2, boolean z, boolean z2, int i3) {
        if ((i3 & 2) != 0) {
            z = false;
        }
        if ((i3 & 4) != 0) {
            z2 = false;
        }
        MultiTrackLayout multiTrackLayout = videoTrackHolder.b;
        multiTrackLayout.q = i2;
        Iterator it = ((ArrayList) multiTrackLayout.a).iterator();
        while (it.hasNext()) {
            ((ItemTrackLayout) it.next()).LJIILLIIL(i2);
        }
        multiTrackLayout.LIZJ();
        if (Math.abs(i2 - videoTrackHolder.g) >= i || z2) {
            TrackPanel.LJIJJ(videoTrackHolder.a, z, null, 2);
            videoTrackHolder.g = i2;
        }
    }
}
