package com.ss.android.ugc.aweme.util;

import X.C14HE;
import X.C1700300uEr;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.photos.annotation.PhotoScaleScene;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class VideoScalingPanelUtil {
    public static final VideoScalingPanelUtil INSTANCE = new VideoScalingPanelUtil();

    public static void LIZJ(IFeedViewHolder viewHolder) {
        MutableLiveData<C1700300uEr> mutableLiveData;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (LIZ(viewHolder)) {
            return;
        }
        C1700300uEr c1700300uEr = new C1700300uEr(1.0f, 0.0f);
        c1700300uEr.LIZLLL = viewHolder.getFeedPlayerView().getVideoView();
        FeedItemFragmentVM feedVM = viewHolder.getFeedVM();
        if (feedVM != null && (mutableLiveData = feedVM.c5) != null) {
            mutableLiveData.postValue(c1700300uEr);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x006e, code lost:
    
        if (r7 != null) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0110 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0105 A[PHI: r3
      0x0105: PHI (r3v1 boolean) = (r3v0 boolean), (r3v8 boolean) binds: [B:94:0x0101, B:13:0x0028] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010a A[PHI: r2 r3
      0x010a: PHI (r2v1 boolean) = (r2v0 boolean), (r2v6 boolean), (r2v6 boolean) binds: [B:97:0x0106, B:16:0x0032, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x010a: PHI (r3v2 boolean) = (r3v1 boolean), (r3v7 boolean), (r3v7 boolean) binds: [B:97:0x0106, B:16:0x0032, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r10) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.util.VideoScalingPanelUtil.LIZ(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder):boolean");
    }

    public static void LIZIZ(float f, boolean z, IFeedViewHolder viewHolder, PhotoScaleScene scene) {
        float f2;
        float f3;
        float f4;
        MutableLiveData<VideoScalingParams> mutableLiveData;
        MutableLiveData<C1700300uEr> mutableLiveData2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZ(viewHolder)) {
            return;
        }
        if (z) {
            f2 = f;
            f3 = 0.0f;
            f4 = f;
        } else {
            f2 = 0.0f;
            f3 = f;
            f4 = 0.0f;
        }
        C1700300uEr c1700300uEr = new C1700300uEr(f2, f3);
        c1700300uEr.LIZLLL = viewHolder.getFeedPlayerView().getVideoView();
        FeedItemFragmentVM feedVM = viewHolder.getFeedVM();
        if (feedVM != null && (mutableLiveData2 = feedVM.c5) != null) {
            mutableLiveData2.setValue(c1700300uEr);
        }
        VideoScalingParams videoScalingParams = new VideoScalingParams(f4, f, 0, null, 96);
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LIZLLL = viewHolder.getFeedPlayerView().getVideoView();
        videoScalingParams.LJII = false;
        videoScalingParams.LJIIIIZZ = false;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIILJJIL = scene;
        FeedItemFragmentVM feedVM2 = viewHolder.getFeedVM();
        if (feedVM2 != null && (mutableLiveData = feedVM2.d5) != null) {
            mutableLiveData.postValue(videoScalingParams);
        }
    }

    public static void LIZLLL(float f, float f2, IFeedViewHolder viewHolder, PhotoScaleScene scene) {
        MutableLiveData<VideoScalingParams> mutableLiveData;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (LIZ(viewHolder)) {
            return;
        }
        VideoScalingParams videoScalingParams = new VideoScalingParams(f, f2, 0, null, 96);
        videoScalingParams.LIZJ = C14HE.LJIJ;
        videoScalingParams.LIZLLL = viewHolder.getFeedPlayerView().getVideoView();
        videoScalingParams.LJII = false;
        videoScalingParams.LJIIIIZZ = false;
        videoScalingParams.LJI = true;
        videoScalingParams.LJIILJJIL = scene;
        FeedItemFragmentVM feedVM = viewHolder.getFeedVM();
        if (feedVM != null && (mutableLiveData = feedVM.d5) != null) {
            mutableLiveData.postValue(videoScalingParams);
        }
    }
}
