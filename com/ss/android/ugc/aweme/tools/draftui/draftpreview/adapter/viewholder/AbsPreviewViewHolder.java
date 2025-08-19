package com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder;

import X.C0R3T;
import X.C1FH1;
import X.C2268221DjV;
import X.C410370FwG;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.widgetcompat.LineProgressBar;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public abstract class AbsPreviewViewHolder extends RecyclerView.ViewHolder {
    public final C0R3T a;
    public boolean b;
    public boolean c;
    public AwemeDraft d;
    public VideoPublishEditModel e;
    public boolean f;
    public boolean g;
    public String h;
    public LineProgressBar i;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final long f13104m;
    public final C1FH1 n;

    public abstract void k2();

    public abstract void o2(AwemeDraft awemeDraft, VideoPublishEditModel videoPublishEditModel);

    public abstract void recyclerItem();

    public abstract void stopVideo();

    public final void p2() {
        this.k = true;
        LineProgressBar lineProgressBar = this.i;
        if (lineProgressBar != null) {
            if (!this.l) {
                TimonTransmit.android_view_View_removeCallbacks(lineProgressBar, this.n);
                lineProgressBar.setVisibility(0);
                TimonTransmit.android_view_View_postDelayed(lineProgressBar, this.n, this.f13104m);
                return;
            }
            lineProgressBar.LIZ();
        }
    }

    public final void q2() {
        this.k = false;
        LineProgressBar lineProgressBar = this.i;
        if (lineProgressBar != null) {
            TimonTransmit.android_view_View_removeCallbacks(lineProgressBar, this.n);
        }
        LineProgressBar lineProgressBar2 = this.i;
        if (lineProgressBar2 != null) {
            lineProgressBar2.LIZIZ();
        }
        LineProgressBar lineProgressBar3 = this.i;
        if (lineProgressBar3 != null) {
            lineProgressBar3.setVisibility(8);
        }
    }

    public final void h2() {
        LineProgressBar lineProgressBar = this.i;
        if (lineProgressBar != null) {
            ValueAnimator valueAnimator = lineProgressBar.d;
            if (valueAnimator != null) {
                valueAnimator.removeAllUpdateListeners();
                lineProgressBar.d.cancel();
            }
            ObjectAnimator objectAnimator = lineProgressBar.e;
            if (objectAnimator != null) {
                objectAnimator.removeAllListeners();
                lineProgressBar.e.cancel();
            }
            ObjectAnimator objectAnimator2 = lineProgressBar.f;
            if (objectAnimator2 != null) {
                objectAnimator2.removeAllListeners();
                lineProgressBar.f.cancel();
            }
            lineProgressBar.clearAnimation();
        }
    }

    public final void m2() {
        String strLJJIJIIJI;
        AwemeDraft awemeDraft = this.d;
        String draftId = null;
        if (awemeDraft != null) {
            strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        } else {
            strLJJIJIIJI = null;
        }
        if (!TextUtils.isEmpty(strLJJIJIIJI)) {
            C0R3T c0r3t = this.a;
            AwemeDraft awemeDraft2 = this.d;
            if (awemeDraft2 != null) {
                draftId = awemeDraft2.LJJIJIIJI();
            }
            Intrinsics.checkNotNull(draftId);
            c0r3t.getClass();
            Intrinsics.checkNotNullParameter(draftId, "draftId");
            c0r3t.e.put(draftId, Boolean.TRUE);
        }
    }

    public static void j2(VideoPublishEditModel videoPublishEditModel) {
        EditPreviewInfo previewInfo;
        List<EditVideoSegment> videoList;
        Ref.IntRef intRef = new Ref.IntRef();
        if (videoPublishEditModel != null && (previewInfo = videoPublishEditModel.getPreviewInfo()) != null && (videoList = previewInfo.getVideoList()) != null && videoList.size() > 1) {
            intRef.element = 1;
        }
        CreativeMonitorExperiment.LJII("draft_play", new ALambdaS482S0200000_9(videoPublishEditModel, intRef, 167));
    }

    public final void i2(VideoPublishEditModel videoPublishEditModel) {
        EditPreviewInfo previewInfo;
        List<EditVideoSegment> videoList;
        Ref.IntRef intRef = new Ref.IntRef();
        if (videoPublishEditModel != null && (previewInfo = videoPublishEditModel.getPreviewInfo()) != null && (videoList = previewInfo.getVideoList()) != null && videoList.size() > 1) {
            intRef.element = 1;
        }
        CreativeMonitorExperiment.LJII("draft_play_time", new ALambdaS232S0300000_9(videoPublishEditModel, intRef, this, 63));
    }

    public final void l2(AwemeDraft awemeDraft) {
        AwemeDraft awemeDraft2;
        String strLJJIJIIJI;
        this.d = awemeDraft;
        VideoPublishEditModel videoPublishEditModelLJJJI = null;
        if (awemeDraft != null) {
            videoPublishEditModelLJJJI = C2268221DjV.LIZ().LJIIZILJ().LJJJI(awemeDraft, null, "DraftInternalService");
        }
        this.e = videoPublishEditModelLJJJI;
        if (videoPublishEditModelLJJJI != null) {
            videoPublishEditModelLJJJI.setFromDraft(true);
        }
        C0R3T c0r3t = this.a;
        VideoPublishEditModel videoPublishEditModel = this.e;
        AwemeDraft awemeDraft3 = this.d;
        c0r3t.getClass();
        if (awemeDraft3 != null && videoPublishEditModel != null) {
            c0r3t.d.put(awemeDraft3.LJJIJIIJI(), videoPublishEditModel);
            if (!C410370FwG.LIZ(c0r3t.c)) {
                ArrayList<AwemeDraft> arrayList = c0r3t.c;
                Intrinsics.checkNotNull(arrayList);
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    ArrayList<AwemeDraft> arrayList2 = c0r3t.c;
                    if (arrayList2 != null && (awemeDraft2 = arrayList2.get(i)) != null && (strLJJIJIIJI = awemeDraft2.LJJIJIIJI()) != null && strLJJIJIIJI.equals(awemeDraft3.LJJIJIIJI())) {
                        if (i >= 0) {
                            ArrayList<AwemeDraft> arrayList3 = c0r3t.c;
                            Intrinsics.checkNotNull(arrayList3);
                            arrayList3.set(i, awemeDraft3);
                        }
                    } else {
                        i++;
                    }
                }
            }
        }
        if (this.f) {
            C0R3T c0r3t2 = this.a;
            VideoPublishEditModel videoPublishEditModel2 = this.e;
            if (awemeDraft != null) {
                c0r3t2.a.Yk1(awemeDraft);
            }
            if (videoPublishEditModel2 != null) {
                c0r3t2.a.Zk1(videoPublishEditModel2);
            } else {
                c0r3t2.getClass();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FH1] */
    public AbsPreviewViewHolder(C0R3T parentAdapter, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(parentAdapter, "parentAdapter");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = parentAdapter;
        this.h = "";
        this.f13104m = 300L;
        this.n = new Runnable() { // from class: X.1FH1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LineProgressBar lineProgressBar;
                AbsPreviewViewHolder absPreviewViewHolder = this.a;
                if (absPreviewViewHolder.k && (lineProgressBar = absPreviewViewHolder.i) != null) {
                    lineProgressBar.LIZ();
                }
            }
        };
    }
}
